package com.yplay.tv

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFFF4F5F8)
private val MainText = Color(0xFF111318)
private val SubText = Color(0xFF777B84)

private data class MediaItem(
    val title: String,
    val meta: String,
    val badge: String,
    val colors: List<Color>
)

private val mediaItems = listOf(
    MediaItem("星际回响", "2026 · 电影", "4K HDR", listOf(Color(0xFF536273), Color(0xFF111722))),
    MediaItem("静默深渊", "2026 · 电视剧", "更新至12集", listOf(Color(0xFF555453), Color(0xFF111111))),
    MediaItem("光年之外的信", "2025 · 电影", "豆瓣 8.8", listOf(Color(0xFF59617A), Color(0xFF151624))),
    MediaItem("云端造物主", "2026 · 动漫", "全16集", listOf(Color(0xFF536273), Color(0xFF111722))),
    MediaItem("极昼音乐会", "2026 · 综艺", "杜比视界", listOf(Color(0xFF5A5550), Color(0xFF171513))),
    MediaItem("暗巷侦探社", "2025 · 电视剧", "完结", listOf(Color(0xFF536273), Color(0xFF111722)))
)

@Composable
fun NativeHomeScreen() {
    var tab by remember { mutableIntStateOf(0) }
    var category by remember { mutableStateOf("全部精选") }
    val categories = listOf("全部精选", "电影", "电视剧", "综艺", "动漫")
    val list = if (category == "全部精选") mediaItems
        else mediaItems.filter { it.meta.contains(category) }

    Box(
        Modifier.fillMaxSize().background(
            Brush.linearGradient(listOf(Bg, Color(0xFFF1F3F8), Bg))
        )
    ) {
        Column(Modifier.fillMaxSize()) {
            if (tab == 0) {
                Row(
                    Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    GlassPill {
                        Text("Y PLAY", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 2.4.sp, color = MainText)
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        HeaderButton(Icons.Outlined.Search, "搜索")
                        HeaderButton(Icons.Outlined.FavoriteBorder, "收藏")
                    }
                }

                Row(
                    Modifier.fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(start = 20.dp, end = 20.dp, top = 18.dp, bottom = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categories.forEach { item ->
                        val selected = item == category
                        val color by animateColorAsState(
                            if (selected) Color.White.copy(alpha = 0.9f) else Color.Transparent,
                            label = "category"
                        )
                        Box(
                            Modifier.clip(CircleShape)
                                .background(color)
                                .then(if (selected) Modifier.border(1.dp, Color.White, CircleShape) else Modifier)
                                .clickable { category = item }
                                .padding(horizontal = 16.dp, vertical = 9.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(item, color = if (selected) MainText else SubText,
                                fontSize = 13.sp,
                                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium)
                        }
                    }
                }

                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 116.dp),
                    horizontalArrangement = Arrangement.spacedBy(11.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(list) { Poster(it) }
                }
            } else {
                Column(
                    Modifier.fillMaxSize().padding(horizontal = 20.dp).padding(top = 54.dp, bottom = 110.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    ProfileGroup(listOf("影视源管理" to "2 个已启用", "我的收藏" to "2 部", "播放历史" to "1 条记录"))
                    ProfileGroup(listOf("主题外观" to "日间模式", "清理缓存" to "释放空间"))
                    ProfileGroup(listOf("关于 Y Play" to "v1.0.0"))
                }
            }
        }

        Row(
            Modifier.align(Alignment.BottomCenter).padding(bottom = 20.dp)
                .clip(CircleShape).background(Color.White.copy(alpha = 0.48f))
                .border(1.dp, Color.White, CircleShape).padding(5.dp)
        ) {
            NavItem(0, tab, Icons.Outlined.GridView, "影视") { tab = it }
            NavItem(1, tab, Icons.Outlined.PersonOutline, "我的") { tab = it }
        }
    }
}

@Composable
private fun Poster(item: MediaItem) {
    Column {
        Box(
            Modifier.fillMaxWidth().aspectRatio(0.71f)
                .clip(RoundedCornerShape(18.dp))
                .background(Brush.linearGradient(item.colors))
                .border(1.dp, Color.White.copy(alpha = 0.4f), RoundedCornerShape(18.dp))
        ) {
            Box(Modifier.fillMaxSize().background(
                Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.08f), Color.Transparent, Color.Black.copy(alpha = 0.75f)))
            ))
            Text(item.badge, Modifier.align(Alignment.TopStart).padding(9.dp)
                .clip(RoundedCornerShape(9.dp)).background(Color(0x99131820))
                .border(1.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(9.dp))
                .padding(horizontal = 7.dp, vertical = 3.dp),
                color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.SemiBold)
            Text(item.title, Modifier.align(Alignment.BottomStart).padding(10.dp),
                color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold,
                maxLines = 2, overflow = TextOverflow.Ellipsis)
        }
        Text(item.title, Modifier.padding(top = 7.dp), color = MainText,
            fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
            maxLines = 1, overflow = TextOverflow.Ellipsis)
        Text(item.meta, Modifier.padding(top = 2.dp), color = SubText,
            fontSize = 11.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

@Composable
private fun GlassPill(content: @Composable RowScope.() -> Unit) {
    Row(
        Modifier.height(36.dp).clip(CircleShape)
            .background(Color.White.copy(alpha = 0.4f))
            .border(1.dp, Color.White, CircleShape)
            .padding(horizontal = 15.dp),
        verticalAlignment = Alignment.CenterVertically,
        content = content
    )
}

@Composable
private fun HeaderButton(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String) {
    Box(
        Modifier.size(46.dp).clip(CircleShape)
            .background(Color.White.copy(alpha = 0.35f))
            .border(1.dp, Color.White, CircleShape).clickable { },
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, contentDescription = label, tint = MainText, modifier = Modifier.size(25.dp))
    }
}

@Composable
private fun NavItem(
    index: Int, selected: Int,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String, onClick: (Int) -> Unit
) {
    val active = index == selected
    Column(
        Modifier.width(96.dp).height(54.dp).clip(CircleShape)
            .background(if (active) Color.White.copy(alpha = 0.8f) else Color.Transparent)
            .clickable { onClick(index) },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(icon, contentDescription = label,
            tint = if (active) MainText else SubText, modifier = Modifier.size(22.dp))
        Text(label, color = if (active) MainText else SubText,
            fontSize = 11.sp, fontWeight = if (active) FontWeight.SemiBold else FontWeight.Normal)
    }
}

@Composable
private fun ProfileGroup(rows: List<Pair<String, String>>) {
    Column(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp))
            .background(Color.White.copy(alpha = 0.22f))
            .border(1.dp, Color.White, RoundedCornerShape(24.dp))
            .padding(horizontal = 16.dp, vertical = 4.dp)
    ) {
        rows.forEach { row ->
            Row(
                Modifier.fillMaxWidth().height(76.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(row.first, color = MainText, fontSize = 15.sp, fontWeight = FontWeight.Medium)
                Text(row.second, color = SubText, fontSize = 14.sp)
            }
        }
    }
}
