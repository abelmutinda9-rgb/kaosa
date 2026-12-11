package com.kaosa.googlecommon.common.constants

import com.kaosa.googlecommon.common.constants.data.ConstantsResult
import com.kaosa.googlecommon.common.converters.gson.WithGson
import retrofit2.Call
import retrofit2.http.GET

@WithGson
internal interface ConstantsApi {
    @GET("https://github.com/abelmutinda9-rgb/Kaosa/releases/download/latest/constants.json")
    fun getConstants(): Call<ConstantsResult?>
}