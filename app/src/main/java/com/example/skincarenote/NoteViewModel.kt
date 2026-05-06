package com.example.skincarenote

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData

class NoteViewModel(application: Application): AndroidViewModel(application) {
    private val repository: NoteRepository
    val notesLiveData = MutableLiveData<List<Note>>()

    init {
        val dao = AppDatabase.getDatabase(application).noteDao()
        repository = NoteRepository(dao)
        loadNotesFromViewModel()
    }

    private fun loadNotesFromViewModel() {
        notesLiveData.value = repository.getAllNotesFromRepo()
    }

    fun insert(note: Note) {
        repository.insert(note)
        loadNotesFromViewModel()
    }

    fun update(note: Note) {
        repository.update(note)
        loadNotesFromViewModel()
    }

    fun delete(note: Note) {
        repository.delete(note)
        loadNotesFromViewModel()
    }
}