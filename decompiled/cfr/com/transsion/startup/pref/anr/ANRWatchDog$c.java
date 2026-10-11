/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.pref.anr;

import android.util.Log;
import com.transsion.startup.pref.anr.ANRWatchDog$f;

class ANRWatchDog$c
implements ANRWatchDog$f {
    ANRWatchDog$c() {
    }

    public void a(InterruptedException object) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Interrupted: ");
        object = ((Throwable)object).getMessage();
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        Log.w("ANRWatchdog", (String)object);
    }
}

