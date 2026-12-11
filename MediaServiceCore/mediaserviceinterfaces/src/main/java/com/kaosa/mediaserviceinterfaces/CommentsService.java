package com.kaosa.mediaserviceinterfaces;

import com.kaosa.mediaserviceinterfaces.data.CommentGroup;
import com.kaosa.mediaserviceinterfaces.data.CommentItem;
import io.reactivex.rxjava3.core.Observable;

public interface CommentsService {
    Observable<CommentGroup> getCommentsObserve(String key);
    Observable<Void> toggleLikeObserve(String key);
    Observable<Void> toggleDislikeObserve(String key);

    /** KAOSA(write-comments): posts a top-level comment on the video; emits the new comment. */
    Observable<CommentItem> createCommentObserve(String videoId, String commentText);

    /** KAOSA(write-comments): replies to a top-level comment; emits the new reply. */
    Observable<CommentItem> createReplyObserve(String videoId, String parentCommentId, String commentText);

    /** KAOSA(write-comments): deletes one of the signed-in account's comments or replies. */
    Observable<Void> deleteCommentObserve(String videoId, String commentId);
}
