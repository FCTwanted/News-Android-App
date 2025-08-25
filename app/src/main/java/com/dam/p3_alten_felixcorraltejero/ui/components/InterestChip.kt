package com.dam.p3_alten_felixcorraltejero.ui.components

import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.dam.p3_alten_felixcorraltejero.data.model.InterestBo

@Composable
fun InterestChip(interest: InterestBo) {
    SuggestionChip(
        onClick = { },
        label = { Text(text = interest.name) }
    )
}