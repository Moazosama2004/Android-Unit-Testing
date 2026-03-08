package com.example.android.architecture.blueprints.todoapp.statistics

import com.example.android.architecture.blueprints.todoapp.data.Task
import com.google.common.base.CharMatcher
import com.google.common.base.CharMatcher.`is`
import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.core.Is.`is`
import org.junit.Test

class GetActiveAndCompletedStatsTest {

    @Test
    fun getActiveAndCompletedStats_noActiveTask_returnsZeroActive() {
        // Given list of completed tasks
        val list = listOf(
            Task(title = "title", isCompleted = true),
            Task(title = "title2", isCompleted = true),
        )

        // When calling getActiveAndCompletedStats
        val result = getActiveAndCompletedStats(tasks = list)

        // Then return 100 completed an zero active
        assertThat(result.completedTasksPercent,  `is`(100f))
        assertThat(result.activeTasksPercent,     `is`(0f))
    }


    @Test
    fun getActiveAndCompletedStats_noCompletedTask_returnsZeroCofmplete() {
        // Given list of completed tasks
        val list = listOf(
            Task(title = "title", isCompleted = false),
            Task(title = "title2", isCompleted = false),
        )

        // When calling getActiveAndCompletedStats
        val result = getActiveAndCompletedStats(tasks = list)

        // Then return 100 completed an zero active
        assertThat(result.completedTasksPercent, `is`( 0f))
        assertThat(result.activeTasksPercent,    `is`( 100f))
    }

    @Test
    fun getActiveAndCompletedStats_both_returnsNumberOfCompletedAndActive() {
        // Given list of completed tasks
        val list = listOf(
            Task(title = "title", isCompleted = false),
            Task(title = "title2", isCompleted = true),
        )

        // When calling getActiveAndCompletedStats
        val result = getActiveAndCompletedStats(tasks = list)

        // Then return 50 completed an 50 active
        assertThat(result.activeTasksPercent,      `is`(  50f))
    }

    @Test
    fun getActiveAndCompletedStats_null_returnsZero() {
        // Given null tasks
        val task = null

        // When getActiveAndCompletedStats
        val result = getActiveAndCompletedStats(tasks = task)

        // Then returns zero active and completed
        assertThat( result.completedTasksPercent,   `is`(  0f))
        assertThat( result.activeTasksPercent,      `is`(  0f))
    }

    @Test
    fun getActiveAndCompletedStats_empty_returnsZero() {
        // Given empty tasks
        val task = emptyList<Task>()

        // When getActiveAndCompletedStats
        val result = getActiveAndCompletedStats(tasks = task)

        // Then returns zero active and completed
        assertThat( result.completedTasksPercent,  `is`( 0f))
        assertThat( result.activeTasksPercent,     `is`( 0f))
    }

}