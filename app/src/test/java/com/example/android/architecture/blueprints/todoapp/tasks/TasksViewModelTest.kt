package com.example.android.architecture.blueprints.todoapp.tasks

import android.app.Application
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.lifecycle.MutableLiveData
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.android.architecture.blueprints.todoapp.R
import com.example.android.architecture.blueprints.todoapp.data.Task
import com.example.android.architecture.blueprints.todoapp.data.source.DefaultTasksRepository
import com.example.android.architecture.blueprints.todoapp.getOrAwaitValue
import io.mockk.MockKAnnotations
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.impl.annotations.MockK
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import io.mockk.verify
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.MatcherAssert.assertThat
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.ArgumentMatchers.any

@RunWith(AndroidJUnit4::class)
class TasksViewModelTest {

    private lateinit var viewModel: TasksViewModel

    @MockK
    private lateinit var tasksRepository: DefaultTasksRepository




    // make LivaData work Sync Sequentially
    @get:Rule
    val instantRule = InstantTaskExecutorRule()

    @OptIn(ExperimentalCoroutinesApi::class)
    val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        MockKAnnotations.init(this)
        every { tasksRepository.observeTasks() } returns MutableLiveData()
        viewModel = TasksViewModel(tasksRepository)
    }

    @After
    fun clear()=  Dispatchers.resetMain()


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

    // today
    @Test
    fun completeTask_taskIsCompleted_repositoryCalledCompleteTaskAndShowSnackBar() = runTest{
        // ARRANGE
        val task = Task("Title" , "Description")
        coEvery { tasksRepository.completeTask(task) } just runs

        // ACT
        viewModel.completeTask(task , true)

        // ASSERT
        coVerify { tasksRepository.completeTask(task) }
        coVerify(exactly = 0){ tasksRepository.activateTask(task) }

        val message = viewModel.snackbarText.getOrAwaitValue()

        assertThat(message.getContentIfNotHandled() , `is`(R.string.task_marked_complete))
    }

}