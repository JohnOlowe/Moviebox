/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.net;

import android.text.TextUtils;
import com.blankj.utilcode.util.b0;
import com.therouter.TheRouter;
import com.transsion.baselib.net.h;
import com.transsion.baselib.net.i$a;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lh.a$a;
import okhttp3.Interceptor;
import okhttp3.Interceptor$Chain;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.Response;
import tg.a;

public final class i
implements Interceptor {
    public static final i$a b;
    private final Lazy a;

    static {
        i$a i$a;
        b = i$a = new i$a(null);
    }

    public i() {
        Object object = new h();
        this.a = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ ILoginApi a() {
        return i.d();
    }

    private final String b() {
        String string2 = String.valueOf(System.currentTimeMillis());
        String string3 = b0.g(string2);
        Object object = lh.a.a;
        Intrinsics.e(string3);
        string3 = ((a$a)object).a(string3);
        object = new StringBuilder();
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(",");
        ((StringBuilder)object).append(string3);
        return ((StringBuilder)object).toString();
    }

    private final ILoginApi c() {
        return (ILoginApi)this.a.getValue();
    }

    private static final ILoginApi d() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    public Response intercept(Interceptor$Chain object) {
        String string2;
        boolean bl;
        Intrinsics.h(object, "chain");
        Object object2 = object.request();
        Object object3 = this.c();
        object3 = object3 != null ? object3.i() : null;
        if (object3 != null && !(bl = TextUtils.isEmpty(string2 = ((UserInfo)object3).getToken()))) {
            if ((object3 = ((UserInfo)object3).getToken()) != null) {
                object2 = ((Request)object2).newBuilder();
                object3 = tg.a.a.a((String)object3);
                string2 = "Authorization";
                object2 = ((Request$Builder)object2).header(string2, (String)object3).build();
            }
        } else {
            object2 = ((Request)object2).newBuilder();
            object3 = "X-Client-Token";
            string2 = this.b();
            object2 = ((Request$Builder)object2).header((String)object3, string2).build();
        }
        object = object.proceed((Request)object2);
        object2 = this.c();
        if (object2 != null) {
            object2.h((Response)object);
        }
        return object;
    }
}

