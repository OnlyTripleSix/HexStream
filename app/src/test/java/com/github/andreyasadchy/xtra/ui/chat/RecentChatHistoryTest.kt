package com.github.andreyasadchy.xtra.ui.chat

import com.github.andreyasadchy.xtra.model.chat.ChatMessage
import com.github.andreyasadchy.xtra.model.chat.Reply
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class RecentChatHistoryTest {
    @Test
    fun twitchHistoryRequiresPreferenceTokenAndDefaultService() {
        val service = RecentChatHistory.DEFAULT_SERVICE
        assertTrue(RecentChatHistory.useTwitch(true, true, service))
        assertFalse(RecentChatHistory.useTwitch(false, true, service))
        assertFalse(RecentChatHistory.useTwitch(true, false, service))
        assertFalse(RecentChatHistory.useTwitch(true, true, "https://example.com/history"))
        assertFalse(RecentChatHistory.useTwitch(true, true, ""))
    }

    @Test
    fun filtersLiveOverlapAndRepeatedHistoryBeforeTakingNewestRows() {
        val duplicate = ChatMessage(id = "history")
        val newer = ChatMessage(id = "history", message = "newer copy")
        val oldest = ChatMessage(id = "oldest")
        val live = ChatMessage(id = "live")

        assertEquals(
            listOf(oldest, newer),
            RecentChatHistory.rowsToPrepend(listOf(oldest, duplicate, newer, live), listOf(live), 3),
        )
        assertEquals(emptyList<ChatMessage>(), RecentChatHistory.rowsToPrepend(listOf(newer), listOf(live), 1))
    }

    @Test
    fun replyPreviewFitsBeforeItsMessageAndNeverTakesTheLastSlotAlone() {
        val reply = ChatMessage(id = "reply", reply = Reply(message = "original message"))
        val rows = RecentChatHistory.rowsToPrepend(listOf(reply), emptyList(), 2)
        assertEquals(ChatMessage.REPLY_MESSAGE, rows.first().type)
        assertSame(reply, rows.first().replyParent)
        assertSame(reply, rows.last())
        assertEquals(listOf(reply), RecentChatHistory.rowsToPrepend(listOf(reply), emptyList(), 1))
    }
}
