package my.edu.utem.ftmk.waterintakecalculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

/** Screen 1: app name, illustration, short description and Get Started button. */
class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(SystemBarStyle.dark(0), SystemBarStyle.dark(0))
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        applyScreenInsets(findViewById(R.id.splashContent), findViewById(R.id.splashContent))

        val btnGetStarted: Button = findViewById(R.id.btnGetStarted)
        btnGetStarted.setOnClickListener {
            startActivity(Intent(this, PersonalInfoActivity::class.java))
        }
    }
}
