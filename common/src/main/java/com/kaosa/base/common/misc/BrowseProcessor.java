package com.kaosa.base.common.misc;

import com.kaosa.base.common.app.models.data.Video;
import com.kaosa.base.common.app.models.data.VideoGroup;

public interface BrowseProcessor {
    interface OnItemReady {
        void onItemReady(Video video);
    }
    void process(VideoGroup videoGroup);
    void dispose();
}
