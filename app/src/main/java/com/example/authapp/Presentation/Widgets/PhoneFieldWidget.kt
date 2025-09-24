package com.example.authapp.Presentation.Widgets

import android.graphics.Paint
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.authapp.Models.CountryModel

@Composable
fun PhoneFieldWidget(modifier: Modifier,cornerRadius: Dp,isExpanded: MutableState<Boolean>,countries: MutableState<List<CountryModel>>,
                     phoneNumber: MutableState<String>){
    val selectedCountry = remember { mutableStateOf(countries.value[0]) }
    Card(modifier = modifier, colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(cornerRadius),
        border = BorderStroke(1.dp, color = Color.LightGray)
    ){
        Row(modifier = Modifier.padding(horizontal = 16.dp).fillMaxSize(), verticalAlignment = Alignment.CenterVertically){
            Box(modifier = Modifier.fillMaxWidth(0.2f).fillMaxHeight(), contentAlignment = Alignment.Center){
                IconButton(modifier= Modifier.fillMaxSize(),onClick = {
                    isExpanded.value = !isExpanded.value
                }) {
                    Row(verticalAlignment = Alignment.CenterVertically){
                        Image(modifier = Modifier.size(27.dp),painter = painterResource(selectedCountry.value.icon), contentDescription = "countryIcon")
                        Icon(modifier = Modifier.size(24.dp),imageVector = Icons.Filled.ArrowDropDown, contentDescription = "drop down arrow")
                    }
                }

                DropdownMenu(containerColor = Color.White,expanded = isExpanded.value, onDismissRequest = {isExpanded.value=false}) {
                    countries.value.forEach { country->
                        DropdownMenuItem(text = {
                                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween){
                                    Image(modifier = Modifier.size(24.dp),painter = painterResource(country.icon), contentDescription = "countryIcon")
                                    Text(modifier = Modifier,text = country.countryCode, color = Color.Gray)
                            }
                        },{
                            selectedCountry.value = country
                            isExpanded.value = false
                        })
                    }
                }
            }
            Spacer(modifier = Modifier.fillMaxWidth(0.01f))
            Text(text = selectedCountry.value.countryCode, fontSize = 12.sp)
            TextField(modifier = Modifier.weight(1f),value = phoneNumber.value, onValueChange = { value->
                phoneNumber.value = value
            }, textStyle = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black), placeholder = {
                Text("7xxxx", fontSize = 12.sp, color = Color.LightGray)
            }, colors = TextFieldDefaults.colors(focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White, focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent),
                keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Phone))
        }
    }
}