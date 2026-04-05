package com.example.housepricepredictor

object LinearRegression {

    // 0: unfurnished
    // 1: semi-furnished
    // 2: fully furnished
    fun predict(data: HouseData): Double {
        return (519552.4163399867 * data.area) +
                (57349.55941862054 * data.bedrooms) +
                (521879.027748052 * data.bathrooms) +
                (349251.43890557304 * data.stories) +
                (192005.95366748708 * data.parking) +
                (367919.947679573 * data.mainroad) +
                (231610.0371756495 * data.guestroom) +
                (390251.1761810935 * data.basement) +
                (684649.8853387902 * data.hotwaterheating) +
                (791426.7358431862 * data.airconditioning) +
                (629890.5653133605 * data.prefarea) +
                (-126881.81758510885 * if (data.furnishingstatus == 1) 1 else 0) + // semi-furnished
                (-413645.0622282221 * if (data.furnishingstatus == 0) 1 else 0) + // unfurnished
                3969403.5565888816
    }
}