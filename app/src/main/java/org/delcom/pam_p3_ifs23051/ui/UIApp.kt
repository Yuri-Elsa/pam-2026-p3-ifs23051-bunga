package org.delcom.pam_p3_ifs23051.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.delcom.pam_p3_ifs23051.helper.ConstHelper
import org.delcom.pam_p3_ifs23051.ui.screens.FlowersDetailScreen
import org.delcom.pam_p3_ifs23051.ui.screens.FlowersScreen
import org.delcom.pam_p3_ifs23051.ui.screens.HomeScreen
import org.delcom.pam_p3_ifs23051.ui.screens.ProfileScreen

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun UIApp(
    navController: NavHostController = rememberNavController(),
) {
    Scaffold { _ ->
        NavHost(
            navController = navController,
            startDestination = ConstHelper.RouteNames.Home.path,
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFFF8FA))
        ) {
            // Home
            composable(route = ConstHelper.RouteNames.Home.path) {
                HomeScreen(navController = navController)
            }

            // Profile
            composable(route = ConstHelper.RouteNames.Profile.path) {
                ProfileScreen(navController = navController)
            }

            // Flowers list
            composable(route = ConstHelper.RouteNames.Flowers.path) {
                FlowersScreen(navController = navController)
            }

            // Flower detail
            composable(
                route = ConstHelper.RouteNames.FlowersDetail.path,
                arguments = listOf(navArgument("name") { type = NavType.StringType })
            ) { backStackEntry ->
                val flowerName = backStackEntry.arguments?.getString("name") ?: ""
                FlowersDetailScreen(navController = navController, flowerName = flowerName)
            }
        }
    }
}