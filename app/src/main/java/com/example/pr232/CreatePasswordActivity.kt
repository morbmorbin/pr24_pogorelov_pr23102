package com.example.pr232

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent


class CreatePasswordActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)


        setContent {

            CreatePasswordScreen(

                onBack = {
                    finish()
                }

            )

        }

    }


}