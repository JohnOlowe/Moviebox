package com.transsion.search.viewmodel;

import android.app.Application;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class SearchWorkViewModel extends t0 {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public boolean f61054a = true;

    /* renamed from: b  reason: collision with root package name */
    private final b0 f61055b = new b0();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final List f61056c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f61057d = LazyKt.b(new c());

    /* renamed from: e  reason: collision with root package name */
    private int f61058e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f61059f = 50;

    /* access modifiers changed from: private */
    public final VideoDetailPlayDao j() {
        return (VideoDetailPlayDao) this.f61057d.getValue();
    }

    public static /* synthetic */ void l(SearchWorkViewModel searchWorkViewModel, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        searchWorkViewModel.k(z10);
    }

    /* access modifiers changed from: private */
    public static final VideoDetailPlayDao n() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).D1();
    }

    public final boolean g() {
        return this.f61054a;
    }

    public final b0 h() {
        return this.f61055b;
    }

    public final int i() {
        return this.f61058e;
    }

    public final void k(boolean z10) {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new SearchWorkViewModel$getVideoHistoryList$1(z10, this, (Continuation<? super SearchWorkViewModel$getVideoHistoryList$1>) null), 2, (Object) null);
    }

    public final void m(int i11) {
        this.f61058e = i11;
    }
}
