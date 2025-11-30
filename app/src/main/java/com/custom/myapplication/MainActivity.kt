package com.custom.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.custom.myapplication.analytic.contract.AnalyticsService
import com.custom.myapplication.api.ApiClient
import com.custom.myapplication.logger.Logger
import com.custom.myapplication.ui.theme.MyApplicationTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var logger: Logger

    @Inject
    lateinit var analyticsService: AnalyticsService

    @Inject
    lateinit var apiClient: ApiClient




    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        analyticsService.trackEvent("MainActivity onCreate")
        logger.log("MainActivity onCreate ")
        apiClient.call("call/api")
    }

    override fun onResume() {
        super.onResume()
        logger.log("MainActivity onResume")
    }

    override fun onPause() {
        super.onPause()
        logger.log("MainActivity onPause")
    }

    override fun onStop() {
        super.onStop()
        logger.log("MainActivity onStop")

    }

    override fun onDestroy() {
        super.onDestroy()
        logger.log("MainActivity onDestroy")
    }

}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
    }
}