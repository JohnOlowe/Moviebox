/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.transsion.baselib.report.launch.b;
import com.transsion.memberapi.IPremiumApi;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import ti.p;

public final class e {
    public static final e a;

    static {
        e e9;
        a = e9 = new e();
    }

    private e() {
    }

    public final void a() {
        Object object = b.a;
        MMKV mMKV = ((b)object).b();
        String string2 = p.a.c();
        mMKV.putString("Nxib7sg2tb5K4j6W", string2);
        mMKV = ((b)object).b();
        String string3 = "wq7I447J58315o5d";
        int n8 = mMKV.getInt(string3, 0);
        object = ((b)object).b();
        ((MMKV)object).putInt(string3, ++n8);
    }

    public final int b() {
        b b9 = b.a;
        String string2 = b9.b().getString("Nxib7sg2tb5K4j6W", "");
        String string3 = p.a.c();
        boolean bl = Intrinsics.c(string2, string3);
        string3 = "wq7I447J58315o5d";
        if (!bl) {
            b9.b().putInt(string3, 0);
            return 0;
        }
        return b9.b().getInt(string3, 0);
    }

    public final boolean c() {
        int n8;
        int n9 = this.b();
        boolean bl = false;
        Object object = new Object[]{};
        Class<IPremiumApi> clazz = IPremiumApi.class;
        if ((object = (IPremiumApi)TheRouter.d(clazz, (Object[])object)) != null) {
            n8 = object.x();
        } else {
            n8 = 0;
            object = null;
        }
        clazz = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("PlaybackFreeTimesManager --> hasFreePlaybackTimes() --> freeTimesCount = ");
        charSequence.append(n9);
        charSequence.append(" --> freePlaybackTimes = ");
        charSequence.append(n8);
        String string2 = charSequence.toString();
        int n10 = 4;
        charSequence = "premium_p";
        a$a.f((a$a)((Object)clazz), (String)charSequence, string2, false, n10, null);
        if (n8 > n9) {
            bl = true;
        }
        return bl;
    }
}

