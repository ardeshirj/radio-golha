package com.radiogolha

import org.junit.Assert.assertEquals
import org.junit.Test

class SongLibraryTest {
    @Test
    fun `builds a programme's addresses from its series and number`() {
        assertEquals("https://music.golhaprogram.com/GR_200B.mp3", audioUrl("golhaye-rangarang", "200B"))
        assertEquals(
            "https://golhaprogram.com/programs/golhaye-rangarang/200B/?utm_source=radiogolha",
            pageUrl("golhaye-rangarang", "200B"),
        )
    }
}
