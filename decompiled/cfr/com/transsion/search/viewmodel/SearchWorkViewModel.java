/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.viewmodel;

import android.app.Application;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.search.viewmodel.SearchWorkViewModel$getVideoHistoryList$1;
import com.transsion.search.viewmodel.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

public final class SearchWorkViewModel
extends t0 {
    private boolean a = true;
    private final b0 b;
    private final List c;
    private final Lazy d;
    private int e;
    private int f;

    public SearchWorkViewModel() {
        Object object = new b0();
        this.b = object;
        object = new ArrayList();
        this.c = object;
        object = new c();
        this.d = object = LazyKt.b((Function0)object);
        this.f = 50;
    }

    public static /* synthetic */ VideoDetailPlayDao b() {
        return SearchWorkViewModel.n();
    }

    public static final /* synthetic */ List c(SearchWorkViewModel searchWorkViewModel) {
        return searchWorkViewModel.c;
    }

    public static final /* synthetic */ int d(SearchWorkViewModel searchWorkViewModel) {
        return searchWorkViewModel.f;
    }

    public static final /* synthetic */ VideoDetailPlayDao e(SearchWorkViewModel searchWorkViewModel) {
        return searchWorkViewModel.j();
    }

    public static final /* synthetic */ void f(SearchWorkViewModel searchWorkViewModel, boolean bl) {
        searchWorkViewModel.a = bl;
    }

    private final VideoDetailPlayDao j() {
        return (VideoDetailPlayDao)this.d.getValue();
    }

    public static /* synthetic */ void l(SearchWorkViewModel searchWorkViewModel, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        searchWorkViewModel.k(bl);
    }

    private static final VideoDetailPlayDao n() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).D1();
    }

    public final boolean g() {
        return this.a;
    }

    public final b0 h() {
        return this.b;
    }

    public final int i() {
        return this.e;
    }

    public final void k(boolean bl) {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        SearchWorkViewModel$getVideoHistoryList$1 searchWorkViewModel$getVideoHistoryList$1 = new SearchWorkViewModel$getVideoHistoryList$1(bl, this, null);
        i.d(n02, i02, null, searchWorkViewModel$getVideoHistoryList$1, 2, null);
    }

    public final void m(int n8) {
        this.e = n8;
    }
}

