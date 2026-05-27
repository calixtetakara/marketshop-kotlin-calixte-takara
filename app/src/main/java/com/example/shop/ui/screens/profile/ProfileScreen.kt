package com.example.shop.ui.screens.profile

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.shop.data.repository.ProfileRepository
import com.example.shop.data.repository.ShopRepository
import com.example.shop.ui.MainViewModel
import kotlinx.coroutines.launch

@Composable
fun ProfileScreen(
    mainViewModel: MainViewModel,
    profileRepository: ProfileRepository,
    repository: ShopRepository
) {
    val isDarkMode by mainViewModel.isDarkMode.collectAsState()
    val name by profileRepository.name.collectAsState(initial = "")
    val email by profileRepository.email.collectAsState(initial = "")
    val phone by profileRepository.phone.collectAsState(initial = "")
    
    val scope = rememberCoroutineScope()
    var showDeleteDialog by remember { mutableStateOf(false) }

    var editName by remember { mutableStateOf(name) }
    var editEmail by remember { mutableStateOf(email) }
    var editPhone by remember { mutableStateOf(phone) }

    LaunchedEffect(name, email, phone) {
        editName = name
        editEmail = email
        editPhone = phone
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Confirmer la suppression") },
            text = { Text("Voulez-vous vraiment supprimer toutes vos données (panier et commandes) ?") },
            confirmButton = {
                TextButton(onClick = {
                    scope.launch {
                        repository.clearAllData()
                        profileRepository.clearProfile()
                        showDeleteDialog = false
                    }
                }) { Text("Supprimer", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) { Text("Annuler") }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Mon Profil", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = editName,
            onValueChange = { editName = it },
            label = { Text("Nom") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = editEmail,
            onValueChange = { editEmail = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = editPhone,
            onValueChange = { editPhone = it },
            label = { Text("Téléphone") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(onClick = {
            scope.launch { profileRepository.saveProfile(editName, editEmail, editPhone) }
        }) {
            Text("Enregistrer le profil")
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Mode Sombre")
            Switch(
                checked = isDarkMode,
                onCheckedChange = { scope.launch { profileRepository.setDarkMode(it) } }
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { showDeleteDialog = true },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Vider mes données")
        }
    }
}
