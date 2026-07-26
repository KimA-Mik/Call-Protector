package ru.kima.callprotector.feature.permissions

import android.app.Activity
import android.app.role.RoleManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import ru.kima.callprotector.shared.R


@Composable
actual fun CallScreeningPermissionComponent(modifier: Modifier) {
    val context = LocalContext.current
    var shouldShowButton by remember {
        val value = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            val roleManager = context.getSystemService(RoleManager::class.java)
            roleManager.isRoleAvailable(RoleManager.ROLE_CALL_SCREENING) &&
                    !roleManager.isRoleHeld(RoleManager.ROLE_CALL_SCREENING)
        } else {
            false
        }
        mutableStateOf(value)
    }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            shouldShowButton = false
        } else {
            // User denied the request
        }
    }

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        AnimatedVisibility(
            visible = shouldShowButton,
            modifier = modifier
        ) {
            Button(
                onClick = {
                    val roleManager = context.getSystemService(RoleManager::class.java)

                    if (roleManager.isRoleAvailable(RoleManager.ROLE_CALL_SCREENING) &&
                        !roleManager.isRoleHeld(RoleManager.ROLE_CALL_SCREENING)
                    ) {
                        val intent = roleManager.createRequestRoleIntent(
                            RoleManager.ROLE_CALL_SCREENING
                        )
                        launcher.launch(intent)
                    }
                }
            ) {
                Text(stringResource(R.string.button_request_call_screening_role))
            }
        }
    }
}