package com.example.koel.screens

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MenuScreen(){
    Column(modifier = Modifier
        .fillMaxWidth()
        .padding(top = 48.dp)){
        Button(onClick ={goToHome()}){
            Text("Home")
        }
        Button(onClick ={}){
            Text("SCAFFOLD")
        }
    }


}

fun goToHome() {
    TODO("Not yet implemented")
}
