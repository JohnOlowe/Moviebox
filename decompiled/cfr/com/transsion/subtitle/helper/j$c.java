/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.helper;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.transsion.subtitle.R$id;
import com.transsion.subtitle.helper.j;
import kotlin.jvm.internal.Intrinsics;

public final class j$c
extends Handler {
    final /* synthetic */ j a;

    j$c(j j8, Looper looper) {
        this.a = j8;
        super(looper);
    }

    public void handleMessage(Message message) {
        String string2 = "msg";
        Intrinsics.h(message, string2);
        super.handleMessage(message);
        int n8 = message.what;
        int n9 = message.arg1;
        int n10 = 1;
        if (n8 == n10) {
            j j8 = this.a;
            int n11 = R$id.iv_sync_adjust_plus;
            if (n9 != n11) {
                n10 = 0;
            }
            j.j(j8, n10 != 0);
            n9 = message.arg1;
            int n12 = message.arg2;
            message = this.obtainMessage(n8, n9, n12);
            long l8 = 100;
            this.sendMessageDelayed(message, l8);
        }
    }
}

