package com.kaosa.youtubeapi.comments.gen

import com.kaosa.youtubeapi.common.models.gen.getAccessibilityLabel
import com.kaosa.youtubeapi.common.models.gen.getContinuations
import com.kaosa.youtubeapi.common.models.gen.getDefaultParams
import com.kaosa.youtubeapi.common.models.gen.getHighResThumbnailUrl
import com.kaosa.youtubeapi.common.models.gen.getText
import com.kaosa.youtubeapi.common.models.gen.getToggleParams
import com.kaosa.youtubeapi.next.v2.gen.getContinuationToken

internal fun CommentsResult.getComments(): List<CommentItemWrapper?>? = continuationContents?.itemSectionContinuation?.contents
internal fun CommentsResult.getContinuationKey(): String? = continuationContents?.itemSectionContinuation?.continuations
    ?.getContinuationToken()
internal fun CommentsResult.getActiveCommentItem(): CommentRenderer? = getComments()?.getOrNull(0)?.commentRenderer

internal fun CommentItemWrapper.getCommentItem() = commentThreadRenderer?.comment?.commentRenderer

internal fun CommentRenderer.getContinuationKey() = detailViewEndpoint?.getContinuations()?.getContinuationToken()
internal fun CommentRenderer.getContinuationLabel() = repliesCount?.getAccessibilityLabel()
internal fun CommentRenderer.getLikeParams() = actionButtons?.commentActionButtonsRenderer?.likeButton?.toggleButtonRenderer?.getDefaultParams()
internal fun CommentRenderer.getUnLikeParams() = actionButtons?.commentActionButtonsRenderer?.likeButton?.toggleButtonRenderer?.getToggleParams()
internal fun CommentRenderer.getPinnedLabel() = pinnedCommentBadge?.pinnedCommentBadgeRenderer?.label?.getText()
internal fun CommentRenderer.getImageUrl() = imageAttachmentViewModel?.commentImageAttachmentViewModel?.image?.getHighResThumbnailUrl()
internal fun CommentRenderer.getImageAspectRatio() = imageAttachmentViewModel?.commentImageAttachmentViewModel?.aspectRatio ?: 0f
internal fun CommentRenderer.getDislikeParams() = actionButtons?.commentActionButtonsRenderer?.dislikeButton?.toggleButtonRenderer?.getDefaultParams()
internal fun CommentRenderer.getUnDislikeParams() = actionButtons?.commentActionButtonsRenderer?.dislikeButton?.toggleButtonRenderer?.getToggleParams()