/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.utils;

import android.os.Handler;
import android.os.Message;

class ToastUtil$a
extends Handler {
    private Handler a;

    ToastUtil$a(Handler handler) {
        this.a = handler;
    }

    public void dispatchMessage(Message message) {
        try {
            super.dispatchMessage(message);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void handleMessage(Message message) {
        this.a.handleMessage(message);
    }
}

