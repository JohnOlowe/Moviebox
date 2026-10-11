package com.transsion.ad.strategy;

import com.tencent.mmkv.MMKV;
import com.transsion.ad.monopoly.model.MbAdPlansBean;
import oi.a;

/* compiled from: source */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    public static final s f51602a = new s();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f51603b = true;

    /* renamed from: c  reason: collision with root package name */
    private static long f51604c;

    /* renamed from: d  reason: collision with root package name */
    private static int f51605d;

    private s() {
    }

    public final int a() {
        if (f51603b) {
            f51605d = f.f51590a.b().getInt("newUserAdShieldHour", 0);
        }
        return f51605d;
    }

    public final long b() {
        if (f51603b) {
            f51604c = f.f51590a.b().getLong("userCreateTime", 0);
        }
        return f51604c;
    }

    public final boolean c() {
        if (f51603b) {
            f fVar = f.f51590a;
            f51604c = fVar.b().getLong("userCreateTime", 0);
            f51605d = fVar.b().getInt("newUserAdShieldHour", 0);
        }
        f51603b = false;
        if (f51605d != 0 && System.currentTimeMillis() - f51604c < ((long) f51605d) * ((long) 3600) * ((long) 1000)) {
            return true;
        }
        return false;
    }

    public final void d(MbAdPlansBean mbAdPlansBean) {
        long j11;
        int i11;
        Long l11;
        Integer newUserAdShieldHour;
        Long userCreateTime;
        f fVar = f.f51590a;
        MMKV b11 = fVar.b();
        if (mbAdPlansBean == null || (userCreateTime = mbAdPlansBean.getUserCreateTime()) == null) {
            j11 = 0;
        } else {
            j11 = userCreateTime.longValue();
        }
        b11.putLong("userCreateTime", j11);
        MMKV b12 = fVar.b();
        if (mbAdPlansBean == null || (newUserAdShieldHour = mbAdPlansBean.getNewUserAdShieldHour()) == null) {
            i11 = 0;
        } else {
            i11 = newUserAdShieldHour.intValue();
        }
        b12.putInt("newUserAdShieldHour", i11);
        f51603b = true;
        a aVar = a.f62864a;
        Integer num = null;
        if (mbAdPlansBean != null) {
            l11 = mbAdPlansBean.getUserCreateTime();
        } else {
            l11 = null;
        }
        if (mbAdPlansBean != null) {
            num = mbAdPlansBean.getNewUserAdShieldHour();
        }
        a.c(aVar, "NewUserShieldStrategy --> saveNewUserShieldData() --> 保存新用户屏蔽数据 --> userCreateTime = " + l11 + ", newUserAdShieldHour = " + num, 0, false, 2, (Object) null);
    }
}
