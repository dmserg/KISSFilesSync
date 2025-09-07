package com.dmserg.filessync.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dmserg.filessync.drive.DriveFile

@Composable
fun FolderPickerScreen(
    folders: List<DriveFile>,
    onFolderSelected: (DriveFile) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Select Google Drive Folder", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn {
            items(folders.size) { index ->
                val folder = folders[index]
                Text(
                    text = folder.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onFolderSelected(folder) }
                        .padding(8.dp)
                )
                HorizontalDivider()
            }
        }
    }
}
