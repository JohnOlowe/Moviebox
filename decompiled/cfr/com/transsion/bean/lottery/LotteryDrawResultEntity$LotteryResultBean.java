/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.lottery.LotteryDrawResultEntity$LotteryResultBean$a;
import com.transsion.bean.lottery.LotteryUserActivityInfoPriceBean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryDrawResultEntity$LotteryResultBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String activityId;
    private final String claimStatus;
    private final String fillStatus;
    private final String fulfillStatus;
    private final String id;
    private final String needClaim;
    private final String needFill;
    private final LotteryUserActivityInfoPriceBean price;

    static {
        LotteryDrawResultEntity$LotteryResultBean$a lotteryDrawResultEntity$LotteryResultBean$a = new LotteryDrawResultEntity$LotteryResultBean$a();
        CREATOR = lotteryDrawResultEntity$LotteryResultBean$a;
    }

    public LotteryDrawResultEntity$LotteryResultBean() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public LotteryDrawResultEntity$LotteryResultBean(String string2, String string3, LotteryUserActivityInfoPriceBean lotteryUserActivityInfoPriceBean, String string4, String string5, String string6, String string7, String string8) {
        this.id = string2;
        this.activityId = string3;
        this.price = lotteryUserActivityInfoPriceBean;
        this.needClaim = string4;
        this.claimStatus = string5;
        this.needFill = string6;
        this.fillStatus = string7;
        this.fulfillStatus = string8;
    }

    public /* synthetic */ LotteryDrawResultEntity$LotteryResultBean(String object, String string2, LotteryUserActivityInfoPriceBean object2, String object3, String string3, String string4, String string5, String string6, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        String string7;
        String string8;
        String string9;
        String string10;
        LotteryUserActivityInfoPriceBean lotteryUserActivityInfoPriceBean;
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
            lotteryUserActivityInfoPriceBean = null;
        } else {
            lotteryUserActivityInfoPriceBean = object2;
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
        object3 = lotteryUserActivityInfoPriceBean;
        string3 = string10;
        string4 = string9;
        string5 = string8;
        string6 = string7;
        this(string12, string11, lotteryUserActivityInfoPriceBean, string10, string9, string8, string7, string13);
    }

    public static /* synthetic */ LotteryDrawResultEntity$LotteryResultBean copy$default(LotteryDrawResultEntity$LotteryResultBean lotteryDrawResultEntity$LotteryResultBean, String string2, String string3, LotteryUserActivityInfoPriceBean lotteryUserActivityInfoPriceBean, String string4, String string5, String string6, String string7, String string8, int n8, Object object) {
        LotteryDrawResultEntity$LotteryResultBean lotteryDrawResultEntity$LotteryResultBean2 = lotteryDrawResultEntity$LotteryResultBean;
        int n9 = n8;
        int n10 = n8 & 1;
        String string9 = n10 != 0 ? lotteryDrawResultEntity$LotteryResultBean.id : string2;
        int n11 = n9 & 2;
        String string10 = n11 != 0 ? lotteryDrawResultEntity$LotteryResultBean2.activityId : string3;
        int n12 = n9 & 4;
        LotteryUserActivityInfoPriceBean lotteryUserActivityInfoPriceBean2 = n12 != 0 ? lotteryDrawResultEntity$LotteryResultBean2.price : lotteryUserActivityInfoPriceBean;
        int n13 = n9 & 8;
        String string11 = n13 != 0 ? lotteryDrawResultEntity$LotteryResultBean2.needClaim : string4;
        int n14 = n9 & 0x10;
        String string12 = n14 != 0 ? lotteryDrawResultEntity$LotteryResultBean2.claimStatus : string5;
        int n15 = n9 & 0x20;
        String string13 = n15 != 0 ? lotteryDrawResultEntity$LotteryResultBean2.needFill : string6;
        int n16 = n9 & 0x40;
        String string14 = n16 != 0 ? lotteryDrawResultEntity$LotteryResultBean2.fillStatus : string7;
        String string15 = (n9 &= 0x80) != 0 ? lotteryDrawResultEntity$LotteryResultBean2.fulfillStatus : string8;
        string2 = string9;
        string3 = string10;
        lotteryUserActivityInfoPriceBean = lotteryUserActivityInfoPriceBean2;
        string4 = string11;
        string5 = string12;
        string6 = string13;
        string7 = string14;
        string8 = string15;
        return lotteryDrawResultEntity$LotteryResultBean.copy(string9, string10, lotteryUserActivityInfoPriceBean2, string11, string12, string13, string14, string15);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.activityId;
    }

    public final LotteryUserActivityInfoPriceBean component3() {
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

    public final LotteryDrawResultEntity$LotteryResultBean copy(String string2, String string3, LotteryUserActivityInfoPriceBean lotteryUserActivityInfoPriceBean, String string4, String string5, String string6, String string7, String string8) {
        LotteryDrawResultEntity$LotteryResultBean lotteryDrawResultEntity$LotteryResultBean = new LotteryDrawResultEntity$LotteryResultBean(string2, string3, lotteryUserActivityInfoPriceBean, string4, string5, string6, string7, string8);
        return lotteryDrawResultEntity$LotteryResultBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LotteryDrawResultEntity$LotteryResultBean;
        if (!bl2) {
            return false;
        }
        object = (LotteryDrawResultEntity$LotteryResultBean)object;
        Object object2 = this.id;
        Object object3 = ((LotteryDrawResultEntity$LotteryResultBean)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.activityId;
        object3 = ((LotteryDrawResultEntity$LotteryResultBean)object).activityId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.price;
        object3 = ((LotteryDrawResultEntity$LotteryResultBean)object).price;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.needClaim;
        object3 = ((LotteryDrawResultEntity$LotteryResultBean)object).needClaim;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.claimStatus;
        object3 = ((LotteryDrawResultEntity$LotteryResultBean)object).claimStatus;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.needFill;
        object3 = ((LotteryDrawResultEntity$LotteryResultBean)object).needFill;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.fillStatus;
        object3 = ((LotteryDrawResultEntity$LotteryResultBean)object).fillStatus;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.fulfillStatus;
        object = ((LotteryDrawResultEntity$LotteryResultBean)object).fulfillStatus;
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

    public final LotteryUserActivityInfoPriceBean getPrice() {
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
            n8 = ((LotteryUserActivityInfoPriceBean)object).hashCode();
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
        LotteryUserActivityInfoPriceBean lotteryUserActivityInfoPriceBean = this.price;
        String string4 = this.needClaim;
        String string5 = this.claimStatus;
        String string6 = this.needFill;
        String string7 = this.fillStatus;
        String string8 = this.fulfillStatus;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LotteryResultBean(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", activityId=");
        stringBuilder.append(string3);
        stringBuilder.append(", price=");
        stringBuilder.append(lotteryUserActivityInfoPriceBean);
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

    public final void writeToParcel(Parcel parcel, int n8) {
        String string2;
        Intrinsics.h(parcel, "dest");
        Object object = this.id;
        parcel.writeString((String)object);
        object = this.activityId;
        parcel.writeString((String)object);
        object = this.price;
        if (object == null) {
            n8 = 0;
            string2 = null;
            parcel.writeInt(0);
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            ((LotteryUserActivityInfoPriceBean)object).writeToParcel(parcel, n8);
        }
        string2 = this.needClaim;
        parcel.writeString(string2);
        string2 = this.claimStatus;
        parcel.writeString(string2);
        string2 = this.needFill;
        parcel.writeString(string2);
        string2 = this.fillStatus;
        parcel.writeString(string2);
        string2 = this.fulfillStatus;
        parcel.writeString(string2);
    }
}

