package br.com.rafaseron.blankapp.data.repository

import br.com.rafaseron.blankapp.data.local.database.AppDatabase
import br.com.rafaseron.blankapp.data.model.entity.ModelEntity
import br.com.rafaseron.blankapp.domain.repository.ModelRepository

class ModelRepositoryImpl(db:AppDatabase): ModelRepository {
    private val modelDao = db.modelDao()

    fun getAll(): List<ModelEntity>{
        return modelDao.getAll()
    }

    override fun algumMetodoAqui() {
        super.algumMetodoAqui()
    }

    override fun anotherMethod() {
        super.anotherMethod()
    }

    //CAMADA ONLINE

    //CAMADA MISTA (ONLINE + OFFLINE)

    //CAMADA OFFLINE
}