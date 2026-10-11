/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.LotteryDisableModule$a;
import com.transsion.memberapi.ThreeInOnePopupTitle;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryDisableModule
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String bannerUrl;
    private final Boolean enable;
    private final ThreeInOnePopupTitle firstTitle;
    private final ThreeInOnePopupTitle secondTitle;

    static {
        LotteryDisableModule$a lotteryDisableModule$a = new LotteryDisableModule$a();
        CREATOR = lotteryDisableModule$a;
    }

    public LotteryDisableModule(Boolean bl, String string2, ThreeInOnePopupTitle threeInOnePopupTitle, ThreeInOnePopupTitle threeInOnePopupTitle2) {
        this.enable = bl;
        this.bannerUrl = string2;
        this.firstTitle = threeInOnePopupTitle;
        this.secondTitle = threeInOnePopupTitle2;
    }

    public static /* synthetic */ LotteryDisableModule copy$default(LotteryDisableModule lotteryDisableModule, Boolean bl, String string2, ThreeInOnePopupTitle threeInOnePopupTitle, ThreeInOnePopupTitle threeInOnePopupTitle2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = lotteryDisableModule.enable;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = lotteryDisableModule.bannerUrl;
        }
        if ((n9 = n8 & 4) != 0) {
            threeInOnePopupTitle = lotteryDisableModule.firstTitle;
        }
        if ((n8 &= 8) != 0) {
            threeInOnePopupTitle2 = lotteryDisableModule.secondTitle;
        }
        return lotteryDisableModule.copy(bl, string2, threeInOnePopupTitle, threeInOnePopupTitle2);
    }

    public final Boolean component1() {
        return this.enable;
    }

    public final String component2() {
        return this.bannerUrl;
    }

    public final ThreeInOnePopupTitle component3() {
        return this.firstTitle;
    }

    public final ThreeInOnePopupTitle component4() {
        return this.secondTitle;
    }

    public final LotteryDisableModule copy(Boolean bl, String string2, ThreeInOnePopupTitle threeInOnePopupTitle, ThreeInOnePopupTitle threeInOnePopupTitle2) {
        LotteryDisableModule lotteryDisableModule = new LotteryDisableModule(bl, string2, threeInOnePopupTitle, threeInOnePopupTitle2);
        return lotteryDisableModule;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LotteryDisableModule;
        if (!bl2) {
            return false;
        }
        object = (LotteryDisableModule)object;
        Object object2 = this.enable;
        Object object3 = ((LotteryDisableModule)object).enable;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.bannerUrl;
        object3 = ((LotteryDisableModule)object).bannerUrl;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.firstTitle;
        object3 = ((LotteryDisableModule)object).firstTitle;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.secondTitle;
        object = ((LotteryDisableModule)object).secondTitle;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getBannerUrl() {
        return this.bannerUrl;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final ThreeInOnePopupTitle getFirstTitle() {
        return this.firstTitle;
    }

    public final ThreeInOnePopupTitle getSecondTitle() {
        return this.secondTitle;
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
        Object object = this.bannerUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.firstTitle;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((ThreeInOnePopupTitle)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.secondTitle;
        if (object != null) {
            n10 = ((ThreeInOnePopupTitle)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        Boolean bl = this.enable;
        String string2 = this.bannerUrl;
        ThreeInOnePopupTitle threeInOnePopupTitle = this.firstTitle;
        ThreeInOnePopupTitle threeInOnePopupTitle2 = this.secondTitle;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LotteryDisableModule(enable=");
        stringBuilder.append(bl);
        stringBuilder.append(", bannerUrl=");
        stringBuilder.append(string2);
        stringBuilder.append(", firstTitle=");
        stringBuilder.append(threeInOnePopupTitle);
        stringBuilder.append(", secondTitle=");
        stringBuilder.append(threeInOnePopupTitle2);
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
        object = this.bannerUrl;
        parcel.writeString((String)object);
        object = this.firstTitle;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((ThreeInOnePopupTitle)object).writeToParcel(parcel, n8);
        }
        object = this.secondTitle;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((ThreeInOnePopupTitle)object).writeToParcel(parcel, n8);
        }
    }
}

