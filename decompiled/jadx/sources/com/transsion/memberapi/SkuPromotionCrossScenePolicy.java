package com.transsion.memberapi;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/transsion/memberapi/SkuPromotionCrossScenePolicy;", "", "offerPopupPushIntervalSeconds", "", "<init>", "(Ljava/lang/String;)V", "getOfferPopupPushIntervalSeconds", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SkuPromotionCrossScenePolicy {
    private final String offerPopupPushIntervalSeconds;

    public SkuPromotionCrossScenePolicy() {
        this((String) null, 1, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ SkuPromotionCrossScenePolicy copy$default(SkuPromotionCrossScenePolicy skuPromotionCrossScenePolicy, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = skuPromotionCrossScenePolicy.offerPopupPushIntervalSeconds;
        }
        return skuPromotionCrossScenePolicy.copy(str);
    }

    public final String component1() {
        return this.offerPopupPushIntervalSeconds;
    }

    public final SkuPromotionCrossScenePolicy copy(String str) {
        return new SkuPromotionCrossScenePolicy(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof SkuPromotionCrossScenePolicy) && Intrinsics.c(this.offerPopupPushIntervalSeconds, ((SkuPromotionCrossScenePolicy) obj).offerPopupPushIntervalSeconds)) {
            return true;
        }
        return false;
    }

    public final String getOfferPopupPushIntervalSeconds() {
        return this.offerPopupPushIntervalSeconds;
    }

    public int hashCode() {
        String str = this.offerPopupPushIntervalSeconds;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        String str = this.offerPopupPushIntervalSeconds;
        return "SkuPromotionCrossScenePolicy(offerPopupPushIntervalSeconds=" + str + ")";
    }

    public SkuPromotionCrossScenePolicy(String str) {
        this.offerPopupPushIntervalSeconds = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkuPromotionCrossScenePolicy(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str);
    }
}
