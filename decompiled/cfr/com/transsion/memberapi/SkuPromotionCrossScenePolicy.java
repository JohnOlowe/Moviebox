/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SkuPromotionCrossScenePolicy {
    private final String offerPopupPushIntervalSeconds;

    public SkuPromotionCrossScenePolicy() {
        this(null, 1, null);
    }

    public SkuPromotionCrossScenePolicy(String string2) {
        this.offerPopupPushIntervalSeconds = string2;
    }

    public /* synthetic */ SkuPromotionCrossScenePolicy(String string2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            string2 = null;
        }
        this(string2);
    }

    public static /* synthetic */ SkuPromotionCrossScenePolicy copy$default(SkuPromotionCrossScenePolicy skuPromotionCrossScenePolicy, String string2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = skuPromotionCrossScenePolicy.offerPopupPushIntervalSeconds;
        }
        return skuPromotionCrossScenePolicy.copy(string2);
    }

    public final String component1() {
        return this.offerPopupPushIntervalSeconds;
    }

    public final SkuPromotionCrossScenePolicy copy(String string2) {
        SkuPromotionCrossScenePolicy skuPromotionCrossScenePolicy = new SkuPromotionCrossScenePolicy(string2);
        return skuPromotionCrossScenePolicy;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SkuPromotionCrossScenePolicy;
        if (!bl2) {
            return false;
        }
        object = (SkuPromotionCrossScenePolicy)object;
        String string2 = this.offerPopupPushIntervalSeconds;
        object = ((SkuPromotionCrossScenePolicy)object).offerPopupPushIntervalSeconds;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getOfferPopupPushIntervalSeconds() {
        return this.offerPopupPushIntervalSeconds;
    }

    public int hashCode() {
        int n8;
        String string2 = this.offerPopupPushIntervalSeconds;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        return n8;
    }

    public String toString() {
        String string2 = this.offerPopupPushIntervalSeconds;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SkuPromotionCrossScenePolicy(offerPopupPushIntervalSeconds=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

