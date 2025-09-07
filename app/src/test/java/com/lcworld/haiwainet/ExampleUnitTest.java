package com.lcworld.haiwainet;


import android.content.Context;

import static com.aliyun.common.utils.Assert.assertEquals;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */

@MediumTest
@RunWith(AndroidJUnit4.class)
public class ExampleUnitTest {
    @Test
    public void useAppContext() throws Exception {
        // Context of the app under test.
        Context appContext = InstrumentationRegistry.getTargetContext();

        assertEquals("uuch.com.Android_activityanim", appContext.getPackageName());
    }
}