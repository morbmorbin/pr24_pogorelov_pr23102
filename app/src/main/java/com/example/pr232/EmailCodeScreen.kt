package com.example.pr232

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay


@Composable
fun EmailCodeScreen(
    onBack: () -> Unit,
    onSuccess: () -> Unit
) {

    var code by remember {
        mutableStateOf("")
    }

    var error by remember {
        mutableStateOf(false)
    }


    var seconds by remember {
        mutableIntStateOf(59)
    }


    LaunchedEffect(Unit) {

        while (seconds > 0) {

            delay(1000)

            seconds--

        }

    }



    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {



        Box(
            modifier = Modifier
                .padding(start = 20.dp, top = 45.dp)
                .size(32.dp)
                .background(
                    Color(0xFFF1F1F1),
                    RoundedCornerShape(8.dp)
                )
                .clickable {

                    onBack()

                },
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "<",
                color = Color.DarkGray,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

        }



        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 170.dp),

            horizontalAlignment = Alignment.CenterHorizontally

        ) {


            Text(
                text = "Введите код из E-mail",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )


            Spacer(
                modifier = Modifier.height(35.dp)
            )



            BasicTextField(

                value = code,

                onValueChange = {

                    if(it.length <= 4 && it.all { char -> char.isDigit() }){


                        code = it


                        if(it.length == 4){

                            if(it == "1234"){

                                error = false


                                onSuccess()


                            } else {


                                error = true


                                code = ""


                            }

                        }


                    }

                },


                keyboardOptions = KeyboardOptions(

                    keyboardType = KeyboardType.Number,

                    imeAction = ImeAction.Done

                ),


                decorationBox = {

                    Row(

                        horizontalArrangement = Arrangement.spacedBy(12.dp)

                    ){


                        repeat(4){ index ->


                            Box(

                                modifier = Modifier
                                    .size(55.dp)
                                    .background(
                                        Color(0xFFF3F3F3),
                                        RoundedCornerShape(12.dp)
                                    ),

                                contentAlignment = Alignment.Center

                            ){


                                Text(

                                    text =
                                        if(index < code.length)
                                            code[index].toString()
                                        else
                                            "",


                                    fontSize = 24.sp,

                                    color = Color.Black,

                                    textAlign = TextAlign.Center

                                )

                            }


                        }


                    }

                }

            )



            Spacer(
                modifier = Modifier.height(25.dp)
            )

            if(error){

                Spacer(
                    modifier = Modifier.height(15.dp)
                )


                Text(

                    text = "Неверный код",

                    color = Color.Red,

                    fontSize = 14.sp

                )

            }



            Text(

                text =
                    "Отправить код повторно можно будет\nчерез $seconds секунд",

                color = Color.Gray,

                fontSize = 15.sp,

                textAlign = TextAlign.Center

            )



        }


    }


}