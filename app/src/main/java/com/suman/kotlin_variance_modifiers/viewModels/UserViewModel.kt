package com.suman.kotlin_variance_modifiers.viewModels

import androidx.lifecycle.ViewModel
import com.suman.kotlin_variance_modifiers.model.User
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class UserViewModel : ViewModel() {
    // out (Covariance)
    fun getUserFlow(): Flow<User> = flow {
        emit(User("Suman Shil",28))
    }

}