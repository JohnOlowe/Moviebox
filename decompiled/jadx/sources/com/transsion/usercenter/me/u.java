package com.transsion.usercenter.me;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import hj.i;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    public static final u f69151a = new u();

    /* renamed from: b  reason: collision with root package name */
    private static String f69152b;

    private u() {
    }

    public final void a(String str) {
        Intrinsics.h(str, "moduleName");
        HashMap hashMap = new HashMap();
        String str2 = f69152b;
        if (str2 == null) {
            str2 = "";
        }
        hashMap.put("user_id", str2);
        hashMap.put("user_status", "me");
        hashMap.put("module_name", str);
        i.f61672a.D("profiledetail", hashMap);
    }

    public final void b(String str) {
        Intrinsics.h(str, "moduleName");
        HashMap hashMap = new HashMap();
        String str2 = f69152b;
        if (str2 == null) {
            str2 = "";
        }
        hashMap.put("user_id", str2);
        hashMap.put("user_status", "me");
        hashMap.put("module_name", str);
        i.f61672a.p("profiledetail", hashMap);
    }

    public final void c(String str, int i11) {
        Intrinsics.h(str, "moduleName");
        HashMap hashMap = new HashMap();
        String str2 = f69152b;
        if (str2 == null) {
            str2 = "";
        }
        hashMap.put("user_id", str2);
        hashMap.put("user_status", "me");
        hashMap.put("module_name", str);
        hashMap.put(RequestParameters.POSITION, String.valueOf(i11));
        i.f61672a.p("profiledetail", hashMap);
    }

    public final void d(String str) {
        f69152b = str;
    }
}
