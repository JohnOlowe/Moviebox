/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import com.transsion.rewardscenterapi.PriceInfo;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ClaimResultDetail
implements Serializable {
    private final String activityId;
    private final String claimStatus;
    private final String fillStatus;
    private final String fulfillStatus;
    private final String id;
    private final String needClaim;
    private final String needFill;
    private final PriceInfo price;

    public ClaimResultDetail() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public ClaimResultDetail(String string2, String string3, PriceInfo priceInfo, String string4, String string5, String string6, String string7, String string8) {
        this.id = string2;
        this.activityId = string3;
        this.price = priceInfo;
        this.needClaim = string4;
        this.claimStatus = string5;
        this.needFill = string6;
        this.fillStatus = string7;
        this.fulfillStatus = string8;
    }

    public /* synthetic */ ClaimResultDetail(String object, String string2, PriceInfo object2, String object3, String string3, String string4, String string5, String string6, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        String string7;
        String string8;
        String string9;
        String string10;
        PriceInfo priceInfo;
        String string11;
        String string12;
        int n9 = n8;
        int n10 = n8 & 1;
        String string13 = null;
        if (n10 != 0) {
            n10 = 0;
            string12 = null;
        } else {
            string12 = object;
        }
        int n11 = n9 & 2;
        if (n11 != 0) {
            n11 = 0;
            string11 = null;
        } else {
            string11 = string2;
        }
        int n12 = n9 & 4;
        if (n12 != 0) {
            n12 = 0;
            priceInfo = null;
        } else {
            priceInfo = object2;
        }
        int n13 = n9 & 8;
        if (n13 != 0) {
            n13 = 0;
            string10 = null;
        } else {
            string10 = object3;
        }
        int n14 = n9 & 0x10;
        if (n14 != 0) {
            n14 = 0;
            string9 = null;
        } else {
            string9 = string3;
        }
        int n15 = n9 & 0x20;
        if (n15 != 0) {
            n15 = 0;
            string8 = null;
        } else {
            string8 = string4;
        }
        int n16 = n9 & 0x40;
        if (n16 != 0) {
            n16 = 0;
            string7 = null;
        } else {
            string7 = string5;
        }
        if ((n9 &= 0x80) == 0) {
            string13 = string6;
        }
        object = this;
        string2 = string12;
        object2 = string11;
        object3 = priceInfo;
        string3 = string10;
        string4 = string9;
        string5 = string8;
        string6 = string7;
        this(string12, string11, priceInfo, string10, string9, string8, string7, string13);
    }

    public static /* synthetic */ ClaimResultDetail copy$default(ClaimResultDetail claimResultDetail, String string2, String string3, PriceInfo priceInfo, String string4, String string5, String string6, String string7, String string8, int n8, Object object) {
        ClaimResultDetail claimResultDetail2 = claimResultDetail;
        int n9 = n8;
        int n10 = n8 & 1;
        String string9 = n10 != 0 ? claimResultDetail.id : string2;
        int n11 = n9 & 2;
        String string10 = n11 != 0 ? claimResultDetail2.activityId : string3;
        int n12 = n9 & 4;
        PriceInfo priceInfo2 = n12 != 0 ? claimResultDetail2.price : priceInfo;
        int n13 = n9 & 8;
        String string11 = n13 != 0 ? claimResultDetail2.needClaim : string4;
        int n14 = n9 & 0x10;
        String string12 = n14 != 0 ? claimResultDetail2.claimStatus : string5;
        int n15 = n9 & 0x20;
        String string13 = n15 != 0 ? claimResultDetail2.needFill : string6;
        int n16 = n9 & 0x40;
        String string14 = n16 != 0 ? claimResultDetail2.fillStatus : string7;
        String string15 = (n9 &= 0x80) != 0 ? claimResultDetail2.fulfillStatus : string8;
        string2 = string9;
        string3 = string10;
        priceInfo = priceInfo2;
        string4 = string11;
        string5 = string12;
        string6 = string13;
        string7 = string14;
        string8 = string15;
        return claimResultDetail.copy(string9, string10, priceInfo2, string11, string12, string13, string14, string15);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.activityId;
    }

    public final PriceInfo component3() {
        return this.price;
    }

    public final String component4() {
        return this.needClaim;
    }

    public final String component5() {
        return this.claimStatus;
    }

    public final String component6() {
        return this.needFill;
    }

    public final String component7() {
        return this.fillStatus;
    }

    public final String component8() {
        return this.fulfillStatus;
    }

    public final ClaimResultDetail copy(String string2, String string3, PriceInfo priceInfo, String string4, String string5, String string6, String string7, String string8) {
        ClaimResultDetail claimResultDetail = new ClaimResultDetail(string2, string3, priceInfo, string4, string5, string6, string7, string8);
        return claimResultDetail;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ClaimResultDetail;
        if (!bl2) {
            return false;
        }
        object = (ClaimResultDetail)object;
        Object object2 = this.id;
        Object object3 = ((ClaimResultDetail)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.activityId;
        object3 = ((ClaimResultDetail)object).activityId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.price;
        object3 = ((ClaimResultDetail)object).price;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.needClaim;
        object3 = ((ClaimResultDetail)object).needClaim;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.claimStatus;
        object3 = ((ClaimResultDetail)object).claimStatus;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.needFill;
        object3 = ((ClaimResultDetail)object).needFill;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.fillStatus;
        object3 = ((ClaimResultDetail)object).fillStatus;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.fulfillStatus;
        object = ((ClaimResultDetail)object).fulfillStatus;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final String getClaimStatus() {
        return this.claimStatus;
    }

    public final String getFillStatus() {
        return this.fillStatus;
    }

    public final String getFulfillStatus() {
        return this.fulfillStatus;
    }

    public final String getId() {
        return this.id;
    }

    public final String getNeedClaim() {
        return this.needClaim;
    }

    public final String getNeedFill() {
        return this.needFill;
    }

    public final PriceInfo getPrice() {
        return this.price;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.id;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.activityId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.price;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((PriceInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.needClaim;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.claimStatus;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.needFill;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.fillStatus;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.fulfillStatus;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.activityId;
        PriceInfo priceInfo = this.price;
        String string4 = this.needClaim;
        String string5 = this.claimStatus;
        String string6 = this.needFill;
        String string7 = this.fillStatus;
        String string8 = this.fulfillStatus;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ClaimResultDetail(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", activityId=");
        stringBuilder.append(string3);
        stringBuilder.append(", price=");
        stringBuilder.append(priceInfo);
        stringBuilder.append(", needClaim=");
        stringBuilder.append(string4);
        stringBuilder.append(", claimStatus=");
        stringBuilder.append(string5);
        stringBuilder.append(", needFill=");
        stringBuilder.append(string6);
        stringBuilder.append(", fillStatus=");
        stringBuilder.append(string7);
        stringBuilder.append(", fulfillStatus=");
        stringBuilder.append(string8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

