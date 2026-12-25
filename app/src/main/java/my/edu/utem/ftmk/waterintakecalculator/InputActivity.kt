package my.edu.utem.ftmk.waterintakecalculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar

/** Screen 3: the user enters Weight and selects an Activity Level. */
class InputActivity : AppCompatActivity() {

    private lateinit var etWeight: EditText
    private lateinit var rgActivityLevel: RadioGroup
    private lateinit var btnCalculate: Button
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(SystemBarStyle.dark(0))
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_input)
        applyScreenInsets(findViewById(R.id.header), findViewById(R.id.scrollContent))

        val toolbar: MaterialToolbar = findViewById(R.id.toolbar)
        toolbar.setNavigationOnClickListener { finish() }

        etWeight = findViewById(R.id.etWeight)
        rgActivityLevel = findViewById(R.id.rgActivityLevel)
        btnCalculate = findViewById(R.id.btnCalculate)
        btnLogout = findViewById(R.id.btnLogout)

        btnCalculate.setOnClickListener { validateAndCalculate() }
        btnLogout.setOnClickListener { logout() }
    }

    private fun validateAndCalculate() {
        val weightText = etWeight.text.toString().trim()

        if (weightText.isEmpty()) {
            showToast(getString(R.string.error_weight_empty))
            etWeight.requestFocus()
            return
        }

        // Weight must be a positive number in a sensible range
        val weight = weightText.toDoubleOrNull()
        if (weight == null || weight <= 0 || weight > MAX_WEIGHT) {
            showToast(getString(R.string.error_weight_invalid, MAX_WEIGHT))
            etWeight.requestFocus()
            return
        }

        val activityLevel = when (rgActivityLevel.checkedRadioButtonId) {
            R.id.rbLow -> getString(R.string.level_low)
            R.id.rbModerate -> getString(R.string.level_moderate)
            R.id.rbHigh -> getString(R.string.level_high)
            else -> {
                showToast(getString(R.string.error_activity_empty))
                return
            }
        }

        // Pass on the name and age from Screen 2, plus the new details
        val resultIntent = Intent(this, ResultActivity::class.java)
        resultIntent.putExtra(IntentKeys.NAME, intent.getStringExtra(IntentKeys.NAME))
        resultIntent.putExtra(IntentKeys.AGE, intent.getIntExtra(IntentKeys.AGE, 0))
        resultIntent.putExtra(IntentKeys.WEIGHT, weight)
        resultIntent.putExtra(IntentKeys.ACTIVITY_LEVEL, activityLevel)
        startActivity(resultIntent)
    }

    companion object {
        private const val MAX_WEIGHT = 500
    }
}
