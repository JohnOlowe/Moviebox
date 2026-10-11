package com.transsion.member.promotion;

import com.transsion.member.c0;
import com.transsion.memberapi.SkuPromotionItem;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public static final m f55611a = new m();

    private m() {
    }

    public static /* synthetic */ long d(m mVar, SkuPromotionItem skuPromotionItem, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            skuPromotionItem = null;
        }
        if ((i11 & 2) != 0) {
            j11 = System.currentTimeMillis();
        }
        return mVar.c(skuPromotionItem, j11);
    }

    private final void e(SkuPromotionItem skuPromotionItem) {
        if (skuPromotionItem != null) {
            String marketingActivityItemId = skuPromotionItem.getMarketingActivityItemId();
            c0 c0Var = c0.f1968a;
            if (!Intrinsics.c(c0Var.b().getString("kv_promotion_dialog_marketing_activity_item_id", (String) null), marketingActivityItemId)) {
                a.C0299a.f(a.f27369a, "premium_discount", "PromotionCountdownManager --> resetCountdownIfActivityItemChanged() --> 活动ID不一致，重置数据", false, 4, (Object) null);
                f();
                c0Var.b().putLong("kv_promotion_dialog_first_show_time", 0);
                c0Var.b().putString("kv_promotion_dialog_marketing_activity_item_id", marketingActivityItemId);
            }
        }
    }

    private final void f() {
        c0 c0Var = c0.f1968a;
        c0Var.b().putLong("kv_promotion_push_show_window_start_time", 0);
        c0Var.b().putInt("kv_promotion_push_show_count_in_window", 0);
        c0Var.b().putLong("kv_promotion_dialog_show_window_start_time", 0);
        c0Var.b().putInt("kv_promotion_dialog_show_count_in_window", 0);
    }

    public final long a() {
        return c0.f1968a.b().getLong("kv_promotion_dialog_first_show_time", 0);
    }

    public final synchronized boolean b(long j11, SkuPromotionItem skuPromotionItem) {
        boolean z10;
        e(skuPromotionItem);
        long currentTimeMillis = System.currentTimeMillis();
        long a11 = a();
        if (a11 == 0 || currentTimeMillis < a11 || currentTimeMillis - a11 < j11) {
            z10 = false;
        } else {
            z10 = true;
        }
        return z10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003a, code lost:
        return r11;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized long c(com.transsion.memberapi.SkuPromotionItem r10, long r11) {
        /*
            r9 = this;
            monitor-enter(r9)
            r9.e(r10)     // Catch:{ all -> 0x0037 }
            long r0 = r9.a()     // Catch:{ all -> 0x0037 }
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x0010
            monitor-exit(r9)
            return r0
        L_0x0010:
            lg.a$a r3 = lg.a.f27369a     // Catch:{ all -> 0x0037 }
            java.lang.String r4 = "premium_discount"
            java.lang.String r5 = "PromotionCountdownManager --> resetCountdownIfActivityItemChanged() --> 保存首次展示时间"
            r7 = 4
            r8 = 0
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0037 }
            com.transsion.member.c0 r0 = com.transsion.member.c0.f1968a     // Catch:{ all -> 0x0037 }
            com.tencent.mmkv.MMKV r1 = r0.b()     // Catch:{ all -> 0x0037 }
            java.lang.String r2 = "kv_promotion_dialog_first_show_time"
            r1.putLong(r2, r11)     // Catch:{ all -> 0x0037 }
            if (r10 == 0) goto L_0x0039
            com.tencent.mmkv.MMKV r0 = r0.b()     // Catch:{ all -> 0x0037 }
            java.lang.String r1 = "kv_promotion_dialog_marketing_activity_item_id"
            java.lang.String r10 = r10.getMarketingActivityItemId()     // Catch:{ all -> 0x0037 }
            r0.putString(r1, r10)     // Catch:{ all -> 0x0037 }
            goto L_0x0039
        L_0x0037:
            r10 = move-exception
            goto L_0x003b
        L_0x0039:
            monitor-exit(r9)
            return r11
        L_0x003b:
            monitor-exit(r9)     // Catch:{ all -> 0x0037 }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.promotion.m.c(com.transsion.memberapi.SkuPromotionItem, long):long");
    }
}
