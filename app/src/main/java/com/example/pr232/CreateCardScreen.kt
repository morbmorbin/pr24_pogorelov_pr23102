package com.example.pr232


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.clickable
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.rememberDatePickerState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateCardScreen(
    onBack: () -> Unit
){


    var name by remember { mutableStateOf("") }

    var middleName by remember { mutableStateOf("") }

    var surname by remember { mutableStateOf("") }

    var birth by remember { mutableStateOf("") }


    var gender by remember { mutableStateOf("") }



    var expanded by remember {
        mutableStateOf(false)
    }
    var showDatePicker by remember {
        mutableStateOf(false)
    }



    val enabled =

        name.isNotBlank() &&
                middleName.isNotBlank() &&
                surname.isNotBlank() &&
                birth.isNotBlank() &&
                gender.isNotBlank()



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

        )



        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    top = 55.dp,
                    start = 24.dp,
                    end = 24.dp
                )

        ){



            Text(

                text = "Создание карты\nпациента",

                fontSize = 28.sp,

                fontWeight = FontWeight.Bold,

                color = Color.Black

            )



            Spacer(
                modifier = Modifier.height(15.dp)
            )



            Text(

                text =
                    "Без карты пациента вы не сможете заказать анализы.",

                color = Color.Gray,

                fontSize = 15.sp

            )


            Spacer(
                modifier = Modifier.height(12.dp)
            )


            Text(

                text =
                    "В картах пациентов будут храниться результаты анализов вас и ваших близких.",

                color = Color.Gray,

                fontSize = 15.sp

            )



            Spacer(
                modifier = Modifier.height(25.dp)
            )



            InputField(
                name,
                "Имя"
            ){

                name = it

            }



            InputField(
                middleName,
                "Отчество"
            ){

                middleName = it

            }



            InputField(
                surname,
                "Фамилия"
            ){

                surname = it

            }



            Box(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp)

            ){


                OutlinedTextField(

                    value = birth,

                    onValueChange = {},

                    readOnly = true,


                    placeholder = {

                        Text(
                            "Дата рождения",
                            color = Color.Gray
                        )

                    },


                    modifier = Modifier
                        .fillMaxWidth(),


                    colors = OutlinedTextFieldDefaults.colors(

                        focusedContainerColor = Color(0xFFF3F3F3),

                        unfocusedContainerColor = Color(0xFFF3F3F3),

                        focusedBorderColor = Color.Transparent,

                        unfocusedBorderColor = Color.Transparent

                    ),


                    shape = RoundedCornerShape(14.dp)

                )


                Box(

                    modifier = Modifier
                        .matchParentSize()
                        .clickable {

                            showDatePicker = true

                        }

                )




            }




            Box(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp)

            ){


                OutlinedTextField(

                    value = gender,

                    onValueChange = {},

                    readOnly = true,


                    placeholder = {

                        Text(
                            "Пол",
                            color = Color.Gray
                        )

                    },


                    modifier = Modifier
                        .fillMaxWidth(),


                    colors = OutlinedTextFieldDefaults.colors(

                        focusedContainerColor = Color(0xFFF3F3F3),

                        unfocusedContainerColor = Color(0xFFF3F3F3),

                        focusedBorderColor = Color.Transparent,

                        unfocusedBorderColor = Color.Transparent

                    ),


                    shape = RoundedCornerShape(14.dp)

                )


                Box(

                    modifier = Modifier
                        .matchParentSize()
                        .clickable {

                            expanded = true

                        }

                )



                DropdownMenu(

                    expanded = expanded,

                    onDismissRequest = {

                        expanded = false

                    }

                ){


                    DropdownMenuItem(

                        text = {
                            Text("Мужской")
                        },

                        onClick = {

                            gender = "Мужской"

                            expanded = false

                        }

                    )


                    DropdownMenuItem(

                        text = {
                            Text("Женский")
                        },

                        onClick = {

                            gender = "Женский"

                            expanded = false

                        }

                    )


                }


            }




            Spacer(
                modifier = Modifier.height(20.dp)
            )



            Button(

                onClick = {


                },

                enabled = enabled,


                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),


                shape = RoundedCornerShape(14.dp),


                colors = ButtonDefaults.buttonColors(

                    containerColor = Color(0xFF1A73E8),

                    disabledContainerColor = Color(0xFFAFCBFF)

                )


            ){


                Text(

                    text = "Создать",

                    color = Color.White,

                    fontSize = 17.sp

                )




            }



        }



        if(showDatePicker){


            val datePickerState = rememberDatePickerState()


            DatePickerDialog(

                onDismissRequest = {

                    showDatePicker = false

                },


                confirmButton = {


                    TextButton(

                        onClick = {


                            val millis =
                                datePickerState.selectedDateMillis


                            if(millis != null){


                                birth =
                                    SimpleDateFormat(
                                        "dd.MM.yyyy",
                                        Locale.getDefault()
                                    )
                                        .format(
                                            Date(millis)
                                        )


                            }


                            showDatePicker = false


                        }

                    ){

                        Text("Выбрать")

                    }


                },


                dismissButton = {


                    TextButton(

                        onClick = {

                            showDatePicker = false

                        }

                    ){

                        Text("Отмена")

                    }


                }


            ){


                DatePicker(

                    state = datePickerState

                )


            }


        }



    }



}





@Composable
fun InputField(

    value:String,

    hint:String,

    onChange:(String)->Unit

){


    OutlinedTextField(

        value = value,

        onValueChange = onChange,


        placeholder = {

            Text(hint)

        },


        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),


        singleLine = true,


        colors = OutlinedTextFieldDefaults.colors(

            focusedContainerColor = Color(0xFFF3F3F3),

            unfocusedContainerColor = Color(0xFFF3F3F3),

            focusedBorderColor = Color.Transparent,

            unfocusedBorderColor = Color.Transparent

        ),


        shape = RoundedCornerShape(14.dp)

    )


}