package com.ethicalmonitor.app.navigation
import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.ethicalmonitor.app.ui.home.HomeScreen
@Composable
fun AppNavGraph(){
val navController = rememberNavController()
NavHost(navController,"home"){
composable("home"){ HomeScreen(navController) }
}}