package com.transsion.postdetail.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.baselib.db.download.DownloadBean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import nh.m;
import qy.a;
import sg.d;
import zg.c;

/* compiled from: source */
public final class LocalVideoDetailViewModel extends t0 {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f59088a = "LocalVideoViewModel";

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f59089b = LazyKt.b(new b());

    /* renamed from: c  reason: collision with root package name */
    private b0 f59090c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private b0 f59091d = new b0();

    /* renamed from: e  reason: collision with root package name */
    private b0 f59092e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private final b0 f59093f = new b0();

    private final a j() {
        return (a) this.f59089b.getValue();
    }

    /* access modifiers changed from: private */
    public static final a k() {
        return (a) c.f2522e.a().h(a.class);
    }

    public final void d(String str) {
        if (str == null || str.length() == 0) {
            this.f59093f.n((Object) null);
        } else if (!m.f34545a.e()) {
            this.f59093f.n((Object) null);
        } else {
            j().h(vg.a.f27554a.a(), str).f(d.f27513a.c()).subscribe(new LocalVideoDetailViewModel$fetchMovieData$1(this));
        }
    }

    public final b0 e() {
        return this.f59091d;
    }

    public final b0 f() {
        return this.f59092e;
    }

    public final b0 g() {
        return this.f59093f;
    }

    public final void h(DownloadBean downloadBean) {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new LocalVideoDetailViewModel$getSeriesFromLocal$1(downloadBean, this, (Continuation<? super LocalVideoDetailViewModel$getSeriesFromLocal$1>) null), 2, (Object) null);
    }

    public final b0 i() {
        return this.f59090c;
    }
}
