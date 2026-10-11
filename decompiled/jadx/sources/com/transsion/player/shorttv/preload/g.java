package com.transsion.player.shorttv.preload;

import android.content.Context;
import android.util.Log;
import androidx.media3.exoplayer.offline.DownloadManager;
import androidx.media3.exoplayer.offline.c;
import androidx.media3.exoplayer.scheduler.Requirements;
import ao.e;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: source */
public final class g {

    /* renamed from: g  reason: collision with root package name */
    public static final a f57413g = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Context f57414a;

    /* renamed from: b  reason: collision with root package name */
    private final List f57415b = new CopyOnWriteArrayList();

    /* renamed from: c  reason: collision with root package name */
    private int f57416c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f57417d;

    /* renamed from: e  reason: collision with root package name */
    private final b f57418e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final ConcurrentHashMap f57419f;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements DownloadManager.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g f57420a;

        b(g gVar) {
            this.f57420a = gVar;
        }

        public void a(DownloadManager downloadManager, boolean z10) {
            Intrinsics.h(downloadManager, "downloadManager");
        }

        public void b(DownloadManager downloadManager, c cVar) {
            Intrinsics.h(downloadManager, "downloadManager");
            Intrinsics.h(cVar, "download");
        }

        public void c(DownloadManager downloadManager, boolean z10) {
            Intrinsics.h(downloadManager, "downloadManager");
        }

        public void d(DownloadManager downloadManager) {
            Intrinsics.h(downloadManager, "downloadManager");
            Log.e("VideoPreloadHelper", "onIdle:");
            this.f57420a.m();
        }

        public void e(DownloadManager downloadManager, Requirements requirements, int i11) {
            Intrinsics.h(downloadManager, "downloadManager");
            Intrinsics.h(requirements, "requirements");
        }

        public void f(DownloadManager downloadManager, c cVar, Exception exc) {
            Intrinsics.h(downloadManager, "downloadManager");
            Intrinsics.h(cVar, "download");
            String str = cVar.f13762a.f13692id;
            long a11 = cVar.a();
            long j11 = cVar.f13766e;
            float b11 = cVar.b();
            Log.e("VideoPreloadHelper", "onDownloadChanged:  download.requestId:" + str + "     bytesDownloaded:" + a11 + "  contentLength:" + j11 + "  percentDownloaded:" + b11);
            a aVar = (a) this.f57420a.f57419f.get(cVar.f13762a.f13692id);
            if (aVar != null) {
                aVar.h(cVar.a());
                aVar.g(cVar.f13766e);
            }
            if (Intrinsics.c(cVar.f13762a.f13692id, this.f57420a.f57417d)) {
                int i11 = cVar.f13763b;
                if (i11 == 1 || i11 == 3 || i11 == 4) {
                    this.f57420a.f57417d = null;
                    this.f57420a.m();
                }
            }
        }

        public void g(DownloadManager downloadManager) {
            Intrinsics.h(downloadManager, "downloadManager");
        }
    }

    public g(Context context) {
        Intrinsics.h(context, "context");
        this.f57414a = context;
        b bVar = new b(this);
        this.f57418e = bVar;
        this.f57419f = new ConcurrentHashMap();
        co.a.h(context).d(bVar);
    }

    private final void i(int i11) {
        e eVar;
        if (i11 >= 0 && i11 < this.f57415b.size() && (eVar = (e) this.f57415b.get(i11)) != null) {
            Log.e("VideoPreloadHelper", "checkToPause   position:" + i11 + "  shortTVItem:" + eVar);
            q.f57428a.D(eVar.g());
        }
    }

    private final void j(int i11) {
        e eVar;
        if (i11 >= 0 && i11 < this.f57415b.size() && (eVar = (e) this.f57415b.get(i11)) != null) {
            q.f57428a.z(new f(eVar, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void k(e eVar, g gVar) {
        gVar.f57419f.put(eVar.g(), q.f57428a.w(eVar));
    }

    private final a l(int i11, e eVar) {
        a aVar = (a) this.f57419f.get(eVar.g());
        if (aVar != null) {
            Log.e("VideoPreloadHelper", "createDownloadRequest [from map] position:" + i11 + "  shortTVItem:" + eVar);
            return aVar;
        }
        String g11 = eVar.g();
        a n11 = q.f57428a.n(eVar);
        this.f57419f.put(g11, n11);
        Log.e("VideoPreloadHelper", "createDownloadRequest [from new] position:" + i11 + "  shortTVItem:" + eVar);
        return n11;
    }

    /* access modifiers changed from: private */
    public static final void n(g gVar, int i11) {
        int size = gVar.f57415b.size();
        Log.e("VideoPreloadHelper", "loadNext， position:" + i11 + "   size:" + size);
        int i12 = RangesKt.i(i11 + 6, size);
        for (int i13 = i11 + 1; i13 < i12; i13++) {
            e eVar = (e) gVar.f57415b.get(i13);
            if (eVar != null) {
                a l11 = gVar.l(i13, eVar);
                l11.i(307200);
                if (l11.b() < l11.d()) {
                    long b11 = l11.b();
                    Log.e("VideoPreloadHelper", "非当前选中  下载大小 downloadLength:" + b11 + "  index:" + i13);
                    gVar.f57417d = l11.c();
                    q.f57428a.s(l11);
                    return;
                }
                l11.b();
                l11.a();
                long b12 = l11.b();
                Log.e("VideoPreloadHelper", "非当前选中  下载大小 downloadLength:" + b12 + " 大于最小下载，跳过 index:" + i13);
            }
        }
        Log.e("VideoPreloadHelper", "不用全量下载");
    }

    public final void f(int i11, e eVar) {
        Intrinsics.h(eVar, "mediaSource");
        if (i11 <= this.f57415b.size()) {
            this.f57415b.add(i11, eVar);
        }
        m();
    }

    public final void g(e eVar) {
        Intrinsics.h(eVar, "mediaSource");
        this.f57415b.add(eVar);
        m();
    }

    public final void h(int i11) {
        Log.e("VideoPreloadHelper", "changeSelect  position:" + i11);
        if (this.f57416c != i11) {
            this.f57417d = null;
            this.f57416c = i11;
            i(i11);
            j(this.f57416c + 1);
        }
    }

    public final void m() {
        int i11 = this.f57416c;
        if (i11 >= 0 && this.f57417d == null) {
            q.f57428a.z(new e(this, i11));
        }
    }

    public final void o() {
        i(this.f57416c);
        this.f57416c = -1;
    }

    public final void p() {
        co.a.h(this.f57414a).w(this.f57418e);
        o();
    }

    public final void q(String str) {
        Intrinsics.h(str, "key");
        this.f57419f.remove(str);
        q.f57428a.x(str);
    }
}
