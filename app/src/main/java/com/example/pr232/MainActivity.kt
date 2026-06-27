package com.example.pr232

import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import android.content.Intent

class MainActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var skipText: TextView

    private lateinit var items: List<OnBoardItem>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        viewPager = findViewById(R.id.viewPager)
        skipText = findViewById(R.id.tvSkip)

        items = listOf(

            OnBoardItem(
                R.drawable.chemistry,
                "Анализы",
                "Экспресс сбор и получение проб"
            ),

            OnBoardItem(
                R.drawable.note,
                "Уведомления",
                "Вы быстро узнаете о результатах"
            ),

            OnBoardItem(
                R.drawable.third,
                "Мониторинг",
                "Наши врачи всегда наблюдают за вашим здоровьем"
            ),



        )

        viewPager.adapter = OnBoardAdapter(items)

        viewPager.registerOnPageChangeCallback(
            object : ViewPager2.OnPageChangeCallback() {

                override fun onPageSelected(position: Int) {
                    super.onPageSelected(position)

                    if (position == 2) {
                        skipText.text = "Завершить"
                    } else {
                        skipText.text = "Пропустить"
                    }
                }
            }
        )

        skipText.setOnClickListener {

            val intent =
                Intent(this, LoginActivity::class.java)

            startActivity(intent)

            finish()
        }
    }
}