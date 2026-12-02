package com.github.andreyasadchy.xtra.ui.player

import android.content.ComponentName
import android.content.pm.ActivityInfo
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.github.andreyasadchy.xtra.ui.login.LoginActivity
import com.github.andreyasadchy.xtra.ui.main.MainActivity
import com.github.andreyasadchy.xtra.ui.settings.SettingsActivity
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RotationPolicyDeviceTest {
    @Test
    fun browsingSettingsAndLoginAllowReversePortraitWithAutoRotate() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        assertEquals("com.github.andreyasadchy.xtra.qa", context.packageName)

        for (activity in listOf(MainActivity::class.java, SettingsActivity::class.java, LoginActivity::class.java)) {
            val info = context.packageManager.getActivityInfo(ComponentName(context, activity), 0)
            assertEquals(activity.simpleName, ActivityInfo.SCREEN_ORIENTATION_FULL_USER, info.screenOrientation)
        }
    }
}
