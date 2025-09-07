package com.dmserg.filessync

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import com.dmserg.filessync.drive.GoogleDriveAuthManager
import com.dmserg.filessync.ui.MainScreen
import com.dmserg.filessync.ui.theme.KISSFilesSyncTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Request token from signed-in Google account
        lifecycleScope.launch {
            val token = GoogleDriveAuthManager.getAccessToken(this@MainActivity)
            if (token != null) {
                // You can now use the token with Google Drive API
                println("Access token: $token")
            } else {
                println("Failed to get token")
            }
        }

        setContent {
            KISSFilesSyncTheme {
                MainScreen()
            }
        }
    }
}
