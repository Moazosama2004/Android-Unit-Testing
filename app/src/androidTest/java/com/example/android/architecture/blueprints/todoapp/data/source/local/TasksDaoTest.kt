package com.example.android.architecture.blueprints.todoapp.data.source.local

import android.app.Application
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.android.architecture.blueprints.todoapp.data.Task
import kotlinx.coroutines.test.runTest
import org.hamcrest.CoreMatchers
import org.hamcrest.MatcherAssert
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TasksDaoTest {

    @get:Rule
    val instantRule = InstantTaskExecutorRule()

    private lateinit var tasksDao: TasksDao
    private lateinit var db : ToDoDatabase

    @Before
    fun setup() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext<Application>(),
            ToDoDatabase::class.java
        )
            .build()
        tasksDao = db.taskDao()

    }

    @After
    fun clear() {
        db.close()
    }

    @Test
    fun insertTask_getTaskById() = runTest {
        // GIVEN - insert a task
        val task = Task(id = "1", title = "title", description = "description")

        // ACT
        tasksDao.insertTask(task)
        val loaded = tasksDao.getTaskById(task.id)

        // ASSERT
        MatcherAssert.assertThat(loaded, CoreMatchers.`is`(task))
        MatcherAssert.assertThat(loaded!!.id, CoreMatchers.`is`(task.id))
        MatcherAssert.assertThat(loaded!!.title, CoreMatchers.`is`(task.title))
        MatcherAssert.assertThat(loaded!!.description, CoreMatchers.`is`(task.description))
    }
}