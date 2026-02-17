package com.prorider.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen(paddingValues: PaddingValues) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "ProRider",
            style = MaterialTheme.typography.headlineMedium
        )
        Card {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Boas-vindas")
                Text("Widget de clima: Origem e destino com alertas bem-humorados.")
                Text("SOS mecânico: abrir busca por oficinas no Google Maps.")
            }
        }
        Card {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Pé de Meia")
                Text("Economia sugerida por km rodado baseada no histórico de gastos.")
            }
        }
    }
}
