package my.edu.utem.ftmk.waterintakecalculator

/** Holds the formula, so the calculation is kept apart from the screens. */
object WaterCalculator {

    private const val ML_PER_KG = 35

    /** Estimated Daily Water Intake (ml) = Weight (kg) x 35 */
    fun calculateMl(weightKg: Double): Double = weightKg * ML_PER_KG

    /** 1 litre = 1000 ml */
    fun toLitres(ml: Double): Double = ml / 1000
}
