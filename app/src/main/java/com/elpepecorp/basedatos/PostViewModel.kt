package com.elpepecorp.basedatos

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PostViewModel(application: Application): AndroidViewModel(application) {
    private val dao = Room.databaseBuilder(
        application,
        AppDatabase::class.java,
        "diario_db"
    ).build().postDao()

    private val _posts = MutableStateFlow<List<PostEntity>>(emptyList())

    val posts: StateFlow<List<PostEntity>>
        get() = _posts

    init {
        loadPosts()
    }

    // Metodo para cargar los posts
    fun loadPosts (){
        viewModelScope.launch {
            _posts.value=dao.getAll()

        }
    }

    // Metodo para agregar un post
    fun addPosts(content: String) {
        viewModelScope.launch {
            // Insertar el post
            dao.insert(PostEntity(content = content))

            // se llama al metodo de listar con cambios
            loadPosts()
        }
    }
    // Metodo para eliminar un post
    fun deletePost(post: PostEntity) {
        viewModelScope.launch {
            dao.delete(post)
            loadPosts()
        }


    }

}