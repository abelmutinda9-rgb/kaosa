package com.kaosa.youtubeapi.videoinfo.models.formats;

import com.kaosa.googlecommon.common.converters.jsonpath.JsonPath;

public class RegularVideoFormat extends VideoFormat {
    @JsonPath("$.audioQuality")
    private String mAudioQuality;

    public String getAudioQuality() {
        return mAudioQuality;
    }
}
