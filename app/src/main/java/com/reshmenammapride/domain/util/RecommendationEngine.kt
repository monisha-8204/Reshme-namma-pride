package com.reshmenammapride.domain.util

object RecommendationEngine {

    data class Recommendation(
        val advice: String,
        val riskLevel: RiskLevel
    )

    enum class RiskLevel {
        SAFE, CAUTION, DANGER
    }

    fun getRecommendation(instar: Int, temp: Float, humidity: Float): Recommendation {
        return when (instar) {
            1 -> getInstar12Advice(temp, humidity)
            2 -> getInstar12Advice(temp, humidity)
            3 -> getInstar3Advice(temp, humidity)
            4 -> getInstar4Advice(temp, humidity)
            5 -> getInstar5Advice(temp, humidity)
            else -> Recommendation("Invalid instar stage.", RiskLevel.DANGER)
        }
    }

    private fun getInstar12Advice(temp: Float, humidity: Float): Recommendation {
        val idealTempRange = 26f..28f
        val idealHumidityRange = 85f..90f

        return when {
            temp > 30f -> Recommendation("Temperature is too high for young larvae. Use wet gunny bags and increase ventilation.", RiskLevel.DANGER)
            temp < 24f -> Recommendation("Too cold for young larvae. Use heaters or charcoal braziers carefully.", RiskLevel.CAUTION)
            humidity < 80f -> Recommendation("Humidity is low. Young larvae need high humidity. Spray water on floor or use wet foam pads.", RiskLevel.CAUTION)
            temp in idealTempRange && humidity in idealHumidityRange -> Recommendation("Conditions are ideal for Instar 1-2. Keep it up!", RiskLevel.SAFE)
            else -> Recommendation("Maintain stable temperature (27°C) and high humidity (85-90%).", RiskLevel.SAFE)
        }
    }

    private fun getInstar3Advice(temp: Float, humidity: Float): Recommendation {
        val idealTempRange = 24f..26f
        val idealHumidityRange = 75f..80f

        return when {
            temp > 28f -> Recommendation("Temperature is high for Instar 3. Ensure good cross-ventilation.", RiskLevel.CAUTION)
            humidity < 70f -> Recommendation("Humidity is dropping. Maintain around 75-80%. Use wet gunny bags on windows.", RiskLevel.CAUTION)
            temp in idealTempRange && humidity in idealHumidityRange -> Recommendation("Perfect climate for Instar 3.", RiskLevel.SAFE)
            else -> Recommendation("Maintain temperature at 25°C and humidity at 80%.", RiskLevel.SAFE)
        }
    }

    private fun getInstar4Advice(temp: Float, humidity: Float): Recommendation {
        val idealTempRange = 23f..25f
        val idealHumidityRange = 70f..75f

        return when {
            temp > 27f -> Recommendation("High temperature! Silkworms may become weak. Increase airflow and reduce bed thickness.", RiskLevel.DANGER)
            humidity > 80f -> Recommendation("Humidity is too high! Risk of diseases. Increase ventilation and use lime powder on beds.", RiskLevel.DANGER)
            temp in idealTempRange && humidity in idealHumidityRange -> Recommendation("Optimal conditions for Instar 4.", RiskLevel.SAFE)
            else -> Recommendation("Target 24°C and 70-75% humidity.", RiskLevel.SAFE)
        }
    }

    private fun getInstar5Advice(temp: Float, humidity: Float): Recommendation {
        val idealTempRange = 22f..24f
        val idealHumidityRange = 65f..70f

        return when {
            temp > 26f -> Recommendation("Warning: High temperature at late stage. Crucial to cool down the rearing house.", RiskLevel.DANGER)
            humidity > 75f -> Recommendation("High humidity is dangerous now. Ensure maximum ventilation. Use plenty of bed disinfectants.", RiskLevel.DANGER)
            temp in idealTempRange && humidity in idealHumidityRange -> Recommendation("Excellent climate for the final stage. Prepare for mounting soon.", RiskLevel.SAFE)
            else -> Recommendation("Keep it cool (23°C) and relatively dry (65-70%) for the best cocoons.", RiskLevel.SAFE)
        }
    }
}
