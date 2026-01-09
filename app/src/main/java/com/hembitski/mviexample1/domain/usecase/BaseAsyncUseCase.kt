package com.hembitski.mviexample1.domain.usecase

interface BaseAsyncUseCase<Param, Result> {
    suspend operator fun invoke(param: Param) : Result
}

suspend fun <Result> BaseAsyncUseCase<Unit, Result>.call(): Result = invoke(Unit)