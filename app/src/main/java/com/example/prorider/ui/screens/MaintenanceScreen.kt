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
fun MaintenanceScreen(paddingValues: PaddingValues) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Semáforo Preventivo",
            style = MaterialTheme.typography.headlineMedium
        )
        Card {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("🟢 Em dia  |  🟡 Falta até 1.000 km  |  🔴 Vencido")
                Text("Itens padrão: óleo, filtros, velas, freios, pneus e fluidos.")
                Text("Atalho Mercado Livre para peças por modelo.")
            }
        }
    }
}
