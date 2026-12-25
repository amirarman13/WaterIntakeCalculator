package my.edu.utem.ftmk.waterintakecalculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

/** Screen 2: the user enters Name and Age. */
class PersonalInfoActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etAge: EditText
    private lateinit var btnStart: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(SystemBarStyle.dark(0))
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_personal_info)
        applyScreenInsets(findViewById(R.id.header), findViewById(R.id.scrollContent))

        etName = findViewById(R.id.etName)
        etAge = findViewById(R.id.etAge)
        btnStart = findViewById(R.id.btnStart)

        btnStart.setOnClickListener { validateAndContinue() }
    }

    private fun validateAndContinue() {
        val name = etName.text.toString().trim()
        val ageText = etAge.text.toString().trim()

        // Required fields must not be empty
        if (name.isEmpty()) {
            showToast(getString(R.string.error_name_empty))
            etName.requestFocus()
            return
        }
        if (ageText.isEmpty()) {
            showToast(getString(R.string.error_age_empty))
            etAge.requestFocus()
            return
        }

        // Age must be a positive whole number in a sensible range
        val age = ageText.toIntOrNull()
        if (age == null || age !in 1..MAX_AGE) {
            showToast(getString(R.string.error_age_invalid, MAX_AGE))
            etAge.requestFocus()
            return
        }

        // Pass the name and age to Screen 3
        val intent = Intent(this, InputActivity::class.java)
        intent.putExtra(IntentKeys.NAME, name)
        intent.putExtra(IntentKeys.AGE, age)
        startActivity(intent)
    }

    companion object {
        private const val MAX_AGE = 120
    }
}
