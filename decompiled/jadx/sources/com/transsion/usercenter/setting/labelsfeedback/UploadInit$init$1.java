package com.transsion.usercenter.setting.labelsfeedback;

import com.google.gson.JsonObject;
import com.transsion.baselib.net.LaunchWithErrorHandlerKt;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import cw.b;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import mg.c;
import ng.a;

/* compiled from: source */
public final class UploadInit$init$1 extends b {
    UploadInit$init$1() {
    }

    public String a() {
        return yg.b.f27678a.c();
    }

    public String b() {
        return new a().a(0, System.currentTimeMillis());
    }

    public List c() {
        return CollectionsKt.o("oneroom-db", "oneroom-subtitle-db", "mb-ad-plans-db");
    }

    public String d() {
        c.a aVar = c.f27403a;
        return aVar.c(aVar.b());
    }

    public void e(Function1 function1) {
        Intrinsics.h(function1, "callback");
        LaunchWithErrorHandlerKt.d(o0.a(y0.b()), new UploadInit$init$1$getLogsConfig$1(function1, (Continuation<? super UploadInit$init$1$getLogsConfig$1>) null), (Function2) null, 2, (Object) null);
    }

    public Object f(Function1 function1, Function1 function12, Continuation continuation) {
        LaunchWithErrorHandlerKt.c(o0.a(y0.b()), new UploadInit$init$1$getTstToken$2(function1, function12, (Continuation<? super UploadInit$init$1$getTstToken$2>) null), new UploadInit$init$1$getTstToken$3(function12, (Continuation<? super UploadInit$init$1$getTstToken$3>) null));
        return Unit.f74408a;
    }

    public String g() {
        UserInfo i11;
        String userId;
        ILoginApi c11 = UploadInit.f69527a.e();
        if (c11 == null || (i11 = c11.i()) == null || (userId = i11.getUserId()) == null) {
            return "";
        }
        return userId;
    }

    public void h(JsonObject jsonObject, Function1 function1) {
        Intrinsics.h(jsonObject, "json");
        Intrinsics.h(function1, "callback");
        LaunchWithErrorHandlerKt.c(o0.a(y0.b()), new UploadInit$init$1$reportUploadLogsResult$1(jsonObject, function1, (Continuation<? super UploadInit$init$1$reportUploadLogsResult$1>) null), new UploadInit$init$1$reportUploadLogsResult$2(function1, (Continuation<? super UploadInit$init$1$reportUploadLogsResult$2>) null));
    }
}
