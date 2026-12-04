package fr.amonteiro.a12_ipi_m1_kmp

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "A12_ipi_m1_kmp",
    ) {
        App()
    }
}
