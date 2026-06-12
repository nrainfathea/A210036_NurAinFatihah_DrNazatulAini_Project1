package com.example.a210036_nurainfatihah_drnazatulaini_project1.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.a210036_nurainfatihah_drnazatulaini_project1.ViewModel.PantryViewModel

@Composable
fun ProfileScreen(viewModel: PantryViewModel, navController: NavHostController) {
    val scrollState = rememberScrollState()
    var profileEmoji by remember { mutableStateOf("👩‍💻") }

    val totalItemsCount by remember {
        derivedStateOf { viewModel.getAllFoodItems().size }
    }
    val toBuyItemsCount by remember {
        derivedStateOf { viewModel.shoppingItems.size }
    }

    // Ambil nama dari ViewModel, jika kosong (contoh: masa testing), letak "User"
    val displayName = if (viewModel.currentLoggedInUser.isNotEmpty()) viewModel.currentLoggedInUser else "User"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Profile",
                style = MaterialTheme.typography.displaySmall,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // EMOJI AVATAR
        Surface(
            modifier = Modifier.size(120.dp).clickable {
                profileEmoji = if (profileEmoji == "👩‍💻") "🍳" else "👩‍💻"
            },
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primaryContainer
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(text = profileEmoji, fontSize = 60.sp)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Hi, $displayName",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))

        // STAT CARDS
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            StatCard(
                modifier = Modifier.weight(1f),
                label = "Total Items",
                value = totalItemsCount.toString(),
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
            StatCard(
                modifier = Modifier.weight(1f),
                label = "To Buy",
                value = toBuyItemsCount.toString(),
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        }

        Spacer(modifier = Modifier.height(48.dp))

        HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))

        ProfileMenuItem(
            label = "Logout",
            icon = Icons.Default.ExitToApp,
            color = MaterialTheme.colorScheme.error,
            onClick = {
                viewModel.logout() // Reset session
                navController.navigate("login") {
                    popUpTo(0) { inclusive = true } // Clear stack terus ke login
                }
            }
        )

        HorizontalDivider(color = Color.LightGray.copy(alpha = 0.3f))
    }
}

@Composable
fun StatCard(modifier: Modifier, label: String, value: String, containerColor: Color) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Column(
            modifier = Modifier.padding(20.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = value, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
            Text(text = label, fontSize = 12.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun ProfileMenuItem(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = label, style = MaterialTheme.typography.bodyLarge, color = color)
        }
        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color.Gray)
    }
}