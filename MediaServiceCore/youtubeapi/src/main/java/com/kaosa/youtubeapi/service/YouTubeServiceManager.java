package com.kaosa.youtubeapi.service;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.kaosa.mediaserviceinterfaces.ChannelGroupService;
import com.kaosa.mediaserviceinterfaces.CastSenderService;
import com.kaosa.mediaserviceinterfaces.CommentsService;
import com.kaosa.mediaserviceinterfaces.ContentService;
import com.kaosa.mediaserviceinterfaces.LiveChatService;
import com.kaosa.mediaserviceinterfaces.MediaItemService;
import com.kaosa.mediaserviceinterfaces.NotificationsService;
import com.kaosa.mediaserviceinterfaces.RemoteControlService;
import com.kaosa.mediaserviceinterfaces.ServiceManager;
import com.kaosa.mediaserviceinterfaces.SignInService;
import com.kaosa.sharedutils.mylogger.Log;
import com.kaosa.sharedutils.rx.RxHelper;
import com.kaosa.youtubeapi.app.AppService;
import com.kaosa.youtubeapi.channelgroups.ChannelGroupServiceImpl;
import com.kaosa.googlecommon.common.locale.LocaleManager;
import com.kaosa.youtubeapi.service.internal.MediaServiceData;
import com.kaosa.youtubeapi.videoinfo.V2.VideoInfoService;

import io.reactivex.rxjava3.disposables.Disposable;

public class YouTubeServiceManager implements ServiceManager {
    private static final String TAG = YouTubeServiceManager.class.getSimpleName();
    private static YouTubeServiceManager sInstance;
    private Disposable mRefreshCoreDataAction;

    private YouTubeServiceManager() {
        Log.d(TAG, "Starting...");
    }

    public static ServiceManager instance() {
        if (sInstance == null) {
            sInstance = new YouTubeServiceManager();
        }

        return sInstance;
    }

    @Override
    public SignInService getSignInService() {
        return getYouTubeSignInService();
    }

    @Override
    public RemoteControlService getRemoteControlService() {
        return getYouTubeRemoteControlService();
    }

    @Override
    public CastSenderService getCastSenderService() {
        return getYouTubeCastSenderService();
    }

    @Override
    public LiveChatService getLiveChatService() {
        return getYouTubeLiveChatService();
    }

    @Override
    public CommentsService getCommentsService() {
        return getYouTubeCommentsService();
    }

    @Override
    public ContentService getContentService() {
        return getYouTubeContentService();
    }

    @Override
    public MediaItemService getMediaItemService() {
        return getYouTubeMediaItemService();
    }

    @Override
    public NotificationsService getNotificationsService() {
        return getYouTubeNotificationsService();
    }

    @Override
    public ChannelGroupService getChannelGroupService() {
        return getChannelGroupServiceImpl();
    }

    @Override
    public void invalidateCache() {
        LocaleManager.unhold();
        getYouTubeSignInService().invalidateCache(); // sections infinite loading fix (request timed out fix)
        getAppService().invalidateCache();
        //AppService.instance().invalidateVisitorData();
        getYouTubeMediaItemService().invalidateCache();
        getVideoInfoService().resetInfoType();
    }

    @Override
    public void refreshCacheIfNeeded() {
        refreshCacheIfNeededInt();
    }

    @Override
    public void applyNoPlaybackFix() {
        getYouTubeMediaItemService().invalidateCache();
        getVideoInfoService().switchNextFormat();
    }

    @Override
    public void applySubtitleFix() {
        getYouTubeMediaItemService().invalidateCache();
        getVideoInfoService().switchNextSubtitle();
    }

    private void refreshCacheIfNeededInt() {
        if (RxHelper.isAnyActionRunning(mRefreshCoreDataAction)) {
            return;
        }

        mRefreshCoreDataAction = RxHelper.execute(RxHelper.fromRunnable(getAppService()::refreshCacheIfNeeded));
    }

    @NonNull
    private static YouTubeSignInService getYouTubeSignInService() {
        return YouTubeSignInService.instance();
    }

    @NonNull
    private static YouTubeRemoteControlService getYouTubeRemoteControlService() {
        return YouTubeRemoteControlService.instance();
    }

    @NonNull
    private static YouTubeCastSenderService getYouTubeCastSenderService() {
        return YouTubeCastSenderService.instance();
    }

    @NonNull
    private static ContentService getYouTubeContentService() {
        return YouTubeContentService.instance();
    }

    @NonNull
    private static YouTubeMediaItemService getYouTubeMediaItemService() {
        return YouTubeMediaItemService.instance();
    }

    @NonNull
    private static YouTubeLiveChatService getYouTubeLiveChatService() {
        return YouTubeLiveChatService.instance();
    }

    @NonNull
    private static CommentsService getYouTubeCommentsService() {
        return YouTubeCommentsService.INSTANCE;
    }

    @NonNull
    private static VideoInfoService getVideoInfoService() {
        return VideoInfoService.instance();
    }

    @NonNull
    private static AppService getAppService() {
        return AppService.instance();
    }

    @NonNull
    private static NotificationsService getYouTubeNotificationsService() {
        return YouTubeNotificationsService.INSTANCE;
    }

    @NonNull
    private static ChannelGroupService getChannelGroupServiceImpl() {
        return ChannelGroupServiceImpl.INSTANCE;
    }

    @Nullable
    private static MediaServiceData getMediaServiceData() {
        return MediaServiceData.instance();
    }
}
