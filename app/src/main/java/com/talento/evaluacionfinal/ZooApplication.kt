package com.talento.evaluacionfinal

import android.app.Application
import com.talento.evaluacionfinal.db.ZooDatabase
import com.talento.evaluacionfinal.network.NetworkModule
import com.talento.evaluacionfinal.repository.ZooRepository

class ZooApplication : Application() {
    val repository: ZooRepository by lazy {
        ZooRepository(
            apiService = NetworkModule.api,
            animalDao = ZooDatabase.getInstance(this).animalDao()
        )
    }
}
