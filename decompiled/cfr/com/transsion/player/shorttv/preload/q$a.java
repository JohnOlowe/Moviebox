/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.shorttv.preload;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import kotlin.jvm.internal.Intrinsics;

public final class q$a
extends Handler {
    q$a(Looper looper) {
        super(looper);
    }

    public void dispatchMessage(Message message) {
        String string2 = "msg";
        Intrinsics.h(message, string2);
        try {
            super.dispatchMessage(message);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}

