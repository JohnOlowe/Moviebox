package com.transsion.baselib.kids;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016Jx\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010(J\u0006\u0010)\u001a\u00020\u0006J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020\u0006HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u0006R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001d\u0010\u0016¨\u00065"}, d2 = {"Lcom/transsion/baselib/kids/KidsProfile;", "Landroid/os/Parcelable;", "kidsId", "", "name", "avatarResId", "", "gender", "birthday", "pinHash", "avatarLocalPath", "favorites", "", "age", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;)V", "getKidsId", "()Ljava/lang/String;", "getName", "getAvatarResId", "()I", "getGender", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBirthday", "getPinHash", "getAvatarLocalPath", "getFavorites", "()Ljava/util/List;", "getAge", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;)Lcom/transsion/baselib/kids/KidsProfile;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class KidsProfile implements Parcelable {
    public static final Parcelable.Creator<KidsProfile> CREATOR = new a();
    @SerializedName("age")
    private final Integer age;
    @SerializedName("avatarLocalPath")
    private final String avatarLocalPath;
    @SerializedName("avatarResId")
    private final int avatarResId;
    @SerializedName("birthday")
    private final String birthday;
    @SerializedName("favorites")
    private final List<String> favorites;
    @SerializedName("gender")
    private final Integer gender;
    @SerializedName("kidsId")
    private final String kidsId;
    @SerializedName("name")
    private final String name;
    @SerializedName("pinHash")
    private final String pinHash;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final KidsProfile createFromParcel(Parcel parcel) {
            Integer num;
            Integer num2;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            int readInt = parcel.readInt();
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            ArrayList<String> createStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(parcel.readInt());
            }
            return new KidsProfile(readString, readString2, readInt, num, readString3, readString4, readString5, createStringArrayList, num2);
        }

        /* renamed from: b */
        public final KidsProfile[] newArray(int i11) {
            return new KidsProfile[i11];
        }
    }

    public KidsProfile(String str, String str2, int i11, Integer num, String str3, String str4, String str5, List<String> list, Integer num2) {
        Intrinsics.h(str, "kidsId");
        Intrinsics.h(str2, "name");
        Intrinsics.h(list, "favorites");
        this.kidsId = str;
        this.name = str2;
        this.avatarResId = i11;
        this.gender = num;
        this.birthday = str3;
        this.pinHash = str4;
        this.avatarLocalPath = str5;
        this.favorites = list;
        this.age = num2;
    }

    public static /* synthetic */ KidsProfile copy$default(KidsProfile kidsProfile, String str, String str2, int i11, Integer num, String str3, String str4, String str5, List list, Integer num2, int i12, Object obj) {
        String str6;
        String str7;
        int i13;
        Integer num3;
        String str8;
        String str9;
        String str10;
        List list2;
        Integer num4;
        KidsProfile kidsProfile2 = kidsProfile;
        int i14 = i12;
        if ((i14 & 1) != 0) {
            str6 = kidsProfile2.kidsId;
        } else {
            str6 = str;
        }
        if ((i14 & 2) != 0) {
            str7 = kidsProfile2.name;
        } else {
            str7 = str2;
        }
        if ((i14 & 4) != 0) {
            i13 = kidsProfile2.avatarResId;
        } else {
            i13 = i11;
        }
        if ((i14 & 8) != 0) {
            num3 = kidsProfile2.gender;
        } else {
            num3 = num;
        }
        if ((i14 & 16) != 0) {
            str8 = kidsProfile2.birthday;
        } else {
            str8 = str3;
        }
        if ((i14 & 32) != 0) {
            str9 = kidsProfile2.pinHash;
        } else {
            str9 = str4;
        }
        if ((i14 & 64) != 0) {
            str10 = kidsProfile2.avatarLocalPath;
        } else {
            str10 = str5;
        }
        if ((i14 & 128) != 0) {
            list2 = kidsProfile2.favorites;
        } else {
            list2 = list;
        }
        if ((i14 & 256) != 0) {
            num4 = kidsProfile2.age;
        } else {
            num4 = num2;
        }
        return kidsProfile.copy(str6, str7, i13, num3, str8, str9, str10, list2, num4);
    }

    public final String component1() {
        return this.kidsId;
    }

    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.avatarResId;
    }

    public final Integer component4() {
        return this.gender;
    }

    public final String component5() {
        return this.birthday;
    }

    public final String component6() {
        return this.pinHash;
    }

    public final String component7() {
        return this.avatarLocalPath;
    }

    public final List<String> component8() {
        return this.favorites;
    }

    public final Integer component9() {
        return this.age;
    }

    public final KidsProfile copy(String str, String str2, int i11, Integer num, String str3, String str4, String str5, List<String> list, Integer num2) {
        Intrinsics.h(str, "kidsId");
        Intrinsics.h(str2, "name");
        List<String> list2 = list;
        Intrinsics.h(list2, "favorites");
        return new KidsProfile(str, str2, i11, num, str3, str4, str5, list2, num2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KidsProfile)) {
            return false;
        }
        KidsProfile kidsProfile = (KidsProfile) obj;
        if (Intrinsics.c(this.kidsId, kidsProfile.kidsId) && Intrinsics.c(this.name, kidsProfile.name) && this.avatarResId == kidsProfile.avatarResId && Intrinsics.c(this.gender, kidsProfile.gender) && Intrinsics.c(this.birthday, kidsProfile.birthday) && Intrinsics.c(this.pinHash, kidsProfile.pinHash) && Intrinsics.c(this.avatarLocalPath, kidsProfile.avatarLocalPath) && Intrinsics.c(this.favorites, kidsProfile.favorites) && Intrinsics.c(this.age, kidsProfile.age)) {
            return true;
        }
        return false;
    }

    public final Integer getAge() {
        return this.age;
    }

    public final String getAvatarLocalPath() {
        return this.avatarLocalPath;
    }

    public final int getAvatarResId() {
        return this.avatarResId;
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final List<String> getFavorites() {
        return this.favorites;
    }

    public final Integer getGender() {
        return this.gender;
    }

    public final String getKidsId() {
        return this.kidsId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPinHash() {
        return this.pinHash;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int hashCode = ((((this.kidsId.hashCode() * 31) + this.name.hashCode()) * 31) + this.avatarResId) * 31;
        Integer num = this.gender;
        int i15 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i16 = (hashCode + i11) * 31;
        String str = this.birthday;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i17 = (i16 + i12) * 31;
        String str2 = this.pinHash;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int i18 = (i17 + i13) * 31;
        String str3 = this.avatarLocalPath;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int hashCode2 = (((i18 + i14) * 31) + this.favorites.hashCode()) * 31;
        Integer num2 = this.age;
        if (num2 != null) {
            i15 = num2.hashCode();
        }
        return hashCode2 + i15;
    }

    public String toString() {
        String str = this.kidsId;
        String str2 = this.name;
        int i11 = this.avatarResId;
        Integer num = this.gender;
        String str3 = this.birthday;
        String str4 = this.pinHash;
        String str5 = this.avatarLocalPath;
        List<String> list = this.favorites;
        Integer num2 = this.age;
        return "KidsProfile(kidsId=" + str + ", name=" + str2 + ", avatarResId=" + i11 + ", gender=" + num + ", birthday=" + str3 + ", pinHash=" + str4 + ", avatarLocalPath=" + str5 + ", favorites=" + list + ", age=" + num2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.kidsId);
        parcel.writeString(this.name);
        parcel.writeInt(this.avatarResId);
        Integer num = this.gender;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.birthday);
        parcel.writeString(this.pinHash);
        parcel.writeString(this.avatarLocalPath);
        parcel.writeStringList(this.favorites);
        Integer num2 = this.age;
        if (num2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(num2.intValue());
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ KidsProfile(java.lang.String r14, java.lang.String r15, int r16, java.lang.Integer r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.util.List r21, java.lang.Integer r22, int r23, kotlin.jvm.internal.DefaultConstructorMarker r24) {
        /*
            r13 = this;
            r0 = r23
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r7 = r2
            goto L_0x000b
        L_0x0009:
            r7 = r17
        L_0x000b:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0011
            r8 = r2
            goto L_0x0013
        L_0x0011:
            r8 = r18
        L_0x0013:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0019
            r9 = r2
            goto L_0x001b
        L_0x0019:
            r9 = r19
        L_0x001b:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0021
            r10 = r2
            goto L_0x0023
        L_0x0021:
            r10 = r20
        L_0x0023:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L_0x002d
            java.util.List r1 = kotlin.collections.CollectionsKt.l()
            r11 = r1
            goto L_0x002f
        L_0x002d:
            r11 = r21
        L_0x002f:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0035
            r12 = r2
            goto L_0x0037
        L_0x0035:
            r12 = r22
        L_0x0037:
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.kids.KidsProfile.<init>(java.lang.String, java.lang.String, int, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.Integer, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
