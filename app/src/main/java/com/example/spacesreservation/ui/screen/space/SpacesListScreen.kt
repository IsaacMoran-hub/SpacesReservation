package com.example.spacesreservation.ui.screen.space

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.spacesreservation.data.Space


@Composable
fun SpacesListScreen(){
    val spacesViewModel: SpacesViewModel = viewModel()
    val uiState by spacesViewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = {}) {
            Text("Les meves reserves")
        }
        OutlinedTextField(
            value = "Filtrar",
            onValueChange = {},
            label = { Text("Filtrar") }
        )

        LazyColumn {
            items(uiState.spaces) {
                SpaceRow(it)
            }


        }
    }
}
@Composable
fun SpaceRow(space: Space){

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card() {
            Text(text = space.id.toString())
            Text(text = space.name)
            Text(text = space.type.toString())
            Text(text = space.capacity.toString())
            Text(text = space.pricePerHour.toString())
        }
    }
}
