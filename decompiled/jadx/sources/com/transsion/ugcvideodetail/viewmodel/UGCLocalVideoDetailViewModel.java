package com.transsion.ugcvideodetail.viewmodel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class UGCLocalVideoDetailViewModel extends t0 {

    /* renamed from: g  reason: collision with root package name */
    public static final a f68566g = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f68567a = LazyKt.b(new b());

    /* renamed from: b  reason: collision with root package name */
    private final b0 f68568b = new b0();

    /* renamed from: c  reason: collision with root package name */
    private final b0 f68569c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private final b0 f68570d = new b0();
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final b0 f68571e;

    /* renamed from: f  reason: collision with root package name */
    private final LiveData f68572f;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public UGCLocalVideoDetailViewModel() {
        b0 b0Var = new b0();
        this.f68571e = b0Var;
        this.f68572f = b0Var;
    }

    /* access modifiers changed from: private */
    public final UGCVideoDetailPlayDao g() {
        return (UGCVideoDetailPlayDao) this.f68567a.getValue();
    }

    /* access modifiers changed from: private */
    public static final UGCVideoDetailPlayDao l() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).C1();
    }

    public final b0 e() {
        return this.f68569c;
    }

    public final b0 f() {
        return this.f68568b;
    }

    public final void h(String str) {
        Intrinsics.h(str, "resourceId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCLocalVideoDetailViewModel$getPlayInfo$1(str, this, (Continuation<? super UGCLocalVideoDetailViewModel$getPlayInfo$1>) null), 3, (Object) null);
    }

    public final b0 i() {
        return this.f68570d;
    }

    public final void j(String str) {
        Intrinsics.h(str, "resourceId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCLocalVideoDetailViewModel$getPlayList$1(str, this, (Continuation<? super UGCLocalVideoDetailViewModel$getPlayList$1>) null), 3, (Object) null);
    }

    public final LiveData k() {
        return this.f68572f;
    }
}
