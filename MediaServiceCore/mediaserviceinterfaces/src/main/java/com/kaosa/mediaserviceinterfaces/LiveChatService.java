package com.kaosa.mediaserviceinterfaces;

import com.kaosa.mediaserviceinterfaces.data.ChatItem;
import io.reactivex.rxjava3.core.Observable;

public interface LiveChatService {
    Observable<ChatItem> openLiveChatObserve(String chatKey);
}
