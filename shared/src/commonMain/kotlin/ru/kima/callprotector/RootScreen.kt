package ru.kima.callprotector

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.kima.callprotector.feature.calls.ui.numbersedit.components.NumbersEditComponent
import ru.kima.callprotector.feature.calls.ui.numbersedit.compose.NumbersEditUi

@Composable
fun RootScreen(rootComponent: NumbersEditComponent) {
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