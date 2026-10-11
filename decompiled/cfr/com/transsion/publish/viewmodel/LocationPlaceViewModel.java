/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.viewmodel;

import android.app.Application;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.place.PlaceDao;
import com.transsion.publish.viewmodel.LocationPlaceViewModel$clearCache$1;
import com.transsion.publish.viewmodel.LocationPlaceViewModel$getCache$1;
import com.transsion.publish.viewmodel.LocationPlaceViewModel$getLocationPlaceList$1;
import com.transsion.publish.viewmodel.LocationPlaceViewModel$insertCache$1;
import com.transsion.publish.viewmodel.a;
import com.transsion.publish.viewmodel.b;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import zg.c;

public final class LocationPlaceViewModel
extends t0 {
    private final Lazy a;
    private final Lazy b;
    private final b0 c;
    private final b0 d;

    public LocationPlaceViewModel() {
        Object object = new a();
        this.a = object = LazyKt.b((Function0)object);
        object = new b();
        this.b = object = LazyKt.b((Function0)object);
        this.c = object = new b0();
        this.d = object = new b0();
    }

    public static /* synthetic */ lp.a b() {
        return LocationPlaceViewModel.q();
    }

    public static /* synthetic */ PlaceDao c() {
        return LocationPlaceViewModel.p();
    }

    public static final /* synthetic */ b0 d(LocationPlaceViewModel locationPlaceViewModel) {
        return locationPlaceViewModel.d;
    }

    public static final /* synthetic */ b0 e(LocationPlaceViewModel locationPlaceViewModel) {
        return locationPlaceViewModel.c;
    }

    public static final /* synthetic */ PlaceDao f(LocationPlaceViewModel locationPlaceViewModel) {
        return locationPlaceViewModel.m();
    }

    public static final /* synthetic */ lp.a g(LocationPlaceViewModel locationPlaceViewModel) {
        return locationPlaceViewModel.n();
    }

    private final PlaceDao m() {
        return (PlaceDao)this.b.getValue();
    }

    private final lp.a n() {
        return (lp.a)this.a.getValue();
    }

    private static final PlaceDao p() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).u1();
    }

    private static final lp.a q() {
        return (lp.a)zg.c.e.a().h(lp.a.class);
    }

    public final void h() {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        LocationPlaceViewModel$clearCache$1 locationPlaceViewModel$clearCache$1 = new LocationPlaceViewModel$clearCache$1(this, null);
        i.d(n02, i02, null, locationPlaceViewModel$clearCache$1, 2, null);
    }

    public final void i() {
        n0 n02 = u0.a(this);
        LocationPlaceViewModel$getCache$1 locationPlaceViewModel$getCache$1 = new LocationPlaceViewModel$getCache$1(this, null);
        i.d(n02, null, null, locationPlaceViewModel$getCache$1, 3, null);
    }

    public final b0 j() {
        return this.d;
    }

    public final void k(Double d9, Double d10) {
        n0 n02 = u0.a(this);
        LocationPlaceViewModel$getLocationPlaceList$1 locationPlaceViewModel$getLocationPlaceList$1 = new LocationPlaceViewModel$getLocationPlaceList$1(this, d9, d10, null);
        i.d(n02, null, null, locationPlaceViewModel$getLocationPlaceList$1, 3, null);
    }

    public final b0 l() {
        return this.c;
    }

    public final void o(List list2) {
        Intrinsics.h(list2, "list");
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        LocationPlaceViewModel$insertCache$1 locationPlaceViewModel$insertCache$1 = new LocationPlaceViewModel$insertCache$1(list2, this, null);
        i.d(n02, i02, null, locationPlaceViewModel$insertCache$1, 2, null);
    }
}

