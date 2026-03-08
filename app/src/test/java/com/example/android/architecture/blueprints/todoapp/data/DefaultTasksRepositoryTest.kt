package com.example.android.architecture.blueprints.todoapp.data

import com.example.android.architecture.blueprints.todoapp.data.source.DefaultTasksRepository
import com.example.android.architecture.blueprints.todoapp.data.source.FakeDataSource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.core.IsEqual
import org.junit.Before
import org.junit.Test

class DefaultTasksRepositoryTest {
    private lateinit var repository: DefaultTasksRepository
    private lateinit var fakeRemoteDataSource: FakeDataSource
    private lateinit var fakeLocalDataSource: FakeDataSource
    private val remoteTasks  = listOf<Task>(
        Task("task1" , isCompleted = true),
        Task("task2" , isCompleted = false)
    )

    private val localTasks  = listOf<Task>(
        Task("task3" , isCompleted = true),
        Task("task4" , isCompleted = false)
    )


    @Before
    fun setup() {
        fakeRemoteDataSource = FakeDataSource(remoteTasks.toMutableList())
        fakeLocalDataSource = FakeDataSource(localTasks.toMutableList())
        repository = DefaultTasksRepository(
            fakeRemoteDataSource,
            fakeLocalDataSource,
            Dispatchers.Unconfined
        )
    }

    @Test
    fun getTasks_forceUpdateTrue_returnListFromRemote() = runTest {
        // when force update is true
        val result = repository.getTasks(true) as Result.Success

        assertThat(result.data , IsEqual(remoteTasks))
    }

    @Test
    fun getTasks_forceUpdateFalse_returnListFromRemote() = runTest {
        // when force update is false
        val result = repository.getTasks(false) as Result.Success

        assertThat(result.data , IsEqual(localTasks))
    }
}