package com.zmm.coffeemasters.pages

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.zmm.coffeemasters.models.ItemInCart
import com.zmm.coffeemasters.models.Product
import com.zmm.coffeemasters.services.DataManager

@Composable
fun OrderPage(dataManager: DataManager) {
    LazyColumn {
        if (dataManager.cart.count() == 0) {
            item {
                Text("Your order is empty.", Modifier.padding(16.dp))
            }
        }
        item {
            if (dataManager.cart.count() > 0) {
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .padding(horizontal = 16.dp, vertical = 24.dp)
                        .fillMaxWidth()
                ) {
                    Text(
                        "Total Amount: $${
                            dataManager.cartTotal().format(2)
                        }"
                    )
                    Icon(
                        imageVector = Icons.Filled.Delete,
                        contentDescription = "Delete",
                        modifier = Modifier.clickable {
                            dataManager.cartClear()
                        }
                    )
                }
            }
        }
        items(dataManager.cart) {
            CardItem(cartItem = it, onDelete = { product ->
                dataManager.cartRemove(product)
            })
        }
    }
}

@Composable
fun CardItem(
    cartItem: ItemInCart, onDelete: (Product) -> Unit,
) {
    Row(
        horizontalArrangement = Arrangement.SpaceEvenly,
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {
        Text("${cartItem.qty} ✖ ")
        Text(cartItem.product.name, modifier = Modifier.width(150.dp))
        Text(
            "$${(cartItem.qty * cartItem.product.price).format(2)}",
            modifier = Modifier.width(50.dp)
        )
        Icon(
            imageVector = Icons.Filled.Delete,
            contentDescription = "Delete",
            modifier = Modifier.clickable {
                onDelete(cartItem.product)
            }
        )
    }
}