package com.reshmenammapride.domain.model

import java.util.Date

data class SilkwormBatch(
    val id: Long = 0,
    val batchName: String,
    val breedType: String,
    val startDate: Date,
    val expectedHarvestDate: Date,
    val notes: String = ""
) {
    val ageInDays: Int
        get() {
            val diff = Date().time - startDate.time
            return (diff / (1000 * 60 * 60 * 24)).toInt() + 1
        }

    val currentInstar: Int
        get() = when (ageInDays) {
            in 1..3 -> 1
            in 4..6 -> 2
            in 7..10 -> 3
            in 11..14 -> 4
            else -> 5
        }
}
