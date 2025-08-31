package com.madhu.realestate.core.model

data class Property(
    var type: String = "Apartment",
    var title: String = "Royal Apartment",
    var address: String = "LosAngles LA",
    var pickPath: String = "pic_1",
    var price: Int = 1500,
    var bed: Int = 2,
    var bath: Int = 3,
    var size: Int = 350,
    var isGarage: Boolean = true,
    var score: Double = 4.5,
    var description: String = "This 2 bed /1 bath home boasts an enormous, open-living plan..."

)
