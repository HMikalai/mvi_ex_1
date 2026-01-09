package com.hembitski.mviexample1.domain.usecase

import com.hembitski.mviexample1.domain.entry.StartTypeEntry
import javax.inject.Inject

class FetchStartTypeUseCase @Inject constructor() : BaseAsyncUseCase<Unit, StartTypeEntry> {
    override suspend fun invoke(param: Unit): StartTypeEntry {
        return StartTypeEntry.FirstStart
    }
}