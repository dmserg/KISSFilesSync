package com.dmserg.filessync.ui

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.dmserg.filessync.data.FolderPreferenceManager

@Composable
fun MainScreen() {
    val context = LocalContext.current
    var folderUri by remember {
        mutableStateOf(FolderPreferenceManager.getFolderUri(context))
    }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocumentTree()
    ) { uri ->
        uri?.let {
            // Persist permission
            val flags = Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
            context.contentResolver.takePersistableUriPermission(it, flags)
            FolderPreferenceManager.saveFolderUri(context, it)
            folderUri = it
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "📁 Folder: ${folderUri?.path ?: "No folder selected"}")
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            launcher.launch(null)
        }) {
            Text("Pick Folder")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            // TODO: trigger sync logic here
        }) {
            Text("Sync with OneDrive")
        }
    }
}
