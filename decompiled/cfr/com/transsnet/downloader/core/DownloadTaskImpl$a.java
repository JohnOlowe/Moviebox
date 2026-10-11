/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.core.DownloadTaskImpl;
import com.transsnet.downloader.core.c;
import com.transsnet.downloader.core.thread.DownloadExecutor;
import com.transsnet.downloader.core.thread.DownloadRunnable;
import com.transsnet.downloader.core.thread.f;
import com.transsnet.downloader.proxy.b;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class DownloadTaskImpl$a
implements com.transsnet.downloader.proxy.c {
    final /* synthetic */ DownloadBean a;
    final /* synthetic */ DownloadTaskImpl b;
    final /* synthetic */ oy.c c;

    DownloadTaskImpl$a(DownloadBean downloadBean, DownloadTaskImpl downloadTaskImpl, oy.c c9) {
        this.a = downloadBean;
        this.b = downloadTaskImpl;
        this.c = c9;
    }

    public static /* synthetic */ Unit b(f f9, DownloadTaskImpl downloadTaskImpl, DownloadRange downloadRange, int n8, oy.c c9, DownloadBean downloadBean, DownloadRange downloadRange2) {
        return DownloadTaskImpl$a.c(f9, downloadTaskImpl, downloadRange, n8, c9, downloadBean, downloadRange2);
    }

    private static final Unit c(f f9, DownloadTaskImpl downloadTaskImpl, DownloadRange downloadRange, int n8, oy.c c9, DownloadBean downloadBean, DownloadRange downloadRange2) {
        DownloadRunnable downloadRunnable;
        f9.removeBreakCallback();
        ((ArrayList)DownloadTaskImpl.l(downloadTaskImpl)).remove(f9);
        a$a a$a = lg.a.a;
        a$a.v(a$a, "DownloadThread", "beak success, start new thread", false, 4, null);
        boolean bl = true;
        Object object = downloadRange;
        downloadRange.setDownloading(bl);
        Object object2 = DownloadTaskImpl.m(downloadTaskImpl);
        c c10 = DownloadTaskImpl.k(downloadTaskImpl);
        Object object3 = downloadRunnable;
        Object object4 = downloadRange;
        int n9 = n8;
        downloadRunnable = new DownloadRunnable(downloadRange, (b)object2, n8, c10, c9, downloadBean, downloadTaskImpl);
        ((ArrayList)DownloadTaskImpl.l(downloadTaskImpl)).add(downloadRunnable);
        object3 = null;
        if (downloadRange2 != null) {
            int n10 = downloadRange2.getRangeId();
            object4 = n10;
        } else {
            boolean bl2 = false;
            object4 = null;
        }
        if (downloadRange2 != null) {
            long l8 = downloadRange2.getStart();
            object2 = l8;
        } else {
            object2 = null;
        }
        if (downloadRange2 != null) {
            long l9 = downloadRange2.getEnd();
            object3 = l9;
        }
        n9 = downloadRange.getRangeId();
        long l10 = downloadRange.getStart();
        long l11 = downloadRange.getEnd();
        object = new StringBuilder();
        ((StringBuilder)object).append("download&play start new thread,oldRangeId:");
        ((StringBuilder)object).append(object4);
        ((StringBuilder)object).append(",start:");
        ((StringBuilder)object).append(object2);
        object4 = ",end:";
        ((StringBuilder)object).append((String)object4);
        ((StringBuilder)object).append(object3);
        ((StringBuilder)object).append(", rangeId: ");
        ((StringBuilder)object).append(n9);
        ((StringBuilder)object).append(", start:");
        ((StringBuilder)object).append(l10);
        ((StringBuilder)object).append((String)object4);
        ((StringBuilder)object).append(l11);
        object3 = ((StringBuilder)object).toString();
        a$a.u("download", (String)object3, bl);
        DownloadExecutor.a.b().e(downloadRunnable);
        return Unit.a;
    }

    public void a(String object, int n8, DownloadRange downloadRange, DownloadRange downloadRange2) {
        Intrinsics.h(downloadRange2, "range");
        Object object2 = this.a.getResourceId();
        boolean bl = Intrinsics.c(object, object2);
        if (!bl) {
            return;
        }
        bl = downloadRange2.isRangeDownloadSuccess();
        if (bl) {
            return;
        }
        object = (ArrayList)DownloadTaskImpl.l(this.b);
        bl = ((ArrayList)object).isEmpty();
        if (bl) {
            return;
        }
        object = (ArrayList)DownloadTaskImpl.l(this.b);
        int n9 = ((ArrayList)DownloadTaskImpl.l(this.b)).size() + -1;
        object = ((ArrayList)object).get(n9);
        Intrinsics.g(object, "get(...)");
        object = (f)object;
        DownloadTaskImpl downloadTaskImpl = this.b;
        oy.c c9 = this.c;
        DownloadBean downloadBean = this.a;
        object2 = new com.transsnet.downloader.core.f((f)object, downloadTaskImpl, downloadRange2, n8, c9, downloadBean, downloadRange);
        object.pause((Function0)object2);
    }
}

