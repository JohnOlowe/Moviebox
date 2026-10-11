/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.spwaitkiller;

import android.util.Log;
import com.transsion.spwaitkiller.UnExpectExceptionCatcher;
import kotlin.text.StringsKt;

public final class SpWaitKiller$1
implements UnExpectExceptionCatcher {
    SpWaitKiller$1() {
    }

    public void onException(Throwable object) {
        object = Log.getStackTraceString((Throwable)object);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("catch Exception ");
        stringBuilder.append((String)object);
        object = StringsKt.n(stringBuilder.toString());
        Log.e("SpWaitKillerException", (String)object);
    }
}

