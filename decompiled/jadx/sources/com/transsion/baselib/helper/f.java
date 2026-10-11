package com.transsion.baselib.helper;

import android.text.TextUtils;
import com.therouter.TheRouter;
import com.transsion.base.report.athena.ClickType;
import com.transsion.memberapi.IPremiumApi;
import hj.i;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public static final f f52521a = new f();

    private f() {
    }

    public static /* synthetic */ void b(f fVar, String str, String str2, String str3, String str4, String str5, String str6, int i11, Object obj) {
        if ((i11 & 32) != 0) {
            str6 = null;
        }
        fVar.a(str, str2, str3, str4, str5, str6);
    }

    public static /* synthetic */ void e(f fVar, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            str5 = null;
        }
        fVar.d(str, str2, str3, str4, str5);
    }

    public static /* synthetic */ void g(f fVar, String str, String str2, String str3, String str4, int i11, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            str4 = null;
        }
        fVar.f(str, str2, str3, str4, i11);
    }

    public static /* synthetic */ void i(f fVar, String str, String str2, String str3, String str4, int i11, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            str4 = null;
        }
        fVar.h(str, str2, str3, str4, i11);
    }

    public final void a(String str, String str2, String str3, String str4, String str5, String str6) {
        String str7;
        Intrinsics.h(str, "pageName");
        Intrinsics.h(str3, "orderId");
        Intrinsics.h(str4, "traceId");
        Intrinsics.h(str5, "skuId");
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str2)) {
            Intrinsics.e(str2);
            hashMap.put("scene_id", str2);
        }
        hashMap.put("order_id", str3);
        if (str6 == null) {
            str6 = "";
        }
        hashMap.put("module_name", str6);
        hashMap.put("trace_id", str4);
        hashMap.put("sku_id", str5);
        hashMap.put("opt_type", "order_submit");
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi == null || (str7 = iPremiumApi.m()) == null) {
            str7 = "non-vip";
        }
        hashMap.put("membership_status", str7);
        i.f61672a.F(str, "vip_buy_click", hashMap);
    }

    public final void c(String str, String str2) {
        String str3;
        Intrinsics.h(str, "pageName");
        Intrinsics.h(str2, "dialogName");
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_name", str2);
        hashMap.put("module_name", "confirm");
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi == null || (str3 = iPremiumApi.m()) == null) {
            str3 = "non-vip";
        }
        hashMap.put("membership_status", str3);
        i.f61672a.q(str, hashMap, ClickType.FEATURE);
    }

    public final void d(String str, String str2, String str3, String str4, String str5) {
        String str6;
        Intrinsics.h(str, "pageName");
        Intrinsics.h(str2, "sceneId");
        Intrinsics.h(str3, "traceId");
        Intrinsics.h(str4, "moduleName");
        HashMap hashMap = new HashMap();
        hashMap.put("scene_id", str2);
        hashMap.put("trace_id", str3);
        hashMap.put("module_name", str4);
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi == null || (str6 = iPremiumApi.m()) == null) {
            str6 = "non-vip";
        }
        hashMap.put("membership_status", str6);
        if (!(str5 == null || str5.length() == 0)) {
            hashMap.put("subject_id", str5);
        }
        i.f61672a.F(str, "vip_sku_show", hashMap);
    }

    public final void f(String str, String str2, String str3, String str4, int i11) {
        String str5;
        Intrinsics.h(str, "pageName");
        Intrinsics.h(str2, "sceneId");
        Intrinsics.h(str3, "traceId");
        HashMap hashMap = new HashMap();
        hashMap.put("scene_id", str2);
        hashMap.put("trace_id", str3);
        if (!(str4 == null || str4.length() == 0)) {
            hashMap.put("subject_id", str4);
        }
        hashMap.put("remind_type", String.valueOf(i11));
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi == null || (str5 = iPremiumApi.m()) == null) {
            str5 = "non-vip";
        }
        hashMap.put("membership_status", str5);
        i.f61672a.F(str, "vip_entry_click", hashMap);
    }

    public final void h(String str, String str2, String str3, String str4, int i11) {
        String str5;
        Intrinsics.h(str, "pageName");
        Intrinsics.h(str2, "sceneId");
        Intrinsics.h(str3, "traceId");
        HashMap hashMap = new HashMap();
        hashMap.put("scene_id", str2);
        hashMap.put("trace_id", str3);
        if (!(str4 == null || str4.length() == 0)) {
            hashMap.put("subject_id", str4);
        }
        hashMap.put("remind_type", String.valueOf(i11));
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi == null || (str5 = iPremiumApi.m()) == null) {
            str5 = "non-vip";
        }
        hashMap.put("membership_status", str5);
        i.f61672a.F(str, "vip_entry_show", hashMap);
    }
}
