package com.transsion.usercenter.profile.report;

import android.app.Application;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.gson.JsonObject;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import zg.c;

/* compiled from: source */
public final class ReportViewModel extends b {

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f69354b = LazyKt.b(new h());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f69355c = LazyKt.b(new i());

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f69356d = LazyKt.b(new j());

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ReportViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public static final b0 h() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public final b k() {
        return (b) this.f69354b.getValue();
    }

    /* access modifiers changed from: private */
    public static final b0 m() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b n() {
        return (b) c.f2522e.a().h(b.class);
    }

    public final void g(String str) {
        Intrinsics.h(str, "userId");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("userId", str);
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ReportViewModel$block$1(jsonObject, this, (Continuation<? super ReportViewModel$block$1>) null), 3, (Object) null);
    }

    public final b0 i() {
        return (b0) this.f69356d.getValue();
    }

    public final b0 j() {
        return (b0) this.f69355c.getValue();
    }

    public final void l(String str, String str2, String str3) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(NativeComponentConstants.KEY_COMPONENT_TYPE, str);
        jsonObject.addProperty("id", str2);
        jsonObject.addProperty("reason", str3);
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ReportViewModel$report$1(jsonObject, this, (Continuation<? super ReportViewModel$report$1>) null), 3, (Object) null);
    }

    public final void o(String str) {
        Intrinsics.h(str, "userId");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("userId", str);
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new ReportViewModel$unBlock$1(jsonObject, this, (Continuation<? super ReportViewModel$unBlock$1>) null), 3, (Object) null);
    }
}
