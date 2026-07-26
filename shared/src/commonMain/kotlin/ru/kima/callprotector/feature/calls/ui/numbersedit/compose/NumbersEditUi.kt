package ru.kima.callprotector.feature.calls.ui.numbersedit.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.kima.callprotector.feature.calls.ui.numbersedit.components.NumbersEditComponent
import ru.kima.callprotector.feature.permissions.CallScreeningPermissionComponent

@Composable
fun NumbersEditUi(
    component: NumbersEditComponent,
    modifier: Modifier = Modifier
) = Column(
    modifier = modifier,
    verticalArrangement = Arrangement.spacedBy(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally
) {
    NumbersListUi(component.numbersListComponent)
    CallScreeningPermissionComponent()
}