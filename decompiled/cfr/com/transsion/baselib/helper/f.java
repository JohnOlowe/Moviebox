/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.helper;

import android.text.TextUtils;
import com.therouter.TheRouter;
import com.transsion.base.report.athena.ClickType;
import com.transsion.memberapi.IPremiumApi;
import hj.i;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

public final class f {
    public static final f a;

    static {
        f f9;
        a = f9 = new f();
    }

    private f() {
    }

    public static /* synthetic */ void b(f f9, String string2, String string3, String string4, String string5, String string6, String string7, int n8, Object object) {
        if ((n8 &= 0x20) != 0) {
            string7 = null;
        }
        f9.a(string2, string3, string4, string5, string6, string7);
    }

    public static /* synthetic */ void e(f f9, String string2, String string3, String string4, String string5, String string6, int n8, Object object) {
        if ((n8 &= 0x10) != 0) {
            string6 = null;
        }
        f9.d(string2, string3, string4, string5, string6);
    }

    public static /* synthetic */ void g(f f9, String string2, String string3, String string4, String string5, int n8, int n9, Object object) {
        if ((n9 &= 8) != 0) {
            string5 = null;
        }
        f9.f(string2, string3, string4, string5, n8);
    }

    public static /* synthetic */ void i(f f9, String string2, String string3, String string4, String string5, int n8, int n9, Object object) {
        if ((n9 &= 8) != 0) {
            string5 = null;
        }
        f9.h(string2, string3, string4, string5, n8);
    }

    public final void a(String string2, String object, String object2, String string3, String string4, String string5) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(object2, "orderId");
        Intrinsics.h(string3, "traceId");
        Intrinsics.h(string4, "skuId");
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (!bl) {
            Intrinsics.e(object);
            String string6 = "scene_id";
            hashMap.put(string6, object);
        }
        object = "order_id";
        hashMap.put(object, object2);
        if (string5 == null) {
            string5 = "";
        }
        hashMap.put("module_name", string5);
        hashMap.put("trace_id", string3);
        hashMap.put("sku_id", string4);
        hashMap.put("opt_type", "order_submit");
        object = new Object[]{};
        object2 = IPremiumApi.class;
        object = (IPremiumApi)TheRouter.d((Class)object2, (Object[])object);
        if (object == null || (object = object.m()) == null) {
            object = "non-vip";
        }
        hashMap.put("membership_status", object);
        i.a.F(string2, "vip_buy_click", hashMap);
    }

    public final void c(String string2, String object) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(object, "dialogName");
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put("dialog_name", object);
        hashMap.put("module_name", "confirm");
        object = new Object[]{};
        Object object2 = IPremiumApi.class;
        object = (IPremiumApi)TheRouter.d(object2, (Object[])object);
        if (object == null || (object = object.m()) == null) {
            object = "non-vip";
        }
        hashMap.put("membership_status", object);
        object = i.a;
        object2 = ClickType.FEATURE;
        ((i)object).q(string2, hashMap, (ClickType)((Object)object2));
    }

    public final void d(String string2, String object, String object2, String string3, String string4) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(object, "sceneId");
        Intrinsics.h(object2, "traceId");
        Intrinsics.h(string3, "moduleName");
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        String string5 = "scene_id";
        hashMap.put(string5, object);
        hashMap.put("trace_id", object2);
        hashMap.put("module_name", string3);
        int n8 = 0;
        object = new Object[]{};
        object2 = IPremiumApi.class;
        object = (IPremiumApi)TheRouter.d((Class)object2, (Object[])object);
        if (object == null || (object = object.m()) == null) {
            object = "non-vip";
        }
        object2 = "membership_status";
        hashMap.put(object2, object);
        if (string4 != null && (n8 = string4.length()) != 0) {
            object = "subject_id";
            hashMap.put(object, string4);
        }
        i.a.F(string2, "vip_sku_show", hashMap);
    }

    public final void f(String string2, String object, String object2, String string3, int n8) {
        int n9;
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(object, "sceneId");
        Intrinsics.h(object2, "traceId");
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        String string4 = "scene_id";
        hashMap.put(string4, object);
        object = "trace_id";
        hashMap.put(object, object2);
        if (string3 != null && (n9 = string3.length()) != 0) {
            object = "subject_id";
            hashMap.put(object, string3);
        }
        object2 = String.valueOf(n8);
        hashMap.put("remind_type", object2);
        n9 = 0;
        object = new Object[]{};
        object2 = IPremiumApi.class;
        object = (IPremiumApi)TheRouter.d((Class)object2, (Object[])object);
        if (object == null || (object = object.m()) == null) {
            object = "non-vip";
        }
        hashMap.put("membership_status", object);
        i.a.F(string2, "vip_entry_click", hashMap);
    }

    public final void h(String string2, String object, String object2, String string3, int n8) {
        int n9;
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(object, "sceneId");
        Intrinsics.h(object2, "traceId");
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        String string4 = "scene_id";
        hashMap.put(string4, object);
        object = "trace_id";
        hashMap.put(object, object2);
        if (string3 != null && (n9 = string3.length()) != 0) {
            object = "subject_id";
            hashMap.put(object, string3);
        }
        object2 = String.valueOf(n8);
        hashMap.put("remind_type", object2);
        n9 = 0;
        object = new Object[]{};
        object2 = IPremiumApi.class;
        object = (IPremiumApi)TheRouter.d((Class)object2, (Object[])object);
        if (object == null || (object = object.m()) == null) {
            object = "non-vip";
        }
        hashMap.put("membership_status", object);
        i.a.F(string2, "vip_entry_show", hashMap);
    }
}

