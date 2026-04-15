package com.example.tv_fragment.presentation.main

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.tv_fragment.presentation.main.detail.PreferenceDetail
import com.example.tv_fragment.presentation.main.list.PreferencesList

@Composable
fun PreferencesScreen() {
    val navController = rememberNavController()
    Row {
        PreferenceDetail(Modifier.weight(1.3f), navController)
        PreferencesList(Modifier.weight(0.7f), navController)
    }
}


