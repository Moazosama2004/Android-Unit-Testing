package com.example.android.architecture.blueprints.todoapp.data.source.local

import android.app.Application
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.android.architecture.blueprints.todoapp.data.Result
import com.example.android.architecture.blueprints.todoapp.data.Task
import kotlinx.coroutines.test.runTest
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.MatcherAssert.assertThat
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class TasksLocalDataSourceTest {
    private lateinit var localDataSource: TasksLocalDataSource
    private lateinit var tasksDao: TasksDao
    private lateinit var db : ToDoDatabase

    @get:Rule
    val instantRule = InstantTaskExecutorRule()

    @Before
    fun setup() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext<Application>(),
            ToDoDatabase::class.java
        )
            .build()
        tasksDao = db.taskDao()
        localDataSource = TasksLocalDataSource(tasksDao)
    }

    @After
    fun clear() {
        db.close()
    }

    @Test
    fun saveTask_getTask() =  runTest{
        // ARRANGE - a new task saved in the database
        val newTask = Task(id = "1", title = "title", description =  "description")

        // ACT
        localDataSource.saveTask(newTask)
//        val cursor = db.query("SELECT * FROM tasks WHERE id = '${newTask.id}'",null)
        val expected = localDataSource.getTask(newTask.id)  as Result.Success

        // ASSERT
//        assertThat(cursor.count, `is`(1))
        assertThat(expected.data, `is`(newTask))
    }
}