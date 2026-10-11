/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.viewmodel.LocalVideoDetailViewModel$fetchMovieData$1;
import com.transsion.postdetail.viewmodel.LocalVideoDetailViewModel$getSeriesFromLocal$1;
import com.transsion.postdetail.viewmodel.b;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import nh.m;
import qy.a;
import sg.d;
import zg.c;

public final class LocalVideoDetailViewModel
extends t0 {
    private final String a;
    private final Lazy b;
    private b0 c;
    private b0 d;
    private b0 e;
    private final b0 f;

    public LocalVideoDetailViewModel() {
        this.a = "LocalVideoViewModel";
        Object object = new b();
        this.b = object = LazyKt.b((Function0)object);
        this.c = object = new b0();
        this.d = object = new b0();
        this.e = object = new b0();
        this.f = object = new b0();
    }

    public static /* synthetic */ a b() {
        return LocalVideoDetailViewModel.k();
    }

    public static final /* synthetic */ String c(LocalVideoDetailViewModel localVideoDetailViewModel) {
        return localVideoDetailViewModel.a;
    }

    private final a j() {
        return (a)this.b.getValue();
    }

    private static final a k() {
        return (a)zg.c.e.a().h(a.class);
    }

    public final void d(String object) {
        int n8;
        Object object2 = null;
        if (object != null && (n8 = object.length()) != 0) {
            Object object3 = m.a;
            n8 = ((m)object3).e() ? 1 : 0;
            if (n8 == 0) {
                this.f.n(null);
                return;
            }
            object2 = this.j();
            object3 = vg.a.a.a();
            object = object2.h((String)object3, (String)object);
            object2 = sg.d.a.c();
            object = ((j)object).f((n)object2);
            object2 = new LocalVideoDetailViewModel$fetchMovieData$1(this);
            ((j)object).subscribe((o)object2);
            return;
        }
        this.f.n(null);
    }

    public final b0 e() {
        return this.d;
    }

    public final b0 f() {
        return this.e;
    }

    public final b0 g() {
        return this.f;
    }

    public final void h(DownloadBean downloadBean) {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        LocalVideoDetailViewModel$getSeriesFromLocal$1 localVideoDetailViewModel$getSeriesFromLocal$1 = new LocalVideoDetailViewModel$getSeriesFromLocal$1(downloadBean, this, null);
        i.d(n02, i02, null, localVideoDetailViewModel$getSeriesFromLocal$1, 2, null);
    }

    public final b0 i() {
        return this.c;
    }
}

