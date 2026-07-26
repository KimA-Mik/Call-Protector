package ru.kima.callprotector.feature.calls.ui.numbersedit.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import callprotector.shared.generated.resources.Res
import callprotector.shared.generated.resources.add_24px
import callprotector.shared.generated.resources.delete_24px
import callprotector.shared.generated.resources.number_header
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import ru.kima.callprotector.data.model.PhoneNumber
import ru.kima.callprotector.feature.calls.ui.numbersedit.components.NumbersListComponent
import ru.kima.callprotector.feature.calls.ui.numbersedit.components.NumbersListComponent.Model

@Composable
fun NumbersListUi(
    component: NumbersListComponent,
    modifier: Modifier = Modifier
) {
    val model by component.model.subscribeAsState()
    NumbersListContent(
        model = model,
        onNumberChange = { component.updateNumber(it) },
        onDeleteNumber = { component.deleteNumber(it) },
        onAddNumber = { component.addNumber() },
        modifier = modifier
    )
}

@Composable
private fun NumbersListContent(
    model: Model,
    onNumberChange: (String) -> Unit,
    onDeleteNumber: (PhoneNumber) -> Unit,
    onAddNumber: () -> Unit,
    modifier: Modifier = Modifier
) = Column(
    modifier = modifier,
    verticalArrangement = Arrangement.spacedBy(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = model.inputField,
            onValueChange = onNumberChange,
            modifier = Modifier.weight(1f),
            label = {
                Text(stringResource(Res.string.number_header))
            },
            isError = model.inputError,
            maxLines = 1,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
        )

        IconButton(onClick = onAddNumber) {
            Icon(
                imageVector = vectorResource(Res.drawable.add_24px),
                contentDescription = null
            )
        }
    }

    Card {
        LazyColumn(
            contentPadding = PaddingValues(8.dp)
        ) {
            items(model.numbers, key = { it.id }) {
                NumberElement(
                    it,
                    modifier = Modifier.fillMaxWidth(),
                    deleteNumberClicked = { onDeleteNumber(it) }
                )
            }
        }
    }
}

@Composable
private fun NumberElement(
    number: PhoneNumber,
    modifier: Modifier = Modifier,
    deleteNumberClicked: () -> Unit
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            number.number,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.headlineSmallEmphasized,
            maxLines = 1
        )

        IconButton(onClick = deleteNumberClicked) {
            Icon(
                vectorResource(Res.drawable.delete_24px),
                contentDescription = null
            )
        }
    }
}

@Composable
@Preview(locale = "ru")
private fun NumbersListPreview() = MaterialTheme {
    Surface {
        NumbersListContent(
            model = Model.default(
                numbers = listOf(
                    PhoneNumber(1, "+1111111111"),
                    PhoneNumber(2, "+222222222")
                ),
                inputField = "+12345"
            ),
            onNumberChange = {},
            onDeleteNumber = {},
            onAddNumber = {},
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        )
    }
}