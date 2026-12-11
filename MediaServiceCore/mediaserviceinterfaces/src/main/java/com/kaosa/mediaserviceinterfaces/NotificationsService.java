package com.kaosa.mediaserviceinterfaces;

import com.kaosa.mediaserviceinterfaces.data.MediaGroup;
import com.kaosa.mediaserviceinterfaces.data.MediaItem;
import com.kaosa.mediaserviceinterfaces.data.NotificationState;
import io.reactivex.rxjava3.core.Observable;

public interface NotificationsService {
    MediaGroup getNotificationItems();
    void hideNotification(MediaItem item);
    void setNotificationState(NotificationState state);

    Observable<MediaGroup> getNotificationItemsObserve();
    Observable<Void> hideNotificationObserve(MediaItem item);
    Observable<Void> setNotificationStateObserve(NotificationState state);
}
