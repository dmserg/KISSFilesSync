package com.dmserg.filessync.drive

import android.accounts.Account
import android.content.Context
import android.util.Log
import com.google.android.gms.auth.GoogleAuthUtil
import com.google.android.gms.auth.UserRecoverableAuthException
import com.google.android.gms.auth.api.signin.GoogleSignIn
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object GoogleDriveAuthManager {
    private const val TAG = "DriveAuth"
    private const val SCOPE = "oauth2:https://www.googleapis.com/auth/drive"

    suspend fun getAccessToken(context: Context): String? {
        return withContext(Dispatchers.IO) {
            try {
                val account = GoogleSignIn.getLastSignedInAccount(context)?.account
                if (account != null) {
                    Log.d(TAG, "Using account: ${account.name}")
                    GoogleAuthUtil.getToken(context, account, SCOPE)
                } else {
                    Log.e(TAG, "No signed-in Google account found")
                    null
                }
            } catch (e: UserRecoverableAuthException) {
                Log.e(TAG, "Recoverable error: ${e.message}")
                // TODO: You may need to launch `startActivityForResult(e.intent)` if this happens
                null
            } catch (e: Exception) {
                Log.e(TAG, "Auth error", e)
                null
            }
        }
    }
}
