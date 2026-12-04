package fr.amonteiro.a12_ipi_m1_kmp.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import fr.amonteiro.a12_ipi_m1_kmp.domain.Weather

@Composable
expect fun WeatherGallery(modifier: Modifier = Modifier, list: List<Weather>, onPictureClick: (Weather)->Unit)