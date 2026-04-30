package com.soul.composer.ui.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.soul.composer.data.model.Product
import com.soul.composer.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    repository: ProductRepository,
): ViewModel() {
    val products: Flow<PagingData<Product>> =
        repository.getProducts().cachedIn(viewModelScope)

}