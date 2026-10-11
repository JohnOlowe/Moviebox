/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class DrawResult
implements Serializable {
    private final String claimStatus;
    private final String drawResultId;
    private final String fillStatus;
    private final String fulfillStatus;
    private final String imgUrl;
    private final String needFill;
    private final String prizeType;
    private final String source;
    private final String title;

    public DrawResult() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public DrawResult(String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10) {
        this.drawResultId = string2;
        this.source = string3;
        this.claimStatus = string4;
        this.needFill = string5;
        this.fillStatus = string6;
        this.fulfillStatus = string7;
        this.imgUrl = string8;
        this.title = string9;
        this.prizeType = string10;
    }

    public /* synthetic */ DrawResult(String object, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        String string15;
        String string16;
        String string17;
        int n9 = n8;
        int n10 = n8 & 1;
        String string18 = null;
        if (n10 != 0) {
            n10 = 0;
            string17 = null;
        } else {
            string17 = object;
        }
        int n11 = n9 & 2;
        if (n11 != 0) {
            n11 = 0;
            string16 = null;
        } else {
            string16 = string2;
        }
        int n12 = n9 & 4;
        if (n12 != 0) {
            n12 = 0;
            string15 = null;
        } else {
            string15 = string3;
        }
        int n13 = n9 & 8;
        if (n13 != 0) {
            n13 = 0;
            string14 = null;
        } else {
            string14 = string4;
        }
        int n14 = n9 & 0x10;
        if (n14 != 0) {
            n14 = 0;
            string13 = null;
        } else {
            string13 = string5;
        }
        int n15 = n9 & 0x20;
        if (n15 != 0) {
            n15 = 0;
            string12 = null;
        } else {
            string12 = string6;
        }
        int n16 = n9 & 0x40;
        if (n16 != 0) {
            n16 = 0;
            string11 = null;
        } else {
            string11 = string7;
        }
        int n17 = n9 & 0x80;
        if (n17 != 0) {
            n17 = 0;
            string10 = null;
        } else {
            string10 = string8;
        }
        if ((n9 &= 0x100) == 0) {
            string18 = string9;
        }
        object = this;
        string2 = string17;
        string3 = string16;
        string4 = string15;
        string5 = string14;
        string6 = string13;
        string7 = string12;
        string8 = string11;
        string9 = string10;
        this(string17, string16, string15, string14, string13, string12, string11, string10, string18);
    }

    public static /* synthetic */ DrawResult copy$default(DrawResult drawResult, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, int n8, Object object) {
        DrawResult drawResult2 = drawResult;
        int n9 = n8;
        int n10 = n8 & 1;
        String string11 = n10 != 0 ? drawResult.drawResultId : string2;
        int n11 = n9 & 2;
        String string12 = n11 != 0 ? drawResult2.source : string3;
        int n12 = n9 & 4;
        String string13 = n12 != 0 ? drawResult2.claimStatus : string4;
        int n13 = n9 & 8;
        String string14 = n13 != 0 ? drawResult2.needFill : string5;
        int n14 = n9 & 0x10;
        String string15 = n14 != 0 ? drawResult2.fillStatus : string6;
        int n15 = n9 & 0x20;
        String string16 = n15 != 0 ? drawResult2.fulfillStatus : string7;
        int n16 = n9 & 0x40;
        String string17 = n16 != 0 ? drawResult2.imgUrl : string8;
        int n17 = n9 & 0x80;
        String string18 = n17 != 0 ? drawResult2.title : string9;
        String string19 = (n9 &= 0x100) != 0 ? drawResult2.prizeType : string10;
        string2 = string11;
        string3 = string12;
        string4 = string13;
        string5 = string14;
        string6 = string15;
        string7 = string16;
        string8 = string17;
        string9 = string18;
        string10 = string19;
        return drawResult.copy(string11, string12, string13, string14, string15, string16, string17, string18, string19);
    }

    public final String component1() {
        return this.drawResultId;
    }

    public final String component2() {
        return this.source;
    }

    public final String component3() {
        return this.claimStatus;
    }

    public final String component4() {
        return this.needFill;
    }

    public final String component5() {
        return this.fillStatus;
    }

    public final String component6() {
        return this.fulfillStatus;
    }

    public final String component7() {
        return this.imgUrl;
    }

    public final String component8() {
        return this.title;
    }

    public final String component9() {
        return this.prizeType;
    }

    public final DrawResult copy(String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10) {
        DrawResult drawResult = new DrawResult(string2, string3, string4, string5, string6, string7, string8, string9, string10);
        return drawResult;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof DrawResult;
        if (!bl2) {
            return false;
        }
        object = (DrawResult)object;
        String string2 = this.drawResultId;
        String string3 = ((DrawResult)object).drawResultId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.source;
        string3 = ((DrawResult)object).source;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.claimStatus;
        string3 = ((DrawResult)object).claimStatus;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.needFill;
        string3 = ((DrawResult)object).needFill;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.fillStatus;
        string3 = ((DrawResult)object).fillStatus;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.fulfillStatus;
        string3 = ((DrawResult)object).fulfillStatus;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.imgUrl;
        string3 = ((DrawResult)object).imgUrl;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.title;
        string3 = ((DrawResult)object).title;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.prizeType;
        object = ((DrawResult)object).prizeType;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getClaimStatus() {
        return this.claimStatus;
    }

    public final String getDrawResultId() {
        return this.drawResultId;
    }

    public final String getFillStatus() {
        return this.fillStatus;
    }

    public final String getFulfillStatus() {
        return this.fulfillStatus;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final String getNeedFill() {
        return this.needFill;
    }

    public final String getPrizeType() {
        return this.prizeType;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.drawResultId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.source;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.claimStatus;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.needFill;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.fillStatus;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.fulfillStatus;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.imgUrl;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.title;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.prizeType;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.drawResultId;
        String string3 = this.source;
        String string4 = this.claimStatus;
        String string5 = this.needFill;
        String string6 = this.fillStatus;
        String string7 = this.fulfillStatus;
        String string8 = this.imgUrl;
        String string9 = this.title;
        String string10 = this.prizeType;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DrawResult(drawResultId=");
        stringBuilder.append(string2);
        stringBuilder.append(", source=");
        stringBuilder.append(string3);
        stringBuilder.append(", claimStatus=");
        stringBuilder.append(string4);
        stringBuilder.append(", needFill=");
        stringBuilder.append(string5);
        stringBuilder.append(", fillStatus=");
        stringBuilder.append(string6);
        stringBuilder.append(", fulfillStatus=");
        stringBuilder.append(string7);
        stringBuilder.append(", imgUrl=");
        stringBuilder.append(string8);
        stringBuilder.append(", title=");
        stringBuilder.append(string9);
        stringBuilder.append(", prizeType=");
        stringBuilder.append(string10);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

