package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/transsion/memberapi/ThreeInOnePopupTitle;", "Landroid/os/Parcelable;", "text", "", "highlightText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getHighlightText", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ThreeInOnePopupTitle implements Parcelable {
    public static final Parcelable.Creator<ThreeInOnePopupTitle> CREATOR = new a();
    private final String highlightText;
    private final String text;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final ThreeInOnePopupTitle createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new ThreeInOnePopupTitle(parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final ThreeInOnePopupTitle[] newArray(int i11) {
            return new ThreeInOnePopupTitle[i11];
        }
    }

    public ThreeInOnePopupTitle(String str, String str2) {
        this.text = str;
        this.highlightText = str2;
    }

    public static /* synthetic */ ThreeInOnePopupTitle copy$default(ThreeInOnePopupTitle threeInOnePopupTitle, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = threeInOnePopupTitle.text;
        }
        if ((i11 & 2) != 0) {
            str2 = threeInOnePopupTitle.highlightText;
        }
        return threeInOnePopupTitle.copy(str, str2);
    }

    public final String component1() {
        return this.text;
    }

    public final String component2() {
        return this.highlightText;
    }

    public final ThreeInOnePopupTitle copy(String str, String str2) {
        return new ThreeInOnePopupTitle(str, str2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThreeInOnePopupTitle)) {
            return false;
        }
        ThreeInOnePopupTitle threeInOnePopupTitle = (ThreeInOnePopupTitle) obj;
        if (Intrinsics.c(this.text, threeInOnePopupTitle.text) && Intrinsics.c(this.highlightText, threeInOnePopupTitle.highlightText)) {
            return true;
        }
        return false;
    }

    public final String getHighlightText() {
        return this.highlightText;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int i11;
        String str = this.text;
        int i12 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i13 = i11 * 31;
        String str2 = this.highlightText;
        if (str2 != null) {
            i12 = str2.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        String str = this.text;
        String str2 = this.highlightText;
        return "ThreeInOnePopupTitle(text=" + str + ", highlightText=" + str2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.text);
        parcel.writeString(this.highlightText);
    }
}
