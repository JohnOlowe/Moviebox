package com.transsion.publish.viewmodel;

import android.app.Application;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.place.PlaceDao;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lp.a;
import zg.c;

/* compiled from: source */
public final class LocationPlaceViewModel extends t0 {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f59656a = LazyKt.b(new a());

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f59657b = LazyKt.b(new b());
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final b0 f59658c = new b0();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final b0 f59659d = new b0();

    /* access modifiers changed from: private */
    public final PlaceDao m() {
        return (PlaceDao) this.f59657b.getValue();
    }

    /* access modifiers changed from: private */
    public final a n() {
        return (a) this.f59656a.getValue();
    }

    /* access modifiers changed from: private */
    public static final PlaceDao p() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).u1();
    }

    /* access modifiers changed from: private */
    public static final a q() {
        return (a) c.f2522e.a().h(a.class);
    }

    public final void h() {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new LocationPlaceViewModel$clearCache$1(this, (Continuation<? super LocationPlaceViewModel$clearCache$1>) null), 2, (Object) null);
    }

    public final void i() {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new LocationPlaceViewModel$getCache$1(this, (Continuation<? super LocationPlaceViewModel$getCache$1>) null), 3, (Object) null);
    }

    public final b0 j() {
        return this.f59659d;
    }

    public final void k(Double d11, Double d12) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new LocationPlaceViewModel$getLocationPlaceList$1(this, d11, d12, (Continuation<? super LocationPlaceViewModel$getLocationPlaceList$1>) null), 3, (Object) null);
    }

    public final b0 l() {
        return this.f59658c;
    }

    public final void o(List list) {
        Intrinsics.h(list, "list");
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new LocationPlaceViewModel$insertCache$1(list, this, (Continuation<? super LocationPlaceViewModel$insertCache$1>) null), 2, (Object) null);
    }
}
