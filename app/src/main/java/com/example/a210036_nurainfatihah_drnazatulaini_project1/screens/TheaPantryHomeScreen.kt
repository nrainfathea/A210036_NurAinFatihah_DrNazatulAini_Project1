package com.example.a210036_nurainfatihah_drnazatulaini_project1.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.a210036_nurainfatihah_drnazatulaini_project1.ViewModel.PantryViewModel

@Composable
fun TheaPantryHomeScreen(navController: NavHostController, viewModel: PantryViewModel) {
    val pantryLists = viewModel.pantryLists
    var isAddingNew by remember { mutableStateOf(false) }
    var newPantryName by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TheaPantryHeader()

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(bottom = 20.dp)
        ) {
            items(pantryLists) { item ->
                val expiringCount = viewModel.getExpiringSoonCount(item.title)

                MainListCard(
                    title = item.title,
                    expiry = if (expiringCount > 0) "$expiringCount EXPIRING" else null,
                    count = item.count,
                    icon = item.icon,
                    imageRes = item.imageRes,
                    onNavigate = {
                        navController.navigate("pantry_detail/${item.title}")
                    }
                )
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))
                if (isAddingNew) {
                    Card(
                        modifier = Modifier.padding(horizontal = 24.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            OutlinedTextField(
                                value = newPantryName,
                                onValueChange = { newPantryName = it },
                                label = { Text("New Pantry Name") },
                                modifier = Modifier.fillMaxWidth()
                            )
                            Button(
                                onClick = {
                                    if (newPantryName.isNotEmpty()) {
                                        viewModel.addPantryItem(newPantryName)
                                        newPantryName = ""
                                        isAddingNew = false
                                    }
                                },
                                modifier = Modifier.align(Alignment.End).padding(top = 8.dp)
                            ) {
                                Text("Confirm Add")
                            }
                        }
                    }
                } else {
                    TextButton(
                        onClick = { isAddingNew = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("+ New List", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun TheaPantryHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 60.dp, start = 24.dp, end = 24.dp, bottom = 10.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Thea", style = MaterialTheme.typography.displaySmall, fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Pantry", style = MaterialTheme.typography.displaySmall, fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            }
            Text(text = "Sustainable Kitchen Management", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.secondary)
        }
    }
}

@Composable
fun MainListCard(
    title: String,
    expiry: String?,
    count: Int,
    icon: String,
    imageRes: Int,
    onNavigate: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp)
            .clickable { onNavigate() }
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = Spring.StiffnessLow
                )
            ),
        shape = RoundedCornerShape(24.dp)
    ) {
        Box(modifier = Modifier.height(IntrinsicSize.Min)) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize().alpha(0.4f)
            )
            Column(modifier = Modifier.padding(24.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        if (expiry != null) {
                            Badge(containerColor = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 4.dp)) {
                                Text(text = expiry, color = Color.White, modifier = Modifier.padding(horizontal = 8.dp))
                            }
                        }
                    }
                    Text(text = icon, fontSize = 40.sp)
                }
                Text(text = "$count ITEMS", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Tap to manage items", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}