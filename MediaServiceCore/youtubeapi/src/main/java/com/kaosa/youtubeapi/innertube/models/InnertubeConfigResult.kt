package com.kaosa.youtubeapi.innertube.models

import com.kaosa.youtubeapi.common.models.gen.ResponseContext

internal data class InnertubeConfigResult(
    val responseContext: ResponseContext?,
    val configData: String?
)
