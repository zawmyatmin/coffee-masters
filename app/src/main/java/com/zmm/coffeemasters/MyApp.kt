package com.zmm.coffeemasters

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.zmm.coffeemasters.models.NavBar
import com.zmm.coffeemasters.models.Routes
import com.zmm.coffeemasters.pages.InfoPage
import com.zmm.coffeemasters.pages.MenuPage
import com.zmm.coffeemasters.pages.OfferPage
import com.zmm.coffeemasters.pages.OrderPage
import com.zmm.coffeemasters.services.DataManager
import com.zmm.coffeemasters.ui.theme.CoffeeMastersTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyApp(dataManager: DataManager) {
    val selectedRoute = remember {
        mutableStateOf(Routes.MenuPage.route)
    }
    CoffeeMastersTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { AppTitleBar() }
                )
            },
            bottomBar = {
                BottomAppBar {
                    NavBar(selectedRoute.value, onClick = {
                        selectedRoute.value = it
                    })
                }
            }
        ) { paddingValues ->
            Box(Modifier.padding(paddingValues)) {
                when (selectedRoute.value) {
                    Routes.MenuPage.route -> MenuPage(dataManager = dataManager)
                    Routes.OfferPage.route -> OfferPage()
                    Routes.OrderPage.route -> OrderPage(dataManager = dataManager)
                    Routes.InfoPage.route -> InfoPage()
                }

            }
        }
    }
}

@Composable
fun AppTitleBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primary)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = "Coffee Masters Logo"
        )
    }
}