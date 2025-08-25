package com.dam.p3_alten_felixcorraltejero.ui.interests

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dam.p3_alten_felixcorraltejero.data.model.InterestBo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InterestScreen(
    onBackClick: () -> Unit,
    onApplyFilters: (List<String>) -> Unit,
    viewModel: InterestsViewModel
) {
    val interests by viewModel.interests.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(interests) { interest ->
            InterestItem(
                interest = interest,
                onSelectionChanged = { viewModel.toggleInterestSelection(interest.id) }
            )
        }
    }
}
@Composable
fun InterestItem(
    interest: InterestBo,
    onSelectionChanged: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = interest.isSelected,
            onCheckedChange = onSelectionChanged
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = interest.name,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(1f)
        )
    }
}