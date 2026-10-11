/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel$a;
import com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel$getPlayInfo$1;
import com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel$getPlayList$1;
import com.transsion.ugcvideodetail.viewmodel.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

public final class UGCLocalVideoDetailViewModel
extends t0 {
    public static final UGCLocalVideoDetailViewModel$a g;
    private final Lazy a;
    private final b0 b;
    private final b0 c;
    private final b0 d;
    private final b0 e;
    private final LiveData f;

    static {
        UGCLocalVideoDetailViewModel$a uGCLocalVideoDetailViewModel$a;
        g = uGCLocalVideoDetailViewModel$a = new UGCLocalVideoDetailViewModel$a(null);
    }

    public UGCLocalVideoDetailViewModel() {
        Object object = new b();
        this.a = object = LazyKt.b((Function0)object);
        this.b = object = new b0();
        this.c = object = new b0();
        this.d = object = new b0();
        this.e = object = new b0();
        this.f = object;
    }

    public static /* synthetic */ UGCVideoDetailPlayDao b() {
        return UGCLocalVideoDetailViewModel.l();
    }

    public static final /* synthetic */ UGCVideoDetailPlayDao c(UGCLocalVideoDetailViewModel uGCLocalVideoDetailViewModel) {
        return uGCLocalVideoDetailViewModel.g();
    }

    public static final /* synthetic */ b0 d(UGCLocalVideoDetailViewModel uGCLocalVideoDetailViewModel) {
        return uGCLocalVideoDetailViewModel.e;
    }

    private final UGCVideoDetailPlayDao g() {
        return (UGCVideoDetailPlayDao)this.a.getValue();
    }

    private static final UGCVideoDetailPlayDao l() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).C1();
    }

    public final b0 e() {
        return this.c;
    }

    public final b0 f() {
        return this.b;
    }

    public final void h(String string2) {
        Intrinsics.h(string2, "resourceId");
        n0 n02 = u0.a(this);
        UGCLocalVideoDetailViewModel$getPlayInfo$1 uGCLocalVideoDetailViewModel$getPlayInfo$1 = new UGCLocalVideoDetailViewModel$getPlayInfo$1(string2, this, null);
        i.d(n02, null, null, uGCLocalVideoDetailViewModel$getPlayInfo$1, 3, null);
    }

    public final b0 i() {
        return this.d;
    }

    public final void j(String string2) {
        Intrinsics.h(string2, "resourceId");
        n0 n02 = u0.a(this);
        UGCLocalVideoDetailViewModel$getPlayList$1 uGCLocalVideoDetailViewModel$getPlayList$1 = new UGCLocalVideoDetailViewModel$getPlayList$1(string2, this, null);
        i.d(n02, null, null, uGCLocalVideoDetailViewModel$getPlayList$1, 3, null);
    }

    public final LiveData k() {
        return this.f;
    }
}

