package com.transsion.member.promotion;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
/* synthetic */ class PromotionManager$showDialog$1 extends FunctionReferenceImpl implements Function2<Long, Integer, Boolean> {
    PromotionManager$showDialog$1(Object obj) {
        super(2, obj, g.class, "canShow", "canShow(JI)Z", 0);
    }

    public final Boolean invoke(long j11, int i11) {
        return Boolean.valueOf(((g) this.receiver).a(j11, i11));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).longValue(), ((Number) obj2).intValue());
    }
}
