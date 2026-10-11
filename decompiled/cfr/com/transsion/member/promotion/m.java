/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import com.tencent.mmkv.MMKV;
import com.transsion.member.c0;
import com.transsion.memberapi.SkuPromotionItem;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class m {
    public static final m a;

    static {
        m m8;
        a = m8 = new m();
    }

    private m() {
    }

    public static /* synthetic */ long d(m m8, SkuPromotionItem skuPromotionItem, long l8, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            skuPromotionItem = null;
        }
        if ((n8 &= 2) != 0) {
            l8 = System.currentTimeMillis();
        }
        return m8.c(skuPromotionItem, l8);
    }

    private final void e(SkuPromotionItem object) {
        if (object == null) {
            return;
        }
        object = ((SkuPromotionItem)object).getMarketingActivityItemId();
        c0 c02 = c0.a;
        Object object2 = c02.b();
        String string2 = "kv_promotion_dialog_marketing_activity_item_id";
        boolean bl = Intrinsics.c(object2 = ((MMKV)object2).getString(string2, null), object);
        if (bl) {
            return;
        }
        a$a.f(lg.a.a, "premium_discount", "PromotionCountdownManager --> resetCountdownIfActivityItemChanged() --> \u6d3b\u52a8ID\u4e0d\u4e00\u81f4\uff0c\u91cd\u7f6e\u6570\u636e", false, 4, null);
        this.f();
        c02.b().putLong("kv_promotion_dialog_first_show_time", 0L);
        c02.b().putString(string2, (String)object);
    }

    private final void f() {
        c0 c02 = c0.a;
        MMKV mMKV = c02.b();
        long l8 = 0L;
        mMKV.putLong("kv_promotion_push_show_window_start_time", l8);
        c02.b().putInt("kv_promotion_push_show_count_in_window", 0);
        c02.b().putLong("kv_promotion_dialog_show_window_start_time", l8);
        c02.b().putInt("kv_promotion_dialog_show_count_in_window", 0);
    }

    public final long a() {
        return c0.a.b().getLong("kv_promotion_dialog_first_show_time", 0L);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean b(long l8, SkuPromotionItem skuPromotionItem) {
        synchronized (this) {
            this.e(skuPromotionItem);
            long l9 = System.currentTimeMillis();
            long l10 = this.a();
            long l11 = 0L;
            long l12 = l10 == l11 ? 0 : (l10 < l11 ? -1 : 1);
            if (l12 == false) return 0 != 0;
            l12 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
            if (l12 < 0) return 0 != 0;
            long l13 = (l9 -= l10) - l8;
            int n8 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
            if (n8 < 0) return 0 != 0;
            return 1 != 0;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final long c(SkuPromotionItem object, long l8) {
        synchronized (this) {
            Throwable throwable2;
            block6: {
                block5: {
                    long l9;
                    try {
                        this.e((SkuPromotionItem)object);
                        l9 = this.a();
                        long l10 = 0L;
                        long l11 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
                        if (l11 == false) break block5;
                    }
                    catch (Throwable throwable2) {}
                    return l9;
                }
                a$a a$a = lg.a.a;
                String string2 = "premium_discount";
                String string3 = "PromotionCountdownManager --> resetCountdownIfActivityItemChanged() --> \u4fdd\u5b58\u9996\u6b21\u5c55\u793a\u65f6\u95f4";
                int n8 = 4;
                a$a.f(a$a, string2, string3, false, n8, null);
                Object object2 = c0.a;
                Object object3 = ((c0)object2).b();
                String string4 = "kv_promotion_dialog_first_show_time";
                ((MMKV)object3).putLong(string4, l8);
                if (object == null) break block6;
                object2 = ((c0)object2).b();
                object3 = "kv_promotion_dialog_marketing_activity_item_id";
                object = ((SkuPromotionItem)object).getMarketingActivityItemId();
                ((MMKV)object2).putString((String)object3, (String)object);
            }
            return l8;
            throw throwable2;
        }
    }
}

