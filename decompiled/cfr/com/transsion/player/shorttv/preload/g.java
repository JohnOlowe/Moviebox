/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.shorttv.preload;

import android.content.Context;
import android.util.Log;
import androidx.media3.exoplayer.offline.DownloadManager;
import androidx.media3.exoplayer.offline.DownloadManager$d;
import com.transsion.player.shorttv.preload.a;
import com.transsion.player.shorttv.preload.e;
import com.transsion.player.shorttv.preload.f;
import com.transsion.player.shorttv.preload.g$a;
import com.transsion.player.shorttv.preload.g$b;
import com.transsion.player.shorttv.preload.q;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class g {
    public static final g$a g;
    private final Context a;
    private final List b;
    private int c;
    private String d;
    private final g$b e;
    private final ConcurrentHashMap f;

    static {
        g$a g$a;
        g = g$a = new g$a(null);
    }

    public g(Context context) {
        ConcurrentHashMap concurrentHashMap;
        Intrinsics.h(context, "context");
        this.a = context;
        Object object = new CopyOnWriteArrayList();
        this.b = object;
        this.e = object = new g$b(this);
        this.f = concurrentHashMap = new ConcurrentHashMap();
        co.a.h(context).d((DownloadManager$d)object);
    }

    public static /* synthetic */ void a(g g9, int n8) {
        com.transsion.player.shorttv.preload.g.n(g9, n8);
    }

    public static /* synthetic */ void b(ao.e e9, g g9) {
        com.transsion.player.shorttv.preload.g.k(e9, g9);
    }

    public static final /* synthetic */ ConcurrentHashMap c(g g9) {
        return g9.f;
    }

    public static final /* synthetic */ String d(g g9) {
        return g9.d;
    }

    public static final /* synthetic */ void e(g g9, String string2) {
        g9.d = string2;
    }

    private final void i(int n8) {
        Object object;
        int n9;
        if (n8 >= 0 && n8 < (n9 = (object = this.b).size())) {
            object = (ao.e)this.b.get(n8);
            if (object == null) {
                return;
            }
            CharSequence charSequence = new StringBuilder();
            String string2 = "checkToPause   position:";
            charSequence.append(string2);
            charSequence.append(n8);
            charSequence.append("  shortTVItem:");
            charSequence.append(object);
            Object object2 = charSequence.toString();
            charSequence = "VideoPreloadHelper";
            Log.e((String)charSequence, (String)object2);
            object2 = q.a;
            object = ((ao.e)object).g();
            ((q)object2).D((String)object);
        }
    }

    private final void j(int n8) {
        Object object;
        int n9;
        if (n8 >= 0 && n8 < (n9 = (object = this.b).size())) {
            object = this.b;
            ao.e e9 = (ao.e)object.get(n8);
            if (e9 == null) {
                return;
            }
            object = q.a;
            f f9 = new f(e9, this);
            ((q)object).z(f9);
        }
    }

    private static final void k(ao.e object, g object2) {
        a a9 = q.a.w((ao.e)object);
        object2 = ((g)object2).f;
        object = ((ao.e)object).g();
        object2.put(object, a9);
    }

    private final a l(int n8, ao.e e9) {
        Object object = this.f;
        String string2 = e9.g();
        object = (a)((ConcurrentHashMap)object).get(string2);
        string2 = "  shortTVItem:";
        String string3 = "VideoPreloadHelper";
        if (object != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("createDownloadRequest [from map] position:");
            stringBuilder.append(n8);
            stringBuilder.append(string2);
            stringBuilder.append(e9);
            String string4 = stringBuilder.toString();
            Log.e(string3, string4);
            return object;
        }
        object = e9.g();
        a a9 = q.a.n(e9);
        this.f.put(object, a9);
        object = new StringBuilder();
        ((StringBuilder)object).append("createDownloadRequest [from new] position:");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(e9);
        String string5 = ((StringBuilder)object).toString();
        Log.e(string3, string5);
        return a9;
    }

    private static final void n(g g9, int n8) {
        Object object = g9.b;
        int n9 = object.size();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("loadNext\uff0c position:");
        charSequence.append(n8);
        charSequence.append("   size:");
        charSequence.append(n9);
        charSequence = charSequence.toString();
        String string2 = "VideoPreloadHelper";
        Log.e(string2, (String)charSequence);
        int n10 = n8 + 1;
        n8 = RangesKt.i(n8 + 6, n9);
        while (n10 < n8) {
            object = (ao.e)g9.b.get(n10);
            if (object != null) {
                object = g9.l(n10, (ao.e)object);
                ((a)object).i(307200L);
                long l8 = ((a)object).b();
                long l9 = ((a)object).d();
                long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
                String string3 = "\u975e\u5f53\u524d\u9009\u4e2d  \u4e0b\u8f7d\u5927\u5c0f downloadLength:";
                if (l10 < 0) {
                    l9 = ((a)object).b();
                    CharSequence charSequence2 = new StringBuilder();
                    charSequence2.append(string3);
                    charSequence2.append(l9);
                    charSequence2.append("  index:");
                    charSequence2.append(n10);
                    charSequence2 = charSequence2.toString();
                    Log.e(string2, (String)charSequence2);
                    charSequence2 = ((a)object).c();
                    g9.d = charSequence2;
                    q.a.s((a)object);
                    return;
                }
                ((a)object).b();
                ((a)object).a();
                l9 = ((a)object).b();
                object = new StringBuilder();
                ((StringBuilder)object).append(string3);
                ((StringBuilder)object).append(l9);
                String string4 = " \u5927\u4e8e\u6700\u5c0f\u4e0b\u8f7d\uff0c\u8df3\u8fc7 index:";
                ((StringBuilder)object).append(string4);
                ((StringBuilder)object).append(n10);
                object = ((StringBuilder)object).toString();
                Log.e(string2, (String)object);
            }
            ++n10;
        }
        Log.e(string2, "\u4e0d\u7528\u5168\u91cf\u4e0b\u8f7d");
    }

    public final void f(int n8, ao.e e9) {
        Intrinsics.h(e9, "mediaSource");
        List list2 = this.b;
        int n9 = list2.size();
        if (n8 <= n9) {
            list2 = this.b;
            list2.add(n8, e9);
        }
        this.m();
    }

    public final void g(ao.e e9) {
        Intrinsics.h(e9, "mediaSource");
        this.b.add(e9);
        this.m();
    }

    public final void h(int n8) {
        CharSequence charSequence = new StringBuilder();
        charSequence.append("changeSelect  position:");
        charSequence.append(n8);
        charSequence = charSequence.toString();
        String string2 = "VideoPreloadHelper";
        Log.e(string2, (String)charSequence);
        int n9 = this.c;
        if (n9 == n8) {
            return;
        }
        this.d = null;
        this.c = n8;
        this.i(n8);
        n8 = this.c + 1;
        this.j(n8);
    }

    public final void m() {
        int n8 = this.c;
        if (n8 < 0) {
            return;
        }
        Object object = this.d;
        if (object != null) {
            return;
        }
        object = q.a;
        e e9 = new e(this, n8);
        ((q)object).z(e9);
    }

    public final void o() {
        int n8 = this.c;
        this.i(n8);
        this.c = -1;
    }

    public final void p() {
        DownloadManager downloadManager = co.a.h(this.a);
        g$b g$b = this.e;
        downloadManager.w(g$b);
        this.o();
    }

    public final void q(String string2) {
        Intrinsics.h(string2, "key");
        this.f.remove(string2);
        q.a.x(string2);
    }
}

