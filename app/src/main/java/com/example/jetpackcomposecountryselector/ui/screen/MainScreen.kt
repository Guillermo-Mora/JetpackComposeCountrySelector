package com.example.jetpackcomposecountryselector.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.jetpackcomposecountryselector.ui.components.Country
import com.example.jetpackcomposecountryselector.ui.components.DropDownMenuWithSearch
import com.example.jetpackcomposecountryselector.ui.components.globe_location_pinIcon
import kotlin.collections.filter

@Composable
fun MainScreen(
    viewModel: MainScreenViewModel = MainScreenViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    Scaffold(
        modifier =
            Modifier
                .fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            DropDownMenuWithSearch(
                value = uiState.country?.let { stringResource(it.displayName) },
                valueIcon = uiState.country?.let { painterResource(it.flag) },
                icon = globe_location_pinIcon,
                searchFilter = { searchValue, list ->
                    list.filter {
                        stringResource(it.displayName)
                            .contains(searchValue.trim(), ignoreCase = true)
                    }
                },
                label = "Country",
                onItemSelected = viewModel::setCountry,
                options = Country.entries
            ) { option ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(
                        space = 8.dp,
                        alignment = Alignment.Start
                    )
                ) {
                    Image(
                        painter = painterResource(option.flag),
                        contentDescription = null,
                    )
                    Text(
                        text = stringResource(option.displayName),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}