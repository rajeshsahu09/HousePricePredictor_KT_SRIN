package com.example.housepricepredictor

import kotlin.math.round

object Utils {

    // Data Scale Configuration
    val areaScale = mapOf("mean" to 5.15414450e+03, "std" to 2.20178433e+03)
    val bedroomsScale = mapOf("mean" to 2.95871560e+00, "std" to 7.46946200e-01)
    val bathroomsScale = mapOf("mean" to 1.26605505e+00, "std" to 4.76843633e-01)
    val storiesScale = mapOf("mean" to 1.78211009e+00, "std" to 8.57107974e-01)
    val parkingScale = mapOf("mean" to 6.85779817e-01, "std" to 8.53959793e-01)

    fun transform(data: HouseData): HouseData {
        // x_scale = (x - mean) / std
        fun roundSix(value: Double): Double = round(value * 1_000_000) / 1_000_000.0

        return data.copy(
            area = roundSix((data.area - (areaScale["mean"] ?: 0.0)) / (areaScale["std"] ?: 1.0)),
            bedrooms = roundSix((data.bedrooms - (bedroomsScale["mean"] ?: 0.0)) / (bedroomsScale["std"] ?: 1.0)),
            bathrooms = roundSix((data.bathrooms - (bathroomsScale["mean"] ?: 0.0)) / (bathroomsScale["std"] ?: 1.0)),
            stories = roundSix((data.stories - (storiesScale["mean"] ?: 0.0)) / (storiesScale["std"] ?: 1.0)),
            parking = roundSix((data.parking - (parkingScale["mean"] ?: 0.0)) / (parkingScale["std"] ?: 1.0))
        )
    }
}