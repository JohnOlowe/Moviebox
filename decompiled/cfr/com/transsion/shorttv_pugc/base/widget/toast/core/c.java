/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.toast.core;

import android.os.Handler;
import android.os.Message;
import android.view.WindowManager;
import kotlin.jvm.internal.Intrinsics;

public final class c
extends Handler {
    private final Handler a;

    public c(Handler handler) {
        Intrinsics.h(handler, "mHandler");
        this.a = handler;
    }

    public void handleMessage(Message message) {
        block4: {
            WindowManager.BadTokenException badTokenException2;
            block6: {
                Object object = "msg";
                Intrinsics.h(message, (String)object);
                object = this.a;
                try {
                    ((Handler)object).handleMessage(message);
                    break block4;
                }
                catch (IllegalStateException illegalStateException) {
                }
                catch (WindowManager.BadTokenException badTokenException2) {
                    break block6;
                }
                illegalStateException.printStackTrace();
                break block4;
            }
            badTokenException2.printStackTrace();
        }
    }
}

