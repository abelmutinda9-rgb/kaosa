package com.kaosa.youtubeapi.panel

import com.kaosa.googlecommon.common.converters.gson.WithGson
import com.kaosa.googlecommon.common.helpers.DefaultHeaders
import com.kaosa.youtubeapi.panel.gen.PanelResult
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

@WithGson
internal interface PanelApi {
    @Headers(
        "Content-Type: application/json",
        "User-Agent: " + DefaultHeaders.USER_AGENT_TV,
        "Referer: https://www.youtube.com/tv"
    )
    @POST("https://www.youtube.com/youtubei/v1/get_panel")
    fun getPanel(@Body panelQuery: String): Call<PanelResult?>
}