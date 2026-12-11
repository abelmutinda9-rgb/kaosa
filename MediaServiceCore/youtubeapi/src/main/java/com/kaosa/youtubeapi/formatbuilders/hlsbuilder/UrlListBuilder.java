package com.kaosa.youtubeapi.formatbuilders.hlsbuilder;

import com.kaosa.mediaserviceinterfaces.data.MediaFormat;

import java.util.List;

public interface UrlListBuilder {
    void append(MediaFormat mediaItem);
    boolean isEmpty();
    List<String> buildUriList();
}
