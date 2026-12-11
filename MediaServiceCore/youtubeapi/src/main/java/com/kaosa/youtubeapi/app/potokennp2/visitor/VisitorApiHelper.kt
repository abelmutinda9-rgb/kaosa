package com.kaosa.youtubeapi.app.potokennp2.visitor

import com.kaosa.youtubeapi.common.helpers.AppClient
import com.kaosa.youtubeapi.common.helpers.QueryBuilder

internal object VisitorApiHelper {
    fun getVisitorQuery(): String {
        return QueryBuilder(AppClient.WEB)
            .build()
    }
}