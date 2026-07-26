package ru.kima.callprotector

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.arkivanov.decompose.defaultComponentContext
import ru.kima.callprotector.feature.calls.ui.numbersedit.components.DefaultNumbersEditComponent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        val rootComponent = DefaultNumbersEditComponent(defaultComponentContext())
        setContent {
            RootScreen(rootComponent)
        }
    }
}