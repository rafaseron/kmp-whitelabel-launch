package br.com.rafaseron.blankapp.navigation

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import br.com.rafaseron.blankapp.navigation.navHost.routeC
import br.com.rafaseron.blankapp.presentation.ui.TerceiraScreen
import br.com.rafaseron.blankapp.presentation.viewmodels.TerceiraViewModel

fun NavGraphBuilder.terceiraScreenNavigation(){

    composable(route = routeC){
        val viewModel: TerceiraViewModel = hiltViewModel()
        val uiState by viewModel.uiState.collectAsState()

        TerceiraScreen(uiState = uiState)
    }

}

fun NavHostController.navigateToRouteC(){
    navigate(routeC){
        popUpTo(route = routeC)
        launchSingleTop = true
    }
}