package com.example.pr232

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

class EmailCodeActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            EmailCodeScreen(

                onBack = {
                    finish()
                },

                onSuccess = {

                    val intent = android.content.Intent(
                        this,
                        CreatePasswordActivity::class.java
                    )

                    startActivity(intent)

                    finish()

                }

            )

        }

    }

}