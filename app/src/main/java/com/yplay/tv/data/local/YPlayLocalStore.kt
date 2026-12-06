package com.yplay.tv.data.local

import android.content.Context
import com.yplay.tv.data.model.*
import org.json.JSONArray
import org.json.JSONObject

class YPlayLocalStore(context: Context) {

    private val prefs = context.applicationContext.getSharedPreferences(
        "yplay_interactive_state_v3",
        Context.MODE_PRIVATE
    )

    fun load(): YPlayAppState {
        val raw = prefs.getString("state", null)
            ?: return YPlaySeedData.defaultState

        return try {
            val json = JSONObject(raw)
            val defaults = YPlaySeedData.defaultState

            val favorites = json.optJSONArray("favorites")
                ?.toStringList() ?: defaults.favorites

            val history = json.optJSONArray("history")
                ?.toPlaybackRecords() ?: defaults.history

            val searches = json.optJSONArray("searchHistory")
                ?.toStringList() ?: defaults.searchHistory

            val sources = json.optJSONArray("sources")
                ?.toMediaSources()
                ?.takeIf { it.isNotEmpty() } ?: defaults.sources

            YPlayAppState(
                theme = json.optString("theme", defaults.theme),
                category = json.optString("category", defaults.category),
                favorites = favorites,
                history = history,
                searchHistory = searches,
                sources = sources
            )
        } catch (_: Exception) {
            defaults
        }
    }

    fun save(state: YPlayAppState) {
        val json = JSONObject().apply {
            put("theme", state.theme)
            put("category", state.category)
            put("favorites", JSONArray(state.favorites))
            put("history", JSONArray().apply {
                state.history.forEach {
                    put(JSONObject().apply {
                        put("mediaId", it.mediaId)
                        put("title", it.title)
                        put("epIdx", it.epIdx)
                        put("epTitle", it.epTitle)
                        put("currentTime", it.currentTime)
                        put("updatedAt", it.updatedAt)
                    })
                }
            })
            put("searchHistory", JSONArray(state.searchHistory))
            put("sources", JSONArray().apply {
                state.sources.forEach {
                    put(JSONObject().apply {
                        put("id", it.id)
                        put("name", it.name)
                        put("url", it.url)
                        put("type", it.type)
                        put("enabled", it.enabled)
                        put("status", it.status)
                    })
                }
            })
        }

        prefs.edit().putString("state", json.toString()).apply()
    }

    private fun JSONArray.toStringList(): List<String> =
        List(length()) { getString(it) }

    private fun JSONArray.toPlaybackRecords(): List<PlaybackRecord> =
        List(length()) { index ->
            getJSONObject(index).let {
                PlaybackRecord(
                    mediaId = it.optString("mediaId"),
                    title = it.optString("title"),
                    epIdx = it.optInt("epIdx"),
                    epTitle = it.optString("epTitle"),
                    currentTime = it.optLong("currentTime"),
                    updatedAt = it.optLong("updatedAt")
                )
            }
        }

    private fun JSONArray.toMediaSources(): List<MediaSource> =
        List(length()) { index ->
            getJSONObject(index).let {
                MediaSource(
                    id = it.optString("id"),
                    name = it.optString("name"),
                    url = it.optString("url"),
                    type = it.optString("type"),
                    enabled = it.optBoolean("enabled"),
                    status = it.optString("status")
                )
            }
        }
}
