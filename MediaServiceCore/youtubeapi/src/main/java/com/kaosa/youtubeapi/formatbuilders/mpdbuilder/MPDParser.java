package com.kaosa.youtubeapi.formatbuilders.mpdbuilder;

import com.kaosa.mediaserviceinterfaces.data.MediaFormat;

import java.util.List;

public interface MPDParser {
    List<MediaFormat> parse();
}
