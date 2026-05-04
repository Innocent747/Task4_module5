package com.example.task4.utils

import android.content.Context
import com.example.task4.data.local.TodoEntity
import com.example.task4.data.local.TodoDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.io.BufferedReader
import java.io.InputStreamReader

object JsonImporter {

    suspend fun importFromJson(context: Context, fileName: String) = withContext(Dispatchers.IO) {
        try {
            val inputStream = context.assets.open(fileName)
            val bufferedReader = BufferedReader(InputStreamReader(inputStream))
            val jsonString = bufferedReader.use { it.readText() }

            val jsonArray = JSONArray(jsonString)
            val database = TodoDatabase.getInstance(context)
            val todoDao = database.todoDao()

            // Проверяем, есть ли уже данные (используем Flow.first())
            val count = todoDao.getTodosCount().first()
            if (count == 0) {
                for (i in 0 until jsonArray.length()) {
                    val jsonObject = jsonArray.getJSONObject(i)
                    val todo = TodoEntity(
                        title = jsonObject.getString("title"),
                        description = jsonObject.optString("description", ""),
                        isCompleted = jsonObject.optBoolean("isCompleted", false)
                    )
                    todoDao.insertTodo(todo)
                }
            }
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}