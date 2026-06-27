package com.example.pr232

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent


class CreateCardActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)


        setContent {


            CreateCardScreen(

                onBack = {
                    finish()
                }

            )


        }


    }


}