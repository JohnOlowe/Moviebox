package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J>\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001aR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006%"}, d2 = {"Lcom/transsion/memberapi/LotteryDisableModule;", "Landroid/os/Parcelable;", "enable", "", "bannerUrl", "", "firstTitle", "Lcom/transsion/memberapi/ThreeInOnePopupTitle;", "secondTitle", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/transsion/memberapi/ThreeInOnePopupTitle;Lcom/transsion/memberapi/ThreeInOnePopupTitle;)V", "getEnable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBannerUrl", "()Ljava/lang/String;", "getFirstTitle", "()Lcom/transsion/memberapi/ThreeInOnePopupTitle;", "getSecondTitle", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/transsion/memberapi/ThreeInOnePopupTitle;Lcom/transsion/memberapi/ThreeInOnePopupTitle;)Lcom/transsion/memberapi/LotteryDisableModule;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class LotteryDisableModule implements Parcelable {
    public static final Parcelable.Creator<LotteryDisableModule> CREATOR = new a();
    private final String bannerUrl;
    private final Boolean enable;
    private final ThreeInOnePopupTitle firstTitle;
    private final ThreeInOnePopupTitle secondTitle;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final LotteryDisableModule createFromParcel(Parcel parcel) {
            Boolean bool;
            ThreeInOnePopupTitle threeInOnePopupTitle;
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            ThreeInOnePopupTitle threeInOnePopupTitle2 = null;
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
            ThreeInOnePopupTitle threeInOnePopupTitle3 = threeInOnePopupTitle;
            if (parcel.readInt() != 0) {
                threeInOnePopupTitle2 = ThreeInOnePopupTitle.CREATOR.createFromParcel(parcel);
            }
            return new LotteryDisableModule(bool, readString, threeInOnePopupTitle3, threeInOnePopupTitle2);
        }

        /* renamed from: b */
        public final LotteryDisableModule[] newArray(int i11) {
            return new LotteryDisableModule[i11];
        }
    }

    public LotteryDisableModule(Boolean bool, String str, ThreeInOnePopupTitle threeInOnePopupTitle, ThreeInOnePopupTitle threeInOnePopupTitle2) {
        this.enable = bool;
        this.bannerUrl = str;
        this.firstTitle = threeInOnePopupTitle;
        this.secondTitle = threeInOnePopupTitle2;
    }

    public static /* synthetic */ LotteryDisableModule copy$default(LotteryDisableModule lotteryDisableModule, Boolean bool, String str, ThreeInOnePopupTitle threeInOnePopupTitle, ThreeInOnePopupTitle threeInOnePopupTitle2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = lotteryDisableModule.enable;
        }
        if ((i11 & 2) != 0) {
            str = lotteryDisableModule.bannerUrl;
        }
        if ((i11 & 4) != 0) {
            threeInOnePopupTitle = lotteryDisableModule.firstTitle;
        }
        if ((i11 & 8) != 0) {
            threeInOnePopupTitle2 = lotteryDisableModule.secondTitle;
        }
        return lotteryDisableModule.copy(bool, str, threeInOnePopupTitle, threeInOnePopupTitle2);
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

    public final LotteryDisableModule copy(Boolean bool, String str, ThreeInOnePopupTitle threeInOnePopupTitle, ThreeInOnePopupTitle threeInOnePopupTitle2) {
        return new LotteryDisableModule(bool, str, threeInOnePopupTitle, threeInOnePopupTitle2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LotteryDisableModule)) {
            return false;
        }
        LotteryDisableModule lotteryDisableModule = (LotteryDisableModule) obj;
        if (Intrinsics.c(this.enable, lotteryDisableModule.enable) && Intrinsics.c(this.bannerUrl, lotteryDisableModule.bannerUrl) && Intrinsics.c(this.firstTitle, lotteryDisableModule.firstTitle) && Intrinsics.c(this.secondTitle, lotteryDisableModule.secondTitle)) {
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

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        Boolean bool = this.enable;
        int i14 = 0;
        if (bool == null) {
            i11 = 0;
        } else {
            i11 = bool.hashCode();
        }
        int i15 = i11 * 31;
        String str = this.bannerUrl;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        ThreeInOnePopupTitle threeInOnePopupTitle = this.firstTitle;
        if (threeInOnePopupTitle == null) {
            i13 = 0;
        } else {
            i13 = threeInOnePopupTitle.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        ThreeInOnePopupTitle threeInOnePopupTitle2 = this.secondTitle;
        if (threeInOnePopupTitle2 != null) {
            i14 = threeInOnePopupTitle2.hashCode();
        }
        return i17 + i14;
    }

    public String toString() {
        Boolean bool = this.enable;
        String str = this.bannerUrl;
        ThreeInOnePopupTitle threeInOnePopupTitle = this.firstTitle;
        ThreeInOnePopupTitle threeInOnePopupTitle2 = this.secondTitle;
        return "LotteryDisableModule(enable=" + bool + ", bannerUrl=" + str + ", firstTitle=" + threeInOnePopupTitle + ", secondTitle=" + threeInOnePopupTitle2 + ")";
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
            return;
        }
        parcel.writeInt(1);
        threeInOnePopupTitle2.writeToParcel(parcel, i11);
    }
}
