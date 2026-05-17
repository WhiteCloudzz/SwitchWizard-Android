package com.whitecloud.SwitchWizard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.whitecloud.SwitchWizard.core.ui.theme.SwitchWizardTheme
import com.whitecloud.SwitchWizard.presentation.navigation.AppNavGraph
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SwitchWizardTheme {
                AppNavGraph()
            }
        }
    }
}
