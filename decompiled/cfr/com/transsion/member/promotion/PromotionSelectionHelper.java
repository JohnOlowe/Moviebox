/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import com.transsion.member.promotion.PromotionSelectionHelper$findBestNonExpiredPair$$inlined$sortedBy$1;
import com.transsion.member.promotion.m;
import com.transsion.memberapi.SkuPromotionContent;
import com.transsion.memberapi.SkuPromotionItem;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class PromotionSelectionHelper {
    public static final PromotionSelectionHelper a;

    static {
        PromotionSelectionHelper promotionSelectionHelper;
        a = promotionSelectionHelper = new PromotionSelectionHelper();
    }

    private PromotionSelectionHelper() {
    }

    public final Pair a(List object) {
        PromotionSelectionHelper$findBestNonExpiredPair$$inlined$sortedBy$1 promotionSelectionHelper$findBestNonExpiredPair$$inlined$sortedBy$1;
        block1: {
            boolean bl;
            Intrinsics.h(object, "matchedPairs");
            object = (Iterable)object;
            promotionSelectionHelper$findBestNonExpiredPair$$inlined$sortedBy$1 = new PromotionSelectionHelper$findBestNonExpiredPair$$inlined$sortedBy$1();
            object = ((Iterable)CollectionsKt.I0((Iterable)object, promotionSelectionHelper$findBestNonExpiredPair$$inlined$sortedBy$1)).iterator();
            while (bl = object.hasNext()) {
                promotionSelectionHelper$findBestNonExpiredPair$$inlined$sortedBy$1 = object.next();
                Object object2 = promotionSelectionHelper$findBestNonExpiredPair$$inlined$sortedBy$1;
                object2 = (Pair)((Object)promotionSelectionHelper$findBestNonExpiredPair$$inlined$sortedBy$1);
                PromotionSelectionHelper promotionSelectionHelper = a;
                boolean bl2 = promotionSelectionHelper.b((SkuPromotionItem)(object2 = (SkuPromotionItem)((Pair)object2).getSecond()));
                if (bl2) continue;
                break block1;
            }
            bl = false;
            promotionSelectionHelper$findBestNonExpiredPair$$inlined$sortedBy$1 = null;
        }
        return (Pair)((Object)promotionSelectionHelper$findBestNonExpiredPair$$inlined$sortedBy$1);
    }

    public final boolean b(SkuPromotionItem object) {
        Intrinsics.h(object, "promotionItem");
        m m8 = m.a;
        long l8 = m8.a();
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        boolean bl = false;
        if (l10 <= 0) {
            return false;
        }
        int n8 = (object = ((SkuPromotionItem)object).getPromotionContent()) != null && (object = ((SkuPromotionContent)object).getCountdownHours()) != null ? RangesKt.f((Integer)object, 0) : 12;
        long l11 = n8;
        long l12 = 3600000L;
        l8 += (l11 *= l12);
        l11 = System.currentTimeMillis();
        long l13 = (l8 = RangesKt.g(l8 - l11, l9)) - l9;
        n8 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
        if (n8 == 0) {
            bl = true;
        }
        return bl;
    }
}

