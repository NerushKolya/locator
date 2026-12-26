package io.github.nerushkolya.locator

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint
import io.github.nerushkolya.locator.core.designsystem.theme.AppTheme
import io.github.nerushkolya.locator.feature.map.MapRoute

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val useTexture = prepareMapRendering(
            internalDebug = BuildConfig.DEBUG && BuildConfig.FLAVOR == "internal",
            sdk = Build.VERSION.SDK_INT,
            hardware = Build.HARDWARE,
        )
        setContent {
            AppTheme {
                MapRoute(useTexture = useTexture)
            }
        }
    }
}
