package com.weyr_associates.animaltrakkerfarmmobile

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.Button
import androidx.constraintlayout.widget.ConstraintLayout

class RequiredPermissionsView : ConstraintLayout {

    var onOpenRequiredPermissions: (() -> Unit)? = null

    constructor(context: Context) : super(context)
    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)

    init {
        LayoutInflater.from(context).inflate(R.layout.view_required_permissions, this, true)
        requireViewById<Button>(R.id.button_open_required_permissions)
            .setOnClickListener {
                onOpenRequiredPermissions?.invoke()
            }
    }
}
