package com.example.data

object Repository {
    val sampleVideos = mutableListOf(
        VideoItem(
            id = "v1",
            title = "Building Jetpack Compose Apps with Material 3 in 2027",
            description = "Learn how to build stunning, modern Android applications using Jetpack Compose, Material Design 3, and Kotlin Coroutines. Complete deep dive into advanced layouts and state management.",
            channelName = "Android Developer Studio",
            channelAvatarUrl = "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=100",
            viewsCount = "142K views",
            uploadTime = "2 days ago",
            duration = "14:25",
            thumbnailUrl = "https://images.unsplash.com/photo-1618761714954-0b8cd0026356?w=800",
            category = "Tech",
            likesCount = 12400,
            isSubscribed = true,
            comments = mutableListOf(
                CommentItem("c1", "CodeMaster", "https://images.unsplash.com/photo-1570295999919-56ceb5ecca61?w=100", "This tutorial cleared up so many things about state hoisting! Thank you.", "1 day ago", 342),
                CommentItem("c2", "Sarah Dev", "https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=100", "Material 3 dynamic color looks incredible here.", "18 hours ago", 129)
            )
        ),
        VideoItem(
            id = "v2",
            title = "Lo-Fi Beats to Relax / Code / Study to 🎧",
            description = "Relaxing lofi hip hop radio - live beats to study/code/relax to. Created with cozy vibes.",
            channelName = "Lofi Radio Official",
            channelAvatarUrl = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=100",
            viewsCount = "2.1M views",
            uploadTime = "Streaming live",
            duration = "LIVE",
            thumbnailUrl = "https://images.unsplash.com/photo-1518609878373-06d740f60d8b?w=800",
            category = "Music",
            likesCount = 98000,
            isSubscribed = false,
            comments = mutableListOf(
                CommentItem("c3", "ChillStudent", "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=100", "Been listening to this stream for 3 hours straight while debugging.", "3 hours ago", 54)
            )
        ),
        VideoItem(
            id = "v3",
            title = "Cyberpunk 2077 Next-Gen Gameplay Walkthrough [4K 60FPS]",
            description = "Maximum settings ray tracing walkthrough exploring Night City streets.",
            channelName = "GameZone X",
            channelAvatarUrl = "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=100",
            viewsCount = "890K views",
            uploadTime = "1 week ago",
            duration = "22:10",
            thumbnailUrl = "https://images.unsplash.com/photo-1542751371-adc38448a05e?w=800",
            category = "Gaming",
            likesCount = 45000,
            isSubscribed = true,
            comments = mutableListOf(
                CommentItem("c4", "GamerPro", "https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=100", "The lighting in this district is next level!", "4 days ago", 880)
            )
        ),
        VideoItem(
            id = "v4",
            title = "Top 10 Breakthrough AI Innovations of the Year",
            description = "Exploring cutting-edge multimodal AI agents, quantum computing leaps, and autonomous robotics.",
            channelName = "Future Tech Daily",
            channelAvatarUrl = "https://images.unsplash.com/photo-1522075469751-3a6694fb2f61?w=100",
            viewsCount = "450K views",
            uploadTime = "3 days ago",
            duration = "11:40",
            thumbnailUrl = "https://images.unsplash.com/photo-1485827404703-89b55fcc595e?w=800",
            category = "Tech",
            likesCount = 31000,
            isSubscribed = false,
            comments = mutableListOf()
        ),
        VideoItem(
            id = "v5",
            title = "Epic Cinematic Travel Vlog: Exploring Kyoto & Tokyo",
            description = "A visual journey through ancient temples, neon streets, and hidden ramen shops in Japan.",
            channelName = "Wanderlust Diaries",
            channelAvatarUrl = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=100",
            viewsCount = "1.2M views",
            uploadTime = "5 days ago",
            duration = "18:50",
            thumbnailUrl = "https://images.unsplash.com/photo-1503899036084-c55cdd92da26?w=800",
            category = "Podcasts",
            likesCount = 82000,
            isSubscribed = true,
            comments = mutableListOf()
        )
    )

    val sampleShorts = mutableListOf(
        VideoItem(
            id = "s1",
            title = "Quick Kotlin Tip: Scope Functions Explained in 30 Seconds! ⚡",
            description = "Master let, run, with, apply, and also in Kotlin.",
            channelName = "Android Developer Studio",
            channelAvatarUrl = "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?w=100",
            viewsCount = "45K",
            uploadTime = "1 day ago",
            duration = "0:30",
            thumbnailUrl = "https://images.unsplash.com/photo-1555066931-4365d14bab8c?w=600",
            category = "Tech",
            likesCount = 5200,
            isShort = true
        ),
        VideoItem(
            id = "s2",
            title = "Insane Gaming Clutch Moment! 🎮🔥",
            description = "1v4 comeback in the final round.",
            channelName = "GameZone X",
            channelAvatarUrl = "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=100",
            viewsCount = "120K",
            uploadTime = "2 days ago",
            duration = "0:45",
            thumbnailUrl = "https://images.unsplash.com/photo-1511512578047-dfb367046420?w=600",
            category = "Gaming",
            likesCount = 18900,
            isShort = true
        ),
        VideoItem(
            id = "s3",
            title = "Cozy Coffee Brewing Aesthetic ☕✨",
            description = "Pour over morning routine.",
            channelName = "Wanderlust Diaries",
            channelAvatarUrl = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=100",
            viewsCount = "89K",
            uploadTime = "3 days ago",
            duration = "0:28",
            thumbnailUrl = "https://images.unsplash.com/photo-1495474472287-4d71bcdd2085?w=600",
            category = "Podcasts",
            likesCount = 9400,
            isShort = true
        )
    )
}
