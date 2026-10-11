package com.transsion.home.viewmodel;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.moviedetailapi.bean.Pager;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import zg.c;

/* compiled from: source */
public final class UGCFilmListViewModel extends b {

    /* renamed from: j  reason: collision with root package name */
    public static final a f54924j = new a((DefaultConstructorMarker) null);

    /* renamed from: k  reason: collision with root package name */
    public static final int f54925k = 8;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final ol.b f54926b = ((ol.b) c.f2522e.a().h(ol.b.class));
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public String f54927c = "";

    /* renamed from: d  reason: collision with root package name */
    private int f54928d = 1;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public Pager f54929e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f54930f;

    /* renamed from: g  reason: collision with root package name */
    private final b0 f54931g = new b0();

    /* renamed from: h  reason: collision with root package name */
    private final b0 f54932h = new b0();
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f54933i;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UGCFilmListViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    private final void i(int i11) {
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f54927c;
        a.C0299a.f(aVar, "FilmListViewModel", "getFilmList: start loading, page=" + i11 + ", filmType=" + str, false, 4, (Object) null);
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new UGCFilmListViewModel$getFilmList$1(this, i11, (Continuation<? super UGCFilmListViewModel$getFilmList$1>) null), 2, (Object) null);
    }

    public final b0 j() {
        return this.f54932h;
    }

    public final b0 k() {
        return this.f54931g;
    }

    public final boolean l() {
        Pager pager = this.f54929e;
        if (pager != null) {
            return Intrinsics.c(pager.getHasMore(), Boolean.TRUE);
        }
        return false;
    }

    public final void m(String str) {
        Intrinsics.h(str, "filmType");
        this.f54927c = str;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "FilmListViewModel", "init: filmType=" + str, false, 4, (Object) null);
    }

    public final boolean n() {
        return this.f54930f;
    }

    public final void o() {
        String str;
        int i11;
        Pager pager = this.f54929e;
        if (pager != null) {
            str = pager.getNextPage();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            a.C0299a.z(lg.a.f27369a, "FilmListViewModel", "loadMore: nextPage is null or empty, cannot load more", false, 4, (Object) null);
            this.f54931g.n((Object) null);
            return;
        }
        a.C0299a.f(lg.a.f27369a, "FilmListViewModel", "loadMore: load nextPage=" + str, false, 4, (Object) null);
        this.f54930f = false;
        Integer v11 = StringsKt.v(str);
        if (v11 != null) {
            i11 = v11.intValue();
        } else {
            i11 = 1;
        }
        i(i11);
    }

    public final void p() {
        a.C0299a.f(lg.a.f27369a, "FilmListViewModel", "refresh: reset page to 1 and load first page", false, 4, (Object) null);
        this.f54928d = 1;
        this.f54929e = null;
        this.f54930f = true;
        i(1);
    }
}
