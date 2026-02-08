package com.example.learningandroidstudio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.em
import com.example.learningandroidstudio.ui.theme.LearningAndroidStudioTheme
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize



// Creates the Activity
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Sets the content or whats in the activity. This is a small app so only one activity
        setContent {
            LearningAndroidStudioTheme {
                // The nav controller is what controlls whats shown to the activity or screen
                val navController = rememberNavController()

                    
                    NavHost(
                        navController = navController,
                        startDestination = "main"
                    ) {
                        composable("main") { MainScreen(navController) }
                        composable("kirby") { KirbyScreen(navController) }
                    }

            }
        }
    }
}



// The main screen which has the two option
@Composable
fun MainScreen(navController: NavController) {
    val activity = LocalActivity.current

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        BigText()

        ButtonOutline("Yes", onClick = {
            navController.navigate("kirby")
        })

        ButtonOutline("No", onClick = {
            activity?.finish()
        })
    }
}


// The second screen which shows a picture
@Composable
fun KirbyScreen(navController: NavController) {
    Box(modifier = Modifier.fillMaxSize()) {

        KirbyImage()

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Kirby Do be Swimming", fontSize = 40.sp)

            ButtonOutline("Back", onClick = {
                navController.navigate("main")
            })
        }
    }
}




// The picture
@Composable
fun KirbyImage() {
    Image(
        painter = painterResource(id = R.drawable.kirbyswimming),
        contentDescription = null,
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.Crop
    )
}



// The Button
@Composable
fun ButtonOutline(text: String, onClick: () -> Unit) {
    Button(onClick = { onClick() }) {
        Text(text)
    }
}


// The Text on Screen
@Composable
fun BigText() {
    Text("Do you want to see Kirby???", fontSize = 5.em)
}
