package com.thedone.foodapp.repo

import android.app.Application
import android.util.Log
import androidx.lifecycle.MutableLiveData
import com.thedone.foodapp.entity.Yemekler
import com.thedone.foodapp.entity.YemeklerCevap
import com.thedone.foodapp.retrofit.ApiUtils
import com.thedone.foodapp.retrofit.YemeklerDaoInterface
import com.thedone.foodapp.room.Veritabani
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class YemeklerDaoRepository(var application: Application) {
    //db işlemleri

    var yemeklerListesi = MutableLiveData<List<Yemekler>>()
    //var vt: Veritabani

    var yemeklerDaoInterface: YemeklerDaoInterface

    init {
        //vt = Veritabani.veritabaniErisim(application)!!

        yemeklerDaoInterface = ApiUtils.getYemeklerDaoInterface()
        yemeklerListesi = MutableLiveData()
    }

    fun yemekleriGetir(): MutableLiveData<List<Yemekler>> {
        return yemeklerListesi
    }

    fun tumYemekleriAl() {/*val job = CoroutineScope(Dispatchers.Main).launch {
            yemeklerListesi.value = vt.yemeklerDao().tumYemekler()
        }*/

        yemeklerDaoInterface.tumYemekler().enqueue(object : Callback<YemeklerCevap> {
            override fun onResponse(call: Call<YemeklerCevap>, response: Response<YemeklerCevap>) {
                val liste = response.body().yemekler
                yemeklerListesi.value = liste

            }

            override fun onFailure(call: Call<YemeklerCevap>?, t: Throwable?) {
                Log.e("YemeklerDaoRepository", "Hata oluştu", t)
            }
        }

        )
    }
}