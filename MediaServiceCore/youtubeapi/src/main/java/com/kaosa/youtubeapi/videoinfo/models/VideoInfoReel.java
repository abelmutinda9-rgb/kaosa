package com.kaosa.youtubeapi.videoinfo.models;

import com.kaosa.googlecommon.common.converters.jsonpath.JsonPath;

public class VideoInfoReel {
    @JsonPath("$.playerResponse")
    private VideoInfo mVideoInfo;

    public VideoInfo getVideoInfo() {
        return mVideoInfo;
    }
}
