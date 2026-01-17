package com.example.titanprocess.ui.character

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.titanprocess.ui.theme.NeonGreen
import com.example.titanprocess.ui.theme.NeonRed

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterCreationScreen(
    viewModel: CharacterCreationViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Spacer(modifier = Modifier.height(32.dp))
            
            // Header
            Text(
                text = "Select Hero Class",
                style = MaterialTheme.typography.titleLarge,
                color = NeonGreen,
                fontWeight = FontWeight.Bold
            )

            // Class Selection
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ClassSelectionButton(
                    text = "Berserker",
                    isSelected = uiState.selectedClass == "Berserker",
                    onClick = { viewModel.onClassSelected("Berserker") },
                    color = NeonRed
                )
                ClassSelectionButton(
                    text = "Paladin",
                    isSelected = uiState.selectedClass == "Paladin",
                    onClick = { viewModel.onClassSelected("Paladin") },
                    color = NeonGreen // Assuming Paladin is green/holy in this context, or we stick to NeonGreen as primary accent
                )
            }

            // Inputs
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                CyberpunkTextField(
                    value = uiState.weight,
                    onValueChange = viewModel::onWeightChanged,
                    label = "Weight (kg)",
                    keyboardType = KeyboardType.Number
                )

                CyberpunkTextField(
                    value = uiState.age,
                    onValueChange = viewModel::onAgeChanged,
                    label = "Age",
                    keyboardType = KeyboardType.Number
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // Initialize Button
            Button(
                onClick = viewModel::onInitialize,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent
                ),
                shape = CutCornerShape(topStart = 12.dp, bottomEnd = 12.dp),
                border = BorderStroke(1.dp, NeonGreen)
            ) {
                Text(
                    text = "INITIALIZE CHARACTER",
                    color = NeonGreen,
                    style = MaterialTheme.typography.labelLarge,
                    fontSize = 16.sp
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun ClassSelectionButton(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    color: Color
) {
    Box(
        modifier = Modifier
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) color else Color.Gray,
                shape = CutCornerShape(8.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 24.dp, vertical = 12.dp)
            .background(if (isSelected) color.copy(alpha = 0.1f) else Color.Transparent)
    ) {
        Text(
            text = text,
            color = if (isSelected) color else Color.Gray,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CyberpunkTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    keyboardType: KeyboardType
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, color = Color.Gray) },
        modifier = Modifier.fillMaxWidth(),
        colors = TextFieldDefaults.outlinedTextFieldColors(
            focusedBorderColor = NeonGreen,
            unfocusedBorderColor = Color.Gray,
            cursorColor = NeonGreen,
            containerColor = Color.Transparent,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
        ),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        shape = CutCornerShape(bottomEnd = 12.dp)
    )
}
