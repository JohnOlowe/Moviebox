package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0016\u001a\u00020\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0017HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0017R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\n\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\u000e¨\u0006#"}, d2 = {"Lcom/transsion/home/bean/Icon;", "Landroid/os/Parcelable;", "selectIcon", "", "defaultIcon", "defaultBigIcon", "selectBigIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSelectIcon", "()Ljava/lang/String;", "getDefaultIcon", "getDefaultBigIcon", "setDefaultBigIcon", "(Ljava/lang/String;)V", "getSelectBigIcon", "setSelectBigIcon", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class Icon implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<Icon> CREATOR = new a();
    private String defaultBigIcon;
    private final String defaultIcon;
    private String selectBigIcon;
    private final String selectIcon;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final Icon createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new Icon(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final Icon[] newArray(int i11) {
            return new Icon[i11];
        }
    }

    public Icon(String str, String str2, String str3, String str4) {
        this.selectIcon = str;
        this.defaultIcon = str2;
        this.defaultBigIcon = str3;
        this.selectBigIcon = str4;
    }

    public static /* synthetic */ Icon copy$default(Icon icon, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = icon.selectIcon;
        }
        if ((i11 & 2) != 0) {
            str2 = icon.defaultIcon;
        }
        if ((i11 & 4) != 0) {
            str3 = icon.defaultBigIcon;
        }
        if ((i11 & 8) != 0) {
            str4 = icon.selectBigIcon;
        }
        return icon.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.selectIcon;
    }

    public final String component2() {
        return this.defaultIcon;
    }

    public final String component3() {
        return this.defaultBigIcon;
    }

    public final String component4() {
        return this.selectBigIcon;
    }

    public final Icon copy(String str, String str2, String str3, String str4) {
        return new Icon(str, str2, str3, str4);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Icon)) {
            return false;
        }
        Icon icon = (Icon) obj;
        if (Intrinsics.c(this.selectIcon, icon.selectIcon) && Intrinsics.c(this.defaultIcon, icon.defaultIcon) && Intrinsics.c(this.defaultBigIcon, icon.defaultBigIcon) && Intrinsics.c(this.selectBigIcon, icon.selectBigIcon)) {
            return true;
        }
        return false;
    }

    public final String getDefaultBigIcon() {
        return this.defaultBigIcon;
    }

    public final String getDefaultIcon() {
        return this.defaultIcon;
    }

    public final String getSelectBigIcon() {
        return this.selectBigIcon;
    }

    public final String getSelectIcon() {
        return this.selectIcon;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        String str = this.selectIcon;
        int i14 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i15 = i11 * 31;
        String str2 = this.defaultIcon;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        String str3 = this.defaultBigIcon;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        String str4 = this.selectBigIcon;
        if (str4 != null) {
            i14 = str4.hashCode();
        }
        return i17 + i14;
    }

    public final void setDefaultBigIcon(String str) {
        this.defaultBigIcon = str;
    }

    public final void setSelectBigIcon(String str) {
        this.selectBigIcon = str;
    }

    public String toString() {
        String str = this.selectIcon;
        String str2 = this.defaultIcon;
        String str3 = this.defaultBigIcon;
        String str4 = this.selectBigIcon;
        return "Icon(selectIcon=" + str + ", defaultIcon=" + str2 + ", defaultBigIcon=" + str3 + ", selectBigIcon=" + str4 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.selectIcon);
        parcel.writeString(this.defaultIcon);
        parcel.writeString(this.defaultBigIcon);
        parcel.writeString(this.selectBigIcon);
    }
}
