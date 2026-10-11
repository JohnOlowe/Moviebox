package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/transsion/home/bean/Text;", "Landroid/os/Parcelable;", "selectColor", "", "defaultColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSelectColor", "()Ljava/lang/String;", "getDefaultColor", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class Text implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<Text> CREATOR = new a();
    private final String defaultColor;
    private final String selectColor;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final Text createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new Text(parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final Text[] newArray(int i11) {
            return new Text[i11];
        }
    }

    public Text(String str, String str2) {
        Intrinsics.h(str, "selectColor");
        Intrinsics.h(str2, "defaultColor");
        this.selectColor = str;
        this.defaultColor = str2;
    }

    public static /* synthetic */ Text copy$default(Text text, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = text.selectColor;
        }
        if ((i11 & 2) != 0) {
            str2 = text.defaultColor;
        }
        return text.copy(str, str2);
    }

    public final String component1() {
        return this.selectColor;
    }

    public final String component2() {
        return this.defaultColor;
    }

    public final Text copy(String str, String str2) {
        Intrinsics.h(str, "selectColor");
        Intrinsics.h(str2, "defaultColor");
        return new Text(str, str2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Text)) {
            return false;
        }
        Text text = (Text) obj;
        if (Intrinsics.c(this.selectColor, text.selectColor) && Intrinsics.c(this.defaultColor, text.defaultColor)) {
            return true;
        }
        return false;
    }

    public final String getDefaultColor() {
        return this.defaultColor;
    }

    public final String getSelectColor() {
        return this.selectColor;
    }

    public int hashCode() {
        return (this.selectColor.hashCode() * 31) + this.defaultColor.hashCode();
    }

    public String toString() {
        String str = this.selectColor;
        String str2 = this.defaultColor;
        return "Text(selectColor=" + str + ", defaultColor=" + str2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.selectColor);
        parcel.writeString(this.defaultColor);
    }
}
