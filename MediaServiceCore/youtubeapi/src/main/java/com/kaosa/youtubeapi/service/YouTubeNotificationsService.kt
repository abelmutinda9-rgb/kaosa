package com.kaosa.youtubeapi.service

import com.kaosa.mediaserviceinterfaces.NotificationsService
import com.kaosa.mediaserviceinterfaces.data.MediaGroup
import com.kaosa.mediaserviceinterfaces.data.MediaItem
import com.kaosa.mediaserviceinterfaces.data.NotificationState
import com.kaosa.sharedutils.rx.RxHelper
import com.kaosa.youtubeapi.notifications.NotificationsServiceInt
import com.kaosa.youtubeapi.notifications.NotificationsServiceIntWrapper
import io.reactivex.rxjava3.core.Observable

internal object YouTubeNotificationsService: NotificationsService {
    override fun getNotificationItems(): MediaGroup? {
        checkSigned()

        return getNotificationServiceInt().getItems()
    }

    override fun hideNotification(item: MediaItem?) {
        checkSigned()

        getNotificationServiceInt().hideNotification(item)
    }

    override fun setNotificationState(state: NotificationState?) {
        checkSigned()

        getNotificationServiceInt().modifyNotification(state)
    }

    override fun getNotificationItemsObserve(): Observable<MediaGroup> {
        return RxHelper.fromCallable { notificationItems }
    }

    override fun hideNotificationObserve(item: MediaItem?): Observable<Void> {
        return RxHelper.fromRunnable { hideNotification(item) }
    }

    override fun setNotificationStateObserve(state: NotificationState?): Observable<Void> {
        return RxHelper.fromRunnable { setNotificationState(state) }
    }

    private fun checkSigned() {
        getYouTubeSignInService().checkAuth()
    }

    private fun getYouTubeSignInService(): YouTubeSignInService = YouTubeSignInService.instance()
    private fun getNotificationServiceInt(): NotificationsServiceInt = NotificationsServiceIntWrapper
}