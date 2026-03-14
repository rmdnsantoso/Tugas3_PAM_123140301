package pam.tugas3.romadhon

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Tugas 3_PAM_123140031",
    ) {
        App()
    }
}