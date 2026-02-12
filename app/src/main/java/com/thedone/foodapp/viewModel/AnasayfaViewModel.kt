package com.thedone.foodapp.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.thedone.foodapp.entity.Yemekler
import com.thedone.foodapp.repo.YemeklerDaoRepository

class AnasayfaViewModel(application: Application) : AndroidViewModel(application) {
    var yemeklerListesi = MutableLiveData<List<Yemekler>>()

    var yRepo = YemeklerDaoRepository(application)

    init {
        yemekleriYukle()
        yemeklerListesi = yRepo.yemekleriGetir()
    }

    fun yemekleriYukle() {
        yRepo.tumYemekleriAl()
    }
}