package com.transsion.shorttv_pugc.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.shorttv_pugc.bean.ShortTVFavInfo;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.web.api.WebConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import zg.c;

/* compiled from: source */
public final class ShortTvDownloadViewModel extends t0 {

    /* renamed from: k  reason: collision with root package name */
    public static final a f66663k = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f66664a = LazyKt.b(new a());

    /* renamed from: b  reason: collision with root package name */
    private final b0 f66665b = new b0();

    /* renamed from: c  reason: collision with root package name */
    private final b0 f66666c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private final b0 f66667d = new b0();

    /* renamed from: e  reason: collision with root package name */
    private final b0 f66668e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private final b0 f66669f = new b0();

    /* renamed from: g  reason: collision with root package name */
    private final b0 f66670g = new b0();

    /* renamed from: h  reason: collision with root package name */
    private final b0 f66671h = new b0();

    /* renamed from: i  reason: collision with root package name */
    private final b0 f66672i = new b0();

    /* renamed from: j  reason: collision with root package name */
    private final b0 f66673j = new b0();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public final rt.a f() {
        return (rt.a) this.f66664a.getValue();
    }

    /* access modifiers changed from: private */
    public static final rt.a p() {
        return (rt.a) c.f2522e.a().h(rt.a.class);
    }

    public final void d(Subject subject) {
        ShortTVFavInfo shortTVFavInfo;
        if (subject != null && (shortTVFavInfo = subject.getShortTVFavInfo()) != null) {
            boolean hasFavorite = shortTVFavInfo.getHasFavorite();
            t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTvDownloadViewModel$favorite$1(subject, hasFavorite, this, shortTVFavInfo, (Continuation<? super ShortTvDownloadViewModel$favorite$1>) null), 3, (Object) null);
        }
    }

    public final b0 e() {
        return this.f66665b;
    }

    public final void g(String str, int i11, int i12) {
        Intrinsics.h(str, "subjectId");
    }

    public final b0 h() {
        return this.f66669f;
    }

    public final b0 i() {
        return this.f66672i;
    }

    public final b0 j() {
        return this.f66671h;
    }

    public final b0 k() {
        return this.f66673j;
    }

    public final b0 l() {
        return this.f66666c;
    }

    public final b0 m() {
        return this.f66667d;
    }

    public final b0 n() {
        return this.f66670g;
    }

    public final b0 o() {
        return this.f66668e;
    }

    public final void q(ot.c cVar) {
        Intrinsics.h(cVar, WebConstants.FIELD_ITEM);
        Map map = (Map) this.f66666c.f();
        if (map == null) {
            map = new LinkedHashMap();
        }
        if (cVar.d()) {
            map.remove(Integer.valueOf(cVar.a()));
        } else {
            map.put(Integer.valueOf(cVar.a()), cVar);
        }
        this.f66666c.q(map);
    }
}
