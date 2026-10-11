package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0017HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0017R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\""}, d2 = {"Lcom/transsion/memberapi/MemberModule;", "Landroid/os/Parcelable;", "enable", "", "iconUrl", "", "text", "Lcom/transsion/memberapi/ThreeInOnePopupTitle;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/transsion/memberapi/ThreeInOnePopupTitle;)V", "getEnable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getIconUrl", "()Ljava/lang/String;", "getText", "()Lcom/transsion/memberapi/ThreeInOnePopupTitle;", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/transsion/memberapi/ThreeInOnePopupTitle;)Lcom/transsion/memberapi/MemberModule;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MemberModule implements Parcelable {
    public static final Parcelable.Creator<MemberModule> CREATOR = new a();
    private final Boolean enable;
    private final String iconUrl;
    private final ThreeInOnePopupTitle text;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final MemberModule createFromParcel(Parcel parcel) {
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
            return new MemberModule(bool, readString, threeInOnePopupTitle);
        }

        /* renamed from: b */
        public final MemberModule[] newArray(int i11) {
            return new MemberModule[i11];
        }
    }

    public MemberModule(Boolean bool, String str, ThreeInOnePopupTitle threeInOnePopupTitle) {
        this.enable = bool;
        this.iconUrl = str;
        this.text = threeInOnePopupTitle;
    }

    public static /* synthetic */ MemberModule copy$default(MemberModule memberModule, Boolean bool, String str, ThreeInOnePopupTitle threeInOnePopupTitle, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = memberModule.enable;
        }
        if ((i11 & 2) != 0) {
            str = memberModule.iconUrl;
        }
        if ((i11 & 4) != 0) {
            threeInOnePopupTitle = memberModule.text;
        }
        return memberModule.copy(bool, str, threeInOnePopupTitle);
    }

    public final Boolean component1() {
        return this.enable;
    }

    public final String component2() {
        return this.iconUrl;
    }

    public final ThreeInOnePopupTitle component3() {
        return this.text;
    }

    public final MemberModule copy(Boolean bool, String str, ThreeInOnePopupTitle threeInOnePopupTitle) {
        return new MemberModule(bool, str, threeInOnePopupTitle);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberModule)) {
            return false;
        }
        MemberModule memberModule = (MemberModule) obj;
        if (Intrinsics.c(this.enable, memberModule.enable) && Intrinsics.c(this.iconUrl, memberModule.iconUrl) && Intrinsics.c(this.text, memberModule.text)) {
            return true;
        }
        return false;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final ThreeInOnePopupTitle getText() {
        return this.text;
    }

    public int hashCode() {
        int i11;
        int i12;
        Boolean bool = this.enable;
        int i13 = 0;
        if (bool == null) {
            i11 = 0;
        } else {
            i11 = bool.hashCode();
        }
        int i14 = i11 * 31;
        String str = this.iconUrl;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        ThreeInOnePopupTitle threeInOnePopupTitle = this.text;
        if (threeInOnePopupTitle != null) {
            i13 = threeInOnePopupTitle.hashCode();
        }
        return i15 + i13;
    }

    public String toString() {
        Boolean bool = this.enable;
        String str = this.iconUrl;
        ThreeInOnePopupTitle threeInOnePopupTitle = this.text;
        return "MemberModule(enable=" + bool + ", iconUrl=" + str + ", text=" + threeInOnePopupTitle + ")";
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
        parcel.writeString(this.iconUrl);
        ThreeInOnePopupTitle threeInOnePopupTitle = this.text;
        if (threeInOnePopupTitle == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        threeInOnePopupTitle.writeToParcel(parcel, i11);
    }
}
