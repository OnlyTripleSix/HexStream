package com.github.andreyasadchy.xtra.ui.chat

import com.github.andreyasadchy.xtra.model.chat.ChatMessage

internal object RecentChatHistory {
    const val DEFAULT_SERVICE = "https://recent-messages.robotty.de/api/v2/recent-messages/\$channel"

    fun useTwitch(preferTwitch: Boolean, hasToken: Boolean, service: String?): Boolean =
        preferTwitch && hasToken && service == DEFAULT_SERVICE

    fun rowsToPrepend(history: List<ChatMessage>, visible: List<ChatMessage>, limit: Int): List<ChatMessage> {
        var remaining = (limit - visible.size).coerceAtLeast(0)
        val seen = visible.mapNotNullTo(mutableSetOf()) { it.id?.takeIf(String::isNotBlank) }
        val rows = mutableListOf<ChatMessage>()
        for (message in history.asReversed()) {
            if (remaining == 0) break
            val id = message.id?.takeIf(String::isNotBlank)
            if (id != null && !seen.add(id)) continue
            rows.add(message)
            remaining--
            if (remaining > 0 && message.reply?.message != null) {
                rows.add(ChatMessage(type = ChatMessage.REPLY_MESSAGE, reply = message.reply, replyParent = message))
                remaining--
            }
        }
        return rows.asReversed()
    }
}
