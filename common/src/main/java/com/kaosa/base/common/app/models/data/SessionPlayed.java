package com.kaosa.base.common.app.models.data;

import androidx.annotation.Nullable;

import com.kaosa.mediaserviceinterfaces.data.MediaGroup;
import com.kaosa.mediaserviceinterfaces.data.MediaItem;

import java.util.LinkedHashSet;
import java.util.Iterator;
import java.util.List;

/**
 * Kaosa: remembers the videos played since the app started, so autoplay doesn't loop back to
 * something you already heard in this session. Playlists and mixes keep their own order.
 */
final class SessionPlayed {
    private static final int MAX = 300;
    private static final LinkedHashSet<String> sPlayed = new LinkedHashSet<>();

    private SessionPlayed() {
    }

    static synchronized void add(@Nullable String videoId) {
        if (videoId == null) {
            return;
        }
        sPlayed.remove(videoId);
        sPlayed.add(videoId);
        if (sPlayed.size() > MAX) {
            Iterator<String> it = sPlayed.iterator();
            it.next();
            it.remove();
        }
    }

    static synchronized boolean contains(@Nullable String videoId) {
        return videoId != null && sPlayed.contains(videoId);
    }

    interface Filter {
        boolean skip(MediaItem item);
    }

    /**
     * The autoplay pick, swapped for the first suggestion not played this session when YouTube's
     * own pick was already played. Keeps the original when every suggestion was played.
     */
    @Nullable
    static MediaItem avoidRepeat(@Nullable MediaItem next, @Nullable List<MediaGroup> suggestions,
                                 @Nullable String currentId, Filter filter) {
        if (next == null || !contains(next.getVideoId()) || suggestions == null) {
            return next;
        }
        for (MediaGroup group : suggestions) {
            if (group == null || group.getMediaItems() == null) {
                continue;
            }
            for (MediaItem item : group.getMediaItems()) {
                String id = item != null ? item.getVideoId() : null;
                if (id == null || id.equals(currentId) || contains(id) || item.isLive()
                        || item.isUpcoming() || filter.skip(item)) {
                    continue;
                }
                return item;
            }
        }
        return next;
    }
}
