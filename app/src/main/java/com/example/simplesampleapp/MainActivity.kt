package com.example.simplesampleapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.simplesampleapp.ui.navigation.NavigationStack
import com.example.simplesampleapp.ui.theme.SimpleSampleAppTheme
import dagger.hilt.android.AndroidEntryPoint

@ExperimentalMaterial3Api
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(0xFFFFFFF))
        setContent {
            SimpleSampleAppTheme {
                val navController = rememberNavController()
                ScaffoldNavigationContent(navController)
            }
        }
    }

    @Composable
    fun ScaffoldNavigationContent(navController: NavHostController) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopBarLayout(navController)
            }
        ) { innerPadding ->
            NavigationStack(Modifier.padding(innerPadding), navController)
        }
    }

    @Composable
    fun TopBarLayout(navController: NavHostController) {
        TopAppBar(
            title = { Text(text = "News Articles") },
            navigationIcon = {
                IconButton(onClick = {
                    /* the BOA icon was just supposed to be added for some branding here... */
                    navController.navigateUp()
                }) {
                    Icon(painter = painterResource(R.drawable.icons8_bank_of_america), contentDescription = "Icon", tint = Color.Unspecified)
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color(0xFF012169),
                titleContentColor = Color.White,
            ))
    }

    companion object {
        private val TAG = MainActivity::class.simpleName
    }
}

