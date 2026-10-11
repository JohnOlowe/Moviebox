package com.transsion.postdetail.shorttv.viewmodel;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.video.ShortTVPlayDao;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import zg.c;

/* compiled from: source */
public final class ShortTVContentViewModel extends b {

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f58116b = LazyKt.b(new a());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f58117c = LazyKt.b(new b());

    /* renamed from: d  reason: collision with root package name */
    private final b0 f58118d = new b0();

    /* renamed from: e  reason: collision with root package name */
    private final b0 f58119e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private final b0 f58120f = new b0();

    /* renamed from: g  reason: collision with root package name */
    private final b0 f58121g = new b0();

    /* renamed from: h  reason: collision with root package name */
    private final b0 f58122h = new b0();

    /* renamed from: i  reason: collision with root package name */
    private final b0 f58123i = new b0();

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f58124j = LazyKt.b(new c());

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTVContentViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public static final n0 g() {
        return o0.a(y0.b());
    }

    /* access modifiers changed from: private */
    public final xo.b k() {
        return (xo.b) this.f58116b.getValue();
    }

    /* access modifiers changed from: private */
    public static final xo.b m() {
        return (xo.b) c.f2522e.a().h(xo.b.class);
    }

    /* access modifiers changed from: private */
    public static final ShortTVPlayDao n() {
        Application a11 = Utils.a();
        if (a11 != null) {
            return AppDatabase.f1616p.b(a11).x1();
        }
        return null;
    }

    public final b0 h() {
        return this.f58120f;
    }

    public final b0 i() {
        return this.f58121g;
    }

    public final b0 j() {
        return this.f58123i;
    }

    public final void l(String str, int i11, boolean z10) {
        Intrinsics.h(str, "nextPage");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShortTVContentViewModel$getShortTVFavoriteList$1(this, str, i11, z10, (Continuation<? super ShortTVContentViewModel$getShortTVFavoriteList$1>) null), 3, (Object) null);
    }
}
