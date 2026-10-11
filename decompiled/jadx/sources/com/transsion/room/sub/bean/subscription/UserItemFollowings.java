package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\bC\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J·\u0001\u0010F\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010G\u001a\u00020\u0005J\u0013\u0010H\u001a\u00020I2\b\u0010J\u001a\u0004\u0018\u00010KHÖ\u0003J\t\u0010L\u001a\u00020\u0005HÖ\u0001J\t\u0010M\u001a\u00020\u0003HÖ\u0001J\u0016\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R\u001a\u0010\t\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0016\"\u0004\b&\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0016\"\u0004\b,\u0010\u0018R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0016\"\u0004\b.\u0010\u0018R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u0010\u0018R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0016\"\u0004\b2\u0010\u0018R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0016\"\u0004\b4\u0010\u0018R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0016\"\u0004\b6\u0010\u0018¨\u0006S"}, d2 = {"Lcom/transsion/room/sub/bean/subscription/UserItemFollowings;", "Landroid/os/Parcelable;", "userId", "", "userType", "", "username", "nickname", "avatar", "gender", "birthday", "age", "country", "province", "city", "cc", "phone", "mail", "profile", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUserId", "()Ljava/lang/String;", "setUserId", "(Ljava/lang/String;)V", "getUserType", "()I", "setUserType", "(I)V", "getUsername", "setUsername", "getNickname", "setNickname", "getAvatar", "setAvatar", "getGender", "setGender", "getBirthday", "setBirthday", "getAge", "setAge", "getCountry", "setCountry", "getProvince", "setProvince", "getCity", "setCity", "getCc", "setCc", "getPhone", "setPhone", "getMail", "setMail", "getProfile", "setProfile", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UserItemFollowings implements Parcelable {
    public static final Parcelable.Creator<UserItemFollowings> CREATOR = new a();
    private int age;
    private String avatar;
    private String birthday;

    /* renamed from: cc  reason: collision with root package name */
    private String f60563cc;
    private String city;
    private String country;
    private int gender;
    private String mail;
    private String nickname;
    private String phone;
    private String profile;
    private String province;
    private String userId;
    private int userType;
    private String username;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final UserItemFollowings createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new UserItemFollowings(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final UserItemFollowings[] newArray(int i11) {
            return new UserItemFollowings[i11];
        }
    }

    public UserItemFollowings() {
        this((String) null, 0, (String) null, (String) null, (String) null, 0, (String) null, 0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 32767, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UserItemFollowings copy$default(UserItemFollowings userItemFollowings, String str, int i11, String str2, String str3, String str4, int i12, String str5, int i13, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i14, Object obj) {
        String str13;
        int i15;
        String str14;
        String str15;
        String str16;
        int i16;
        String str17;
        int i17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        UserItemFollowings userItemFollowings2 = userItemFollowings;
        int i18 = i14;
        if ((i18 & 1) != 0) {
            str13 = userItemFollowings2.userId;
        } else {
            str13 = str;
        }
        if ((i18 & 2) != 0) {
            i15 = userItemFollowings2.userType;
        } else {
            i15 = i11;
        }
        if ((i18 & 4) != 0) {
            str14 = userItemFollowings2.username;
        } else {
            str14 = str2;
        }
        if ((i18 & 8) != 0) {
            str15 = userItemFollowings2.nickname;
        } else {
            str15 = str3;
        }
        if ((i18 & 16) != 0) {
            str16 = userItemFollowings2.avatar;
        } else {
            str16 = str4;
        }
        if ((i18 & 32) != 0) {
            i16 = userItemFollowings2.gender;
        } else {
            i16 = i12;
        }
        if ((i18 & 64) != 0) {
            str17 = userItemFollowings2.birthday;
        } else {
            str17 = str5;
        }
        if ((i18 & 128) != 0) {
            i17 = userItemFollowings2.age;
        } else {
            i17 = i13;
        }
        if ((i18 & 256) != 0) {
            str18 = userItemFollowings2.country;
        } else {
            str18 = str6;
        }
        if ((i18 & 512) != 0) {
            str19 = userItemFollowings2.province;
        } else {
            str19 = str7;
        }
        if ((i18 & 1024) != 0) {
            str20 = userItemFollowings2.city;
        } else {
            str20 = str8;
        }
        if ((i18 & 2048) != 0) {
            str21 = userItemFollowings2.f60563cc;
        } else {
            str21 = str9;
        }
        if ((i18 & 4096) != 0) {
            str22 = userItemFollowings2.phone;
        } else {
            str22 = str10;
        }
        if ((i18 & 8192) != 0) {
            str23 = userItemFollowings2.mail;
        } else {
            str23 = str11;
        }
        if ((i18 & 16384) != 0) {
            str24 = userItemFollowings2.profile;
        } else {
            str24 = str12;
        }
        return userItemFollowings.copy(str13, i15, str14, str15, str16, i16, str17, i17, str18, str19, str20, str21, str22, str23, str24);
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
        return this.f60563cc;
    }

    public final String component13() {
        return this.phone;
    }

    public final String component14() {
        return this.mail;
    }

    public final String component15() {
        return this.profile;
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

    public final UserItemFollowings copy(String str, int i11, String str2, String str3, String str4, int i12, String str5, int i13, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        return new UserItemFollowings(str, i11, str2, str3, str4, i12, str5, i13, str6, str7, str8, str9, str10, str11, str12);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserItemFollowings)) {
            return false;
        }
        UserItemFollowings userItemFollowings = (UserItemFollowings) obj;
        if (Intrinsics.c(this.userId, userItemFollowings.userId) && this.userType == userItemFollowings.userType && Intrinsics.c(this.username, userItemFollowings.username) && Intrinsics.c(this.nickname, userItemFollowings.nickname) && Intrinsics.c(this.avatar, userItemFollowings.avatar) && this.gender == userItemFollowings.gender && Intrinsics.c(this.birthday, userItemFollowings.birthday) && this.age == userItemFollowings.age && Intrinsics.c(this.country, userItemFollowings.country) && Intrinsics.c(this.province, userItemFollowings.province) && Intrinsics.c(this.city, userItemFollowings.city) && Intrinsics.c(this.f60563cc, userItemFollowings.f60563cc) && Intrinsics.c(this.phone, userItemFollowings.phone) && Intrinsics.c(this.mail, userItemFollowings.mail) && Intrinsics.c(this.profile, userItemFollowings.profile)) {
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
        return this.f60563cc;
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

    public final String getProfile() {
        return this.profile;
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
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        String str = this.userId;
        int i22 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i23 = ((i11 * 31) + this.userType) * 31;
        String str2 = this.username;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i24 = (i23 + i12) * 31;
        String str3 = this.nickname;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i25 = (i24 + i13) * 31;
        String str4 = this.avatar;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i26 = (((i25 + i14) * 31) + this.gender) * 31;
        String str5 = this.birthday;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i27 = (((i26 + i15) * 31) + this.age) * 31;
        String str6 = this.country;
        if (str6 == null) {
            i16 = 0;
        } else {
            i16 = str6.hashCode();
        }
        int i28 = (i27 + i16) * 31;
        String str7 = this.province;
        if (str7 == null) {
            i17 = 0;
        } else {
            i17 = str7.hashCode();
        }
        int i29 = (i28 + i17) * 31;
        String str8 = this.city;
        if (str8 == null) {
            i18 = 0;
        } else {
            i18 = str8.hashCode();
        }
        int i30 = (i29 + i18) * 31;
        String str9 = this.f60563cc;
        if (str9 == null) {
            i19 = 0;
        } else {
            i19 = str9.hashCode();
        }
        int i31 = (i30 + i19) * 31;
        String str10 = this.phone;
        if (str10 == null) {
            i20 = 0;
        } else {
            i20 = str10.hashCode();
        }
        int i32 = (i31 + i20) * 31;
        String str11 = this.mail;
        if (str11 == null) {
            i21 = 0;
        } else {
            i21 = str11.hashCode();
        }
        int i33 = (i32 + i21) * 31;
        String str12 = this.profile;
        if (str12 != null) {
            i22 = str12.hashCode();
        }
        return i33 + i22;
    }

    public final void setAge(int i11) {
        this.age = i11;
    }

    public final void setAvatar(String str) {
        this.avatar = str;
    }

    public final void setBirthday(String str) {
        this.birthday = str;
    }

    public final void setCc(String str) {
        this.f60563cc = str;
    }

    public final void setCity(String str) {
        this.city = str;
    }

    public final void setCountry(String str) {
        this.country = str;
    }

    public final void setGender(int i11) {
        this.gender = i11;
    }

    public final void setMail(String str) {
        this.mail = str;
    }

    public final void setNickname(String str) {
        this.nickname = str;
    }

    public final void setPhone(String str) {
        this.phone = str;
    }

    public final void setProfile(String str) {
        this.profile = str;
    }

    public final void setProvince(String str) {
        this.province = str;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public final void setUserType(int i11) {
        this.userType = i11;
    }

    public final void setUsername(String str) {
        this.username = str;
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
        String str9 = this.f60563cc;
        String str10 = this.phone;
        String str11 = this.mail;
        String str12 = this.profile;
        return "UserItemFollowings(userId=" + str + ", userType=" + i11 + ", username=" + str2 + ", nickname=" + str3 + ", avatar=" + str4 + ", gender=" + i12 + ", birthday=" + str5 + ", age=" + i13 + ", country=" + str6 + ", province=" + str7 + ", city=" + str8 + ", cc=" + str9 + ", phone=" + str10 + ", mail=" + str11 + ", profile=" + str12 + ")";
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
        parcel.writeString(this.f60563cc);
        parcel.writeString(this.phone);
        parcel.writeString(this.mail);
        parcel.writeString(this.profile);
    }

    public UserItemFollowings(String str, int i11, String str2, String str3, String str4, int i12, String str5, int i13, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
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
        this.f60563cc = str9;
        this.phone = str10;
        this.mail = str11;
        this.profile = str12;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ UserItemFollowings(java.lang.String r17, int r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, int r22, java.lang.String r23, int r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, int r32, kotlin.jvm.internal.DefaultConstructorMarker r33) {
        /*
            r16 = this;
            r0 = r32
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000b
        L_0x0009:
            r1 = r17
        L_0x000b:
            r3 = r0 & 2
            r4 = 0
            if (r3 == 0) goto L_0x0012
            r3 = r4
            goto L_0x0014
        L_0x0012:
            r3 = r18
        L_0x0014:
            r5 = r0 & 4
            if (r5 == 0) goto L_0x001a
            r5 = r2
            goto L_0x001c
        L_0x001a:
            r5 = r19
        L_0x001c:
            r6 = r0 & 8
            if (r6 == 0) goto L_0x0022
            r6 = r2
            goto L_0x0024
        L_0x0022:
            r6 = r20
        L_0x0024:
            r7 = r0 & 16
            if (r7 == 0) goto L_0x002a
            r7 = r2
            goto L_0x002c
        L_0x002a:
            r7 = r21
        L_0x002c:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x0032
            r8 = r4
            goto L_0x0034
        L_0x0032:
            r8 = r22
        L_0x0034:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x003a
            r9 = r2
            goto L_0x003c
        L_0x003a:
            r9 = r23
        L_0x003c:
            r10 = r0 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L_0x0041
            goto L_0x0043
        L_0x0041:
            r4 = r24
        L_0x0043:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0049
            r10 = r2
            goto L_0x004b
        L_0x0049:
            r10 = r25
        L_0x004b:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x0051
            r11 = r2
            goto L_0x0053
        L_0x0051:
            r11 = r26
        L_0x0053:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0059
            r12 = r2
            goto L_0x005b
        L_0x0059:
            r12 = r27
        L_0x005b:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0061
            r13 = r2
            goto L_0x0063
        L_0x0061:
            r13 = r28
        L_0x0063:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0069
            r14 = r2
            goto L_0x006b
        L_0x0069:
            r14 = r29
        L_0x006b:
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L_0x0071
            r15 = r2
            goto L_0x0073
        L_0x0071:
            r15 = r30
        L_0x0073:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L_0x0078
            goto L_0x007a
        L_0x0078:
            r2 = r31
        L_0x007a:
            r17 = r16
            r18 = r1
            r19 = r3
            r20 = r5
            r21 = r6
            r22 = r7
            r23 = r8
            r24 = r9
            r25 = r4
            r26 = r10
            r27 = r11
            r28 = r12
            r29 = r13
            r30 = r14
            r31 = r15
            r32 = r2
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.sub.bean.subscription.UserItemFollowings.<init>(java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
