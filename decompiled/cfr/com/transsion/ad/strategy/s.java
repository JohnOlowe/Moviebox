/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import com.tencent.mmkv.MMKV;
import com.transsion.ad.monopoly.model.MbAdPlansBean;
import com.transsion.ad.strategy.f;
import oi.a;

public final class s {
    public static final s a;
    private static boolean b;
    private static long c;
    private static int d;

    static {
        s s8;
        a = s8 = new s();
        b = true;
    }

    private s() {
    }

    public final int a() {
        int n8 = b;
        if (n8 != 0) {
            MMKV mMKV = f.a.b();
            String string2 = "newUserAdShieldHour";
            d = n8 = mMKV.getInt(string2, 0);
        }
        return d;
    }

    public final long b() {
        boolean bl = b;
        if (bl) {
            long l8;
            MMKV mMKV = f.a.b();
            String string2 = "userCreateTime";
            long l9 = 0L;
            c = l8 = mMKV.getLong(string2, l9);
        }
        return c;
    }

    public final boolean c() {
        long l8;
        long l9;
        int n8 = b;
        boolean bl = false;
        if (n8 != 0) {
            Object object = f.a;
            Object object2 = ((f)object).b();
            String string2 = "userCreateTime";
            l9 = 0L;
            c = l8 = ((MMKV)object2).getLong(string2, l9);
            object = ((f)object).b();
            object2 = "newUserAdShieldHour";
            d = n8 = ((MMKV)object).getInt((String)object2, 0);
        }
        b = false;
        n8 = d;
        if (n8 == 0) {
            return false;
        }
        l8 = System.currentTimeMillis();
        l9 = c;
        l8 -= l9;
        l9 = d;
        long l10 = 3600;
        l9 *= l10;
        l10 = 1000;
        long l11 = l8 - (l9 *= l10);
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8 < 0) {
            bl = true;
        }
        return bl;
    }

    public final void d(MbAdPlansBean object) {
        int n8;
        Object object2;
        Object object3 = f.a;
        Object object4 = ((f)object3).b();
        long l8 = object != null && (object2 = ((MbAdPlansBean)object).getUserCreateTime()) != null ? (Long)object2 : 0L;
        String string2 = "userCreateTime";
        ((MMKV)object4).putLong(string2, l8);
        object3 = ((f)object3).b();
        if (object != null && (object4 = ((MbAdPlansBean)object).getNewUserAdShieldHour()) != null) {
            n8 = (Integer)object4;
        } else {
            n8 = 0;
            object4 = null;
        }
        object2 = "newUserAdShieldHour";
        ((MMKV)object3).putInt((String)object2, n8);
        b = true;
        object4 = oi.a.a;
        object3 = null;
        object2 = object != null ? ((MbAdPlansBean)object).getUserCreateTime() : null;
        if (object != null) {
            object3 = ((MbAdPlansBean)object).getNewUserAdShieldHour();
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("NewUserShieldStrategy --> saveNewUserShieldData() --> \u4fdd\u5b58\u65b0\u7528\u6237\u5c4f\u853d\u6570\u636e --> userCreateTime = ");
        ((StringBuilder)object).append(object2);
        ((StringBuilder)object).append(", newUserAdShieldHour = ");
        ((StringBuilder)object).append(object3);
        object2 = ((StringBuilder)object).toString();
        oi.a.c((a)object4, (String)object2, 0, false, 2, null);
    }
}

