package com.transsion.member.promotion;

import com.transsion.memberapi.SkuPromotionContent;
import com.transsion.memberapi.SkuPromotionItem;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: source */
public final class PromotionSelectionHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final PromotionSelectionHelper f55581a = new PromotionSelectionHelper();

    private PromotionSelectionHelper() {
    }

    public final Pair a(List list) {
        Object obj;
        Intrinsics.h(list, "matchedPairs");
        Iterator it = CollectionsKt.I0(list, new PromotionSelectionHelper$findBestNonExpiredPair$$inlined$sortedBy$1()).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!f55581a.b((SkuPromotionItem) ((Pair) obj).getSecond())) {
                break;
            }
        }
        return (Pair) obj;
    }

    public final boolean b(SkuPromotionItem skuPromotionItem) {
        int i11;
        Integer countdownHours;
        Intrinsics.h(skuPromotionItem, "promotionItem");
        long a11 = m.f55611a.a();
        if (a11 <= 0) {
            return false;
        }
        SkuPromotionContent promotionContent = skuPromotionItem.getPromotionContent();
        if (promotionContent == null || (countdownHours = promotionContent.getCountdownHours()) == null) {
            i11 = 12;
        } else {
            i11 = RangesKt.f(countdownHours.intValue(), 0);
        }
        if (RangesKt.g((a11 + (((long) i11) * 3600000)) - System.currentTimeMillis(), 0) == 0) {
            return true;
        }
        return false;
    }
}
