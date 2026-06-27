package com.example.pr232


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp



@Composable
fun CreatePasswordScreen(
    onBack: () -> Unit,
    onSuccess: () -> Unit
){


    var password by remember {

        mutableStateOf("")

    }


    fun addNumber(number:String){

        if(password.length < 4){

            password += number


            if(password.length == 4){

                onSuccess()

            }

        }

    }


    fun deleteNumber(){

        if(password.isNotEmpty()){

            password =
                password.dropLast(1)

        }

    }


    Box(

        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)

    ){



        Text(

            text = "Пропустить",

            color = Color(0xFF1A73E8),

            fontSize = 16.sp,

            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(
                    top = 45.dp,
                    end = 25.dp
                )
                .clickable {


                }

        )



        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 110.dp),

            horizontalAlignment = Alignment.CenterHorizontally

        ){



            Text(

                text = "Создайте пароль",

                fontSize = 26.sp,

                fontWeight = FontWeight.Bold,

                color = Color.Black

            )



            Spacer(
                modifier = Modifier.height(12.dp)
            )


            Text(

                text = "Для защиты ваших персональных данных",

                fontSize = 15.sp,

                color = Color.Gray

            )



            Spacer(
                modifier = Modifier.height(45.dp)
            )



            Row(

                horizontalArrangement = Arrangement.spacedBy(18.dp)

            ){


                repeat(4){ index ->


                    Box(

                        modifier = Modifier
                            .size(16.dp)
                            .background(

                                if(index < password.length)
                                    Color(0xFF1A73E8)
                                else
                                    Color.White,

                                CircleShape

                            )

                    )


                }


            }



        }



        Column(

            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 70.dp),

            horizontalAlignment = Alignment.CenterHorizontally

        ){



            Row {

                NumberButton("1"){addNumber("1")}
                NumberButton("2"){addNumber("2")}
                NumberButton("3"){addNumber("3")}

            }


            Row {

                NumberButton("4"){addNumber("4")}
                NumberButton("5"){addNumber("5")}
                NumberButton("6"){addNumber("6")}

            }


            Row {

                NumberButton("7"){addNumber("7")}
                NumberButton("8"){addNumber("8")}
                NumberButton("9"){addNumber("9")}

            }



            Row(

                verticalAlignment = Alignment.CenterVertically

            ){

                Spacer(
                    modifier = Modifier.size(80.dp)
                )


                NumberButton("0"){

                    addNumber("0")

                }



                Text(

                    text = "⌫",

                    fontSize = 30.sp,

                    color = Color.DarkGray,

                    modifier = Modifier
                        .size(80.dp)
                        .clickable {

                            deleteNumber()

                        },

                    textAlign = androidx.compose.ui.text.style.TextAlign.Center

                )


            }



        }


    }


}




@Composable
fun NumberButton(

    number:String,

    onClick:()->Unit

){


    Box(

        modifier = Modifier

            .padding(8.dp)

            .size(80.dp)

            .background(

                Color(0xFFF1F1F1),

                CircleShape

            )

            .clickable {

                onClick()

            },


        contentAlignment = Alignment.Center

    ){


        Text(

            text = number,

            fontSize = 26.sp,

            color = Color.Black

        )


    }


}