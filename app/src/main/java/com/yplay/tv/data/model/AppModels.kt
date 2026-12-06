package com.yplay.tv.data.model

data class YPlayEpisode(
    val title: String,
    val url: String
)

data class YPlayMedia(
    val id: String,
    val title: String,
    val category: String,
    val year: String,
    val badge: String,
    val gradient: String,
    val region: String,
    val actors: String,
    val synopsis: String,
    val episodes: List<YPlayEpisode>
)

data class PlaybackRecord(
    val mediaId: String,
    val title: String,
    val epIdx: Int,
    val epTitle: String,
    val currentTime: Long,
    val updatedAt: Long
)

data class MediaSource(
    val id: String,
    val name: String,
    val url: String,
    val type: String,
    val enabled: Boolean,
    val status: String
)

data class YPlayAppState(
    val theme: String = "system",
    val category: String = "全部精选",
    val favorites: List<String> = listOf("m1", "m4"),
    val history: List<PlaybackRecord> = emptyList(),
    val searchHistory: List<String> = listOf("星际", "悬疑", "动画"),
    val sources: List<MediaSource> = emptyList()
)

object YPlaySeedData {

    val categories = listOf(
        "全部精选", "电影", "电视剧", "综艺", "动漫"
    )

    val defaultState = YPlayAppState(
        history = listOf(
            PlaybackRecord(
                mediaId = "m1",
                title = "星际回响",
                epIdx = 0,
                epTitle = "正片完整版",
                currentTime = 42,
                updatedAt = System.currentTimeMillis() - 3600000
            )
        ),
        sources = listOf(
            MediaSource(
                "s1", "高清主源 (CMS)",
                "https://example.com/api.php/provide/vod/",
                "CMS JSON", true, "连接正常"
            ),
            MediaSource(
                "s2", "极速备用源 (Spider)",
                "https://spider.example.net/rule.json",
                "Spider 规则", true, "连接正常"
            ),
            MediaSource(
                "s3", "4K 蓝光扩展源",
                "https://4k.example.org/vod/json",
                "自定义扩展", false, "未测试"
            )
        )
    )

    val media = listOf(
        YPlayMedia(
            "m1", "星际回响", "电影", "2026", "4K HDR",
            "linear-gradient(135deg, #1e293b 0%, #0f172a 100%)",
            "科幻 · 冒险", "林远航、苏晚星、周默",
            "深空勘测船“回响号”在边缘星域捕获到来自千年前的规律脉冲，船员必须在跃迁窗口关闭前揭开信号背后的真相。",
            listOf(
                YPlayEpisode(
                    "正片完整版",
                    "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4"
                )
            )
        ),
        YPlayMedia(
            "m2", "静默深渊", "电视剧", "2026", "更新至12集",
            "linear-gradient(135deg, #27272a 0%, #18181b 100%)",
            "悬疑 · 剧情", "陈屿、陆清禾",
            "一座海岛气象站连续收到失踪科考队的加密日志，随着潮汐涨落，尘封十年的秘密逐渐浮出水面。",
            listOf(
                YPlayEpisode("第01集", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerEscapes.mp4"),
                YPlayEpisode("第02集", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerFun.mp4"),
                YPlayEpisode("第03集", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerJoy.mp4")
            )
        ),
        YPlayMedia(
            "m3", "光年之外的信", "电影", "2025", "豆瓣 8.8",
            "linear-gradient(135deg, #334155 0%, #1e1b4b 100%)",
            "剧情 · 奇幻", "许知夏、顾言",
            "在时间流速差异显著的轨道站中，两封跨越数年的信件将彼此的生活重新连接。",
            listOf(
                YPlayEpisode("正片完整版", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerMeltdowns.mp4")
            )
        ),
        YPlayMedia(
            "m4", "云端造物主", "动漫", "2026", "全16集",
            "linear-gradient(135deg, #1f2937 0%, #111827 100%)",
            "动画 · 赛博", "阿澈、零",
            "悬浮都市的年轻修复师在清理旧日算力塔时，唤醒了一位拥有记忆碎片的人工智能向导。",
            listOf(
                YPlayEpisode("第01集", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4"),
                YPlayEpisode("第02集", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/TearsOfSteel.mp4")
            )
        ),
        YPlayMedia(
            "m5", "极昼音乐会", "综艺", "2026", "杜比视界",
            "linear-gradient(135deg, #292524 0%, #1c1917 100%)",
            "音乐 · 纪实", "多位独立音乐人",
            "在北纬高地极昼时分的自然剧场中，音乐人与环境声场展开即兴对话。",
            listOf(
                YPlayEpisode("上篇", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/WeAreGoingOnBullrun.mp4"),
                YPlayEpisode("下篇", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/SubaruOutbackOnStreetAndDirt.mp4")
            )
        ),
        YPlayMedia(
            "m6", "暗巷侦探社", "电视剧", "2025", "完结",
            "linear-gradient(135deg, #1e293b 0%, #18181b 100%)",
            "推理 · 都市", "沈北、乔安",
            "老城区巷弄里的微型事务所，专门处理警方尚未立案却充满疑点的委托事件。",
            listOf(
                YPlayEpisode("第01集", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4"),
                YPlayEpisode("第02集", "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerEscapes.mp4")
            )
        )
    )
}
