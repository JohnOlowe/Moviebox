package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003JJ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0006\u0010\u001c\u001a\u00020\u001dJ\u0013\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001dHÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001dR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012¨\u0006("}, d2 = {"Lcom/transsion/memberapi/LotteryModule;", "Landroid/os/Parcelable;", "enable", "", "bannerUrl", "", "firstTitle", "Lcom/transsion/memberapi/ThreeInOnePopupTitle;", "secondTitle", "thirdTitle", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/transsion/memberapi/ThreeInOnePopupTitle;Lcom/transsion/memberapi/ThreeInOnePopupTitle;Lcom/transsion/memberapi/ThreeInOnePopupTitle;)V", "getEnable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBannerUrl", "()Ljava/lang/String;", "getFirstTitle", "()Lcom/transsion/memberapi/ThreeInOnePopupTitle;", "getSecondTitle", "getThirdTitle", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/transsion/memberapi/ThreeInOnePopupTitle;Lcom/transsion/memberapi/ThreeInOnePopupTitle;Lcom/transsion/memberapi/ThreeInOnePopupTitle;)Lcom/transsion/memberapi/LotteryModule;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class LotteryModule implements Parcelable {
    public static final Parcelable.Creator<LotteryModule> CREATOR = new a();
    private final String bannerUrl;
    private final Boolean enable;
    private final ThreeInOnePopupTitle firstTitle;
    private final ThreeInOnePopupTitle secondTitle;
    private final ThreeInOnePopupTitle thirdTitle;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final LotteryModule createFromParcel(Parcel parcel) {
            Boolean bool;
            ThreeInOnePopupTitle threeInOnePopupTitle;
            ThreeInOnePopupTitle threeInOnePopupTitle2;
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            ThreeInOnePopupTitle threeInOnePopupTitle3 = null;
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                if (parcel.readInt() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                bool = Boolean.valueOf(z10);
            }
            String readString = parcel.readString();
            if (parcel.readInt() == 0) {
                threeInOnePopupTitle = null;
            } else {
                threeInOnePopupTitle = ThreeInOnePopupTitle.CREATOR.createFromParcel(parcel);
            }
            ThreeInOnePopupTitle threeInOnePopupTitle4 = threeInOnePopupTitle;
            if (parcel.readInt() == 0) {
                threeInOnePopupTitle2 = null;
            } else {
                threeInOnePopupTitle2 = ThreeInOnePopupTitle.CREATOR.createFromParcel(parcel);
            }
            ThreeInOnePopupTitle threeInOnePopupTitle5 = threeInOnePopupTitle2;
            if (parcel.readInt() != 0) {
                threeInOnePopupTitle3 = ThreeInOnePopupTitle.CREATOR.createFromParcel(parcel);
            }
            return new LotteryModule(bool, readString, threeInOnePopupTitle4, threeInOnePopupTitle5, threeInOnePopupTitle3);
        }

        /* renamed from: b */
        public final LotteryModule[] newArray(int i11) {
            return new LotteryModule[i11];
        }
    }

    public LotteryModule(Boolean bool, String str, ThreeInOnePopupTitle threeInOnePopupTitle, ThreeInOnePopupTitle threeInOnePopupTitle2, ThreeInOnePopupTitle threeInOnePopupTitle3) {
        this.enable = bool;
        this.bannerUrl = str;
        this.firstTitle = threeInOnePopupTitle;
        this.secondTitle = threeInOnePopupTitle2;
        this.thirdTitle = threeInOnePopupTitle3;
    }

    public static /* synthetic */ LotteryModule copy$default(LotteryModule lotteryModule, Boolean bool, String str, ThreeInOnePopupTitle threeInOnePopupTitle, ThreeInOnePopupTitle threeInOnePopupTitle2, ThreeInOnePopupTitle threeInOnePopupTitle3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = lotteryModule.enable;
        }
        if ((i11 & 2) != 0) {
            str = lotteryModule.bannerUrl;
        }
        String str2 = str;
        if ((i11 & 4) != 0) {
            threeInOnePopupTitle = lotteryModule.firstTitle;
        }
        ThreeInOnePopupTitle threeInOnePopupTitle4 = threeInOnePopupTitle;
        if ((i11 & 8) != 0) {
            threeInOnePopupTitle2 = lotteryModule.secondTitle;
        }
        ThreeInOnePopupTitle threeInOnePopupTitle5 = threeInOnePopupTitle2;
        if ((i11 & 16) != 0) {
            threeInOnePopupTitle3 = lotteryModule.thirdTitle;
        }
        return lotteryModule.copy(bool, str2, threeInOnePopupTitle4, threeInOnePopupTitle5, threeInOnePopupTitle3);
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

    public final LotteryModule copy(Boolean bool, String str, ThreeInOnePopupTitle threeInOnePopupTitle, ThreeInOnePopupTitle threeInOnePopupTitle2, ThreeInOnePopupTitle threeInOnePopupTitle3) {
        return new LotteryModule(bool, str, threeInOnePopupTitle, threeInOnePopupTitle2, threeInOnePopupTitle3);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LotteryModule)) {
            return false;
        }
        LotteryModule lotteryModule = (LotteryModule) obj;
        if (Intrinsics.c(this.enable, lotteryModule.enable) && Intrinsics.c(this.bannerUrl, lotteryModule.bannerUrl) && Intrinsics.c(this.firstTitle, lotteryModule.firstTitle) && Intrinsics.c(this.secondTitle, lotteryModule.secondTitle) && Intrinsics.c(this.thirdTitle, lotteryModule.thirdTitle)) {
            return true;
        }
        return false;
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
        int i11;
        int i12;
        int i13;
        int i14;
        Boolean bool = this.enable;
        int i15 = 0;
        if (bool == null) {
            i11 = 0;
        } else {
            i11 = bool.hashCode();
        }
        int i16 = i11 * 31;
        String str = this.bannerUrl;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i17 = (i16 + i12) * 31;
        ThreeInOnePopupTitle threeInOnePopupTitle = this.firstTitle;
        if (threeInOnePopupTitle == null) {
            i13 = 0;
        } else {
            i13 = threeInOnePopupTitle.hashCode();
        }
        int i18 = (i17 + i13) * 31;
        ThreeInOnePopupTitle threeInOnePopupTitle2 = this.secondTitle;
        if (threeInOnePopupTitle2 == null) {
            i14 = 0;
        } else {
            i14 = threeInOnePopupTitle2.hashCode();
        }
        int i19 = (i18 + i14) * 31;
        ThreeInOnePopupTitle threeInOnePopupTitle3 = this.thirdTitle;
        if (threeInOnePopupTitle3 != null) {
            i15 = threeInOnePopupTitle3.hashCode();
        }
        return i19 + i15;
    }

    public String toString() {
        Boolean bool = this.enable;
        String str = this.bannerUrl;
        ThreeInOnePopupTitle threeInOnePopupTitle = this.firstTitle;
        ThreeInOnePopupTitle threeInOnePopupTitle2 = this.secondTitle;
        ThreeInOnePopupTitle threeInOnePopupTitle3 = this.thirdTitle;
        return "LotteryModule(enable=" + bool + ", bannerUrl=" + str + ", firstTitle=" + threeInOnePopupTitle + ", secondTitle=" + threeInOnePopupTitle2 + ", thirdTitle=" + threeInOnePopupTitle3 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        Boolean bool = this.enable;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.bannerUrl);
        ThreeInOnePopupTitle threeInOnePopupTitle = this.firstTitle;
        if (threeInOnePopupTitle == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threeInOnePopupTitle.writeToParcel(parcel, i11);
        }
        ThreeInOnePopupTitle threeInOnePopupTitle2 = this.secondTitle;
        if (threeInOnePopupTitle2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threeInOnePopupTitle2.writeToParcel(parcel, i11);
        }
        ThreeInOnePopupTitle threeInOnePopupTitle3 = this.thirdTitle;
        if (threeInOnePopupTitle3 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        threeInOnePopupTitle3.writeToParcel(parcel, i11);
    }
}
