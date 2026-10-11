/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.viewmodel;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsnet.downloader.ugc.viewmodel.UGCForYouViewModel$getUGCDownloadForYouList$1;
import com.transsnet.downloader.ugc.viewmodel.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import sy.a;

public final class UGCForYouViewModel
extends t0 {
    private final String a;
    private final Lazy b;
    private String c;
    private final b0 d;

    public UGCForYouViewModel() {
        Object object = UGCForYouViewModel.class.getSimpleName();
        this.a = object;
        object = new c();
        this.b = object = LazyKt.b((Function0)object);
        this.d = object = new b0();
    }

    public static /* synthetic */ a b() {
        return UGCForYouViewModel.j();
    }

    public static final /* synthetic */ a c(UGCForYouViewModel uGCForYouViewModel) {
        return uGCForYouViewModel.f();
    }

    public static final /* synthetic */ String d(UGCForYouViewModel uGCForYouViewModel) {
        return uGCForYouViewModel.a;
    }

    public static final /* synthetic */ b0 e(UGCForYouViewModel uGCForYouViewModel) {
        return uGCForYouViewModel.d;
    }

    private final a f() {
        return (a)this.b.getValue();
    }

    private static final a j() {
        return (a)zg.c.e.a().h(a.class);
    }

    public final void g(boolean bl) {
        n0 n02 = u0.a(this);
        UGCForYouViewModel$getUGCDownloadForYouList$1 uGCForYouViewModel$getUGCDownloadForYouList$1 = new UGCForYouViewModel$getUGCDownloadForYouList$1(bl, this, null);
        i.d(n02, null, null, uGCForYouViewModel$getUGCDownloadForYouList$1, 3, null);
    }

    public final b0 h() {
        return this.d;
    }

    public final String i() {
        return this.c;
    }

    public final void k(String string2) {
        this.c = string2;
    }
}

