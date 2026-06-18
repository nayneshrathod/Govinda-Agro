package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        AppNavigation()
      }
    }
  }
}

@Composable
fun AppNavigation() {
  val navController = rememberNavController()

  NavHost(
    navController = navController,
    startDestination = "splash"
  ) {
    // 1. Splash Screen
    composable("splash") {
      SplashScreen {
        navController.navigate("home") {
          popUpTo("splash") { inclusive = true }
        }
      }
    }

    // 2. Home Screen
    composable("home") {
      HomeScreen(
        onNavigateToCatalog = { category ->
          if (category != null) {
            navController.navigate("catalog?category=$category")
          } else {
            navController.navigate("catalog")
          }
        },
        onNavigateToMedia = {
          navController.navigate("media")
        },
        onNavigateToContact = {
          navController.navigate("contact")
        },
        onNavigateToProductDetail = { productId ->
          navController.navigate("detail/$productId")
        }
      )
    }

    // 3. Product Catalog Screen
    composable(
      route = "catalog?category={category}",
      arguments = listOf(
        navArgument("category") {
          type = NavType.StringType
          nullable = true
          defaultValue = null
        }
      )
    ) { backStackEntry ->
      val category = backStackEntry.arguments?.getString("category")
      CatalogScreen(
        initialCategory = category,
        onNavigateBack = { navController.popBackStack() },
        onNavigateToProductDetail = { productId ->
          navController.navigate("detail/$productId")
        }
      )
    }

    // 4. Media Section (Reels/Shorts format)
    composable("media") {
      MediaScreen(
        onNavigateBack = { navController.popBackStack() },
        onViewProductDetails = { productId ->
          navController.navigate("detail/$productId")
        }
      )
    }

    // 5. Product Details Screen
    composable(
      route = "detail/{productId}",
      arguments = listOf(
        navArgument("productId") { type = NavType.StringType }
      )
    ) { backStackEntry ->
      val productId = backStackEntry.arguments?.getString("productId") ?: ""
      DetailScreen(
        productId = productId,
        onNavigateBack = { navController.popBackStack() }
      )
    }

    // 6. Contact & About Us Screen
    composable("contact") {
      ContactScreen(
        onNavigateBack = { navController.popBackStack() }
      )
    }
  }
}
