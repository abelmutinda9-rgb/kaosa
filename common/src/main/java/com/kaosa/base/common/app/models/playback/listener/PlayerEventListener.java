package com.kaosa.base.common.app.models.playback.listener;

import com.kaosa.mediaserviceinterfaces.data.MediaItemMetadata;
import com.kaosa.base.common.app.models.data.Video;
import com.kaosa.base.common.app.models.playback.manager.PlayerManager;
import com.kaosa.base.common.misc.TickleManager.TickleListener;

public interface PlayerEventListener extends PlayerUiEventListener, PlayerEngineEventListener, ViewEventListener, TickleListener {
    void onNewVideo(Video item);
    void onMetadata(MediaItemMetadata metadata);
    /**
     * Called after creation of {@link PlayerManager}
     */
    void onInit();
    void onFinish();
}
