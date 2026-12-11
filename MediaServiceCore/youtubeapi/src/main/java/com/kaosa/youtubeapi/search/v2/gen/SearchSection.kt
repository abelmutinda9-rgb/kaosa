package com.kaosa.youtubeapi.search.v2.gen

import com.kaosa.youtubeapi.common.models.gen.ItemWrapper

internal data class SearchSection(
    val title: String?,
    val nextPageKey: String?,
    val itemWrappers: List<ItemWrapper?>?
)