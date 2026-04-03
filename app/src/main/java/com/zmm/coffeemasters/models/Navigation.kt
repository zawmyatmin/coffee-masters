package com.zmm.coffeemasters.models

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zmm.coffeemasters.ui.theme.OnPrimary
import com.zmm.coffeemasters.ui.theme.Yellow

data class NavigationPage(var name: String, var icon: ImageVector, var route: String)

object Routes {
    val MenuPage = NavigationPage("Menu", Icons.Outlined.Home, "menu")
    val OfferPage = NavigationPage("Offers", Icons.Outlined.Star, "offers")
    val OrderPage = NavigationPage("Order", Icons.Outlined.ShoppingCart, "order")
    val InfoPage = NavigationPage("Info", Icons.Outlined.Info, "info")

    val pages = listOf(MenuPage, OfferPage, OrderPage, InfoPage)
}

@Composable
fun NavBarItem(page: NavigationPage, selected: Boolean, modifier: Modifier) {
    Column(
        modifier = modifier
            .padding(16.dp)
    ) {
        Icon(
            imageVector = page.icon,
            contentDescription = page.name,
            modifier = Modifier
                .size(24.dp), tint =
                if (selected) Yellow else OnPrimary
        )
        Text(page.name, fontSize = 12.sp, color = if (selected) Yellow else OnPrimary)
    }
}


@Composable
fun NavBar(selectedRoute: String, onClick: (String) -> Unit) {
    Row(
        horizontalArrangement = Arrangement.SpaceAround,
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primary)
    ) {
        for (page in Routes.pages) {
            val selected = selectedRoute == page.route
            NavBarItem(
                page, selected, modifier = Modifier.clickable(
                    onClick = { onClick(page.route) }
                )
            )
        }
    }
}

