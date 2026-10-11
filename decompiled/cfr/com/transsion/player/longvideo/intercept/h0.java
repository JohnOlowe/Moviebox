/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import com.therouter.TheRouter;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.longvideo.member.q;
import kotlin.text.StringsKt;

public final class h0 {
    public static final h0 a;

    static {
        h0 h02;
        a = h02 = new h0();
    }

    private h0() {
    }

    public final int a(Subject serializable) {
        int n8;
        if (serializable != null && (serializable = ((Subject)serializable).getVipInfo()) != null && (serializable = ((VipInfo)serializable).getFreeEpisodeCount()) != null) {
            n8 = (Integer)serializable;
        } else {
            n8 = 0;
            serializable = null;
        }
        return n8;
    }

    public final int b(Subject object) {
        int n8;
        int n9;
        Class<IPremiumApi> clazz;
        int n10 = 300000;
        if (object != null && (clazz = ((Subject)object).getVipInfo()) != null && (clazz = ((VipInfo)((Object)clazz)).getRequireMemberType()) != null && (n9 = ((Integer)((Object)clazz)).intValue()) == (n8 = 1)) {
            if ((object = ((Subject)object).getVipInfo()) != null && (object = ((VipInfo)object).getPreviewSeconds()) != null) {
                n10 = (Integer)object;
            }
        } else {
            object = new Object[]{};
            clazz = IPremiumApi.class;
            if ((object = (IPremiumApi)TheRouter.d(clazz, (Object[])object)) != null) {
                n10 = object.w();
            }
        }
        return n10;
    }

    public final boolean c(Subject serializable, int n8) {
        int n9;
        boolean bl = false;
        if (serializable != null && (serializable = ((Subject)serializable).getVipInfo()) != null && (serializable = ((VipInfo)serializable).getFreeEpisodeCount()) != null) {
            n9 = (Integer)serializable;
        } else {
            n9 = 0;
            serializable = null;
        }
        if (n9 > n8) {
            bl = true;
        }
        return bl;
    }

    public final boolean d(Subject subject) {
        boolean bl;
        block6: {
            block5: {
                boolean bl2;
                bl = false;
                boolean bl3 = subject != null ? subject.isMovieType() : false;
                if (bl3) break block5;
                if (subject != null) {
                    bl2 = subject.isTvType();
                } else {
                    bl2 = false;
                    subject = null;
                }
                if (!bl2) break block6;
            }
            bl = true;
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     */
    public final boolean e(Subject var1_1, String var2_2) {
        var3_3 = 0;
        var4_4 = new Object[]{};
        var5_5 = IPremiumApi.class;
        var6_6 = (var4_4 = (IPremiumApi)TheRouter.d(var5_5, (Object[])var4_4)) != null ? var4_4.t() : 720;
        if (var2_2 == null) ** GOTO lbl-1000
        var5_5 = ",";
        var7_7 = new String[]{var5_5};
        var8_8 = 6;
        var9_9 = var2_2;
        if ((var2_2 = StringsKt.S0((CharSequence)var2_2, (String[])var7_7, false, 0, var8_8, null)) == null) ** GOTO lbl-1000
        var10_10 = (int)(var2_2 = ((Iterable)var2_2).iterator()).hasNext();
        if (var10_10 == 0) {
            var11_11 = 0;
            var2_2 = null;
        } else {
            var5_5 = (String)var2_2.next();
            var9_9 = q.a;
            var5_5 = StringsKt.n1((CharSequence)var5_5).toString();
            var10_10 = var9_9.e((String)var5_5);
            var5_5 = var10_10;
            while ((var12_12 = var2_2.hasNext()) != 0) {
                var9_9 = (String)var2_2.next();
                var7_7 = q.a;
                var9_9 = StringsKt.n1((CharSequence)var9_9).toString();
                var12_12 = var7_7.e((String)var9_9);
                var13_13 = var5_5.compareTo((IPremiumApi)(var9_9 = Integer.valueOf(var12_12)));
                if (var13_13 >= 0) continue;
                var5_5 = var9_9;
            }
            var2_2 = var5_5;
        }
        if (var2_2 != null) {
            var11_11 = var2_2.intValue();
        } else lbl-1000:
        // 3 sources

        {
            var11_11 = 0;
            var2_2 = null;
        }
        var10_10 = 1;
        if (var1_1 != null && (var1_1 = var1_1.getVipInfo()) != null && (var1_1 = var1_1.getRequireMemberType()) != null && (var14_14 = var1_1.intValue()) == var10_10 || var11_11 >= var6_6) {
            var3_3 = var10_10;
        }
        return (boolean)var3_3;
    }

    public final boolean f(Subject serializable) {
        int n8;
        int n9;
        int n10 = 0;
        if (serializable != null && (serializable = ((Subject)serializable).getVipInfo()) != null && (serializable = ((VipInfo)serializable).getRequireMemberType()) != null && (n9 = ((Integer)serializable).intValue()) == (n8 = 1)) {
            n10 = n8;
        }
        return n10 != 0;
    }
}

