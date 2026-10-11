/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback;

import android.app.Application;
import com.google.gson.JsonObject;
import com.transsion.baselib.net.LaunchWithErrorHandlerKt;
import com.transsion.usercenter.setting.labelsfeedback.UploadInit;
import com.transsion.usercenter.setting.labelsfeedback.UploadInit$init$1$getLogsConfig$1;
import com.transsion.usercenter.setting.labelsfeedback.UploadInit$init$1$getTstToken$2;
import com.transsion.usercenter.setting.labelsfeedback.UploadInit$init$1$getTstToken$3;
import com.transsion.usercenter.setting.labelsfeedback.UploadInit$init$1$reportUploadLogsResult$1;
import com.transsion.usercenter.setting.labelsfeedback.UploadInit$init$1$reportUploadLogsResult$2;
import com.transsnet.loginapi.bean.UserInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import mg.c;
import mg.c$a;
import ng.a;
import yg.b;

public final class UploadInit$init$1
extends cw.b {
    UploadInit$init$1() {
    }

    public String a() {
        return b.a.c();
    }

    public String b() {
        a a9 = new a();
        long l8 = System.currentTimeMillis();
        return a9.a(0, l8);
    }

    public List c() {
        return CollectionsKt.o("oneroom-db", "oneroom-subtitle-db", "mb-ad-plans-db");
    }

    public String d() {
        c$a c$a = c.a;
        Application application = c$a.b();
        return c$a.c(application);
    }

    public void e(Function1 function1) {
        Intrinsics.h(function1, "callback");
        n0 n02 = o0.a(y0.b());
        UploadInit$init$1$getLogsConfig$1 uploadInit$init$1$getLogsConfig$1 = new UploadInit$init$1$getLogsConfig$1(function1, null);
        LaunchWithErrorHandlerKt.d(n02, uploadInit$init$1$getLogsConfig$1, null, 2, null);
    }

    public Object f(Function1 function, Function1 function1, Continuation object) {
        object = o0.a(y0.b());
        UploadInit$init$1$getTstToken$2 uploadInit$init$1$getTstToken$2 = new UploadInit$init$1$getTstToken$2((Function1)function, function1, null);
        function = new UploadInit$init$1$getTstToken$3(function1, null);
        LaunchWithErrorHandlerKt.c((n0)object, uploadInit$init$1$getTstToken$2, (Function2)function);
        return Unit.a;
    }

    public String g() {
        Object object = UploadInit.c(UploadInit.a);
        if (object == null || (object = object.i()) == null || (object = ((UserInfo)object).getUserId()) == null) {
            object = "";
        }
        return object;
    }

    public void h(JsonObject object, Function1 function1) {
        Intrinsics.h(object, "json");
        Intrinsics.h(function1, "callback");
        n0 n02 = o0.a(y0.b());
        UploadInit$init$1$reportUploadLogsResult$1 uploadInit$init$1$reportUploadLogsResult$1 = new UploadInit$init$1$reportUploadLogsResult$1((JsonObject)object, function1, null);
        object = new UploadInit$init$1$reportUploadLogsResult$2(function1, null);
        LaunchWithErrorHandlerKt.c(n02, uploadInit$init$1$reportUploadLogsResult$1, (Function2)object);
    }
}

