package com.thedone.foodapp.repo

import android.app.Application
import androidx.lifecycle.MutableLiveData
import com.thedone.foodapp.entity.Yemekler
import com.thedone.foodapp.room.Veritabani
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class YemeklerDaoRepository(var application: Application) {
    //db işlemleri

    var yemeklerListesi = MutableLiveData<List<Yemekler>>()
    var vt: Veritabani

    init {
        vt = Veritabani.veritabaniErisim(application)!!
        yemeklerListesi = MutableLiveData()
    }

    fun yemekleriGetir(): MutableLiveData<List<Yemekler>> {
        return yemeklerListesi
    }

    fun tumYemekleriAl() {
        val job = CoroutineScope(Dispatchers.Main).launch {
            yemeklerListesi.value = vt.yemeklerDao().tumYemekler()
        }
    }
}