package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0012R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/transsion/memberapi/AdModule;", "Landroid/os/Parcelable;", "enable", "", "adStyle", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;)V", "getEnable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAdStyle", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;)Lcom/transsion/memberapi/AdModule;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class AdModule implements Parcelable {
    public static final Parcelable.Creator<AdModule> CREATOR = new a();
    private final String adStyle;
    private final Boolean enable;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final AdModule createFromParcel(Parcel parcel) {
            Boolean bool;
            boolean z10;
            Intrinsics.h(parcel, "parcel");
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
            return new AdModule(bool, parcel.readString());
        }

        /* renamed from: b */
        public final AdModule[] newArray(int i11) {
            return new AdModule[i11];
        }
    }

    public AdModule(Boolean bool, String str) {
        this.enable = bool;
        this.adStyle = str;
    }

    public static /* synthetic */ AdModule copy$default(AdModule adModule, Boolean bool, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = adModule.enable;
        }
        if ((i11 & 2) != 0) {
            str = adModule.adStyle;
        }
        return adModule.copy(bool, str);
    }

    public final Boolean component1() {
        return this.enable;
    }

    public final String component2() {
        return this.adStyle;
    }

    public final AdModule copy(Boolean bool, String str) {
        return new AdModule(bool, str);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdModule)) {
            return false;
        }
        AdModule adModule = (AdModule) obj;
        if (Intrinsics.c(this.enable, adModule.enable) && Intrinsics.c(this.adStyle, adModule.adStyle)) {
            return true;
        }
        return false;
    }

    public final String getAdStyle() {
        return this.adStyle;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public int hashCode() {
        int i11;
        Boolean bool = this.enable;
        int i12 = 0;
        if (bool == null) {
            i11 = 0;
        } else {
            i11 = bool.hashCode();
        }
        int i13 = i11 * 31;
        String str = this.adStyle;
        if (str != null) {
            i12 = str.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        Boolean bool = this.enable;
        String str = this.adStyle;
        return "AdModule(enable=" + bool + ", adStyle=" + str + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        boolean booleanValue;
        Intrinsics.h(parcel, "dest");
        Boolean bool = this.enable;
        if (bool == null) {
            booleanValue = false;
        } else {
            parcel.writeInt(1);
            booleanValue = bool.booleanValue();
        }
        parcel.writeInt(booleanValue ? 1 : 0);
        parcel.writeString(this.adStyle);
    }
}
