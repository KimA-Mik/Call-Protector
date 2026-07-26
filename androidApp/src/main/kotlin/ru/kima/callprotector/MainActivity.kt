package ru.kima.callprotector

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.arkivanov.decompose.defaultComponentContext
import ru.kima.callprotector.feature.calls.ui.numbersedit.components.DefaultNumbersEditComponent
import ru.kima.callprotector.feature.calls.ui.numbersedit.compose.NumbersEditUi

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        val rootComponent = DefaultNumbersEditComponent(defaultComponentContext())
        setContent {
            MaterialTheme {
                Surface {
                    Scaffold { paddingValues ->
                        NumbersEditUi(
                            rootComponent,
                            modifier = Modifier
                                .padding(paddingValues)
                                .padding(horizontal = 8.dp)
                        )
                    }
                }
            }
        }
    }
}