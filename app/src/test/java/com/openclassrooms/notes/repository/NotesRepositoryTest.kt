package com.openclassrooms.notes.repository

import app.cash.turbine.test
import com.openclassrooms.notes.model.Note
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class NotesRepositoryTest {

    private lateinit var repository: NotesRepository

    @Before
    fun setup() {
        repository = NotesRepository()
    }

    @Test
    fun notes_emitsNonEmptyList() = runTest {
        repository.notes.test {
            val notes = awaitItem()
            assertNotNull(notes)
            assertTrue(notes.isNotEmpty())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun notes_emitsCorrectNumberOfNotes() = runTest {
        repository.notes.test {
            val notes = awaitItem()
            assertEquals(10, notes.size)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun notes_emitsNotesWithValidData() = runTest {
        repository.notes.test {
            val notes = awaitItem()
            notes.forEach { note ->
                assertNotNull(note.title)
                assertNotNull(note.content)
                assertTrue(note.title.isNotEmpty())
                assertTrue(note.content.isNotEmpty())
            }
            cancelAndIgnoreRemainingEvents()
        }
    }



    @Test
    fun notes_firstNoteHasExpectedTitle() = runTest {
        repository.notes.test {
            val notes = awaitItem()
            assertEquals("La vie est belle", notes.first().title)
            cancelAndIgnoreRemainingEvents()
        }
    }



    @Test
    fun notes_flowIsNotNull() {
        val notesFlow = repository.notes
        assertNotNull(notesFlow)
    }
}
