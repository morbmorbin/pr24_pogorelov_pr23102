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
                },

                onSuccess = {

                    val intent = android.content.Intent(
                        this,
                        CreateCardActivity::class.java
                    )

                    startActivity(intent)

                    finish()

                }

            )

        }

    }


}