package com.example.shop.ui.screens.history

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.shop.data.models.Order
import com.example.shop.data.models.OrderItem
import com.example.shop.data.repository.ShopRepository
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun HistoryScreen(repository: ShopRepository) {
    val viewModel: HistoryViewModel = remember { HistoryViewModel(repository) }
    val orders by viewModel.orders.collectAsState()
    var selectedOrder by remember { mutableStateOf<Order?>(null) }
    var orderItems by remember { mutableStateOf<List<OrderItem>>(emptyList()) }
    val scope = rememberCoroutineScope()

    if (selectedOrder != null) {
        AlertDialog(
            onDismissRequest = { selectedOrder = null },
            title = { Text("Détails Commande #${selectedOrder!!.orderId}") },
            text = {
                LazyColumn {
                    items(orderItems) { item ->
                        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("${item.quantity}x ${item.title}", modifier = Modifier.weight(1f), maxLines = 1)
                            Text("${String.format("%.2f", item.price * item.quantity)} €")
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { selectedOrder = null }) { Text("Fermer") }
            }
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "Historique des commandes",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
        )

        if (orders.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Aucune commande passée")
            }
        } else {
            LazyColumn {
                items(orders) { order ->
                    OrderCard(
                        order = order,
                        onClick = {
                            selectedOrder = order
                        }
                    )
                }
            }
        }
    }
    
    LaunchedEffect(selectedOrder) {
        selectedOrder?.let {
            orderItems = viewModel.getItemsForOrder(it.orderId)
        }
    }
}

@Composable
fun OrderCard(order: Order, onClick: () -> Unit) {
    val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Commande #${order.orderId}", fontWeight = FontWeight.Bold)
                Text(dateFormat.format(Date(order.date)), style = MaterialTheme.typography.bodySmall)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("${order.itemsCount} articles", style = MaterialTheme.typography.bodyMedium)
            Text(
                "Total: ${String.format("%.2f", order.totalAmount)} €",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
