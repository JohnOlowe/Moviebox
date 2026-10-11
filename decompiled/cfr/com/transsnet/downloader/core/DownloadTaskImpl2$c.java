/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.core.DownloadTaskImpl2;
import com.transsnet.downloader.core.h;
import com.transsnet.downloader.core.thread.f;
import com.transsnet.downloader.proxy.c;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;

public final class DownloadTaskImpl2$c
implements c {
    final /* synthetic */ DownloadTaskImpl2 a;

    DownloadTaskImpl2$c(DownloadTaskImpl2 downloadTaskImpl2) {
        this.a = downloadTaskImpl2;
    }

    public static /* synthetic */ Unit b(f f9, DownloadTaskImpl2 downloadTaskImpl2, DownloadRange downloadRange, DownloadRange downloadRange2, int n8) {
        return DownloadTaskImpl2$c.c(f9, downloadTaskImpl2, downloadRange, downloadRange2, n8);
    }

    private static final Unit c(f f9, DownloadTaskImpl2 downloadTaskImpl2, DownloadRange downloadRange, DownloadRange downloadRange2, int n8) {
        Long l8;
        f9.removeBreakCallback();
        Object object = DownloadTaskImpl2.l(downloadTaskImpl2);
        Object object2 = f9;
        object.remove(f9);
        object = lg.a.a;
        int n9 = 4;
        Long l9 = null;
        String string2 = "DownloadThread";
        int n10 = 0;
        Object object3 = null;
        object2 = object;
        a$a.v((a$a)object, string2, "beak success, start new thread", false, n9, null);
        object2 = DownloadTaskImpl2.i(downloadTaskImpl2);
        long l10 = ((DownloadBean)object2).getProgress();
        Long l11 = null;
        if (downloadRange != null) {
            n10 = downloadRange.getRangeId();
            object3 = n10;
        } else {
            n10 = 0;
            object3 = null;
        }
        if (downloadRange != null) {
            long l12 = downloadRange.getStart();
            l8 = l12;
        } else {
            n9 = 0;
            l8 = null;
        }
        if (downloadRange != null) {
            long l13 = downloadRange.getEnd();
            l9 = l13;
        } else {
            l9 = null;
        }
        if (downloadRange != null) {
            long l14 = downloadRange.getProgress();
            l11 = l14;
        }
        int n11 = downloadRange2.getRangeId();
        long l15 = downloadRange2.getStart();
        long l16 = downloadRange2.getEnd();
        long l17 = downloadRange2.getProgress();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("download&play start new thread, totalProgress = ");
        stringBuilder.append(l10);
        stringBuilder.append("\n                        oldRangeId:");
        stringBuilder.append(object3);
        object2 = ", start:";
        stringBuilder.append((String)object2);
        stringBuilder.append(l8);
        string2 = ", end:";
        stringBuilder.append(string2);
        stringBuilder.append(l9);
        object3 = ", progress:";
        stringBuilder.append((String)object3);
        stringBuilder.append(l11);
        stringBuilder.append(" \n                        newRangeId:");
        stringBuilder.append(n11);
        stringBuilder.append((String)object2);
        stringBuilder.append(l15);
        stringBuilder.append(string2);
        stringBuilder.append(l16);
        stringBuilder.append((String)object3);
        stringBuilder.append(l17);
        stringBuilder.append(" \n                    ");
        object2 = StringsKt.n(stringBuilder.toString());
        ((a$a)object).u("download", (String)object2, true);
        object = downloadTaskImpl2;
        object2 = downloadRange2;
        DownloadTaskImpl2.p(downloadTaskImpl2, downloadRange2, n8);
        return Unit.a;
    }

    public void a(String object, int n8, DownloadRange downloadRange, DownloadRange downloadRange2) {
        h h9;
        Intrinsics.h(downloadRange2, "range");
        Object object2 = DownloadTaskImpl2.i(this.a).getResourceId();
        boolean bl = Intrinsics.c(object, object2);
        if (!bl) {
            return;
        }
        bl = downloadRange2.isRangeDownloadSuccess();
        int n9 = 1;
        if (bl) {
            lg.a.a.u("download", "download&play, range download success\uff0c do nothing", n9 != 0);
            return;
        }
        object = DownloadTaskImpl2.l(this.a);
        bl = object.isEmpty();
        if (bl) {
            a$a.v(lg.a.a, "DownloadThread", "download&play, thread null", false, 4, null);
            return;
        }
        object = DownloadTaskImpl2.l(this.a);
        int n10 = DownloadTaskImpl2.l(this.a).size() - n9;
        object = (f)object.get(n10);
        DownloadTaskImpl2 downloadTaskImpl2 = this.a;
        object2 = h9;
        h9 = new h((f)object, downloadTaskImpl2, downloadRange, downloadRange2, n8);
        object.pause(h9);
    }
}

