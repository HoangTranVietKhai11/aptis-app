package com.aptismaster.app.utils

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.IOException

object JsonUtils {
    private val gson = Gson()

    fun <T> loadListFromAsset(context: Context, fileName: String, typeToken: TypeToken<List<T>>): List<T> {
        return try {
            val jsonString = context.assets.open(fileName).bufferedReader().use { it.readText() }
            gson.fromJson(jsonString, typeToken.type)
        } catch (e: IOException) {
            e.printStackTrace()
            emptyList()
        }
    }

    fun <T> loadFromAsset(context: Context, fileName: String, clazz: Class<T>): T? {
        return try {
            val jsonString = context.assets.open(fileName).bufferedReader().use { it.readText() }
            gson.fromJson(jsonString, clazz)
        } catch (e: IOException) {
            e.printStackTrace()
            null
        }
    }
}
