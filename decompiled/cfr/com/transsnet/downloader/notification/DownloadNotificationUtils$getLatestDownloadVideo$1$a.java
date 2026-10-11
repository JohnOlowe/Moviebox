/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.notification;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.notification.DownloadNotificationUtils;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class DownloadNotificationUtils$getLatestDownloadVideo$1$a
implements c {
    public static final DownloadNotificationUtils$getLatestDownloadVideo$1$a a;

    static {
        DownloadNotificationUtils$getLatestDownloadVideo$1$a downloadNotificationUtils$getLatestDownloadVideo$1$a;
        a = downloadNotificationUtils$getLatestDownloadVideo$1$a = new DownloadNotificationUtils$getLatestDownloadVideo$1$a();
    }

    DownloadNotificationUtils$getLatestDownloadVideo$1$a() {
    }

    public final Object a(DownloadBean downloadBean, Continuation object) {
        if (downloadBean != null) {
            object = DownloadNotificationUtils.a;
            DownloadNotificationUtils.k((DownloadNotificationUtils)object, downloadBean);
        }
        return Unit.a;
    }
}

