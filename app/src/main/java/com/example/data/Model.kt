package com.example.data

import android.net.Uri

data class CommentItem(
    val id: String,
    val authorName: String,
    val authorAvatarUrl: String,
    val text: String,
    val timestamp: String,
    val likesCount: Int
)

data class VideoItem(
    val id: String,
    val title: String,
    val description: String,
    val channelName: String,
    val channelAvatarUrl: String,
    val viewsCount: String,
    val uploadTime: String,
    val duration: String,
    val thumbnailUrl: String,
    val videoUri: Uri? = null,
    val videoAssetUrl: String? = null,
    val category: String,
    var likesCount: Int,
    var isLiked: Boolean = false,
    var isDisliked: Boolean = false,
    var isSubscribed: Boolean = false,
    val isShort: Boolean = false,
    val comments: MutableList<CommentItem> = mutableListOf()
)

data class Channel(
    val id: String,
    val name: String,
    val handle: String,
    val avatarUrl: String,
    val subscribersCount: String,
    var isSubscribed: Boolean = false
)
