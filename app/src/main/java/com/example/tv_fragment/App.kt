package com.example.tv_fragment

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.tv_fragment.ui.theme.Tv_fragmentTheme
import com.example.tv_fragment.presentation.main.PreferencesScreen

@Composable
fun App() {
    Tv_fragmentTheme {
        PreferencesScreen()
    }
}

@Preview
@Composable
private fun AppPrev() {
    App()
}