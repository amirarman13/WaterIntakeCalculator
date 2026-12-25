package my.edu.utem.ftmk.waterintakecalculator

import org.junit.Assert.assertEquals
import org.junit.Test

class WaterCalculatorTest {

    @Test
    fun exampleFromAssignment_68kg() {
        val ml = WaterCalculator.calculateMl(68.0)
        assertEquals(2380.0, ml, 0.001)
        assertEquals(2.38, WaterCalculator.toLitres(ml), 0.00001)
    }

    @Test
    fun decimalWeight_55point5kg() {
        assertEquals(1942.5, WaterCalculator.calculateMl(55.5), 0.001)
    }
}
