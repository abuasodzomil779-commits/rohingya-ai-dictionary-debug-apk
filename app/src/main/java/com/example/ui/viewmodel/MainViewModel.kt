package com.example.ui.viewmodel

import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.data.CommentItem
import com.example.data.Repository
import com.example.data.VideoItem
import java.util.UUID

class MainViewModel : ViewModel() {
    var videos by mutableStateOf(Repository.sampleVideos)
        private set

    var shorts by mutableStateOf(Repository.sampleShorts)
        private set

    var selectedCategory by mutableStateOf("All")
        private set

    var searchQuery by mutableStateOf("")
        private set

    var selectedVideo by mutableStateOf<VideoItem?>(null)
        private set

    var currentScreen by mutableStateOf("home") // home, shorts, upload, subscriptions, library, detail, search
        private set

    fun setCategory(category: String) {
        selectedCategory = category
    }

    fun updateSearchQuery(query: String) {
        searchQuery = query
    }

    fun selectVideo(video: VideoItem?) {
        selectedVideo = video
        if (video != null) {
            currentScreen = "detail"
        }
    }

    fun navigateTo(screen: String) {
        currentScreen = screen
        if (screen != "detail") {
            selectedVideo = null
        }
    }

    fun toggleLike(videoId: String) {
        videos = videos.map { v ->
            if (v.id == videoId) {
                val newLiked = !v.isLiked
                v.copy(
                    isLiked = newLiked,
                    likesCount = if (newLiked) v.likesCount + 1 else v.likesCount - 1
                )
            } else v
        }.toMutableList()

        if (selectedVideo?.id == videoId) {
            selectedVideo = videos.find { it.id == videoId }
        }
    }

    fun toggleSubscribe(channelName: String) {
        videos = videos.map { v ->
            if (v.channelName == channelName) {
                v.copy(isSubscribed = !v.isSubscribed)
            } else v
        }.toMutableList()

        shorts = shorts.map { s ->
            if (s.channelName == channelName) {
                s.copy(isSubscribed = !s.isSubscribed)
            } else s
        }.toMutableList()

        if (selectedVideo?.channelName == channelName) {
            selectedVideo = selectedVideo?.copy(isSubscribed = !selectedVideo!!.isSubscribed)
        }
    }

    fun addComment(videoId: String, commentText: String) {
        if (commentText.isBlank()) return
        val newComment = CommentItem(
            id = UUID.randomUUID().toString(),
            authorName = "You (MayyuTube Creator)",
            authorAvatarUrl = "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=100",
            text = commentText,
            timestamp = "Just now",
            likesCount = 0
        )
        videos = videos.map { v ->
            if (v.id == videoId) {
                v.comments.add(0, newComment)
                v.copy()
            } else v
        }.toMutableList()

        if (selectedVideo?.id == videoId) {
            selectedVideo = videos.find { it.id == videoId }
        }
    }

    fun uploadVideo(uri: Uri?, title: String, description: String, category: String, isShort: Boolean) {
        val newVideo = VideoItem(
            id = "user_${System.currentTimeMillis()}",
            title = if (title.isBlank()) "My MayyuTube Video" else title,
            description = if (description.isBlank()) "Uploaded from device using MayyuTube creator studio." else description,
            channelName = "You (Creator)",
            channelAvatarUrl = "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=100",
            viewsCount = "1 view",
            uploadTime = "Just now",
            duration = "0:45",
            thumbnailUrl = "https://images.unsplash.com/photo-1618761714954-0b8cd0026356?w=800",
            videoUri = uri,
            category = category,
            likesCount = 1,
            isSubscribed = false,
            isShort = isShort
        )
        if (isShort) {
            shorts.add(0, newVideo)
        } else {
            videos.add(0, newVideo)
        }
        currentScreen = "home"
    }
}
