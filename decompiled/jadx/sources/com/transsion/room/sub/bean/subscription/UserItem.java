package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b/\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0006\u00103\u001a\u00020\u0005J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u00020\u0005HÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001J\u0016\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u0006?"}, d2 = {"Lcom/transsion/room/sub/bean/subscription/UserItem;", "Landroid/os/Parcelable;", "userId", "", "userType", "", "username", "nickname", "avatar", "gender", "birthday", "age", "country", "province", "city", "cc", "phone", "mail", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUserId", "()Ljava/lang/String;", "getUserType", "()I", "getUsername", "getNickname", "getAvatar", "getGender", "getBirthday", "getAge", "getCountry", "getProvince", "getCity", "getCc", "getPhone", "getMail", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UserItem implements Parcelable {
    public static final Parcelable.Creator<UserItem> CREATOR = new a();
    private final int age;
    private final String avatar;
    private final String birthday;

    /* renamed from: cc  reason: collision with root package name */
    private final String f60562cc;
    private final String city;
    private final String country;
    private final int gender;
    private final String mail;
    private final String nickname;
    private final String phone;
    private final String province;
    private final String userId;
    private final int userType;
    private final String username;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final UserItem createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new UserItem(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final UserItem[] newArray(int i11) {
            return new UserItem[i11];
        }
    }

    public UserItem() {
        this((String) null, 0, (String) null, (String) null, (String) null, 0, (String) null, 0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 16383, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UserItem copy$default(UserItem userItem, String str, int i11, String str2, String str3, String str4, int i12, String str5, int i13, String str6, String str7, String str8, String str9, String str10, String str11, int i14, Object obj) {
        String str12;
        int i15;
        String str13;
        String str14;
        String str15;
        int i16;
        String str16;
        int i17;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        UserItem userItem2 = userItem;
        int i18 = i14;
        if ((i18 & 1) != 0) {
            str12 = userItem2.userId;
        } else {
            str12 = str;
        }
        if ((i18 & 2) != 0) {
            i15 = userItem2.userType;
        } else {
            i15 = i11;
        }
        if ((i18 & 4) != 0) {
            str13 = userItem2.username;
        } else {
            str13 = str2;
        }
        if ((i18 & 8) != 0) {
            str14 = userItem2.nickname;
        } else {
            str14 = str3;
        }
        if ((i18 & 16) != 0) {
            str15 = userItem2.avatar;
        } else {
            str15 = str4;
        }
        if ((i18 & 32) != 0) {
            i16 = userItem2.gender;
        } else {
            i16 = i12;
        }
        if ((i18 & 64) != 0) {
            str16 = userItem2.birthday;
        } else {
            str16 = str5;
        }
        if ((i18 & 128) != 0) {
            i17 = userItem2.age;
        } else {
            i17 = i13;
        }
        if ((i18 & 256) != 0) {
            str17 = userItem2.country;
        } else {
            str17 = str6;
        }
        if ((i18 & 512) != 0) {
            str18 = userItem2.province;
        } else {
            str18 = str7;
        }
        if ((i18 & 1024) != 0) {
            str19 = userItem2.city;
        } else {
            str19 = str8;
        }
        if ((i18 & 2048) != 0) {
            str20 = userItem2.f60562cc;
        } else {
            str20 = str9;
        }
        if ((i18 & 4096) != 0) {
            str21 = userItem2.phone;
        } else {
            str21 = str10;
        }
        if ((i18 & 8192) != 0) {
            str22 = userItem2.mail;
        } else {
            str22 = str11;
        }
        return userItem.copy(str12, i15, str13, str14, str15, i16, str16, i17, str17, str18, str19, str20, str21, str22);
    }

    public final String component1() {
        return this.userId;
    }

    public final String component10() {
        return this.province;
    }

    public final String component11() {
        return this.city;
    }

    public final String component12() {
        return this.f60562cc;
    }

    public final String component13() {
        return this.phone;
    }

    public final String component14() {
        return this.mail;
    }

    public final int component2() {
        return this.userType;
    }

    public final String component3() {
        return this.username;
    }

    public final String component4() {
        return this.nickname;
    }

    public final String component5() {
        return this.avatar;
    }

    public final int component6() {
        return this.gender;
    }

    public final String component7() {
        return this.birthday;
    }

    public final int component8() {
        return this.age;
    }

    public final String component9() {
        return this.country;
    }

    public final UserItem copy(String str, int i11, String str2, String str3, String str4, int i12, String str5, int i13, String str6, String str7, String str8, String str9, String str10, String str11) {
        String str12 = str;
        Intrinsics.h(str12, "userId");
        String str13 = str2;
        Intrinsics.h(str13, "username");
        String str14 = str3;
        Intrinsics.h(str14, "nickname");
        String str15 = str4;
        Intrinsics.h(str15, "avatar");
        String str16 = str5;
        Intrinsics.h(str16, "birthday");
        String str17 = str6;
        Intrinsics.h(str17, PlaceTypes.COUNTRY);
        String str18 = str7;
        Intrinsics.h(str18, "province");
        String str19 = str8;
        Intrinsics.h(str19, "city");
        String str20 = str9;
        Intrinsics.h(str20, "cc");
        String str21 = str10;
        Intrinsics.h(str21, "phone");
        String str22 = str11;
        Intrinsics.h(str22, "mail");
        return new UserItem(str12, i11, str13, str14, str15, i12, str16, i13, str17, str18, str19, str20, str21, str22);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserItem)) {
            return false;
        }
        UserItem userItem = (UserItem) obj;
        if (Intrinsics.c(this.userId, userItem.userId) && this.userType == userItem.userType && Intrinsics.c(this.username, userItem.username) && Intrinsics.c(this.nickname, userItem.nickname) && Intrinsics.c(this.avatar, userItem.avatar) && this.gender == userItem.gender && Intrinsics.c(this.birthday, userItem.birthday) && this.age == userItem.age && Intrinsics.c(this.country, userItem.country) && Intrinsics.c(this.province, userItem.province) && Intrinsics.c(this.city, userItem.city) && Intrinsics.c(this.f60562cc, userItem.f60562cc) && Intrinsics.c(this.phone, userItem.phone) && Intrinsics.c(this.mail, userItem.mail)) {
            return true;
        }
        return false;
    }

    public final int getAge() {
        return this.age;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final String getCc() {
        return this.f60562cc;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCountry() {
        return this.country;
    }

    public final int getGender() {
        return this.gender;
    }

    public final String getMail() {
        return this.mail;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getProvince() {
        return this.province;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final int getUserType() {
        return this.userType;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.userId.hashCode() * 31) + this.userType) * 31) + this.username.hashCode()) * 31) + this.nickname.hashCode()) * 31) + this.avatar.hashCode()) * 31) + this.gender) * 31) + this.birthday.hashCode()) * 31) + this.age) * 31) + this.country.hashCode()) * 31) + this.province.hashCode()) * 31) + this.city.hashCode()) * 31) + this.f60562cc.hashCode()) * 31) + this.phone.hashCode()) * 31) + this.mail.hashCode();
    }

    public String toString() {
        String str = this.userId;
        int i11 = this.userType;
        String str2 = this.username;
        String str3 = this.nickname;
        String str4 = this.avatar;
        int i12 = this.gender;
        String str5 = this.birthday;
        int i13 = this.age;
        String str6 = this.country;
        String str7 = this.province;
        String str8 = this.city;
        String str9 = this.f60562cc;
        String str10 = this.phone;
        String str11 = this.mail;
        return "UserItem(userId=" + str + ", userType=" + i11 + ", username=" + str2 + ", nickname=" + str3 + ", avatar=" + str4 + ", gender=" + i12 + ", birthday=" + str5 + ", age=" + i13 + ", country=" + str6 + ", province=" + str7 + ", city=" + str8 + ", cc=" + str9 + ", phone=" + str10 + ", mail=" + str11 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.userId);
        parcel.writeInt(this.userType);
        parcel.writeString(this.username);
        parcel.writeString(this.nickname);
        parcel.writeString(this.avatar);
        parcel.writeInt(this.gender);
        parcel.writeString(this.birthday);
        parcel.writeInt(this.age);
        parcel.writeString(this.country);
        parcel.writeString(this.province);
        parcel.writeString(this.city);
        parcel.writeString(this.f60562cc);
        parcel.writeString(this.phone);
        parcel.writeString(this.mail);
    }

    public UserItem(String str, int i11, String str2, String str3, String str4, int i12, String str5, int i13, String str6, String str7, String str8, String str9, String str10, String str11) {
        Intrinsics.h(str, "userId");
        Intrinsics.h(str2, "username");
        Intrinsics.h(str3, "nickname");
        Intrinsics.h(str4, "avatar");
        Intrinsics.h(str5, "birthday");
        Intrinsics.h(str6, PlaceTypes.COUNTRY);
        Intrinsics.h(str7, "province");
        Intrinsics.h(str8, "city");
        Intrinsics.h(str9, "cc");
        Intrinsics.h(str10, "phone");
        Intrinsics.h(str11, "mail");
        this.userId = str;
        this.userType = i11;
        this.username = str2;
        this.nickname = str3;
        this.avatar = str4;
        this.gender = i12;
        this.birthday = str5;
        this.age = i13;
        this.country = str6;
        this.province = str7;
        this.city = str8;
        this.f60562cc = str9;
        this.phone = str10;
        this.mail = str11;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ UserItem(java.lang.String r16, int r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, int r21, java.lang.String r22, int r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, int r30, kotlin.jvm.internal.DefaultConstructorMarker r31) {
        /*
            r15 = this;
            r0 = r30
            r1 = r0 & 1
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r1 = r2
            goto L_0x000c
        L_0x000a:
            r1 = r16
        L_0x000c:
            r3 = r0 & 2
            r4 = 0
            if (r3 == 0) goto L_0x0013
            r3 = r4
            goto L_0x0015
        L_0x0013:
            r3 = r17
        L_0x0015:
            r5 = r0 & 4
            if (r5 == 0) goto L_0x001b
            r5 = r2
            goto L_0x001d
        L_0x001b:
            r5 = r18
        L_0x001d:
            r6 = r0 & 8
            if (r6 == 0) goto L_0x0023
            r6 = r2
            goto L_0x0025
        L_0x0023:
            r6 = r19
        L_0x0025:
            r7 = r0 & 16
            if (r7 == 0) goto L_0x002b
            r7 = r2
            goto L_0x002d
        L_0x002b:
            r7 = r20
        L_0x002d:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x0033
            r8 = r4
            goto L_0x0035
        L_0x0033:
            r8 = r21
        L_0x0035:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x003b
            r9 = r2
            goto L_0x003d
        L_0x003b:
            r9 = r22
        L_0x003d:
            r10 = r0 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L_0x0042
            goto L_0x0044
        L_0x0042:
            r4 = r23
        L_0x0044:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x004a
            r10 = r2
            goto L_0x004c
        L_0x004a:
            r10 = r24
        L_0x004c:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x0052
            r11 = r2
            goto L_0x0054
        L_0x0052:
            r11 = r25
        L_0x0054:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x005a
            r12 = r2
            goto L_0x005c
        L_0x005a:
            r12 = r26
        L_0x005c:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0062
            r13 = r2
            goto L_0x0064
        L_0x0062:
            r13 = r27
        L_0x0064:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x006a
            r14 = r2
            goto L_0x006c
        L_0x006a:
            r14 = r28
        L_0x006c:
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L_0x0071
            goto L_0x0073
        L_0x0071:
            r2 = r29
        L_0x0073:
            r16 = r15
            r17 = r1
            r18 = r3
            r19 = r5
            r20 = r6
            r21 = r7
            r22 = r8
            r23 = r9
            r24 = r4
            r25 = r10
            r26 = r11
            r27 = r12
            r28 = r13
            r29 = r14
            r30 = r2
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.sub.bean.subscription.UserItem.<init>(java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
