package com.transsion.ad.ps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010&\u001a\u00020'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020'HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020'R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010¨\u00063"}, d2 = {"Lcom/transsion/ad/ps/model/PsLinkAdInfo;", "Landroid/os/Parcelable;", "advertiserName", "", "advertiserAvatar", "advertiserAvatarPath", "title", "desc", "buttonText", "url", "path", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdvertiserName", "()Ljava/lang/String;", "setAdvertiserName", "(Ljava/lang/String;)V", "getAdvertiserAvatar", "setAdvertiserAvatar", "getAdvertiserAvatarPath", "setAdvertiserAvatarPath", "getTitle", "getDesc", "getButtonText", "setButtonText", "getUrl", "setUrl", "getPath", "setPath", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class PsLinkAdInfo implements Parcelable {
    public static final Parcelable.Creator<PsLinkAdInfo> CREATOR = new a();
    private String advertiserAvatar;
    private String advertiserAvatarPath;
    private String advertiserName;
    private String buttonText;
    private final String desc;
    private String path;
    private final String title;
    private String url;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final PsLinkAdInfo createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new PsLinkAdInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final PsLinkAdInfo[] newArray(int i11) {
            return new PsLinkAdInfo[i11];
        }
    }

    public PsLinkAdInfo() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 255, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ PsLinkAdInfo copy$default(PsLinkAdInfo psLinkAdInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i11, Object obj) {
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        PsLinkAdInfo psLinkAdInfo2 = psLinkAdInfo;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str9 = psLinkAdInfo2.advertiserName;
        } else {
            str9 = str;
        }
        if ((i12 & 2) != 0) {
            str10 = psLinkAdInfo2.advertiserAvatar;
        } else {
            str10 = str2;
        }
        if ((i12 & 4) != 0) {
            str11 = psLinkAdInfo2.advertiserAvatarPath;
        } else {
            str11 = str3;
        }
        if ((i12 & 8) != 0) {
            str12 = psLinkAdInfo2.title;
        } else {
            str12 = str4;
        }
        if ((i12 & 16) != 0) {
            str13 = psLinkAdInfo2.desc;
        } else {
            str13 = str5;
        }
        if ((i12 & 32) != 0) {
            str14 = psLinkAdInfo2.buttonText;
        } else {
            str14 = str6;
        }
        if ((i12 & 64) != 0) {
            str15 = psLinkAdInfo2.url;
        } else {
            str15 = str7;
        }
        if ((i12 & 128) != 0) {
            str16 = psLinkAdInfo2.path;
        } else {
            str16 = str8;
        }
        return psLinkAdInfo.copy(str9, str10, str11, str12, str13, str14, str15, str16);
    }

    public final String component1() {
        return this.advertiserName;
    }

    public final String component2() {
        return this.advertiserAvatar;
    }

    public final String component3() {
        return this.advertiserAvatarPath;
    }

    public final String component4() {
        return this.title;
    }

    public final String component5() {
        return this.desc;
    }

    public final String component6() {
        return this.buttonText;
    }

    public final String component7() {
        return this.url;
    }

    public final String component8() {
        return this.path;
    }

    public final PsLinkAdInfo copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        return new PsLinkAdInfo(str, str2, str3, str4, str5, str6, str7, str8);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PsLinkAdInfo)) {
            return false;
        }
        PsLinkAdInfo psLinkAdInfo = (PsLinkAdInfo) obj;
        if (Intrinsics.c(this.advertiserName, psLinkAdInfo.advertiserName) && Intrinsics.c(this.advertiserAvatar, psLinkAdInfo.advertiserAvatar) && Intrinsics.c(this.advertiserAvatarPath, psLinkAdInfo.advertiserAvatarPath) && Intrinsics.c(this.title, psLinkAdInfo.title) && Intrinsics.c(this.desc, psLinkAdInfo.desc) && Intrinsics.c(this.buttonText, psLinkAdInfo.buttonText) && Intrinsics.c(this.url, psLinkAdInfo.url) && Intrinsics.c(this.path, psLinkAdInfo.path)) {
            return true;
        }
        return false;
    }

    public final String getAdvertiserAvatar() {
        return this.advertiserAvatar;
    }

    public final String getAdvertiserAvatarPath() {
        return this.advertiserAvatarPath;
    }

    public final String getAdvertiserName() {
        return this.advertiserName;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        String str = this.advertiserName;
        int i18 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i19 = i11 * 31;
        String str2 = this.advertiserAvatar;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        String str3 = this.advertiserAvatarPath;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        String str4 = this.title;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        String str5 = this.desc;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i23 = (i22 + i15) * 31;
        String str6 = this.buttonText;
        if (str6 == null) {
            i16 = 0;
        } else {
            i16 = str6.hashCode();
        }
        int i24 = (i23 + i16) * 31;
        String str7 = this.url;
        if (str7 == null) {
            i17 = 0;
        } else {
            i17 = str7.hashCode();
        }
        int i25 = (i24 + i17) * 31;
        String str8 = this.path;
        if (str8 != null) {
            i18 = str8.hashCode();
        }
        return i25 + i18;
    }

    public final void setAdvertiserAvatar(String str) {
        this.advertiserAvatar = str;
    }

    public final void setAdvertiserAvatarPath(String str) {
        this.advertiserAvatarPath = str;
    }

    public final void setAdvertiserName(String str) {
        this.advertiserName = str;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        String str = this.advertiserName;
        String str2 = this.advertiserAvatar;
        String str3 = this.advertiserAvatarPath;
        String str4 = this.title;
        String str5 = this.desc;
        String str6 = this.buttonText;
        String str7 = this.url;
        String str8 = this.path;
        return "PsLinkAdInfo(advertiserName=" + str + ", advertiserAvatar=" + str2 + ", advertiserAvatarPath=" + str3 + ", title=" + str4 + ", desc=" + str5 + ", buttonText=" + str6 + ", url=" + str7 + ", path=" + str8 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.advertiserName);
        parcel.writeString(this.advertiserAvatar);
        parcel.writeString(this.advertiserAvatarPath);
        parcel.writeString(this.title);
        parcel.writeString(this.desc);
        parcel.writeString(this.buttonText);
        parcel.writeString(this.url);
        parcel.writeString(this.path);
    }

    public PsLinkAdInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.advertiserName = str;
        this.advertiserAvatar = str2;
        this.advertiserAvatarPath = str3;
        this.title = str4;
        this.desc = str5;
        this.buttonText = str6;
        this.url = str7;
        this.path = str8;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PsLinkAdInfo(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, int r18, kotlin.jvm.internal.DefaultConstructorMarker r19) {
        /*
            r9 = this;
            r0 = r18
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r10
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r11
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r12
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r13
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r14
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002d
        L_0x002c:
            r7 = r15
        L_0x002d:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0033
            r8 = r2
            goto L_0x0035
        L_0x0033:
            r8 = r16
        L_0x0035:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r2 = r17
        L_0x003c:
            r10 = r9
            r11 = r1
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.ps.model.PsLinkAdInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
