package br.com.rafaseron.blankapp.presentation.viewmodels

import androidx.lifecycle.ViewModel
import br.com.rafaseron.blankapp.domain.repository.ModelRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class PrimeiraViewModel @Inject constructor(private val modelRepositoryImpl: ModelRepository): ViewModel(){
    private val _uiState = MutableStateFlow(PrimeiraUiState())
    val uiState = _uiState.asStateFlow()

    fun changeTextoDoTest(newValue: String){
        _uiState.value = _uiState.value.copy(teste = newValue)
    }

}