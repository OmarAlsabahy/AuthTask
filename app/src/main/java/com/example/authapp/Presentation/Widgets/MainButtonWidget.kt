package com.example.authapp.Presentation.Widgets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp

@Composable
fun MainButtonWidget(modifier: Modifier,cornerRadius: Dp,buttonColor: Color,title:@Composable ()-> Unit,icon:@Composable ()-> Unit,onButtonClicked:()-> Unit){
    ElevatedButton(modifier = modifier, shape = CircleShape, colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
        onClick = onButtonClicked){
        Row(modifier = Modifier.fillMaxSize(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween){
            title()
            icon()
        }
    }
}