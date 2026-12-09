package com.hatspoon.koneai.ai.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.hatspoon.koneai.ui.theme.appColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(){
    var query by remember { mutableStateOf("") }
    Column(horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
        .background(color = appColors.background_DarkMode)
    )
    {
        Spacer(modifier = Modifier.weight(0.69f))
        SearchBar(
            inputField = {
                SearchBarDefaults.InputField(
                    query = query,
                    onQueryChange = {query = it },
                    onSearch = {
                    },
                    expanded = false,
                    onExpandedChange = {},
                    placeholder = {Text("write topic your learning")}
                )
            },
            expanded = false,
            onExpandedChange = {},
            content = {}
        )
    }
}