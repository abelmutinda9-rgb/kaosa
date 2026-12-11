package com.kaosa.youtubeapi.service;

import com.kaosa.mediaserviceinterfaces.LiveChatService;
import com.kaosa.mediaserviceinterfaces.data.ChatItem;
import com.kaosa.sharedutils.rx.RxHelper;
import com.kaosa.youtubeapi.chat.LiveChatServiceInt;
import io.reactivex.rxjava3.core.Observable;

class YouTubeLiveChatService implements LiveChatService {
    private static YouTubeLiveChatService sInstance;
    private final LiveChatServiceInt mLiveChatServiceInt;

    private YouTubeLiveChatService() {
        mLiveChatServiceInt = LiveChatServiceInt.INSTANCE;
    }

    public static YouTubeLiveChatService instance() {
        if (sInstance == null) {
            sInstance = new YouTubeLiveChatService();
        }

        return sInstance;
    }

    @Override
    public Observable<ChatItem> openLiveChatObserve(String chatKey) {
        return RxHelper.createLong(emitter -> {
            // KAOSA(chat-backoff): the poll loop never ends on its own, so hand it the subscriber's
            // disposed state - disposal used to leave it polling (the interrupted read came back
            // wrapped in IllegalStateException and was retried like any other error).
            mLiveChatServiceInt.openLiveChat(
                    chatKey, emitter::onNext, emitter::isDisposed
            );

            emitter.onComplete();
        });
    }
}
