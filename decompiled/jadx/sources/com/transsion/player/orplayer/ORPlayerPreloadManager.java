package com.transsion.player.orplayer;

import com.aliyun.loader.MediaLoader;
import com.aliyun.player.AliPlayerGlobalSettings;
import com.blankj.utilcode.util.Utils;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import oo.e;

/* compiled from: source */
public final class ORPlayerPreloadManager implements MediaLoader.OnLoadStatusListener {

    /* renamed from: i  reason: collision with root package name */
    public static final a f57298i = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public static final Lazy f57299j = LazyKt.b(new d0());

    /* renamed from: a  reason: collision with root package name */
    private final String f57300a = "ORPlayerPreload";

    /* renamed from: b  reason: collision with root package name */
    private final long f57301b = 4000;

    /* renamed from: c  reason: collision with root package name */
    private long f57302c = 4000;

    /* renamed from: d  reason: collision with root package name */
    private String f57303d = "";

    /* renamed from: e  reason: collision with root package name */
    private final CopyOnWriteArrayList f57304e = new CopyOnWriteArrayList();

    /* renamed from: f  reason: collision with root package name */
    private final CopyOnWriteArrayList f57305f = new CopyOnWriteArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final CopyOnWriteArrayList f57306g = new CopyOnWriteArrayList();

    /* renamed from: h  reason: collision with root package name */
    private long f57307h;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ORPlayerPreloadManager a() {
            return (ORPlayerPreloadManager) ORPlayerPreloadManager.f57299j.getValue();
        }

        private a() {
        }
    }

    public ORPlayerPreloadManager() {
        String str;
        MediaLoader.getInstance().setOnLoadStatusListener(this);
        File externalCacheDir = Utils.a().getExternalCacheDir();
        if (externalCacheDir != null) {
            str = externalCacheDir.getAbsolutePath();
        } else {
            str = null;
        }
        String str2 = str + File.separator + "video_cache";
        try {
            Result.Companion companion = Result.Companion;
            AliPlayerGlobalSettings.enableLocalCache(true, 0, str2);
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: private */
    public static final ORPlayerPreloadManager d() {
        return new ORPlayerPreloadManager();
    }

    private final void l(String str) {
        this.f57307h = System.currentTimeMillis();
        e eVar = e.f62915a;
        String str2 = this.f57300a;
        e.b(eVar, str2, "startPreload, url = " + str, false, 4, (Object) null);
        MediaLoader.getInstance().load(str, this.f57302c);
    }

    public final void c() {
        e.b(e.f62915a, this.f57300a, "cancelAll", false, 4, (Object) null);
        this.f57303d = "";
        this.f57306g.clear();
        this.f57304e.clear();
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new ORPlayerPreloadManager$cancelAll$1((Continuation<? super ORPlayerPreloadManager$cancelAll$1>) null), 3, (Object) null);
    }

    public final boolean e(String str) {
        Intrinsics.h(str, "url");
        return this.f57305f.contains(str);
    }

    public final boolean f(String str) {
        Intrinsics.h(str, "url");
        if ((this.f57303d.length() <= 0 || !Intrinsics.c(str, this.f57303d)) && !this.f57306g.contains(str)) {
            return false;
        }
        return true;
    }

    public final void g(String str) {
        Intrinsics.h(str, "url");
        if (!f(str)) {
            e eVar = e.f62915a;
            String str2 = this.f57300a;
            boolean contains = this.f57304e.contains(str);
            e.b(eVar, str2, "pause, but not contains, PausedContains =  " + contains + ", url = " + str, false, 4, (Object) null);
            return;
        }
        e eVar2 = e.f62915a;
        String str3 = this.f57300a;
        e.b(eVar2, str3, "pause, url = " + str, false, 4, (Object) null);
        this.f57304e.add(str);
        if (Intrinsics.c(this.f57303d, str)) {
            this.f57303d = "";
            MediaLoader.getInstance().pause(str);
            if (!this.f57306g.isEmpty()) {
                Object i02 = CollectionsKt.i0(this.f57306g);
                Intrinsics.g(i02, "first(...)");
                String str4 = (String) i02;
                this.f57303d = str4;
                l(str4);
                this.f57306g.remove(this.f57303d);
            }
        } else if (this.f57306g.contains(str)) {
            this.f57306g.remove(str);
        }
    }

    public final void h() {
        e eVar = e.f62915a;
        String str = this.f57300a;
        int size = this.f57304e.size();
        int size2 = this.f57306g.size();
        String str2 = this.f57303d;
        e.b(eVar, str, "pauseAll, paused size = " + size + ", urlsCache size = " + size2 + ", curUrl = " + str2 + " ", false, 4, (Object) null);
        if (this.f57303d.length() > 0) {
            MediaLoader.getInstance().pause(this.f57303d);
            this.f57304e.add(this.f57303d);
            this.f57303d = "";
        }
        if (!this.f57306g.isEmpty()) {
            this.f57304e.addAll(this.f57306g);
            this.f57306g.clear();
        }
    }

    public final void i(String str) {
        Intrinsics.h(str, "url");
        j(str, this.f57301b);
    }

    public final void j(String str, long j11) {
        Intrinsics.h(str, "url");
        if (j11 > 0) {
            this.f57302c = j11;
        }
        if (f(str)) {
            e eVar = e.f62915a;
            String str2 = this.f57300a;
            e.b(eVar, str2, "start preload, contains return~ url = " + str, false, 4, (Object) null);
        } else if (this.f57304e.contains(str)) {
            e eVar2 = e.f62915a;
            String str3 = this.f57300a;
            e.b(eVar2, str3, "start preload, pause contains resume~ url = " + str, false, 4, (Object) null);
            if (this.f57303d.length() > 0) {
                this.f57306g.add(str);
            } else {
                this.f57303d = str;
                MediaLoader.getInstance().resume(str);
            }
            this.f57304e.remove(str);
        } else if (this.f57305f.contains(str)) {
            e eVar3 = e.f62915a;
            String str4 = this.f57300a;
            e.b(eVar3, str4, "is preloaded, return, url = " + str, false, 4, (Object) null);
        } else if (this.f57303d.length() <= 0) {
            this.f57303d = str;
            l(str);
        } else if (System.currentTimeMillis() - this.f57307h > 5000) {
            e.i(e.f62915a, this.f57300a, "last is more than 5 sec, preload new url", false, 4, (Object) null);
            if (!this.f57306g.isEmpty()) {
                Object i02 = CollectionsKt.i0(this.f57306g);
                Intrinsics.g(i02, "first(...)");
                String str5 = (String) i02;
                this.f57303d = str5;
                l(str5);
                this.f57306g.remove(this.f57303d);
                this.f57306g.add(str);
                return;
            }
            this.f57303d = str;
            l(str);
        } else {
            e eVar4 = e.f62915a;
            String str6 = this.f57300a;
            e.b(eVar4, str6, "start preload, add to cache, url = " + str, false, 4, (Object) null);
            this.f57306g.add(str);
        }
    }

    public final void k() {
        e eVar = e.f62915a;
        String str = this.f57300a;
        int size = this.f57304e.size();
        int size2 = this.f57306g.size();
        String str2 = this.f57303d;
        e.b(eVar, str, "resumeAll, paused size = " + size + ", urlsCache size = " + size2 + ", curUrl = " + str2 + " ", false, 4, (Object) null);
        if (this.f57303d.length() <= 0) {
            if (!this.f57304e.isEmpty()) {
                Iterator it = this.f57304e.iterator();
                Intrinsics.g(it, "iterator(...)");
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    if (this.f57303d.length() > 0) {
                        this.f57306g.add(str3);
                    } else {
                        Intrinsics.e(str3);
                        this.f57303d = str3;
                        MediaLoader.getInstance().resume(str3);
                    }
                }
            }
            this.f57304e.clear();
        }
    }

    public void onCompleted(String str) {
        e eVar = e.f62915a;
        String str2 = this.f57300a;
        e.i(eVar, str2, "preload complete, url = " + str, false, 4, (Object) null);
        this.f57304e.remove(str);
        if (!this.f57306g.isEmpty()) {
            Object i02 = CollectionsKt.i0(this.f57306g);
            Intrinsics.g(i02, "first(...)");
            String str3 = (String) i02;
            this.f57303d = str3;
            l(str3);
            this.f57306g.remove(this.f57303d);
        } else {
            this.f57303d = "";
        }
        if (str != null) {
            this.f57305f.add(str);
        }
    }

    public void onError(String str, int i11, String str2) {
        String str3;
        e eVar = e.f62915a;
        String str4 = this.f57300a;
        if (i11 == -300) {
            str3 = "is preloaded code";
        } else {
            str3 = "errorCode";
        }
        e.b(eVar, str4, "preload error, " + str3 + " = " + i11 + ", errorMsg= " + str2 + ", url = " + str, false, 4, (Object) null);
        if (!this.f57306g.isEmpty()) {
            Object i02 = CollectionsKt.i0(this.f57306g);
            Intrinsics.g(i02, "first(...)");
            String str5 = (String) i02;
            this.f57303d = str5;
            l(str5);
            this.f57306g.remove(this.f57303d);
        }
        this.f57304e.remove(str);
        if (i11 == -300) {
            this.f57305f.add(str);
        }
    }

    public void onCanceled(String str) {
    }
}
