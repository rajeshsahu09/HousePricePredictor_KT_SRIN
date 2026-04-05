package com.example.housepricepredictor

import android.content.Context
import com.example.housepricepredictor.ml.HousePricePredictor
import org.tensorflow.lite.DataType
import org.tensorflow.lite.support.tensorbuffer.TensorBuffer

class ANN {

    fun predict(context: Context, data: HouseData): Float {
        val model = HousePricePredictor.newInstance(context)


        // Creates inputs for reference.
        val inputFeature0 = TensorBuffer.createFixedSize(intArrayOf(1, 13), DataType.FLOAT32)

        // input feature order in a vector should match the order specified in the model while training
        val input = floatArrayOf(
            data.area.toFloat(),
            data.bedrooms.toFloat(),
            data.bathrooms.toFloat(),
            data.stories.toFloat(),
            data.parking.toFloat(),
            data.mainroad.toFloat(),
            data.guestroom.toFloat(),
            data.basement.toFloat(),
            data.hotwaterheating.toFloat(),
            data.airconditioning.toFloat(),
            data.prefarea.toFloat(),
            if (data.furnishingstatus == 1) 1.0f else 0.0f, // semi-furnished
            if (data.furnishingstatus == 0) 1.0f else 0.0f  // unfurnished
        )

        inputFeature0.loadArray(input)

        // Runs model inference and gets result.
        val outputs = model.process(inputFeature0)
        val outputFeature0 = outputs.outputFeature0AsTensorBuffer

        val prediction = outputFeature0.floatArray[0]

        // Releases model resources if no longer used.
        model.close()
        
        return prediction
    }
}