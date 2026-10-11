/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.transsion.http.impl.q;

class q$a
extends Handler {
    private final q a;

    q$a(q q8, Looper looper) {
        super(looper);
        this.a = q8;
    }

    public void handleMessage(Message message) {
        this.a.g(message);
    }
}

