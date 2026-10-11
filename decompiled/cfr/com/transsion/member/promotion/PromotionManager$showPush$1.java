/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import com.transsion.member.promotion.j;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

final class PromotionManager$showPush$1
extends FunctionReferenceImpl
implements Function2 {
    PromotionManager$showPush$1(Object object) {
        super(2, object, j.class, "canShow", "canShow(JI)Z", 0);
    }

    public final Boolean invoke(long l8, int n8) {
        return ((j)this.receiver).a(l8, n8);
    }
}

