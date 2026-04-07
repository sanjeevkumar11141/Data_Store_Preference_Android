package com.madept.datastorepreferenceapp.data.util

import android.content.Context
import com.google.gson.Gson
import com.madept.datastorepreferenceapp.R
import com.madept.datastorepreferenceapp.data.model.UserModel

object JsonReader {

    fun readUserDataFromRaw(context: Context): UserModel? {
        return try {
            // Open the raw JSON file
            val inputStream = context.resources.openRawResource(R.raw.user_data)
            val jsonString = inputStream.bufferedReader().use { it.readText() }

            // Parse using Gson
            Gson().fromJson(jsonString, UserModel::class.java)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}