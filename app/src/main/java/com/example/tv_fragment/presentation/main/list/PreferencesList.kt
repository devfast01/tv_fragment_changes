package com.example.tv_fragment.presentation.main.list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.tv_fragment.presentation.data.PreferencesData
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.tv.material3.Text

@Composable
fun PreferencesList(modifier: Modifier, navController: NavHostController) {

    val data = remember {
        PreferencesData.data
    }

    Box(
        modifier
            .fillMaxHeight()
            .background(Color.DarkGray.copy(alpha = 0.6f)),
        contentAlignment = Alignment.Center
    ) {
        LazyColumn(
            Modifier
                .wrapContentHeight()
                .fillMaxWidth()
                .padding(bottom = 120.dp)
                .padding(horizontal = 24.dp)
        ) {
            item {
                Heading()
            }
            items(data) { item ->
                PreferenceItem(item) {
                    navController.navigate(item.screen)
                }
            }
        }
    }
}

@Composable
fun Heading() {
    Text(
        "Preferences",
        Modifier.padding(16.dp),
        style = MaterialTheme.typography.headlineMedium
    )
}


@Preview
@Composable
private fun PreferencesListPrev() {
    PreferencesList(Modifier, rememberNavController())
}
