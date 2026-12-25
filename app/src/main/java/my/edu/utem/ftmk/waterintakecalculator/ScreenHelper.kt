package my.edu.utem.ftmk.waterintakecalculator

import android.app.Activity
import android.content.Intent
import android.view.View
import android.widget.Toast
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding

/** Shows a short Toast message. */
fun Activity.showToast(message: String) {
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}

/** LOGOUT: go back to the Splash screen and remove all the other screens. */
fun Activity.logout() {
    val intent = Intent(this, SplashActivity::class.java)
    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
    startActivity(intent)
}

/** Keeps the content clear of the status bar, navigation bar and keyboard. */
fun applyScreenInsets(topView: View, bottomView: View) {
    val topPadding = topView.paddingTop
    val bottomPadding = bottomView.paddingBottom

    ViewCompat.setOnApplyWindowInsetsListener(topView.rootView) { _, insets ->
        val bars = insets.getInsets(
            WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
        )
        val keyboard = insets.getInsets(WindowInsetsCompat.Type.ime())
        topView.updatePadding(top = topPadding + bars.top)
        bottomView.updatePadding(bottom = bottomPadding + maxOf(bars.bottom, keyboard.bottom))
        insets
    }
}
