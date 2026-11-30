package com.example.kotline_commerceapplication.Core.LocalStorage

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject


private val Context.dataStore by preferencesDataStore(
    "local_storage"
)

class LocalStorage @Inject constructor(
    @ApplicationContext private val context: Context
) {


    suspend fun saveToken(token: String) {
        context.dataStore.edit { it ->
            it[LocalKeys.token] = token
        }
    }


    val getToken: Flow<String?> =
        context.dataStore.data.map { it ->
            it[LocalKeys.token]
        }

    suspend fun clearToken(token: String) {
        context.dataStore.edit { it ->
            it.remove(LocalKeys.token)
        }
    }

}