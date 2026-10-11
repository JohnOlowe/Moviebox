/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.utils;

import com.therouter.TheRouter;
import com.transsion.rewardscenter.utils.b;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.Country;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;

public final class c {
    public static final c a;
    private static final Regex b;
    public static final int c;

    static {
        Object object = new c();
        a = object;
        b = object = new Regex("^\\d{7,15}$");
        c = 8;
    }

    private c() {
    }

    public final Triple a() {
        Object object = com.transsion.rewardscenter.utils.b.a;
        Object object2 = ((b)object).c();
        String string2 = ((b)object).d();
        object = ((b)object).e();
        a$a a$a = lg.a.a;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("getPhoneInfo mmkv: ");
        ((StringBuilder)object3).append(object2);
        String string3 = ", ";
        ((StringBuilder)object3).append(string3);
        ((StringBuilder)object3).append((Object)string2);
        ((StringBuilder)object3).append(string3);
        ((StringBuilder)object3).append(object);
        String string4 = ((StringBuilder)object3).toString();
        int n8 = 4;
        object3 = a$a;
        a$a.f(a$a, "RewardsCenter", string4, false, n8, null);
        boolean bl = false;
        object3 = new Object[]{};
        Object object4 = ILoginApi.class;
        Object object5 = object3 = TheRouter.d(object4, (Object[])object3);
        object5 = (ILoginApi)object3;
        if (object5 != null) {
            bl = StringsKt.q0((CharSequence)object);
            String string5 = "";
            String string6 = null;
            if (bl) {
                boolean bl2;
                object = object5.i();
                if (object != null) {
                    object3 = ((UserInfo)object).getPhone();
                } else {
                    bl = false;
                    object3 = null;
                }
                if (object3 == null) {
                    object3 = string5;
                }
                if (bl2 = StringsKt.q0((CharSequence)object2)) {
                    object = object != null ? ((UserInfo)object).getCc() : null;
                    object2 = object == null ? string5 : object;
                }
                object = object3;
            }
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("getPhoneInfo userInfo: ");
            ((StringBuilder)object3).append(object2);
            ((StringBuilder)object3).append(string3);
            ((StringBuilder)object3).append((Object)string2);
            ((StringBuilder)object3).append(string3);
            ((StringBuilder)object3).append(object);
            string4 = ((StringBuilder)object3).toString();
            n8 = 4;
            object4 = "RewardsCenter";
            object3 = a$a;
            a$a.f(a$a, (String)object4, string4, false, n8, null);
            bl = StringsKt.q0((CharSequence)object2);
            if (bl || (bl = StringsKt.q0(string2))) {
                object5 = object5.e();
                object3 = new StringBuilder();
                ((StringBuilder)object3).append("getPhoneInfo --> country: ");
                ((StringBuilder)object3).append(object5);
                string4 = ((StringBuilder)object3).toString();
                n8 = 4;
                object4 = "RewardsCenter";
                object3 = a$a;
                a$a.f(a$a, (String)object4, string4, false, n8, null);
                bl = StringsKt.q0((CharSequence)object2);
                if (bl && (object2 = object5 != null ? ((Country)object5).getCode() : null) == null) {
                    object2 = string5;
                }
                if (bl = StringsKt.q0(string2)) {
                    if (object5 != null) {
                        object3 = ((Country)object5).getCode();
                    } else {
                        bl = false;
                        object3 = null;
                    }
                    if (object3 == null) {
                        object3 = string5;
                    }
                    if (bl = Intrinsics.c(object2, object3)) {
                        if (object5 != null) {
                            string6 = ((Country)object5).getCountry_s();
                        }
                        string2 = string6 == null ? string5 : string6;
                    }
                }
            }
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("getPhoneInfo result: ");
            ((StringBuilder)object3).append(object2);
            ((StringBuilder)object3).append(string3);
            ((StringBuilder)object3).append((Object)string2);
            ((StringBuilder)object3).append(string3);
            ((StringBuilder)object3).append(object);
            string4 = ((StringBuilder)object3).toString();
            n8 = 4;
            object4 = "RewardsCenter";
            object3 = a$a;
            a$a.f(a$a, (String)object4, string4, false, n8, null);
        }
        object3 = new Triple(object2, string2, object);
        return object3;
    }

    public final boolean b(String string2) {
        Intrinsics.h(string2, "number");
        return b.matches(string2);
    }
}

