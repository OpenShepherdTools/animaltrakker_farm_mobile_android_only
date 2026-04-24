package com.weyr_associates.animaltrakkerfarmmobile.app.select.animal

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.weyr_associates.animaltrakkerfarmmobile.app.core.ErrorReport
import com.weyr_associates.animaltrakkerfarmmobile.app.core.Result
import com.weyr_associates.animaltrakkerfarmmobile.app.core.kt.coroutines.awaitAll
import com.weyr_associates.animaltrakkerfarmmobile.app.core.kt.coroutines.channel.sendIn
import com.weyr_associates.animaltrakkerfarmmobile.app.core.kt.coroutines.flow.mapToResult
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.AnimalRepository
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.IdTypeRepository
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.SexRepository
import com.weyr_associates.animaltrakkerfarmmobile.app.settings.LoadActiveDefaultSettings
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBasicInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId
import com.weyr_associates.animaltrakkerfarmmobile.model.IdType
import com.weyr_associates.animaltrakkerfarmmobile.model.Species
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.shareIn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SelectAnimalViewModel(
    private val databaseHandler: DatabaseHandler,
    private val params: SelectAnimalParams,
    private val animalRepository: AnimalRepository,
    private val idTypesRepository: IdTypeRepository,
    private val sexRepository: SexRepository,
    private val loadDefaultSettings: LoadActiveDefaultSettings
) : ViewModel() {

    companion object {

        //NOTE: If these values change, update the error report
        //summary for when loading these values from settings fails.
        private val ID_SPECIES_DEFAULT = Species.ID_SHEEP
        private val ID_TYPE_DEFAULT = IdType.ID_TYPE_ID_NAME

        private val ID_TYPE_PLACEHOLDER = IdType(
            id = ID_TYPE_DEFAULT,
            name = "",
            abbreviation = "",
            order = 0
        )

        private val ERROR_REPORT_ACTION_LOAD_DEFAULTS = "Load Defaults"
        private val ERROR_REPORT_SUMMARY_LOAD_DEFAULTS by lazy {
            "Failed to load default species and default id type. Continuing with species id $ID_SPECIES_DEFAULT and id type id $ID_TYPE_DEFAULT."
        }
    }

    data class ViewState(
        val isLoading: Boolean = false,
        val showIdTypeFilter: Boolean = true,
        val searchTerm: String = "",
        val idType: IdType = ID_TYPE_PLACEHOLDER,
        val animalInfo: List<AnimalBasicInfo>? = null
    )

    private data class Defaults(
        val speciesId: EntityId,
        val defaultIdType: IdType
    )

    private data class SearchCriteria(
        val searchTerm: String,
        val speciesId: EntityId,
    )

    private data class SearchResults(
        val criteria: SearchCriteria,
        val animalInfo: List<AnimalBasicInfo>?
    )

    private data class SearchAction(
        val criteria: SearchCriteria,
        val dataSource: SearchDataSource,
        val idType: IdType
    )

    private data class SearchError(
        val criteria: SearchCriteria,
        val dataSource: String,
        val error: Throwable
    )

    private val dataSourceFlow = MutableStateFlow<SearchDataSource>(
        createInitialDataSource(ID_TYPE_PLACEHOLDER)
    )

    private val defaultsFlow: Flow<Defaults> = flow { emit(loadDefaults()) }
        .catch {
            notifyOfError(
                ErrorReport(
                    action = ERROR_REPORT_ACTION_LOAD_DEFAULTS,
                    summary = ERROR_REPORT_SUMMARY_LOAD_DEFAULTS,
                    it
                )
            )
            emit(Defaults(ID_SPECIES_DEFAULT, ID_TYPE_PLACEHOLDER))
        }
        .shareIn(viewModelScope, SharingStarted.Lazily, replay = 1)

    private val isLoadingDefaults = MutableStateFlow(false)
    private val isLoadingSearchResults = MutableStateFlow(false)

    private val searchTermChannel = Channel<String>()
    private val searchTermFlow = searchTermChannel.receiveAsFlow()
        .onStart { emit("") }
        .debounce(500L)
        .shareIn(viewModelScope, SharingStarted.Lazily)

    private val searchIdTypeChannel = Channel<IdType>()
    private val searchIdTypeFlow = searchIdTypeChannel.receiveAsFlow()
        .onStart { emit(defaultsFlow.map { it.defaultIdType }.first()) }
        .shareIn(viewModelScope, SharingStarted.Lazily)

    private val isLoadingFlow = combine(
        isLoadingDefaults,
        isLoadingSearchResults
    ) { isLoadingDefaults, isLoadingSearchResults ->
        isLoadingDefaults || isLoadingSearchResults
    }

    private val criteriaFlow = combine(
        defaultsFlow,
        searchTermFlow
    ) { defaults, term ->
        SearchCriteria(term, defaults.speciesId)
    }

    private val searchResultsFlow: Flow<Result<SearchResults, SearchError>> =
        combine(criteriaFlow, dataSourceFlow, searchIdTypeFlow) { criteria, dataSource, idType ->
            SearchAction(criteria, dataSource, idType)
        }.flatMapLatest { action ->
            performSearch(action.criteria, action.dataSource)
                .mapToResult { SearchError(action.criteria, action.dataSource.dataSourceName, it) }
        }.shareIn(viewModelScope, SharingStarted.Lazily)

    private val searchErrorFlow: Flow<ErrorReport> =
        searchResultsFlow.filterIsInstance<Result.Failure<SearchResults, SearchError>>()
            .map { createSearchErrorReport(it.error) }

    private val animalInfoFlow = searchResultsFlow.map {
        when (it) {
            is Result.Success -> it.data.animalInfo
            else -> null
        }
    }

    val viewStateFlow: StateFlow<ViewState> = combine(
        isLoadingFlow, dataSourceFlow, searchTermFlow, searchIdTypeFlow, animalInfoFlow
    ) { isLoading, dataSource, searchTerm, searchIdType, animalInfo ->
        ViewState(
            isLoading = isLoading,
            showIdTypeFilter = dataSource.showIdTypeFilter,
            searchTerm = searchTerm,
            idType = searchIdType,
            animalInfo = animalInfo
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.Lazily,
        ViewState(
            isLoading = true,
            showIdTypeFilter = dataSourceFlow.value.showIdTypeFilter
        )
    )

    private val _errorReportChannel = Channel<ErrorReport>()
    val errorReportFlow = _errorReportChannel.receiveAsFlow()

    init {
        viewModelScope.launch {
            searchErrorFlow.collectLatest { notifyOfError(it) }
        }
        viewModelScope.launch {
            if (params is SelectAnimalParams.Default) {
                searchIdTypeFlow.collectLatest { idType ->
                    dataSourceFlow.update {
                        DefaultSearchDataSource(
                            params.sexStandard,
                            idType,
                            animalRepository
                        )
                    }
                }
            }
        }
    }

    fun updateSearchTerm(term: String) {
        searchTermChannel.sendIn(viewModelScope, term)
    }

    fun updateSearchIdType(idType: IdType) {
        searchIdTypeChannel.sendIn(viewModelScope, idType)
    }

    override fun onCleared() {
        super.onCleared()
        databaseHandler.close()
    }

    private fun createInitialDataSource(defaultIdType: IdType): SearchDataSource {
        return when (params) {
            is SelectAnimalParams.Default -> DefaultSearchDataSource(
                params.sexStandard, defaultIdType, animalRepository
            )
            is SelectAnimalParams.ParentSelection -> ParentSelectionSearchDataSource(
                params.speciesId, params.sexStandard, animalRepository, sexRepository
            )
        }
    }

    private suspend fun loadDefaults(): Defaults {

        isLoadingDefaults.update { true }

        //TODO: Remove explicit dispatcher here once underlying repositories use suspend and are made main safe.
        val defaultSettingsAsync = viewModelScope.async(Dispatchers.IO) {
            loadDefaultSettings()
        }
        //TODO: Remove explicit dispatcher here once underlying repositories use suspend and are made main safe.
        val defaultIdTypeAsync = viewModelScope.async(Dispatchers.IO) {
            idTypesRepository.queryForIdType(ID_TYPE_DEFAULT)
        }
        val defaults = awaitAll(defaultSettingsAsync, defaultIdTypeAsync) { defaultSettings, defaultIdType ->
            val idType = requireNotNull(defaultIdType)
            val dataSource = dataSourceFlow.value
            val speciesId = dataSource.resolveSpeciesId(defaultSettings.speciesId)
            if (dataSource is DefaultSearchDataSource) {
                dataSourceFlow.update { dataSource.withIdType(idType) }
            }
            Defaults(speciesId, idType)
        }

        isLoadingDefaults.update { false }

        return defaults
    }

    private fun performSearch(
        criteria: SearchCriteria,
        dataSource: SearchDataSource
    ): Flow<SearchResults> = flow {
        try {
            isLoadingSearchResults.update { true }
            val results = withContext(Dispatchers.IO) {
                dataSource.search(criteria.searchTerm, criteria.speciesId)
            }
            emit(SearchResults(criteria, results))
        } finally {
            isLoadingSearchResults.update { false }
        }
    }

    private fun createSearchErrorReport(searchError: SearchError): ErrorReport {
        val criteria = searchError.criteria
        val summary = """
            |The search for an animal failed.
            |dataSource=${searchError.dataSource}, searchTerm=${criteria.searchTerm}, speciesId=${criteria.speciesId}
            """.trimMargin()
        return ErrorReport(
            action = "Lookup Animal",
            summary = summary,
            error = searchError.error
        )
    }

    private suspend fun notifyOfError(errorReport: ErrorReport) {
        _errorReportChannel.send(errorReport)
    }
}
