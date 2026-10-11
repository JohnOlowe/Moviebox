/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.al;

import android.content.Context;
import com.transsion.al.ka.KaManager;
import com.transsion.mb.config.manager.ConfigBean;
import sm.f;

public class KeepAliveHelper {
    public static final int AL_ERROR_COUNT = 2;
    public static final int AL_ERROR_TIME_MIN = 3;
    public static final String KEY_AL_CUR_START_COUNT = "KEY_AL_CUR_START_COUNT";
    public static final String KEY_AL_LAST_START_TIME = "KEY_AL_LAST_START_TIME";
    public static final String KEY_CLOSE_ALIVE_CURRENT = "key_close_alive_current";
    public static final String KEY_IS_ALIVE_PROCESS_START = "KEY_IS_ALIVE_PROCESS_START";
    public static final String KEY_IS_MAIN_PROCESS_START = "KEY_IS_MAIN_PROCESS_START";

    public static void init(Context context) {
        boolean bl;
        Object object = f.c.a();
        String string2 = "keyAliveOff";
        if ((object = ((f)object).c(string2, false)) == null || !(bl = (string2 = "1").equals(object = ((ConfigBean)object).getValue()))) {
            KaManager.init(context);
        }
    }
}

