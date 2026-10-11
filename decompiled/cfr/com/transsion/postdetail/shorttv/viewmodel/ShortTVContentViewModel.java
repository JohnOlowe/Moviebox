/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.ShortTVPlayDao;
import com.transsion.postdetail.shorttv.viewmodel.ShortTVContentViewModel$getShortTVFavoriteList$1;
import com.transsion.postdetail.shorttv.viewmodel.a;
import com.transsion.postdetail.shorttv.viewmodel.b;
import com.transsion.postdetail.shorttv.viewmodel.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class ShortTVContentViewModel
extends androidx.lifecycle.b {
    private final Lazy b;
    private final Lazy c;
    private final b0 d;
    private final b0 e;
    private final b0 f;
    private final b0 g;
    private final b0 h;
    private final b0 i;
    private final Lazy j;

    public ShortTVContentViewModel(Application object) {
        Intrinsics.h(object, "application");
        super((Application)object);
        object = new a();
        this.b = object = LazyKt.b((Function0)object);
        object = new b();
        this.c = object = LazyKt.b((Function0)object);
        this.d = object = new b0();
        this.e = object = new b0();
        this.f = object = new b0();
        this.g = object = new b0();
        this.h = object = new b0();
        this.i = object = new b0();
        object = new c();
        this.j = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ ShortTVPlayDao c() {
        return ShortTVContentViewModel.n();
    }

    public static /* synthetic */ n0 d() {
        return ShortTVContentViewModel.g();
    }

    public static /* synthetic */ xo.b e() {
        return ShortTVContentViewModel.m();
    }

    public static final /* synthetic */ xo.b f(ShortTVContentViewModel shortTVContentViewModel) {
        return shortTVContentViewModel.k();
    }

    private static final n0 g() {
        return o0.a(y0.b());
    }

    private final xo.b k() {
        return (xo.b)this.b.getValue();
    }

    private static final xo.b m() {
        return (xo.b)zg.c.e.a().h(xo.b.class);
    }

    private static final ShortTVPlayDao n() {
        Object object = Utils.a();
        if (object != null) {
            AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
            object = appDatabase$g1.b((Context)object).x1();
        } else {
            object = null;
        }
        return object;
    }

    public final b0 h() {
        return this.f;
    }

    public final b0 i() {
        return this.g;
    }

    public final b0 j() {
        return this.i;
    }

    public final void l(String string2, int n8, boolean bl) {
        Intrinsics.h(string2, "nextPage");
        n0 n02 = u0.a(this);
        ShortTVContentViewModel$getShortTVFavoriteList$1 shortTVContentViewModel$getShortTVFavoriteList$1 = new ShortTVContentViewModel$getShortTVFavoriteList$1(this, string2, n8, bl, null);
        kotlinx.coroutines.i.d(n02, null, null, shortTVContentViewModel$getShortTVFavoriteList$1, 3, null);
    }
}

