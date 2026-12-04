package com.example.lab3.ui.screens.product

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab3.model.Product

@Composable
fun ProductScreen(
    product: Product?,
    quantity: Int,
    totalPrice: Int,
    isFavorite: Boolean,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onToggleFavorite: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .padding(16.dp)
    ) {
        Button(onClick = onBack) {
            Text("Назад")
        }

        if (product == null) {
            Text(
                text = "Товар не найден",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 16.dp)
            )
            return
        }

        Text(
            text = product.name,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 16.dp)
        )
        Text(
            text = "Цена: ${product.price} ₽",
            fontSize = 20.sp
        )
        Text(
            text = product.description,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(onClick = onDecrease) {
                Text("−")
            }
            Text(
                text = "$quantity шт.",
                fontSize = 20.sp
            )
            Button(onClick = onIncrease) {
                Text("+")
            }
        }

        Text(
            text = "Итого: $totalPrice ₽",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Button(
            onClick = onToggleFavorite,
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text(if (isFavorite) "В избранном" else "В избранное")
        }
    }
}
