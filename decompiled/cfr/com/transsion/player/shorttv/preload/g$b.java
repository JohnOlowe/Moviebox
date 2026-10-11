/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.shorttv.preload;

import android.util.Log;
import androidx.media3.exoplayer.offline.DownloadManager;
import androidx.media3.exoplayer.offline.DownloadManager$d;
import androidx.media3.exoplayer.offline.c;
import androidx.media3.exoplayer.scheduler.Requirements;
import com.transsion.player.shorttv.preload.a;
import com.transsion.player.shorttv.preload.g;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

public final class g$b
implements DownloadManager$d {
    final /* synthetic */ g a;

    g$b(g g9) {
        this.a = g9;
    }

    public void a(DownloadManager downloadManager, boolean bl) {
        Intrinsics.h(downloadManager, "downloadManager");
    }

    public void b(DownloadManager downloadManager, c c9) {
        Intrinsics.h(downloadManager, "downloadManager");
        Intrinsics.h(c9, "download");
    }

    public void c(DownloadManager downloadManager, boolean bl) {
        Intrinsics.h(downloadManager, "downloadManager");
    }

    public void d(DownloadManager downloadManager) {
        Intrinsics.h(downloadManager, "downloadManager");
        Log.e("VideoPreloadHelper", "onIdle:");
        this.a.m();
    }

    public void e(DownloadManager downloadManager, Requirements requirements, int n8) {
        Intrinsics.h(downloadManager, "downloadManager");
        Intrinsics.h(requirements, "requirements");
    }

    public void f(DownloadManager object, c c9, Exception object2) {
        int n8;
        int n9;
        Intrinsics.h(object, "downloadManager");
        Intrinsics.h(c9, "download");
        object = c9.a.id;
        long l8 = c9.a();
        long l9 = c9.e;
        float f9 = c9.b();
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "onDownloadChanged:  download.requestId:";
        stringBuilder.append(string2);
        stringBuilder.append((String)object);
        stringBuilder.append("     bytesDownloaded:");
        stringBuilder.append(l8);
        stringBuilder.append("  contentLength:");
        stringBuilder.append(l9);
        stringBuilder.append("  percentDownloaded:");
        stringBuilder.append(f9);
        object = stringBuilder.toString();
        Log.e("VideoPreloadHelper", (String)object);
        object = g.c(this.a);
        object2 = c9.a.id;
        object = (a)((ConcurrentHashMap)object).get(object2);
        if (object != null) {
            l8 = c9.a();
            ((a)object).h(l8);
            l8 = c9.e;
            ((a)object).g(l8);
        }
        if ((n9 = Intrinsics.c(object = c9.a.id, object2 = g.d(this.a))) != 0 && ((n9 = c9.b) == (n8 = 1) || n9 == (n8 = 3) || n9 == (n8 = 4))) {
            object = this.a;
            n8 = 0;
            c9 = null;
            g.e((g)object, null);
            object = this.a;
            ((g)object).m();
        }
    }

    public void g(DownloadManager downloadManager) {
        Intrinsics.h(downloadManager, "downloadManager");
    }
}

