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
import com.transsion.player.shorttv.preload.q;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

public final class q$b
implements DownloadManager$d {
    q$b() {
    }

    public void a(DownloadManager downloadManager, boolean bl) {
        Intrinsics.h(downloadManager, "downloadManager");
        Log.e("VideoPreloadUtil", "onWaitingForRequirementsChanged:");
    }

    public void b(DownloadManager downloadManager, c c9) {
        Intrinsics.h(downloadManager, "downloadManager");
        Intrinsics.h(c9, "download");
        Log.e("VideoPreloadUtil", "onDownloadRemoved:");
    }

    public void c(DownloadManager downloadManager, boolean bl) {
        Intrinsics.h(downloadManager, "downloadManager");
        Log.e("VideoPreloadUtil", "onDownloadsPausedChanged:");
    }

    public void d(DownloadManager downloadManager) {
        Intrinsics.h(downloadManager, "downloadManager");
        Log.e("VideoPreloadUtil", "onIdle:");
        q.l(q.a);
    }

    public void e(DownloadManager downloadManager, Requirements requirements, int n8) {
        Intrinsics.h(downloadManager, "downloadManager");
        Intrinsics.h(requirements, "requirements");
        Log.e("VideoPreloadUtil", "onRequirementsStateChanged:");
    }

    public void f(DownloadManager object, c object2, Exception object3) {
        block5: {
            String string2;
            block7: {
                int n8;
                int n9;
                float f9;
                block6: {
                    Intrinsics.h(object, "downloadManager");
                    Intrinsics.h(object2, "download");
                    object = ((c)object2).a.id;
                    long l8 = ((c)object2).a();
                    long l9 = ((c)object2).e;
                    f9 = ((c)object2).b();
                    StringBuilder stringBuilder = new StringBuilder();
                    String string3 = "onDownloadChanged:  download.requestId:";
                    stringBuilder.append(string3);
                    stringBuilder.append((String)object);
                    stringBuilder.append("     bytesDownloaded:");
                    stringBuilder.append(l8);
                    stringBuilder.append("  contentLength:");
                    stringBuilder.append(l9);
                    stringBuilder.append("  percentDownloaded:");
                    stringBuilder.append(f9);
                    object = stringBuilder.toString();
                    Log.e("VideoPreloadUtil", (String)object);
                    object = q.j();
                    object3 = ((c)object2).a.id;
                    object = (a)((ConcurrentHashMap)object).get(object3);
                    if (object == null) break block5;
                    l8 = ((c)object2).a();
                    ((a)object).h(l8);
                    l8 = ((c)object2).e;
                    ((a)object).g(l8);
                    n9 = ((c)object2).b;
                    n8 = 2;
                    f9 = 2.8E-45f;
                    string2 = "id";
                    if (n9 != n8) break block6;
                    long l10 = ((a)object).b();
                    long l11 = 1L;
                    long l12 = ((a)object).d();
                    long l13 = l11 - l12;
                    long l14 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
                    if (l14 <= 0 && (n9 = (int)(l12 == l10 ? 0 : (l12 < l10 ? -1 : 1))) < 0) {
                        object2 = q.a;
                        object = ((a)object).e().id;
                        Intrinsics.g(object, string2);
                        ((q)object2).D((String)object);
                    }
                    break block5;
                }
                n8 = 1;
                f9 = Float.MIN_VALUE;
                if (n9 == n8) break block7;
                n8 = 3;
                f9 = 4.2E-45f;
                if (n9 != n8) break block5;
            }
            object2 = q.a;
            object = ((a)object).e().id;
            Intrinsics.g(object, string2);
            ((q)object2).x((String)object);
        }
        q.k(q.a);
    }

    public void g(DownloadManager downloadManager) {
        Intrinsics.h(downloadManager, "downloadManager");
    }
}

