package fr.amonteiro.a12_ipi_m1_kmp

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.jetbrains.compose.resources.painterResource

import a12_ipi_m1_kmp.shared.generated.resources.Res
import a12_ipi_m1_kmp.shared.generated.resources.compose_multiplatform
import a12_ipi_m1_kmp.shared.generated.resources.error
import a12_ipi_m1_kmp.shared.generated.resources.mykey
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import fr.amonteiro.a12_ipi_m1_kmp.presentation.AppNavigation
import fr.amonteiro.a12_ipi_m1_kmp.presentation.ui.theme.AppTheme
import org.jetbrains.compose.resources.stringResource

@Composable
@Preview
fun App() {
    AppTheme() {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            AppNavigation(
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
