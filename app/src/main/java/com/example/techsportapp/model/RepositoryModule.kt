package com.example.techsportapp.model

import com.example.techsportapp.repository.SkillRepository
import com.example.techsportapp.repository.SkillRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindSkillRepository(
        impl: SkillRepositoryImpl
    ): SkillRepository
}
