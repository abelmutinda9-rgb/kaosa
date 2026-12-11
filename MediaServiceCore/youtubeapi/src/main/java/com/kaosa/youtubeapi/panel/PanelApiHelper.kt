package com.kaosa.youtubeapi.panel

import com.kaosa.youtubeapi.common.helpers.AppClient
import com.kaosa.youtubeapi.common.helpers.QueryBuilder

internal object PanelApiHelper {
    fun getPanelQuery(panelId: String, params: String): String {
        return QueryBuilder(AppClient.TV)
            .setPanelId(panelId)
            .setParams(params)
            .build()
    }
}