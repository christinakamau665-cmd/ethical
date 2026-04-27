package com.ethicalmonitor.app
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.ethicalmonitor.app.navigation.AppNavGraph
class MainActivity: ComponentActivity(){
override fun onCreate(savedInstanceState: Bundle?){
super.onCreate(savedInstanceState)
setContent { AppNavGraph() }
}}