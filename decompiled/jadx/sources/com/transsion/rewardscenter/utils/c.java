package com.transsion.rewardscenter.utils;

import com.therouter.TheRouter;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.Country;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import lg.a;

/* compiled from: source */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f60153a = new c();

    /* renamed from: b  reason: collision with root package name */
    private static final Regex f60154b = new Regex("^\\d{7,15}$");

    /* renamed from: c  reason: collision with root package name */
    public static final int f60155c = 8;

    private c() {
    }

    public final Triple a() {
        String str;
        String str2;
        String str3;
        b bVar = b.f60150a;
        String c11 = bVar.c();
        String d11 = bVar.d();
        String e11 = bVar.e();
        a.C0299a aVar = a.f27369a;
        a.C0299a.f(aVar, "RewardsCenter", "getPhoneInfo mmkv: " + c11 + ", " + d11 + ", " + e11, false, 4, (Object) null);
        ILoginApi iLoginApi = (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
        if (iLoginApi != null) {
            String str4 = null;
            if (StringsKt.q0(e11)) {
                UserInfo i11 = iLoginApi.i();
                if (i11 != null) {
                    str2 = i11.getPhone();
                } else {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = "";
                }
                if (StringsKt.q0(c11)) {
                    if (i11 != null) {
                        str3 = i11.getCc();
                    } else {
                        str3 = null;
                    }
                    if (str3 == null) {
                        c11 = "";
                    } else {
                        c11 = str3;
                    }
                }
                e11 = str2;
            }
            a.C0299a.f(aVar, "RewardsCenter", "getPhoneInfo userInfo: " + c11 + ", " + d11 + ", " + e11, false, 4, (Object) null);
            if (StringsKt.q0(c11) || StringsKt.q0(d11)) {
                Country e12 = iLoginApi.e();
                a.C0299a.f(aVar, "RewardsCenter", "getPhoneInfo --> country: " + e12, false, 4, (Object) null);
                if (StringsKt.q0(c11)) {
                    if (e12 != null) {
                        c11 = e12.getCode();
                    } else {
                        c11 = null;
                    }
                    if (c11 == null) {
                        c11 = "";
                    }
                }
                if (StringsKt.q0(d11)) {
                    if (e12 != null) {
                        str = e12.getCode();
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        str = "";
                    }
                    if (Intrinsics.c(c11, str)) {
                        if (e12 != null) {
                            str4 = e12.getCountry_s();
                        }
                        d11 = str4 == null ? "" : str4;
                    }
                }
            }
            a.C0299a.f(aVar, "RewardsCenter", "getPhoneInfo result: " + c11 + ", " + d11 + ", " + e11, false, 4, (Object) null);
        }
        return new Triple(c11, d11, e11);
    }

    public final boolean b(String str) {
        Intrinsics.h(str, "number");
        return f60154b.matches(str);
    }
}
