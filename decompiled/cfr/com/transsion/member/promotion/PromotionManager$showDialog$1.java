/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import com.transsion.member.promotion.g;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

final class PromotionManager$showDialog$1
extends FunctionReferenceImpl
implements Function2 {
    PromotionManager$showDialog$1(Object object) {
        super(2, object, g.class, "canShow", "canShow(JI)Z", 0);
    }

    public final Boolean invoke(long l8, int n8) {
        return ((g)this.receiver).a(l8, n8);
    }
}

