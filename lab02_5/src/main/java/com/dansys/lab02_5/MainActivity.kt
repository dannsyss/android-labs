package com.dansys.lab02_5

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Создаем экземпляр фрагмента и добавляем его в контейнер
        supportFragmentManager
            .beginTransaction()
            .replace(R.id.container, ParentFragment())
            .commit()
    }
}
