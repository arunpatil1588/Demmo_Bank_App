package com.example.bankapp.ui.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.bankapp.R
import com.example.bankapp.ui.cards.CardsScreen
import com.example.bankapp.ui.home.HomeScreen
import com.example.bankapp.ui.home.HomeViewModel
import com.example.bankapp.ui.payments.PaymentsScreen
import com.example.bankapp.ui.profile.ProfileScreen

sealed class BottomNavItem(
    val route: String,
    val titleRes: Int,
    val icon: ImageVector
) {
    object Home : BottomNavItem("home", R.string.tab_home, Icons.Default.Home)
    object Payments : BottomNavItem("payments", R.string.tab_payments, Icons.Default.Payments)
    object Cards : BottomNavItem("cards", R.string.tab_cards, Icons.Default.CreditCard)
    object Profile : BottomNavItem("profile", R.string.tab_profile, Icons.Default.Person)
}

@Composable
fun MainScreen(
    homeViewModel: HomeViewModel,
    mainViewModel: MainViewModel,
    onLogout: () -> Unit
) {
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Payments,
        BottomNavItem.Cards,
        BottomNavItem.Profile
    )

    val homeState by homeViewModel.uiState.collectAsState()
    val isDarkTheme by mainViewModel.isDarkTheme.collectAsState()

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp
            ) {
                items.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedTabIndex == index,
                        onClick = { selectedTabIndex = index },
                        label = {
                            Text(
                                text = stringResource(id = item.titleRes),
                                fontWeight = if (selectedTabIndex == index) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = stringResource(id = item.titleRes)
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                            unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                            indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (selectedTabIndex) {
                0 -> HomeScreen(viewModel = homeViewModel)
                1 -> PaymentsScreen()
                2 -> CardsScreen()
                3 -> ProfileScreen(
                    user = homeState.user,
                    isDarkTheme = isDarkTheme,
                    onToggleDarkTheme = { mainViewModel.toggleDarkTheme(it) },
                    onLogoutClicked = {
                        mainViewModel.logout()
                        onLogout()
                    }
                )
            }
        }
    }
}
