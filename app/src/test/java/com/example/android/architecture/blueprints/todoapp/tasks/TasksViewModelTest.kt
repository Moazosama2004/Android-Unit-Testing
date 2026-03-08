package com.example.android.architecture.blueprints.todoapp.tasks

import android.app.Application
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.lifecycle.MutableLiveData
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.android.architecture.blueprints.todoapp.data.Task
import com.example.android.architecture.blueprints.todoapp.data.source.DefaultTasksRepository
import com.example.android.architecture.blueprints.todoapp.getOrAwaitValue
import io.mockk.MockKAnnotations
import io.mockk.coVerify
import io.mockk.every
import io.mockk.impl.annotations.MockK
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.test.runTest
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.MatcherAssert.assertThat
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TasksViewModelTest {

    private lateinit var viewModel: TasksViewModel

    @MockK
    private lateinit var tasksRepository: DefaultTasksRepository



    // make LivaData work Sync Sequentially
    @get:Rule
    val instantRule = InstantTaskExecutorRule()


    @Before
    fun setup() {
        MockKAnnotations.init(this)
        every { tasksRepository.observeTasks() } returns MutableLiveData()
        viewModel = TasksViewModel(tasksRepository)
    }

    @Test
    fun tasksAddViewVisible_allTasks_isTrue() {
        // When setting filter to ALL_TASKS
        viewModel.setFiltering(TasksFilterType.ALL_TASKS)

        // Then tasksAddViewVisible should be true
        val value = viewModel.tasksAddViewVisible.getOrAwaitValue()
        assertThat(value, `is`(true))
    }

    @Test
    fun tasksAddViewVisible_activeTasks_isFalse() {
        // When setting filter to ACTIVE_TASKS
        viewModel.setFiltering(TasksFilterType.ACTIVE_TASKS)

        // Then tasksAddViewVisible should be false
        val value = viewModel.tasksAddViewVisible.getOrAwaitValue()
        assertThat(value, `is`(false))
    }

    @Test
    fun tasksAddViewVisible_completedTasks_isFalse() {
        // When setting filter to COMPLETED_TASKS
        viewModel.setFiltering(TasksFilterType.COMPLETED_TASKS)

        // Then tasksAddViewVisible should be false
        val value = viewModel.tasksAddViewVisible.getOrAwaitValue()
        assertThat(value, `is`(false))
    }

}