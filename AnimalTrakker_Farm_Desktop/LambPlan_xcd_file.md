---
publish: false
---
```xml
<?xml version="1.0" encoding="utf-8"?>
<?xml-stylesheet type="text/xsl" href="xsdTransform.xslt"?>
<xs:schema version="2.0.0" targetNamespace="http://www.sheepgenetics.org.au/sheepgenetics"
	elementFormDefault="qualified" xmlns:xs="http://www.w3.org/2001/XMLSchema" xmlns="http://www.sheepgenetics.org.au/sheepgenetics">
	<xs:simpleType name="sixteendigitid">
		<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
			<xsd:documentation
				xmlns:xsd="http://www.w3.org/2001/XMLSchema">
				Sixteen digit Sheep Genetics ID of the form
				000000-0000-000000, alpha numerics should be avoided in
				the year portion
			</xsd:documentation>
		</xsd:annotation>
		<xs:restriction base="xs:string">
			<xs:pattern value="[A-Z0-9]{6}[\-]?[0-9]{4}[\-]?[A-Z0-9]{6}"></xs:pattern>
		</xs:restriction>
	</xs:simpleType>
	<xs:simpleType name="visualscore">
		<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
			<xsd:documentation
				xmlns:xsd="http://www.w3.org/2001/XMLSchema">Visual scores are single numeric digits ranging from 0-5
			</xsd:documentation>
		</xsd:annotation>
		<xs:restriction base="xs:decimal">
			<xs:minInclusive value="0"></xs:minInclusive>
			<xs:maxInclusive value="5"></xs:maxInclusive>
		</xs:restriction>
	</xs:simpleType>
	<xs:simpleType name="birthreartype">
		<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
			<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema"> Single digit number
				for birth or rear type, * indicates missing value
			</xsd:documentation>
		</xsd:annotation>
		<xs:restriction base="xs:string">
			<xs:enumeration value="*">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema"> Missing BT/RT
						(backwards compatibility)
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="0">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema"> Dead or missing
						(not raised)
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="1">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Single
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="2">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Twin
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="3">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Triplet
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="4">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Quadruplet
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="5">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Pentuplet
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="6">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Sextuplet
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="7">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Septuplet
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="8">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Octuplet
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="9">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Nontuplet
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
		</xs:restriction>
	</xs:simpleType>
	<xs:simpleType name="cmtype">
		<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
			<xsd:documentation
				xmlns:xsd="http://www.w3.org/2001/XMLSchema">Shows code for conception method which can be 1=Natural, 2=Embryo Transfer, 3=Artificial Insemination, 4=Jivet,  5=MoET, 6=Pen/Yard mated
			</xsd:documentation>
		</xsd:annotation>
		<xs:restriction base="xs:integer">
			<xs:enumeration value="1">
				<xsd:annotation
					xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation
						xmlns:xsd="http://www.w3.org/2001/XMLSchema">
						Conception method natural (1)
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="2">
				<xsd:annotation
					xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation
						xmlns:xsd="http://www.w3.org/2001/XMLSchema">
						Conception method Embryo Transfer ET (2)
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="3">
				<xsd:annotation
					xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation
						xmlns:xsd="http://www.w3.org/2001/XMLSchema">
						Conception method Artificial Insemination AI (3)
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="4">
				<xsd:annotation
					xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation
						xmlns:xsd="http://www.w3.org/2001/XMLSchema">
						Conception method: JivET (4)
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="5">
				<xsd:annotation
					xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation
						xmlns:xsd="http://www.w3.org/2001/XMLSchema">
						Conception method: MoET (5)
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="6">
				<xsd:annotation
					xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation
						xmlns:xsd="http://www.w3.org/2001/XMLSchema">
						Conception method: Pen/Yard mated (6)
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
		</xs:restriction>
	</xs:simpleType>
	<xs:simpleType name="breedingtype">
		<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
			<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Shows code for
				breeding type which can be P=Pure breed, F=Full blood, 1=1st cross,
				2=2nd cross , 3=3rd cross, 4=4th cross, 5=5th cross
			</xsd:documentation>
		</xsd:annotation>
		<xs:restriction base="xs:string">
			<xs:enumeration value="P">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema"> Pure bred (P)
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="F">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema"> Full blood (F)
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="1">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema"> 1st cross (1)
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="2">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema"> 2nd cross (2)
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="3">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema"> 3rd cross (3)
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="4">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema"> 4th cross (4)
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="5">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema"> 5th cross (5)
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
		</xs:restriction>
	</xs:simpleType>
	<xs:simpleType name="pregscanresult">
		<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
			<xsd:documentation
				xmlns:xsd="http://www.w3.org/2001/XMLSchema">Preg scan result which can be 0-9 for multi scanning or W/D for Wet-dry scanning
			</xsd:documentation>
		</xsd:annotation>
		<xs:restriction base="xs:string">
			<xs:enumeration value="0">
				<xs:annotation>
					<xs:documentation>Multiple Pregnancy scan result DRY
					</xs:documentation>
				</xs:annotation>
			</xs:enumeration>
			<xs:enumeration value="1">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
						Multiple Pregnancy
						scan result Single
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="2">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
						Multiple Pregnancy
						scan result Twin
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="3">
				<xs:annotation>
					<xs:documentation>
						Multiple Pregnancy scan result Triplet
					</xs:documentation>
				</xs:annotation>
			</xs:enumeration>
			<xs:enumeration value="4">
				<xs:annotation>
					<xs:documentation>
						Multiple Pregnancy scan result Quadruplet
					</xs:documentation>
				</xs:annotation>
			</xs:enumeration>
			<xs:enumeration value="5">
				<xs:annotation>
					<xs:documentation>
						Multiple Pregnancy scan result Pentuplet
					</xs:documentation>
				</xs:annotation>
			</xs:enumeration>
			<xs:enumeration value="6">
				<xs:annotation>
					<xs:documentation>
						Multiple Pregnancy scan result Sextuplet
					</xs:documentation>
				</xs:annotation>
			</xs:enumeration>
			<xs:enumeration value="7">
				<xs:annotation>
					<xs:documentation>
						Multiple Pregnancy scan result Septuplet
					</xs:documentation>
				</xs:annotation>
			</xs:enumeration>
			<xs:enumeration value="8">
				<xs:annotation>
					<xs:documentation>
						Multiple Pregnancy scan result Octuplet
					</xs:documentation>
				</xs:annotation>
			</xs:enumeration>
			<xs:enumeration value="9">
				<xs:annotation>
					<xs:documentation>
						Multiple Pregnancy scan result Nontuplet
					</xs:documentation>
				</xs:annotation>
			</xs:enumeration>
			<xs:enumeration value="W">
				<xs:annotation>
					<xs:documentation>
						Pregnancy scan result WET
					</xs:documentation>
				</xs:annotation>
			</xs:enumeration>
			<xs:enumeration value="D">
				<xs:annotation>
					<xs:documentation>
						Pregnancy scan result DRY
					</xs:documentation>
				</xs:annotation>
			</xs:enumeration>
		</xs:restriction>
	</xs:simpleType>
	<xs:simpleType name="wetdryresult">
		<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
			<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema"> [Wet or Dry result as
				W or D]
			</xsd:documentation>
		</xsd:annotation>
		<xs:restriction base="xs:string">
			<xs:enumeration value="W">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Udder check in race
						WET
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="D">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Udder check in race
						DRY
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
		</xs:restriction>
	</xs:simpleType>
	<xs:simpleType name="matingfatecode">
		<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
			<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Fate code of ewe
				involved in this mating
			</xsd:documentation>
		</xsd:annotation>
		<xs:restriction base="xs:string">
			<xs:enumeration value="LIVE">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Pregnancy resulted
						in one or more live lambs
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="DEAD">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Pregnancy resulted
						in a dead lamb
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="SOLD">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Ewe was sold
						pregnant before pregnancy result could be recorded
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="FATALITY">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Ewe died while
						pregnant
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="DRY">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Ewe scanned dry and
						no lambs
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
			<xs:enumeration value="UNKNOWN">
				<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
					<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Outcome from joining
						not recorded
					</xsd:documentation>
				</xsd:annotation>
			</xs:enumeration>
		</xs:restriction>
	</xs:simpleType>
	<xs:simpleType name="decimaltype">
		<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
			<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema"> Measurement with
				possible decimal places
			</xsd:documentation>
		</xsd:annotation>
		<xs:restriction base="xs:decimal"></xs:restriction>
	</xs:simpleType>
	<xs:simpleType name="integertype">
		<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
			<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema"> Measurement with no
				possible decimal places
			</xsd:documentation>
		</xsd:annotation>
		<xs:restriction base="xs:integer"></xs:restriction>
	</xs:simpleType>
	<xs:simpleType name="standarddate">
		<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
			<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema"> Standard XML date
				type
			</xsd:documentation>
		</xsd:annotation>
		<xs:restriction base="xs:date"></xs:restriction>
	</xs:simpleType>
	<xs:simpleType name="standardstring">
		<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
			<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema"> Standard XML string
				type
			</xsd:documentation>
		</xsd:annotation>
		<xs:restriction base="xs:string"></xs:restriction>
	</xs:simpleType>
	<xs:simpleType name="standardsubgroup">
		<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
			<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Standard XML string
				type
			</xsd:documentation>
		</xsd:annotation>
		<xs:restriction base="xs:integer">
			<xs:minInclusive value="1"></xs:minInclusive>
			<xs:maxInclusive value="9"></xs:maxInclusive>
		</xs:restriction>
	</xs:simpleType>	
	<xs:simpleType name="pedigreetype">
		<xs:annotation>
			<xs:documentation>
				MOTHERING-BIRTH = Mothering at birth, MOTHERING-MARKING
				= Mothering at marking, MOTHERING-WEANING = Mothering at
				weaning, DNA = DNA, PEDIGREE-MATCHMAKER = Pedigree
				Matchmaker, SINGLE-SIRE-LAMBING = Single Sire lambing,
				INFERRED-FROM-DAM = Inferred from Dam,
				INFERRED-FROM-LAMBING-DATE = Inferred from lambing date, PROXIMITY-TAG = Proximity tag
				OTHER = Other
			</xs:documentation>
		</xs:annotation>
		<xs:restriction base="xs:string">
			<xs:enumeration value="MOTHERING-BIRTH"></xs:enumeration>
			<xs:enumeration value="MOTHERING-MARKING"></xs:enumeration>
			<xs:enumeration value="MOTHERING-WEANING"></xs:enumeration>
			<xs:enumeration value="DNA"></xs:enumeration>
			<xs:enumeration value="PEDIGREE-MATCHMAKER"></xs:enumeration>
			<xs:enumeration value="SINGLE-SIRE-LAMBING"></xs:enumeration>
			<xs:enumeration value="INFERRED-FROM-DAM"></xs:enumeration>
			<xs:enumeration value="INFERRED-FROM-LAMBING-DATE"></xs:enumeration>
			<xs:enumeration value="PROXIMITY-TAG"></xs:enumeration>
			<xs:enumeration value="OTHER"></xs:enumeration>
		</xs:restriction>
	</xs:simpleType>
	<xs:simpleType name="fatecodetype">
		<xs:annotation>
			<xs:documentation>
				Explains why the animal leaves the system: FOS =
				Fostered, POD = Hand-reared, DAB = Born Dead (Unknown),
				DBM = Died between birth and marking, DMW = Died between
				marking and weaning, DIED-MIS = Died misadventure,
				DAB-PREM = Born dead - Premature, DIED-WEATHER = Died
				from weather, CAB = Culled at birth (alive but not
				tagged), DAB-DYS = Died during lambing, DRY-CULLED =
				Barren / Dry ewe culled, ET = ET recipient, CULL =
				Culled for being crap, DIED = Died from unknown causes,
				DAL = Died during lambing, MGT-CULL = Management cull,
				SOLD = Sold, CFA = Cast for age, MIA = Missing for
				unknown reason, RAM = Ram breakdown, COM = Downgrade
				(commercial), DIED-CAST = Died Cast, PRED = Predation, PROLAPSE = Prolapsed ewes
			</xs:documentation>
		</xs:annotation>
		<xs:restriction base="xs:string">
			<xs:enumeration value="FOS"></xs:enumeration>
			<xs:enumeration value="POD"></xs:enumeration>
			<xs:enumeration value="DAB"></xs:enumeration>
			<xs:enumeration value="DBM"></xs:enumeration>
			<xs:enumeration value="DMW"></xs:enumeration>
			<xs:enumeration value="DIED-MIS"></xs:enumeration>
			<xs:enumeration value="DAB-PREM"></xs:enumeration>
			<xs:enumeration value="DIED-WEATHER"></xs:enumeration>
			<xs:enumeration value="CAB"></xs:enumeration>
			<xs:enumeration value="DAB-DYS"></xs:enumeration>
			<xs:enumeration value="DRY-CULLED"></xs:enumeration>
			<xs:enumeration value="ET"></xs:enumeration>
			<xs:enumeration value="CULL"></xs:enumeration>
			<xs:enumeration value="DIED"></xs:enumeration>
			<xs:enumeration value="DAL"></xs:enumeration>
			<xs:enumeration value="MGT-CULL"></xs:enumeration>
			<xs:enumeration value="SOLD"></xs:enumeration>
			<xs:enumeration value="CFA"></xs:enumeration>
			<xs:enumeration value="MIA"></xs:enumeration>
			<xs:enumeration value="RAM"></xs:enumeration>
			<xs:enumeration value="COM"></xs:enumeration>
			<xs:enumeration value="DIED-CAST"></xs:enumeration>
			<xs:enumeration value="PRED"></xs:enumeration>
			<xs:enumeration value="PROLAPSE"></xs:enumeration>
		</xs:restriction>
	</xs:simpleType>
	<xs:element name="sheepgenetics">
		<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
			<xsd:documentation
				xmlns:xsd="http://www.w3.org/2001/XMLSchema">Main section of file which encompasses performance, pedigree, mating and visuals. NOTE: all measurments should be in standard SI units (Metric)
			</xsd:documentation>
		</xsd:annotation>
		<xs:complexType>
			<xs:sequence>
				<xs:element name="performance" minOccurs="1" maxOccurs="1">
					<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
						<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
							Performance
							section: where all the phenotypic measurements of animal
							performance are recorded
						</xsd:documentation>
					</xsd:annotation>
					<xs:complexType>
						<xs:sequence>
							<xs:element maxOccurs="unbounded" name="animal">
								<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
									<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Individual
										animal records
									</xsd:documentation>
								</xsd:annotation>
								<xs:complexType>
									<xs:all>
										<xs:element name="ID"
											type="sixteendigitid" minOccurs="1" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Sixteen digit animal
													id whose records
													these are
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="SEX"
											type="standardstring" minOccurs="1" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Sex of animal (1 or
													M is male, 2 or F is
													female
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="DOB"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Date of birth
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="BT"
											type="birthreartype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Birth type
													(1=single, 2=twin
													etc)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="RT"
											type="birthreartype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Rear type (1=single,
													2=twin, can be born
													2 and raised 1 if
													twin died)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="CM"
											type="cmtype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Conception Method
													(1=Natural, 2=Embryo
													Transfer,
													3=Artificial
													Insemination,
													4=Jivet, 5=MoET,
													6=Pen/Yard mated)


												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="SIRE"
											type="sixteendigitid" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													16 digit id of sire
													of this animal
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="DAM"
											type="sixteendigitid" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													16 digit id of dam
													of this animal
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element
											name="PEDIGREETYPESIRE" minOccurs="0" maxOccurs="1"
											type="pedigreetype">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													The type used to
													identify the
													pedigree
												</xsd:documentation>
											</xsd:annotation>

										</xs:element>
										<xs:element
											name="PEDIGREEACCURACYSIRE" minOccurs="0" maxOccurs="1"
											type="decimaltype">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													The accuracy of the
													pedigree used
												</xsd:documentation>
											</xsd:annotation>

										</xs:element>
										<xs:element
											name="PEDIGREETYPEDAM" minOccurs="0" maxOccurs="1"
											type="pedigreetype">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													The type used to
													identify the
													pedigree
												</xsd:documentation>
											</xsd:annotation>

										</xs:element>
										<xs:element
											name="PEDIGREEACCURACYDAM" minOccurs="0" maxOccurs="1"
											type="decimaltype">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													The accuracy of the
													pedigree used
												</xsd:documentation>
											</xsd:annotation>

										</xs:element>
										<xs:element name="COMMENT"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Breeder comment
													relating to this
													animal
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="BREEDING"
											type="breedingtype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Breeder comment
													relating to this
													animal
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="TEATS"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Comment relating to
													ewe teats
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="FOSTER"
											type="sixteendigitid" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Foster ewe of this
													animal
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="FOSTER_EWE"
											type="sixteendigitid" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Foster ewe of this
													animal (alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="GENGROUP"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Genetic group of
													this animal (note -
													this is restricted
													please contact sheep
													genetics)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="LAMBEASE"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Lamb ease score at
													birth
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="TATTOO"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Details of tattoo on
													this animal
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="TESTICLES"
											type="integertype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Number of testicles
													if male (2, 1, 0)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="DAGE_CLASS"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Dam age class
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="DAM_AGE"
											type="integertype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Dam age (years,
													deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EID"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Electronic ID - best
													to remove all spaces
													and punctuation
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="E_ID"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Electronic ID - best
													to remove all spaces
													and punctuation
													(alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="NICKNAME"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Breeder nickname for
													this animal
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="RECIP"
											type="sixteendigitid" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Sixteen digit ID of
													recipient ewe if
													this animal is ET
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="RECIP_ID"
											type="sixteendigitid" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Sixteen digit ID of
													recipient ewe if
													this animal is ET
													(alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="REGDID"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Registered id with
													breed society
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="STATUS"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Status of animal
													(CURRENT, SOLD,
													CULLED, REFERENCE,
													DEAD, MISSING,
													ACTIVE, COMMERCIAL,
													UNKNOWN or {Blank} )
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="FATECODE"
											minOccurs="0" maxOccurs="1" type="fatecodetype">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Explains why the
													animal lives the
													system: FOS =
													Fostered, POD =
													Hand-reared, DAB =
													Born Dead (Unknown),
													DBM = Died between
													birth and marking,
													DMW = Died between
													marking and weaning,
													DIED-Mis = Died
													misadventure,
													DAB-Prem = Born dead
													- Premature,
													DIED-Weather = Died
													from weather, CAB =
													Culled at birth
													(alive but not
													tagged), DAB-Dys =
													Died during lambing,
													DRY-Culled = Barren
													/ Dry ewe culled, ET
													= ET recipient, CULL
													= Culled for being
													crap, DIED = Died
													from unknown causes,
													DAL = Died during
													lambing, MGT-CULL =
													Management cull,
													SOLD = Sold, CFA =
													Cast for age, MIA =
													Missing for unknown
													reason, RAM = Ram
													breakdown, COM =
													Downgrade
													(commercial)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="FATEDATE"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xs:annotation>
												<xs:documentation>
													Fate date
												</xs:documentation>
											</xs:annotation>
										</xs:element>
										<xs:element name="FLOCK"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Four digit flock
													code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MBBA"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking bare breech
													area visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WBBA"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning bare breech
													area visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EBBA"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													bare breech area
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PBBA"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning bare
													breech area visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YBBA"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling bare breech
													area visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HBBA"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget bare breech
													area visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ABBA"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult bare breech
													area visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3BBA"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult bare
													breech area visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4BBA"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult bare
													breech area visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5BBA"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult bare
													breech area visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MBCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking breech cover
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WBCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning breech cover
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EBCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													breech cover visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PBCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning breech
													cover visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YBCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling breech
													cover visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HBCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget breech cover
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ABCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult breech cover
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3BCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult breech
													cover visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4BCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult breech
													cover visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5BCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult breech
													cover visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MBDWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking body wrinkle
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WBDWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning body wrinkle
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EBDWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													body wrinkle visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PBDWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning body
													wrinkle visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YBDWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling body
													wrinkle visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HBDWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget body wrinkle
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ABDWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult body wrinkle
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3BDWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult body
													wrinkle visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4BDWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult body
													wrinkle visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5BDWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult body
													wrinkle visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MBLK"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking recessive
													black visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MBRWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking breech
													wrinkle visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WBRWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning breech
													wrinkle visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EBRWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													breech wrinkle
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PBRWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning breech
													wrinkle visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YBRWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling breech
													wrinkle visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HBRWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget breech
													wrinkle visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ABRWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult breech wrinkle
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3BRWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult breech
													wrinkle visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4BRWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult breech
													wrinkle visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5BRWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult breech
													wrinkle visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MBWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking body wrinkle
													visual score
													(deprecated -
													reverse score
													system)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WBWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning body wrinkle
													visual score
													(deprecated -
													reverse score
													system)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EBWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													body wrinkle visual
													score (deprecated -
													reverse score
													system)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PBWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning body
													wrinkle visual score
													(deprecated -
													reverse score
													system)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YBWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling body
													wrinkle visual score
													(deprecated -
													reverse score
													system)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HBWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget body wrinkle
													visual score
													(deprecated -
													reverse score
													system)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ABWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult body wrinkle
													visual score
													(deprecated -
													reverse score
													system)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3BWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult body
													wrinkle visual score
													(deprecated -
													reverse score
													system)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4BWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult body
													wrinkle visual score
													(deprecated -
													reverse score
													system)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5BWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult body
													wrinkle visual score
													(deprecated -
													reverse score
													system)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MHORN"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking horn visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WHORN"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning horn visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EHORN"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													horn visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PHORN"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning horn
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YHORN"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling horn visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HHORN"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget horn visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AHORN"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult horn visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3HORN"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult horn
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4HORN"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult horn
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5HORN"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult horn
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MCCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking crutch cover
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WCCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning crutch cover
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ECCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													crutch cover visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PCCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning crutch
													cover visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YCCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling crutch
													cover visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HCCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget crutch cover
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ACCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult crutch cover
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3CCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult crutch
													cover visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4CCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult crutch
													cover visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5CCOV"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult crutch
													cover visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="CDDMM"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Carcase measurement
													date of this animal
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="CMDDMM"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Conception date of
													this animal
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WCEM"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning fleece
													coarse edge
													measurement
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PCEM"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													coarse edge
													measurement
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YCEM"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece
													coarse edge
													measurement
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HCEM"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece coarse
													edge measurement
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ACEM"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece coarse
													edge measurement
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3CEM"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult fleece
													coarse edge
													measurement
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4CEM"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult fleece
													coarse edge
													measurement
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5CEM"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult fleece
													coarse edge
													measurement
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PCFW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning clean
													fleece weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YCFW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling clean
													fleece weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HCFW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget clean fleece
													weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ACFW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult clean fleece
													weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3CFW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult clean
													fleece weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4CFW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult clean
													fleece weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5CFW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult clean
													fleece weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WCHAR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning fleece
													character visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ECHAR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													fleece character
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PCHAR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													character visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YCHAR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece
													character visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HCHAR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece
													character visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ACHAR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece
													character visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3CHAR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult fleece
													character visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4CHAR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult fleece
													character visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5CHAR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult fleece
													character visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WCOL"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning fleece
													colour visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ECOL"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													fleece colour visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PCOL"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													colour visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YCOL"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece
													colour visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HCOL"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece colour
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ACOL"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece colour
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3COL"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult fleece
													colour visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4COL"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult fleece
													colour visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5COL"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult fleece
													colour visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WCS"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning condition
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ECS"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													condition score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PCS"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning
													condition score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YCS"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling condition
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HCS"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget condition
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ACS"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult condition
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3CS"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult condition
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4CS"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult condition
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5CS"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult condition
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PCURV"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													fibre curvature
													(deg/mm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YCURV"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece
													fibre curvature
													(deg/mm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HCURV"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece fibre
													curvature (deg/mm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ACURV"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece fibre
													curvature (deg/mm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3CURV"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult fleece
													fibre curvature
													(deg/mm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4CURV"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult fleece
													fibre curvature
													(deg/mm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5CURV"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult fleece
													fibre curvature
													(deg/mm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>

										<xs:element name="PFDCR"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													fibre curvature
													(deg/mm) (alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YFDCR"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece
													fibre curvature
													(deg/mm) (alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HFDCR"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece fibre
													curvature (deg/mm)
													(alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AFDCR"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece fibre
													curvature (deg/mm)
													(alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3FDCR"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult fleece
													fibre curvature
													(deg/mm) (alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4FDCR"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult fleece
													fibre curvature
													(deg/mm) (alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5FDCR"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult fleece
													fibre curvature
													(deg/mm) (alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>

										<xs:element name="WCURVESD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning fleece fibre
													curvature standard
													deviation
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PCURVESD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													fibre curvature
													standard deviation
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YCURVESD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece
													fibre curvature
													standard deviation
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HCURVESD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece fibre
													curvature standard
													deviation
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ACURVESD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece fibre
													curvature standard
													deviation
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3CURVESD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult fleece
													fibre curvature
													standard deviation
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4CURVESD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult fleece
													fibre curvature
													standard deviation
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5CURVESD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult fleece
													fibre curvature
													standard deviation
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>

										<xs:element name="WDAG"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning dag score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EDAG"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													dag score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PDAG"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning dag
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YDAG"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling dag score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HDAG"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget dag score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ADAG"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult dag score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3DAG"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult dag score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4DAG"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult dag score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5DAG"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult dag score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MDATE"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking measurement
													date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WDATE"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning measurement
													date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EDATE"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													measurement date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PDATE"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning
													measurement date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YDATE"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling measurement
													date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HDATE"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget measurement
													date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ADATE"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult measurement
													date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3DATE"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult
													measurement date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4DATE"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult
													measurement date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5DATE"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult
													measurement date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="CDATE"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Carcase measurement
													date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PFDATE"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													measurement date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YFDATE"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece
													measurement date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HFDATE"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece
													measurement date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AFDATE"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece
													measurement date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3FDATE"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult fleece
													measurement date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4FDATE"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult fleece
													measurement date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5FDATE"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult fleece
													measurement date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MDDMM"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking measurement
													date (deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WDDMM"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning measurement
													date (deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EDDMM"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													measurement date
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EPDDMM"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													measurement date
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PDDMM"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning
													measurement date
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PWDDMM"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning
													measurement date
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YDDMM"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling measurement
													date (deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HDDMM"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget measurement
													date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ADDMM"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult measurement
													date (deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3DDMM"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult
													measurement date
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4DDMM"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult
													measurement date
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5DDMM"
											type="standarddate" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult
													measurement date
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WDEST"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning destination
													code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EDEST"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													destination code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PDEST"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning
													destination code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YDEST"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling destination
													code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HDEST"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget destination
													code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ADEST"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult destination
													code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3DEST"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult
													destination code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4DEST"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult
													destination code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5DEST"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult
													destination code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WDUST"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning fleece dust
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EDUST"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													fleece dust visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PDUST"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													dust visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YDUST"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece dust
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HDUST"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece dust
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ADUST"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece dust
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3DUST"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult fleece
													dust visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4DUST"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult fleece
													dust visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5DUST"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult fleece
													dust visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WEMD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning eye muscle
													depth (scan)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EEMD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													eye muscle depth
													(scan)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EPEMD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													eye muscle depth
													(scan - deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PEMD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning eye
													muscle depth (scan)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YEMD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling eye muscle
													depth (scan)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HEMD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget eye muscle
													depth (scan)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AEMD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult eye muscle
													depth (scan)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3EMD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult eye muscle
													depth (scan)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4EMD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult eye muscle
													depth (scan)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5EMD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult eye muscle
													depth (scan)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="CEMD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Carcase eye muscle
													depth (measured)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WEMW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning eye muscle
													width (deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EEMW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Earlypostweaning eye
													muscle width
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PEMW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning eye
													muscle width
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YEMW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling eye muscle
													width (deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HEMW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget eye muscle
													width (deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AEMW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult eye muscle
													width (deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3EMW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult eye muscle
													width (deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4EMW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult eye muscle
													width (deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5EMW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult eye muscle
													width (deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="CEMW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Carcase eye muscle
													width (measured)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WFACE"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning face cover
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EFACE"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													face cover visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PFACE"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning face
													cover visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YFACE"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling face cover
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HFACE"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget face cover
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AFACE"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult face cover
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3FACE"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult face cover
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4FACE"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult face cover
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5FACE"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult face cover
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WCF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning C site fat
													depth (scanned)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ECF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning C
													site fat depth
													(scanned)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EPCF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning C
													site fat depth
													(scanned -
													deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PCF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													FIXME
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YCF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling C site fat
													depth (scanned)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HCF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget C site fat
													depth (scanned)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ACF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult C site fat
													depth (scanned)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3CF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult C site fat
													depth (scanned)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4CF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult C site fat
													depth (scanned)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5CF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult C site fat
													depth (scanned)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="CFAT"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Carcase fat depth
													(measured)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WFCF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning fleece
													comfort factor
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PFCF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													comfort factor
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YFCF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece
													comfort factor
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HFCF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece
													comfort factor
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AFCF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece comfort
													factor
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3FCF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult fleece
													comfort factor
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4FCF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult fleece
													comfort factor
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5FCF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult fleece
													comfort factor
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PFD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													fibre diameter
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YFD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece
													fibre diameter
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HFD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece fibre
													diameter
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AFD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece fibre
													diameter
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3FD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult fleece
													fibre diameter
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4FD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult fleece
													fibre diameter
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5FD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult fleece
													fibre diameter
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WFDCV"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning fleece fibre
													diameter coefficient
													of variance
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EFDCV"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													fleece fibre
													diameter coefficient
													of variance
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PFDCV"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													fibre diameter
													coefficient of
													variance
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YFDCV"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece
													fibre diameter
													coefficient of
													variance
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HFDCV"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece fibre
													diameter coefficient
													of variance
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AFDCV"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece fibre
													diameter coefficient
													of variance
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3FDCV"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult fleece
													fibre diameter
													coefficient of
													variance
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4FDCV"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult fleece
													fibre diameter
													coefficient of
													variance
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5FDCV"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult fleece
													fibre diameter
													coefficient of
													variance
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PFDPF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													prickle factor
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YFDPF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece
													prickle factor
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HFDPF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece
													prickle factor
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AFDPF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece prickle
													factor
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3FDPF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult fleece
													prickle factor
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4FDPF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult fleece
													prickle factor
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5FDPF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult fleece
													prickle factor
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EFDSD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													fleece fibre
													diameter standard
													deviation
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PFDSD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													fibre diameter
													standard deviation
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YFDSD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece
													fibre diameter
													standard deviation
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HFDSD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece fibre
													diameter standard
													deviation
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AFDSD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece fibre
													diameter standard
													deviation
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3FDSD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult fleece
													fibre diameter
													standard deviation
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4FDSD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult fleece
													fibre diameter
													standard deviation
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5FDSD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult fleece
													fibre diameter
													standard deviation
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EFDSF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													fleece fibre
													spinning fineness
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PFDSF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													fibre spinning
													fineness
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YFDSF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece
													fibre spinning
													fineness
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AFDSF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece fibre
													spinning fineness
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3FDSF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult fleece
													fibre spinning
													fineness
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4FDSF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult fleece
													fibre spinning
													fineness
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5FDSF"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult fleece
													fibre spinning
													fineness
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WFEC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning worm egg
													count (eggs per
													gram, deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EFEC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													worm egg count (eggs
													per gram,
													deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PFEC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning worm egg
													count (eggs per
													gram, deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YFEC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling worm egg
													count (eggs per
													gram, deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HFEC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget worm egg
													count (eggs per
													gram, deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AFEC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult worm egg count
													(eggs per gram,
													deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3FEC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult worm egg
													count (eggs per
													gram, deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4FEC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult worm egg
													count (eggs per
													gram, deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5FEC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult worm egg
													count (eggs per
													gram, deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WFECN"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning worm egg
													count nematode (eggs
													per gram,
													deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EFECN"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													worm egg count
													nematode (eggs per
													gram, deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PFECN"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning worm egg
													count nematode (eggs
													per gram,
													deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YFECN"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling worm egg
													count nematode (eggs
													per gram,
													deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HFECN"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget worm egg
													count nematode (eggs
													per gram,
													deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AFECN"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult worm egg count
													nematode (eggs per
													gram, deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WFECST"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning worm egg
													count strongyle
													(eggs per gram,
													deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PFECST"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning worm egg
													count strongyle
													(eggs per gram,
													deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YFECST"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling worm egg
													count strongyle
													(eggs per gram,
													deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HFECST"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget worm egg
													count strongyle
													(eggs per gram,
													deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AFECST"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult worm egg count
													strongyle (eggs per
													gram, deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WWEC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning worm egg
													count (eggs per
													gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EWEC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													worm egg count (eggs
													per gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PWEC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning worm egg
													count (eggs per
													gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YWEC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling worm egg
													count (eggs per
													gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HWEC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget worm egg
													count (eggs per
													gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AWEC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult worm egg count
													(eggs per gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3WEC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult worm egg
													count (eggs per
													gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4WEC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult worm egg
													count (eggs per
													gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5WEC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult worm egg
													count (eggs per
													gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WWECN"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning worm egg
													count nematode (eggs
													per gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EWECN"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													worm egg count
													nematode (eggs per
													gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PWECN"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning worm egg
													count nematode (eggs
													per gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YWECN"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling worm egg
													count nematode (eggs
													per gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HWECN"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget weaning worm
													egg count nematode
													(eggs per gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AWECN"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult worm egg count
													nematode (eggs per
													gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WWECST"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning worm egg
													count strongyle
													(eggs per gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EWECST"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning worm egg
													count strongyle
													(eggs per gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PWECST"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning worm egg
													count strongyle
													(eggs per gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YWECST"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling worm egg
													count strongyle
													(eggs per gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HWECST"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget worm egg
													count strongyle
													(eggs per gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AWECST"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult worm egg count
													strongyle (eggs per
													gram)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MFEET"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking feet visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WFEET"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning feet visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EFEET"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													feet visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PFEET"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning feet
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YFEET"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling feet visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HFEET"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget feet visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AFEET"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult feet visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3FEET"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult feet
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4FEET"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult feet
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5FEET"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult feet
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MFLROT"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking fleece rot
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WFLROT"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning fleece rot
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EFLROT"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													fleece rot visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PFLROT"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													rot visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YFLROT"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece rot
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HFLROT"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece rot
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AFLROT"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece rot
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3FLROT"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult fleece rot
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4FLROT"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult fleece rot
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5FLROT"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult fleece rot
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PGFW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning greasy
													fleece weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YGFW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling greasy
													fleece weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HGFW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget greasy fleece
													weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AGFW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult greasy fleece
													weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3GFW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult greasy
													fleece weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4GFW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult greasy
													fleece weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5GFW"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult greasy
													fleece weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="BGROUP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Birth contemporary
													subgroup (1-9)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MGROUP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking contemporary
													subgroup (1-9)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WGROUP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning contemporary
													subgroup (1-9)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EGROUP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													contemporary
													subgroup (1-9)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PGROUP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning
													contemporary
													subgroup (1-9)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YGROUP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling
													contemporary
													subgroup (1-9)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HGROUP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget contemporary
													subgroup (1-9)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AGROUP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult contemporary
													subgroup (1-9)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3GROUP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult
													contemporary
													subgroup (1-9)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4GROUP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult
													contemporary
													subgroup (1-9)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5GROUP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult
													contemporary
													subgroup (1-9)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="GRP_NAME"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Birth group (main
													contemporary group
													for analysis -
													freeform)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="GROUP"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Birth group (main
													contemporary group
													for analysis -
													freeform)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element
											name="MANAGEMENTGROUP" type="standardstring" minOccurs="0"
											maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Birth group (main
													contemporary group
													for analysis -
													freeform -
													deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="BGRP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Birth contemporary
													subgroup (1-9) (alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MGRP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking contemporary
													subgroup (1-9) (alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WGRP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning contemporary
													subgroup (1-9) (alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EGRP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													contemporary
													subgroup (1-9) (alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PGRP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning
													contemporary
													subgroup (1-9) (alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YGRP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling
													contemporary
													subgroup (1-9) (alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HGRP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget contemporary
													subgroup (1-9) (alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AGRP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult contemporary
													subgroup (1-9) (alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3GRP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult
													contemporary
													subgroup (1-9) (alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4GRP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult
													contemporary
													subgroup (1-9) (alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5GRP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult
													contemporary
													subgroup (1-9) (alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="CGROUP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Carcase contemporary
													subgroup (1-9)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="CGRP"
											type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Carcase contemporary
													subgroup (1-9) (alt)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MLEGS"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking legs visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WLEGS"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning legs visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ELEGS"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													legs visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PLEGS"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning legs
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YLEGS"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling legs visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HLEGS"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget legs visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ALEGS"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult legs visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3LEGS"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult legs
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4LEGS"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult legs
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5LEGS"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult legs
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WMONTHSAGE"
											type="integertype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning months age
													at measurement
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PMONTHSAGE"
											type="integertype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning months
													age at measurement
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YMONTHSAGE"
											type="integertype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling months age
													at measurement
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HMONTHSAGE"
											type="integertype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget months age at
													measurement
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AMONTHSAGE"
											type="integertype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult months age at
													measurement
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3MONTHSAGE"
											type="integertype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult months age
													at measurement
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4MONTHSAGE"
											type="integertype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult months age
													at measurement
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5MONTHSAGE"
											type="integertype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult months age
													at measurement
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PMONTHSWOOL"
											type="integertype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning months
													wool at shearing
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YMONTHSWOOL"
											type="integertype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling months wool
													at shearing
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HMONTHSWOOL"
											type="integertype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget months wool
													at shearing
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AMONTHSWOOL"
											type="integertype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult months wool at
													shearing
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3MONTHSWOOL"
											type="integertype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult months
													wool at shearing
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4MONTHSWOOL"
											type="integertype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult months
													wool at shearing
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5MONTHSWOOL"
											type="integertype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult months
													wool at shearing
													(deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MMULESED"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking animal has
													been mulesed (Y or
													N)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YMULESED"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling animal has
													been mulesed (Y or
													N)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HMULESED"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget animal has
													been mulesed (Y or
													N)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MNKWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking neck wrinkle
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WNKWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning neck wrinkle
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ENKWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													neck wrinkle visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PNKWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning neck
													wrinkle visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YNKWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling neck
													wrinkle visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HNKWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget neck wrinkle
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ANKWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult neck wrinkle
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3NKWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult neck
													wrinkle visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4NKWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult neck
													wrinkle visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5NKWR"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult neck
													wrinkle visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WSC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning scrotal
													circumference (cm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ESC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													scrotal
													circumference (cm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PSC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning scrotal
													circumference (cm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YSC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling scrotal
													circumference (cm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HSC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget scrotal
													circumference (cm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ASC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult scrotal
													circumference (cm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3SC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult scrotal
													circumference (cm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4SC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult scrotal
													circumference (cm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5SC"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult scrotal
													circumference (cm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MSCORER"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking visual
													scorer code (if more
													than one scorer in
													group)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WSCORER"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning visual
													scorer code (if more
													than one scorer in
													group)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ESCORER"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													visual scorer code
													(if more than one
													scorer in group)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PSCORER"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning visual
													scorer code (if more
													than one scorer in
													group)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YSCORER"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling visual
													scorer code (if more
													than one scorer in
													group)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HSCORER"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget visual scorer
													code (if more than
													one scorer in group)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ASCORER"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult visual scorer
													code (if more than
													one scorer in group)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3SCORER"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult visual
													scorer code (if more
													than one scorer in
													group)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4SCORER"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult visual
													scorer code (if more
													than one scorer in
													group)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5SCORER"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult visual
													scorer code (if more
													than one scorer in
													group)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MSITE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking measurement
													site code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WSITE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning measurement
													site code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ESITE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													measurement site
													code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PSITE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning
													measurement site
													code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YSITE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling measurement
													site code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HSITE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget measurement
													site code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ASITE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult measurement
													site code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3SITE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult
													measurement site
													code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4SITE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult
													measurement site
													code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5SITE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult
													measurement site
													code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PSL"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													staple length (mm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YSL"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece
													staple length (mm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HSL"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece staple
													length (mm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ASL"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece staple
													length (mm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3SL"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult fleece
													staple length (mm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4SL"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult fleece
													staple length (mm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5SL"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult fleece
													staple length (mm)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MSPIG"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking skin
													pigmentation visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MSPOT"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking fleece black
													spot visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PSS"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													staple strength
													(kt/N)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YSS"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece
													staple strength
													(kt/N)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HSS"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece staple
													strength (kt/N)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ASS"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece staple
													strength (kt/N)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3SS"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult fleece
													staple strength
													(kt/N)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4SS"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult fleece
													staple strength
													(kt/N)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5SS"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult fleece
													staple strength
													(kt/N)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WSSTRC"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning fleece
													staple structure
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ESSTRC"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													fleece staple
													structure visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PSSTRC"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													staple structure
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YSSTRC"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece
													staple structure
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HSSTRC"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece staple
													structure visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="ASSTRC"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece staple
													structure visual
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3SSTRC"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult fleece
													staple structure
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4SSTRC"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult fleece
													staple structure
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5SSTRC"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult fleece
													staple structure
													visual score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MURINE"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking fleece urine
													stain score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WURINE"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning fleece urine
													stain score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PURINE"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													urine stain score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YWEATH"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece
													weather damage score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HURINE"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece urine
													stain score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HWEATH"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece
													weather damage score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AWEATH"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece weather
													damage score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3WEATH"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd Adult fleece
													weather damage score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4WEATH"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th Adult fleece
													weather damage score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5WEATH"
											type="visualscore" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th Adult fleece
													weather damage score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="BWT"
											type="decimaltype" minOccurs="0">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Birth body weight
													(kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MWT"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking body weight
													(kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WWT"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning body weight
													(kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EWT"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													body weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EPWT"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													body weight (kg -
													deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PWT"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning body
													weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YWT"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling body weight
													(kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HWT"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget body weight
													(kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AWT"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult body weight
													(kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3WT"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd Adult body
													weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4WT"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th Adult body
													weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5WT"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th Adult body
													weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="CWT"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Carcase weight (kg)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WYLD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning fleece yield
													(percentage)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PYLD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning fleece
													yield (percentage)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YYLD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling fleece
													yield (percentage)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HYLD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget fleece yield
													(percentage)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AYLD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult fleece yield
													(percentage)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3YLD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd Adult fleece
													yield (percentage)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4YLD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th Adult fleece
													yield (percentage)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5YLD"
											type="decimaltype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th Adult fleece
													yield (percentage)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="BGRADE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Birth grade score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="MGRADE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Marking grade score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="WGRADE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning grade score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="EGRADE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													grade score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="PGRADE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning grade
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="YGRADE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling grade score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="HGRADE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget grade score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="AGRADE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult grade score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A3GRADE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult grade
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A4GRADE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult grade
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="A5GRADE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult grade
													score
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element
											name="WSCANNER_ACCREDITATION_NUMBER" type="standardstring"
											minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Weaning muscle
													scanner
													accreditation number
													(scan) (scan)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element
											name="ESCANNER_ACCREDITATION_NUMBER" type="standardstring"
											minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													muscle scanner
													accreditation number
													(scan) (scan)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element
											name="EPSCANNER_ACCREDITATION_NUMBER" type="standardstring"
											minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Early postweaning
													muscle scanner
													accreditation number
													(scan) (scan -
													deprecated)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element
											name="PSCANNER_ACCREDITATION_NUMBER" type="standardstring"
											minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Postweaning muscle
													scanner
													accreditation number
													(scan) (scan)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element
											name="YSCANNER_ACCREDITATION_NUMBER" type="standardstring"
											minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Yearling eye muscle
													depth (scan)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element
											name="HSCANNER_ACCREDITATION_NUMBER" type="standardstring"
											minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Hogget muscle
													scanner
													accreditation number
													(scan) (scan)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element
											name="ASCANNER_ACCREDITATION_NUMBER" type="standardstring"
											minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Adult stage muscle
													scanner
													accreditation number
													(scan)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element
											name="A3SCANNER_ACCREDITATION_NUMBER" type="standardstring"
											minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													3rd adult muscle
													scanner
													accreditation number
													(scan) (scan)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element
											name="A4SCANNER_ACCREDITATION_NUMBER" type="standardstring"
											minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													4th adult muscle
													scanner
													accreditation number
													(scan) (scan)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element
											name="A5SCANNER_ACCREDITATION_NUMBER" type="standardstring"
											minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													5th adult muscle
													scanner
													accreditation number
													(scan) (scan)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element
											name="CSCANNER_ACCREDITATION_NUMBER" type="standardstring"
											minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Carcase muscle
													scanner
													accreditation number
													(scan) (measured)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="TSU"
											type="standardstring" minOccurs="0">
                                            <xs:annotation>
                                            	<xs:documentation>Tissue Sampling Unit (TSU)</xs:documentation></xs:annotation>
										</xs:element>
									</xs:all>
								</xs:complexType>
							</xs:element>
						</xs:sequence>
					</xs:complexType>
				</xs:element>
				<xs:element name="visuals-alt" minOccurs="0" maxOccurs="1">
					<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
						<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Alternative visual
							score section</xsd:documentation>
					</xsd:annotation>
					<xs:complexType>
						<xs:sequence>
							<xs:element maxOccurs="unbounded" name="visual">
								<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
									<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">One visual score
										for one animal, mimics old visdata database
									</xsd:documentation>
								</xsd:annotation>
								<xs:complexType>
									<xs:all>
										<xs:element name="ID"
											type="sixteendigitid" minOccurs="1" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Sixteen digit animal
													id
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="TRAIT"
											type="standardstring" minOccurs="1" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Visually scored
													trait name
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="DATE"
											type="standarddate" minOccurs="1" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Visual scoring date
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="STAGE"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Visual score
													measurement stage
													(M,W,P,H,Y,A)
													otherwise look at
													trait for stage code
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="VALUE"
											type="standardstring" minOccurs="1" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Visual score value
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="GROUP"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Visual score
													contemporary group
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="SCORER"
											type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Code of scorer if
													more than one scorer
													in group
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>

										<xs:element name="SITE"
											type="standardstring" minOccurs="0" maxOccurs="1">
										</xs:element>
									</xs:all>
								</xs:complexType>
							</xs:element>
						</xs:sequence>
					</xs:complexType>
				</xs:element>
				<xs:element name="syndicates" minOccurs="0">
					<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
						<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Syndicate animals
							section</xsd:documentation>
					</xsd:annotation>
					<xs:complexType>
						<xs:sequence>
							<xs:element minOccurs="1" maxOccurs="unbounded" name="syndicate">
								<xs:complexType>
									<xs:sequence>
										<xs:element name="syndicateid" type="sixteendigitid"
											minOccurs="1" maxOccurs="1">
											<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Syndicate
													code used as substitute for sire (000000-YYYY-NAM000) year
													code must be prior year of joining</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="member" type="sixteendigitid"
											minOccurs="1" maxOccurs="unbounded">
											<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Sire id used
													in this syndicate, one per line</xsd:documentation>
											</xsd:annotation>
										</xs:element>
									</xs:sequence>
								</xs:complexType>
							</xs:element>
						</xs:sequence>
					</xs:complexType>
				</xs:element>
				<xs:element name="matings" minOccurs="0" maxOccurs="1">
					<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
						<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Matings detail
							section</xsd:documentation>
					</xsd:annotation>
					<xs:complexType>
						<xs:sequence>
							<xs:element name="mating" minOccurs="1" maxOccurs="unbounded">
								<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
									<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">One mating
										record for a single ewe</xsd:documentation>
								</xsd:annotation>
								<xs:complexType>
									<xs:all>
										<xs:element name="mateeweid" type="sixteendigitid" minOccurs="1" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													The 16 digit id of the Ewe whose mating record this is
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="mategroup" type="standardstring" minOccurs="1" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Contemporary group of ewe joining group
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="matesubgroup" type="standardsubgroup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Contemporary joining subgroup of ewe (1-9)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="matedate" type="standarddate" minOccurs="1" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Date of first joining / mating
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="matemethod" type="cmtype" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Type of first joining / mating
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="matesire" type="sixteendigitid" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													The 16 digit id of the sire of first joining
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="pharm" type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Whether fertility treatments were used
													for any of this years matings on this individual (Y or N)
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="naturaldetails" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Extra details relating to natural mating
												</xsd:documentation>
											</xsd:annotation>
											<xs:complexType>
												<xs:all>
													<xs:element
														name="natpharm" type="standardstring" minOccurs="0"
														maxOccurs="1">
														<xsd:annotation
															xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation
																xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																Whether fertility treatments were used for any of
																this years natural matings on this individual (Y or N)
																(deprecated, see pharm)
															</xsd:documentation>
														</xsd:annotation>
													</xs:element>
													<xs:element
														name="ramindate" type="standarddate" minOccurs="1"
														maxOccurs="1">
														<xsd:annotation
															xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation
																xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																Date the ram was introduced for initial natural mating
															</xsd:documentation>
														</xsd:annotation>
													</xs:element>
													<xs:element
														name="ramoutdate" type="standarddate" minOccurs="1"
														maxOccurs="1">
														<xsd:annotation
															xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation
																xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																Date the ram was removed for initial natural mating
															</xsd:documentation>
														</xsd:annotation>
													</xs:element>
												</xs:all>
											</xs:complexType>
										</xs:element>
										<xs:element name="prejoin" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Pre-joining information collected on ewe
												</xsd:documentation>
											</xsd:annotation>
											<xs:complexType>
												<xs:all>
													<xs:element
														name="prejoindate" type="standarddate" minOccurs="1">
														<xsd:annotation
															xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation
																xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																Pre-joining evaluation date
															</xsd:documentation>
														</xsd:annotation>
													</xs:element>
													<xs:element
														name="prejoinewewt" type="decimaltype" minOccurs="0">
														<xsd:annotation
															xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation
																xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																Pre-joining body weight of ewe (kg)
															</xsd:documentation>
														</xsd:annotation>
													</xs:element>
													<xs:element
														name="prejoincondscore" type="decimaltype"
														minOccurs="0">
														<xsd:annotation
															xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation
																xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																Pre-joining condition score (CS) 1-5
															</xsd:documentation>
														</xsd:annotation>
													</xs:element>
												</xs:all>
											</xs:complexType>
										</xs:element>
										<xs:element name="backup" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Details of backup sire used after initial mating
												</xsd:documentation>
											</xsd:annotation>
											<xs:complexType>
												<xs:all>
													<xs:element
														name="backupsire" type="sixteendigitid" minOccurs="1"
														maxOccurs="1">
														<xsd:annotation
															xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation
																xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																The 16 digit id of the backup sire of an AI or natural joining
															</xsd:documentation>
														</xsd:annotation>
													</xs:element>
													<xs:element
														name="backindate" type="standarddate" minOccurs="1"
														maxOccurs="1">
														<xsd:annotation
															xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation
																xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																Date the backup sire was introduced
															</xsd:documentation>
														</xsd:annotation>
													</xs:element>
													<xs:element
														name="backoutdate" type="standarddate" minOccurs="0"
														maxOccurs="1">
														<xsd:annotation
															xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation
																xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																Date the backup sire was removed if known
															</xsd:documentation>
														</xsd:annotation>
													</xs:element>
												</xs:all>
											</xs:complexType>
										</xs:element>
										<xs:element name="embryotransfers" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													A list of all the recipient ewes who received embryos from this particular mating
												</xsd:documentation>
											</xsd:annotation>
											<xs:complexType>
												<xs:sequence>
													<xs:element
														name="embryotransfer" minOccurs="0"
														maxOccurs="unbounded">
														<xsd:annotation
															xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation
																xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																Details of a single embryo transfer
															</xsd:documentation>
														</xsd:annotation>
														<xs:complexType>
															<xs:all>
																<xs:element
																	name="transdate" type="standarddate" minOccurs="1"
																	maxOccurs="1">
																	<xsd:annotation
																		xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																		<xsd:documentation
																			xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																			Embryo transfer date for ET mating
																		</xsd:documentation>
																	</xsd:annotation>
																</xs:element>
																<xs:element
																	name="recipid" type="sixteendigitid" minOccurs="1"
																	maxOccurs="1">
																	<xsd:annotation
																		xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																		<xsd:documentation
																			xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																			Embryo transfer recipient id
																		</xsd:documentation>
																	</xsd:annotation>
																</xs:element>
															</xs:all>
														</xs:complexType>
													</xs:element>
												</xs:sequence>
											</xs:complexType>
										</xs:element>
										<xs:element name="outcomes" minOccurs="0" maxOccurs="1">
											<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Records of lambs (or otherwise) from this mating
												</xsd:documentation>
											</xsd:annotation>
											<xs:complexType>
												<xs:sequence>
													<xs:element
														name="outcomefatecode" type="matingfatecode" minOccurs="0"
														maxOccurs="1">
														<xsd:annotation
															xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation
																xmlns:xsd="http://www.w3.org/2001/XMLSchema">Fate code of the ewe - sold, live lambs, dead lambs, ewe died, unknown, dry
															</xsd:documentation>
														</xsd:annotation>
													</xs:element>
													<xs:element name="outcomefatedate" type="standarddate" minOccurs="0" maxOccurs="1">
														<xsd:annotation
															xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation
																xmlns:xsd="http://www.w3.org/2001/XMLSchema">Outcome Fate date</xsd:documentation>
														</xsd:annotation>
													</xs:element>
													<xs:element name="outcome" minOccurs="0" maxOccurs="unbounded">
														<xsd:annotation
															xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation
																xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																A single lamb record that can be cross referenced against pedigree later
															</xsd:documentation>
														</xsd:annotation>
														<xs:complexType>
															<xs:all>
																<xs:element
																	name="outcomeid" type="sixteendigitid" minOccurs="0"
																	maxOccurs="1">
																	<xsd:annotation
																		xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																		<xsd:documentation
																			xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																			The 16 digit id of the lamb produced, or DAB tag of dead lamb
																		</xsd:documentation>
																	</xsd:annotation>
																</xs:element>
																<xs:element
																	name="outcomedate" type="standarddate" minOccurs="0"
																	maxOccurs="1">
																	<xsd:annotation
																		xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																		<xsd:documentation
																			xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																			The date of birth recorded against the lamb, or date dead lamb was found
																		</xsd:documentation>
																	</xsd:annotation>
																</xs:element>
																<xs:element
																	name="outcomereared" type="standardstring"
																	minOccurs="0" maxOccurs="1">
																	<xsd:annotation
																		xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																		<xsd:documentation
																			xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																			Whether the lamb survived (0 or 1)
																		</xsd:documentation>
																	</xsd:annotation>
																</xs:element>
																<xs:element
																	name="LAMBEASE" type="visualscore" minOccurs="0"
																	maxOccurs="1">
																	<xs:annotation>
																		<xs:documentation>
																			Lamb ease score at birth
																		</xs:documentation>
																	</xs:annotation>
																</xs:element>
																<xs:element
																	name="BWT" type="decimaltype" minOccurs="0"
																	maxOccurs="1">
																	<xs:annotation>
																		<xs:documentation>
																			Birth body weight (kg)
																		</xs:documentation>
																	</xs:annotation>
																</xs:element>
																<xs:element
																	name="GROUP" type="standardstring" minOccurs="0" maxOccurs="1">
                                                                    									<xs:annotation>
                                                                    										<xs:documentation>
																			Birth group (main contemporary group for analysis - freeform)
																		</xs:documentation>
																	</xs:annotation>
																</xs:element>
															</xs:all>
														</xs:complexType>
													</xs:element>
												</xs:sequence>
											</xs:complexType>
										</xs:element>	
																			
										<xs:element name="scan" minOccurs="0" maxOccurs="1">
											<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													The results of any pregnancy scanning for this ewe
												</xsd:documentation>
											</xsd:annotation>
											<xs:complexType>
												<xs:all>
													<xs:element name="scandate" type="standarddate" minOccurs="1" maxOccurs="1">
														<xsd:annotation
															xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation
																xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																Date of pregnancy scanning
															</xsd:documentation>
														</xsd:annotation>
													</xs:element>
													<xs:element name="scangroup" type="standardsubgroup" minOccurs="1" maxOccurs="1">
														<xsd:annotation
															xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation
																xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																Contemporary subgroup of ewe at scanning
															</xsd:documentation>
														</xsd:annotation>
													</xs:element>
													<xs:element name="scanop" type="standardstring" minOccurs="0" maxOccurs="1">
														<xsd:annotation
															xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation
																xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																Pregnancy scan operator code if multiple
																scanners working in this group
															</xsd:documentation>
														</xsd:annotation>
													</xs:element>
													<xs:element name="scanresult" type="pregscanresult" minOccurs="1" maxOccurs="1">
														<xsd:annotation
															xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation
																xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																Preg scan result which can be 0-9 for multi scaning or W/D for Wet-dry scaning
															</xsd:documentation>
														</xsd:annotation>
													</xs:element>
													<xs:element name="feedmulti" type="standardstring" minOccurs="0" maxOccurs="1">
														<xsd:annotation
															xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation
																xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																Whether this ewe received supplemental feed
																once scanned as multiple (Y or N)
															</xsd:documentation>
														</xsd:annotation>
													</xs:element>
													<xs:element name="fetalage" type="integertype" minOccurs="0" maxOccurs="1">
                                                                 <xs:annotation>
                                                                 	<xs:documentation>Fetal age in weeks</xs:documentation>
                                                                 </xs:annotation>
													</xs:element>
												</xs:all>
											</xs:complexType>
										</xs:element>
										
										<xs:element name="lambing" minOccurs="0" maxOccurs="1">
                                            <xs:annotation>
                                            	<xs:documentation>Lambing score of the animal</xs:documentation>
                                           	</xs:annotation>
											<xs:complexType>
												<xs:all>
													<xs:element name="maternalbehaviour" type="visualscore" minOccurs="1" maxOccurs="1">
														<xsd:annotation
															xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation
																xmlns:xsd="http://www.w3.org/2001/XMLSchema">Maternal Behaviour refers to the ewe's behaviour towards its lamb - the distance a ewe travels from the lamb when handled by operators. 
																1 = Ewe stays close to the lamb and operator, 
																2 = Ewe stays within 10 meters of the lamb and operator, 
																3 = Ewe stays within 30 meters of the lamb and operator, 
																4 = Ewe ran away but readily returned when operator moved away
																5 = Ewe ran away and was difficult to get to return to the lamb
															</xsd:documentation>
														</xsd:annotation>
													</xs:element>
												</xs:all>
											</xs:complexType>
										</xs:element>
										
										<xs:element name="weaningwetdry" minOccurs="0" maxOccurs="1">
											<xsd:annotation
												xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation
													xmlns:xsd="http://www.w3.org/2001/XMLSchema">
													Post lambing assessment of ewe (can be marking or
													weaning stage of lamb) udder check for wet or dry
												</xsd:documentation>
											</xsd:annotation>
											<xs:complexType>
												<xs:all>
													<xs:element name="weaningwetdry" type="wetdryresult" minOccurs="1" maxOccurs="1">
														<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
															<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																Result of udder test of ewe when lamb from this join is at weaning age (W or D)
															</xsd:documentation>
														</xsd:annotation>
													</xs:element>
													<xs:element name="weaningwetdrydate" type="standarddate" minOccurs="1" maxOccurs="1">
														<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema"> 
															<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
																Date of weaning udder check
															</xsd:documentation>
														</xsd:annotation>
													</xs:element>
												</xs:all>
											</xs:complexType>
										</xs:element>
									</xs:all>
								</xs:complexType>
							</xs:element>
						</xs:sequence>
					</xs:complexType>
				</xs:element>
				<xs:element name="pedigree-external" minOccurs="0" maxOccurs="1">
					<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
						<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Pedigree for
							animals not from this flock section</xsd:documentation>
					</xsd:annotation>
					<xs:complexType>
						<xs:sequence>
							<xs:element maxOccurs="unbounded" name="pedigree">
								<xs:complexType>
									<xs:sequence>
										<xs:element name="id" type="sixteendigitid" minOccurs="1">
											<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Sixteen digit
													id whose sire and dam are being supplied
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="sire" type="sixteendigitid" maxOccurs="1" minOccurs="1">
											<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Sixteen digit
													sire id</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="dam" type="sixteendigitid" minOccurs="0" maxOccurs="1">
											<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Sixteen digit
													dam id (optional)</xsd:documentation>
											</xsd:annotation>
										</xs:element>
									</xs:sequence>
								</xs:complexType>
							</xs:element>
						</xs:sequence>
					</xs:complexType>
				</xs:element>
				<xs:element name="meta" minOccurs="1" maxOccurs="1">
					<xsd:annotation
						xmlns:xsd="http://www.w3.org/2001/XMLSchema">
						<xsd:documentation
							xmlns:xsd="http://www.w3.org/2001/XMLSchema">Meta data of file production details</xsd:documentation>
					</xsd:annotation>
					<xs:complexType>
						<xs:sequence>
							<xs:element minOccurs="1" maxOccurs="1" name="generator">
								<xsd:annotation
									xmlns:xsd="http://www.w3.org/2001/XMLSchema">
									<xsd:documentation
										xmlns:xsd="http://www.w3.org/2001/XMLSchema">Comment block that describes how the file is generated
									</xsd:documentation>
								</xsd:annotation>
								<xs:complexType>
									<xs:all>
										<xs:element name="software" type="standardstring" minOccurs="1" maxOccurs="1">
											<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Name of the
													software that produced this file</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="version" type="standardstring" minOccurs="1" maxOccurs="1">
											<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Version
													number of the software that produced this file
												</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="generationdate" type="standarddate" minOccurs="1" maxOccurs="1">
											<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Date file was
													produced</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="generationtime" type="xs:time" minOccurs="1" maxOccurs="1">
											<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Time file was
													produced</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="comment" type="standardstring" minOccurs="0" maxOccurs="1">
											<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Any user
													comments at file production time</xsd:documentation>
											</xsd:annotation>
										</xs:element>
										<xs:element name="checksum" type="xs:integer" minOccurs="0" maxOccurs="1">
											<xsd:annotation xmlns:xsd="http://www.w3.org/2001/XMLSchema">
												<xsd:documentation xmlns:xsd="http://www.w3.org/2001/XMLSchema">Overall
													checksum of file with checksum empty</xsd:documentation>
											</xsd:annotation>
										</xs:element>
									</xs:all>
								</xs:complexType>
							</xs:element>
						</xs:sequence>
					</xs:complexType>
				</xs:element>
			</xs:sequence>
		</xs:complexType>
	</xs:element>
</xs:schema>

```

