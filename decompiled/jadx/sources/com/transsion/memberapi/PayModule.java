package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J>\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001aR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006%"}, d2 = {"Lcom/transsion/memberapi/PayModule;", "Landroid/os/Parcelable;", "enable", "", "money", "", "text", "Lcom/transsion/memberapi/ThreeInOnePopupTitle;", "skuId", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/transsion/memberapi/ThreeInOnePopupTitle;Ljava/lang/String;)V", "getEnable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMoney", "()Ljava/lang/String;", "getText", "()Lcom/transsion/memberapi/ThreeInOnePopupTitle;", "getSkuId", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/transsion/memberapi/ThreeInOnePopupTitle;Ljava/lang/String;)Lcom/transsion/memberapi/PayModule;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PayModule implements Parcelable {
    public static final Parcelable.Creator<PayModule> CREATOR = new a();
    private final Boolean enable;
    private final String money;
    private final String skuId;
    private final ThreeInOnePopupTitle text;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final PayModule createFromParcel(Parcel parcel) {
            Boolean bool;
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            ThreeInOnePopupTitle threeInOnePopupTitle = null;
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
            if (parcel.readInt() != 0) {
                threeInOnePopupTitle = ThreeInOnePopupTitle.CREATOR.createFromParcel(parcel);
            }
            return new PayModule(bool, readString, threeInOnePopupTitle, parcel.readString());
        }

        /* renamed from: b */
        public final PayModule[] newArray(int i11) {
            return new PayModule[i11];
        }
    }

    public PayModule(Boolean bool, String str, ThreeInOnePopupTitle threeInOnePopupTitle, String str2) {
        this.enable = bool;
        this.money = str;
        this.text = threeInOnePopupTitle;
        this.skuId = str2;
    }

    public static /* synthetic */ PayModule copy$default(PayModule payModule, Boolean bool, String str, ThreeInOnePopupTitle threeInOnePopupTitle, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = payModule.enable;
        }
        if ((i11 & 2) != 0) {
            str = payModule.money;
        }
        if ((i11 & 4) != 0) {
            threeInOnePopupTitle = payModule.text;
        }
        if ((i11 & 8) != 0) {
            str2 = payModule.skuId;
        }
        return payModule.copy(bool, str, threeInOnePopupTitle, str2);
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

    public final PayModule copy(Boolean bool, String str, ThreeInOnePopupTitle threeInOnePopupTitle, String str2) {
        return new PayModule(bool, str, threeInOnePopupTitle, str2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayModule)) {
            return false;
        }
        PayModule payModule = (PayModule) obj;
        if (Intrinsics.c(this.enable, payModule.enable) && Intrinsics.c(this.money, payModule.money) && Intrinsics.c(this.text, payModule.text) && Intrinsics.c(this.skuId, payModule.skuId)) {
            return true;
        }
        return false;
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
        String str = this.money;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        ThreeInOnePopupTitle threeInOnePopupTitle = this.text;
        if (threeInOnePopupTitle == null) {
            i13 = 0;
        } else {
            i13 = threeInOnePopupTitle.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        String str2 = this.skuId;
        if (str2 != null) {
            i14 = str2.hashCode();
        }
        return i17 + i14;
    }

    public String toString() {
        Boolean bool = this.enable;
        String str = this.money;
        ThreeInOnePopupTitle threeInOnePopupTitle = this.text;
        String str2 = this.skuId;
        return "PayModule(enable=" + bool + ", money=" + str + ", text=" + threeInOnePopupTitle + ", skuId=" + str2 + ")";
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
        parcel.writeString(this.money);
        ThreeInOnePopupTitle threeInOnePopupTitle = this.text;
        if (threeInOnePopupTitle == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threeInOnePopupTitle.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.skuId);
    }
}
