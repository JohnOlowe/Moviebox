/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.LotteryModule$a;
import com.transsion.memberapi.ThreeInOnePopupTitle;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryModule
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String bannerUrl;
    private final Boolean enable;
    private final ThreeInOnePopupTitle firstTitle;
    private final ThreeInOnePopupTitle secondTitle;
    private final ThreeInOnePopupTitle thirdTitle;

    static {
        LotteryModule$a lotteryModule$a = new LotteryModule$a();
        CREATOR = lotteryModule$a;
    }

    public LotteryModule(Boolean bl, String string2, ThreeInOnePopupTitle threeInOnePopupTitle, ThreeInOnePopupTitle threeInOnePopupTitle2, ThreeInOnePopupTitle threeInOnePopupTitle3) {
        this.enable = bl;
        this.bannerUrl = string2;
        this.firstTitle = threeInOnePopupTitle;
        this.secondTitle = threeInOnePopupTitle2;
        this.thirdTitle = threeInOnePopupTitle3;
    }

    public static /* synthetic */ LotteryModule copy$default(LotteryModule lotteryModule, Boolean bl, String object, ThreeInOnePopupTitle object2, ThreeInOnePopupTitle object3, ThreeInOnePopupTitle threeInOnePopupTitle, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = lotteryModule.enable;
        }
        if ((n9 = n8 & 2) != 0) {
            object = lotteryModule.bannerUrl;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = lotteryModule.firstTitle;
        }
        ThreeInOnePopupTitle threeInOnePopupTitle2 = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object3 = lotteryModule.secondTitle;
        }
        ThreeInOnePopupTitle threeInOnePopupTitle3 = object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            threeInOnePopupTitle = lotteryModule.thirdTitle;
        }
        ThreeInOnePopupTitle threeInOnePopupTitle4 = threeInOnePopupTitle;
        object = lotteryModule;
        object2 = bl;
        object3 = object4;
        threeInOnePopupTitle = threeInOnePopupTitle2;
        object4 = threeInOnePopupTitle4;
        return lotteryModule.copy(bl, (String)object3, threeInOnePopupTitle2, threeInOnePopupTitle3, threeInOnePopupTitle4);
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

    public final ThreeInOnePopupTitle component5() {
        return this.thirdTitle;
    }

    public final LotteryModule copy(Boolean bl, String string2, ThreeInOnePopupTitle threeInOnePopupTitle, ThreeInOnePopupTitle threeInOnePopupTitle2, ThreeInOnePopupTitle threeInOnePopupTitle3) {
        LotteryModule lotteryModule = new LotteryModule(bl, string2, threeInOnePopupTitle, threeInOnePopupTitle2, threeInOnePopupTitle3);
        return lotteryModule;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LotteryModule;
        if (!bl2) {
            return false;
        }
        object = (LotteryModule)object;
        Object object2 = this.enable;
        Object object3 = ((LotteryModule)object).enable;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.bannerUrl;
        object3 = ((LotteryModule)object).bannerUrl;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.firstTitle;
        object3 = ((LotteryModule)object).firstTitle;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.secondTitle;
        object3 = ((LotteryModule)object).secondTitle;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.thirdTitle;
        object = ((LotteryModule)object).thirdTitle;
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

    public final ThreeInOnePopupTitle getThirdTitle() {
        return this.thirdTitle;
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
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((ThreeInOnePopupTitle)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.thirdTitle;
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
        ThreeInOnePopupTitle threeInOnePopupTitle3 = this.thirdTitle;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LotteryModule(enable=");
        stringBuilder.append(bl);
        stringBuilder.append(", bannerUrl=");
        stringBuilder.append(string2);
        stringBuilder.append(", firstTitle=");
        stringBuilder.append(threeInOnePopupTitle);
        stringBuilder.append(", secondTitle=");
        stringBuilder.append(threeInOnePopupTitle2);
        stringBuilder.append(", thirdTitle=");
        stringBuilder.append(threeInOnePopupTitle3);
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
        object = this.thirdTitle;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((ThreeInOnePopupTitle)object).writeToParcel(parcel, n8);
        }
    }
}

