package com.transsion.baselib.net;

import android.text.TextUtils;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.blankj.utilcode.util.b0;
import com.therouter.TheRouter;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lh.a;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: source */
public final class i implements Interceptor {

    /* renamed from: b  reason: collision with root package name */
    public static final a f1657b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f1658a = LazyKt.b(new h());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final String b() {
        String valueOf = String.valueOf(System.currentTimeMillis());
        String g11 = b0.g(valueOf);
        a.C0406a aVar = lh.a.f34404a;
        Intrinsics.e(g11);
        String a11 = aVar.a(g11);
        return valueOf + "," + a11;
    }

    private final ILoginApi c() {
        return (ILoginApi) this.f1658a.getValue();
    }

    /* access modifiers changed from: private */
    public static final ILoginApi d() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    public Response intercept(Interceptor.Chain chain) {
        UserInfo userInfo;
        Intrinsics.h(chain, "chain");
        Request request = chain.request();
        ILoginApi c11 = c();
        if (c11 != null) {
            userInfo = c11.i();
        } else {
            userInfo = null;
        }
        if (userInfo == null || TextUtils.isEmpty(userInfo.getToken())) {
            request = request.newBuilder().header("X-Client-Token", b()).build();
        } else {
            String token = userInfo.getToken();
            if (token != null) {
                request = request.newBuilder().header(HttpHeaders.AUTHORIZATION, tg.a.f27521a.a(token)).build();
            }
        }
        Response proceed = chain.proceed(request);
        ILoginApi c12 = c();
        if (c12 != null) {
            c12.h(proceed);
        }
        return proceed;
    }
}
