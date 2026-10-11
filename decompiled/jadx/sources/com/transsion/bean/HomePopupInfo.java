package com.transsion.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.collection.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003JO\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0006\u0010&\u001a\u00020\u0007J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\u0007HÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u001a\u0010\n\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0018¨\u00062"}, d2 = {"Lcom/transsion/bean/HomePopupInfo;", "Landroid/os/Parcelable;", "id", "", "name", "", "type", "", "img", "closeDelay", "innerUrl", "externalUrl", "<init>", "(JLjava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getId", "()J", "getName", "()Ljava/lang/String;", "getType", "()I", "setType", "(I)V", "getImg", "setImg", "(Ljava/lang/String;)V", "getCloseDelay", "getInnerUrl", "setInnerUrl", "getExternalUrl", "setExternalUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "CommercializationApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class HomePopupInfo implements Parcelable {
    public static final Parcelable.Creator<HomePopupInfo> CREATOR = new a();
    private final int closeDelay;
    private String externalUrl;

    /* renamed from: id  reason: collision with root package name */
    private final long f52917id;
    private String img;
    private String innerUrl;
    private final String name;
    private int type;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final HomePopupInfo createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new HomePopupInfo(parcel.readLong(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final HomePopupInfo[] newArray(int i11) {
            return new HomePopupInfo[i11];
        }
    }

    public HomePopupInfo(long j11, String str, int i11, String str2, int i12, String str3, String str4) {
        Intrinsics.h(str, "name");
        Intrinsics.h(str2, "img");
        Intrinsics.h(str3, "innerUrl");
        Intrinsics.h(str4, "externalUrl");
        this.f52917id = j11;
        this.name = str;
        this.type = i11;
        this.img = str2;
        this.closeDelay = i12;
        this.innerUrl = str3;
        this.externalUrl = str4;
    }

    public static /* synthetic */ HomePopupInfo copy$default(HomePopupInfo homePopupInfo, long j11, String str, int i11, String str2, int i12, String str3, String str4, int i13, Object obj) {
        long j12;
        String str5;
        int i14;
        String str6;
        int i15;
        String str7;
        String str8;
        HomePopupInfo homePopupInfo2 = homePopupInfo;
        if ((i13 & 1) != 0) {
            j12 = homePopupInfo2.f52917id;
        } else {
            j12 = j11;
        }
        if ((i13 & 2) != 0) {
            str5 = homePopupInfo2.name;
        } else {
            str5 = str;
        }
        if ((i13 & 4) != 0) {
            i14 = homePopupInfo2.type;
        } else {
            i14 = i11;
        }
        if ((i13 & 8) != 0) {
            str6 = homePopupInfo2.img;
        } else {
            str6 = str2;
        }
        if ((i13 & 16) != 0) {
            i15 = homePopupInfo2.closeDelay;
        } else {
            i15 = i12;
        }
        if ((i13 & 32) != 0) {
            str7 = homePopupInfo2.innerUrl;
        } else {
            str7 = str3;
        }
        if ((i13 & 64) != 0) {
            str8 = homePopupInfo2.externalUrl;
        } else {
            str8 = str4;
        }
        return homePopupInfo.copy(j12, str5, i14, str6, i15, str7, str8);
    }

    public final long component1() {
        return this.f52917id;
    }

    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.type;
    }

    public final String component4() {
        return this.img;
    }

    public final int component5() {
        return this.closeDelay;
    }

    public final String component6() {
        return this.innerUrl;
    }

    public final String component7() {
        return this.externalUrl;
    }

    public final HomePopupInfo copy(long j11, String str, int i11, String str2, int i12, String str3, String str4) {
        Intrinsics.h(str, "name");
        Intrinsics.h(str2, "img");
        String str5 = str3;
        Intrinsics.h(str5, "innerUrl");
        String str6 = str4;
        Intrinsics.h(str6, "externalUrl");
        return new HomePopupInfo(j11, str, i11, str2, i12, str5, str6);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomePopupInfo)) {
            return false;
        }
        HomePopupInfo homePopupInfo = (HomePopupInfo) obj;
        if (this.f52917id == homePopupInfo.f52917id && Intrinsics.c(this.name, homePopupInfo.name) && this.type == homePopupInfo.type && Intrinsics.c(this.img, homePopupInfo.img) && this.closeDelay == homePopupInfo.closeDelay && Intrinsics.c(this.innerUrl, homePopupInfo.innerUrl) && Intrinsics.c(this.externalUrl, homePopupInfo.externalUrl)) {
            return true;
        }
        return false;
    }

    public final int getCloseDelay() {
        return this.closeDelay;
    }

    public final String getExternalUrl() {
        return this.externalUrl;
    }

    public final long getId() {
        return this.f52917id;
    }

    public final String getImg() {
        return this.img;
    }

    public final String getInnerUrl() {
        return this.innerUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((((s.a(this.f52917id) * 31) + this.name.hashCode()) * 31) + this.type) * 31) + this.img.hashCode()) * 31) + this.closeDelay) * 31) + this.innerUrl.hashCode()) * 31) + this.externalUrl.hashCode();
    }

    public final void setExternalUrl(String str) {
        Intrinsics.h(str, "<set-?>");
        this.externalUrl = str;
    }

    public final void setImg(String str) {
        Intrinsics.h(str, "<set-?>");
        this.img = str;
    }

    public final void setInnerUrl(String str) {
        Intrinsics.h(str, "<set-?>");
        this.innerUrl = str;
    }

    public final void setType(int i11) {
        this.type = i11;
    }

    public String toString() {
        long j11 = this.f52917id;
        String str = this.name;
        int i11 = this.type;
        String str2 = this.img;
        int i12 = this.closeDelay;
        String str3 = this.innerUrl;
        String str4 = this.externalUrl;
        return "HomePopupInfo(id=" + j11 + ", name=" + str + ", type=" + i11 + ", img=" + str2 + ", closeDelay=" + i12 + ", innerUrl=" + str3 + ", externalUrl=" + str4 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeLong(this.f52917id);
        parcel.writeString(this.name);
        parcel.writeInt(this.type);
        parcel.writeString(this.img);
        parcel.writeInt(this.closeDelay);
        parcel.writeString(this.innerUrl);
        parcel.writeString(this.externalUrl);
    }
}
