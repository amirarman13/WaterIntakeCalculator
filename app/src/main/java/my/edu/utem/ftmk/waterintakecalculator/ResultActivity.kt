package my.edu.utem.ftmk.waterintakecalculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale
import kotlin.math.roundToInt

/** Screen 4: shows the user's details, the water intake and a recommendation. */
class ResultActivity : AppCompatActivity() {

    private val symbols = DecimalFormatSymbols(Locale.US)
    private val numberFormat = DecimalFormat("#,##0.##", symbols)
    private val litreFormat = DecimalFormat("0.00", symbols)

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(SystemBarStyle.dark(0))
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)
        applyScreenInsets(findViewById(R.id.header), findViewById(R.id.scrollContent))

        // Receive the data sent by Screen 3
        val name = intent.getStringExtra(IntentKeys.NAME).orEmpty()
        val age = intent.getIntExtra(IntentKeys.AGE, 0)
        val weight = intent.getDoubleExtra(IntentKeys.WEIGHT, 0.0)
        val activityLevel = intent.getStringExtra(IntentKeys.ACTIVITY_LEVEL).orEmpty()

        // Calculate: Weight (kg) x 35
        val waterMl = WaterCalculator.calculateMl(weight)
        val litres = litreFormat.format(WaterCalculator.toLitres(waterMl))

        // Personal details
        setText(R.id.tvName, name)
        setText(R.id.tvAge, resources.getQuantityString(R.plurals.value_age, age, age))
        setText(R.id.tvWeight, getString(R.string.value_weight, numberFormat.format(weight)))
        setText(R.id.tvActivity, activityLevel)

        // Water intake in ml and litres
        setText(R.id.tvWaterMl, getString(R.string.value_ml, numberFormat.format(waterMl)))
        setText(R.id.tvWaterLitres, getString(R.string.value_litres, litres))

        // Hydration recommendation
        val glasses = (waterMl / GLASS_ML).roundToInt().coerceAtLeast(1)
        setText(R.id.tvTipAmount, resources.getQuantityString(R.plurals.tip_amount, glasses, litres, glasses))
        setText(R.id.tvTipActivity, getActivityTip(activityLevel))

        // BACK returns to Screen 3, where the input is still filled in
        findViewById<Button>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<Button>(R.id.btnLogout).setOnClickListener { logout() }
    }

    /** The activity level changes the advice only, not the formula. */
    private fun getActivityTip(activityLevel: String): String = when (activityLevel) {
        getString(R.string.level_high) -> getString(R.string.tip_high)
        getString(R.string.level_moderate) -> getString(R.string.tip_moderate)
        else -> getString(R.string.tip_low)
    }

    private fun setText(viewId: Int, text: String) {
        findViewById<TextView>(viewId).text = text
    }

    companion object {
        private const val GLASS_ML = 250
    }
}
