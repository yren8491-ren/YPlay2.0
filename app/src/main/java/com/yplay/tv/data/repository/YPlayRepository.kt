package com.yplay.tv.data.repository

import android.content.Context
import com.yplay.tv.data.local.YPlayLocalStore
import com.yplay.tv.data.model.*

class YPlayRepository(context: Context) {

    private val store = YPlayLocalStore(context)

    @Volatile
    private var currentState = store.load()

    @Synchronized
    fun getState(): YPlayAppState = currentState

    @Synchronized
    private fun update(
        transform: (YPlayAppState) -> YPlayAppState
    ): YPlayAppState {
        currentState = transform(currentState)
        store.save(currentState)
        return currentState
    }

    fun getMedia(): List<YPlayMedia> = YPlaySeedData.media

    fun getMediaById(id: String): YPlayMedia? =
        YPlaySeedData.media.find { it.id == id }

    @Synchronized
    fun toggleFavorite(mediaId: String): YPlayAppState =
        update { state ->
            val favorites = if (mediaId in state.favorites) {
                state.favorites - mediaId
            } else {
                state.favorites + mediaId
            }
            state.copy(favorites = favorites)
        }

    fun isFavorite(mediaId: String): Boolean =
        mediaId in getState().favorites

    fun getFavorites(): List<YPlayMedia> {
        val ids = getState().favorites.toSet()
        return YPlaySeedData.media.filter { it.id in ids }
    }

    @Synchronized
    fun addSearchHistory(keyword: String): YPlayAppState {
        val value = keyword.trim()
        if (value.isEmpty()) return getState()

        return update { state ->
            state.copy(
                searchHistory = (listOf(value) +
                    state.searchHistory.filterNot { it == value }
                ).take(10)
            )
        }
    }

    @Synchronized
    fun clearSearchHistory(): YPlayAppState =
        update { it.copy(searchHistory = emptyList()) }

    fun search(keyword: String): List<YPlayMedia> {
        val query = keyword.trim()
        if (query.isEmpty()) return emptyList()

        return YPlaySeedData.media.filter { media ->
            media.title.contains(query, ignoreCase = true) ||
            media.category.contains(query, ignoreCase = true) ||
            media.actors.contains(query, ignoreCase = true) ||
            media.region.contains(query, ignoreCase = true)
        }
    }

    @Synchronized
    fun savePlayback(record: PlaybackRecord): YPlayAppState =
        update { state ->
            state.copy(
                history = listOf(record) +
                    state.history.filterNot {
                        it.mediaId == record.mediaId &&
                        it.epIdx == record.epIdx
                    }
            )
        }

    fun getHistory(): List<PlaybackRecord> =
        getState().history.sortedByDescending { it.updatedAt }

    @Synchronized
    fun clearHistory(): YPlayAppState =
        update { it.copy(history = emptyList()) }

    @Synchronized
    fun addSource(source: MediaSource): YPlayAppState =
        update { state ->
            state.copy(
                sources = state.sources.filterNot {
                    it.id == source.id
                } + source
            )
        }

    @Synchronized
    fun updateSource(source: MediaSource): YPlayAppState =
        update { state ->
            state.copy(
                sources = state.sources.map {
                    if (it.id == source.id) source else it
                }
            )
        }

    @Synchronized
    fun removeSource(sourceId: String): YPlayAppState =
        update { state ->
            state.copy(
                sources = state.sources.filterNot {
                    it.id == sourceId
                }
            )
        }

    @Synchronized
    fun setCategory(category: String): YPlayAppState =
        update { it.copy(category = category) }

    @Synchronized
    fun setTheme(theme: String): YPlayAppState =
        update { it.copy(theme = theme) }
}
