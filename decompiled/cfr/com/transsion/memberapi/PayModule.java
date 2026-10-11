/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.PayModule$a;
import com.transsion.memberapi.ThreeInOnePopupTitle;
import kotlin.jvm.internal.Intrinsics;

public final class PayModule
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final Boolean enable;
    private final String money;
    private final String skuId;
    private final ThreeInOnePopupTitle text;

    static {
        PayModule$a payModule$a = new PayModule$a();
        CREATOR = payModule$a;
    }

    public PayModule(Boolean bl, String string2, ThreeInOnePopupTitle threeInOnePopupTitle, String string3) {
        this.enable = bl;
        this.money = string2;
        this.text = threeInOnePopupTitle;
        this.skuId = string3;
    }

    public static /* synthetic */ PayModule copy$default(PayModule payModule, Boolean bl, String string2, ThreeInOnePopupTitle threeInOnePopupTitle, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = payModule.enable;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = payModule.money;
        }
        if ((n9 = n8 & 4) != 0) {
            threeInOnePopupTitle = payModule.text;
        }
        if ((n8 &= 8) != 0) {
            string3 = payModule.skuId;
        }
        return payModule.copy(bl, string2, threeInOnePopupTitle, string3);
    }

    public final Boolean component1() {
        return this.enable;
    }

    public final String component2() {
        return this.money;
    }

    public final ThreeInOnePopupTitle component3() {
        return this.text;
    }

    public final String component4() {
        return this.skuId;
    }

    public final PayModule copy(Boolean bl, String string2, ThreeInOnePopupTitle threeInOnePopupTitle, String string3) {
        PayModule payModule = new PayModule(bl, string2, threeInOnePopupTitle, string3);
        return payModule;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PayModule;
        if (!bl2) {
            return false;
        }
        object = (PayModule)object;
        Object object2 = this.enable;
        Object object3 = ((PayModule)object).enable;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.money;
        object3 = ((PayModule)object).money;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.text;
        object3 = ((PayModule)object).text;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.skuId;
        object = ((PayModule)object).skuId;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final String getMoney() {
        return this.money;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final ThreeInOnePopupTitle getText() {
        return this.text;
    }

    public int hashCode() {
        int n8;
        int n9;
        Boolean bl = this.enable;
        int n10 = 0;
        if (bl == null) {
            n9 = 0;
            bl = null;
        } else {
            n9 = ((Object)bl).hashCode();
        }
        n9 *= 31;
        Object object = this.money;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.text;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((ThreeInOnePopupTitle)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.skuId;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        Boolean bl = this.enable;
        String string2 = this.money;
        ThreeInOnePopupTitle threeInOnePopupTitle = this.text;
        String string3 = this.skuId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PayModule(enable=");
        stringBuilder.append(bl);
        stringBuilder.append(", money=");
        stringBuilder.append(string2);
        stringBuilder.append(", text=");
        stringBuilder.append(threeInOnePopupTitle);
        stringBuilder.append(", skuId=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.enable;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = ((Boolean)object).booleanValue();
            parcel.writeInt(n10);
        }
        object = this.money;
        parcel.writeString((String)object);
        object = this.text;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((ThreeInOnePopupTitle)object).writeToParcel(parcel, n8);
        }
        String string2 = this.skuId;
        parcel.writeString(string2);
    }
}

