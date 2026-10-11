/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.core.DownloadResponseImpl;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadResponseImpl$b
extends Handler {
    final /* synthetic */ DownloadResponseImpl a;

    DownloadResponseImpl$b(DownloadResponseImpl downloadResponseImpl, Looper looper) {
        this.a = downloadResponseImpl;
        super(looper);
    }

    public void handleMessage(Message message) {
        Object object;
        Intrinsics.h(message, "msg");
        super.handleMessage(message);
        Object object2 = message.obj;
        if (object2 != null) {
            object = "null cannot be cast to non-null type com.transsion.baselib.db.download.DownloadBean";
            Intrinsics.f(object2, (String)object);
            object2 = (DownloadBean)object2;
        } else {
            object2 = null;
        }
        if (object2 == null) {
            return;
        }
        object = this.a;
        int n8 = message.what;
        int n9 = message.arg1;
        int n10 = 1;
        if (n9 != n10) {
            n10 = 0;
        }
        DownloadResponseImpl.f((DownloadResponseImpl)object, (DownloadBean)object2, n8, n10 != 0);
    }
}

