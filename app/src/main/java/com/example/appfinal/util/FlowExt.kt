package com.example.appfinal.util

import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

fun <T> Flow<T>.collectWithLifecycle(owner: LifecycleOwner, action: (T) -> Unit) {
    owner.lifecycleScope.launch {
        collect {
            action(it)
        }
    }
}