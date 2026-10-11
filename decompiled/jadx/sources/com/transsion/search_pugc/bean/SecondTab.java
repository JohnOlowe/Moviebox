package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/transsion/search_pugc/bean/SecondTab;", "Landroid/os/Parcelable;", "tagType", "", "tagValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTagType", "()Ljava/lang/String;", "getTagValue", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SecondTab implements Parcelable {
    public static final Parcelable.Creator<SecondTab> CREATOR = new a();
    @SerializedName("tagType")
    private final String tagType;
    @SerializedName("tagValue")
    private final String tagValue;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final SecondTab createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new SecondTab(parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final SecondTab[] newArray(int i11) {
            return new SecondTab[i11];
        }
    }

    public SecondTab() {
        this((String) null, (String) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ SecondTab copy$default(SecondTab secondTab, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = secondTab.tagType;
        }
        if ((i11 & 2) != 0) {
            str2 = secondTab.tagValue;
        }
        return secondTab.copy(str, str2);
    }

    public final String component1() {
        return this.tagType;
    }

    public final String component2() {
        return this.tagValue;
    }

    public final SecondTab copy(String str, String str2) {
        Intrinsics.h(str, "tagType");
        Intrinsics.h(str2, "tagValue");
        return new SecondTab(str, str2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SecondTab)) {
            return false;
        }
        SecondTab secondTab = (SecondTab) obj;
        if (Intrinsics.c(this.tagType, secondTab.tagType) && Intrinsics.c(this.tagValue, secondTab.tagValue)) {
            return true;
        }
        return false;
    }

    public final String getTagType() {
        return this.tagType;
    }

    public final String getTagValue() {
        return this.tagValue;
    }

    public int hashCode() {
        return (this.tagType.hashCode() * 31) + this.tagValue.hashCode();
    }

    public String toString() {
        String str = this.tagType;
        String str2 = this.tagValue;
        return "SecondTab(tagType=" + str + ", tagValue=" + str2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.tagType);
        parcel.writeString(this.tagValue);
    }

    public SecondTab(String str, String str2) {
        Intrinsics.h(str, "tagType");
        Intrinsics.h(str2, "tagValue");
        this.tagType = str;
        this.tagValue = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SecondTab(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2);
    }
}
