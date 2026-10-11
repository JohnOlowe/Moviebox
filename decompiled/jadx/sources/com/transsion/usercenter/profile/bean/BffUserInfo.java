package com.transsion.usercenter.profile.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0016\b\b\u0018\u0000 @2\u00020\u0001:\u0001AB\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0016J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0018J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0016J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0018J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0016J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0016J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0016J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0016J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0016J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0016J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u0016JÄ\u0001\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010\u0016J\u0010\u0010)\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b2\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b3\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b4\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b5\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b6\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b7\u0010\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b8\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b9\u0010\u0016R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b:\u0010\u0016R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b;\u0010\u0016R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b<\u0010\u0016R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0010\u0010/\u001a\u0004\b=\u0010\u0016R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0011\u0010/\u001a\u0004\b>\u0010\u0016R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0012\u0010/\u001a\u0004\b?\u0010\u0016¨\u0006B"}, d2 = {"Lcom/transsion/usercenter/profile/bean/BffUserInfo;", "", "", "userId", "", "userType", "username", "nickname", "avatar", "gender", "birthday", "age", "country", "province", "city", "cc", "phone", "email", "profile", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/usercenter/profile/bean/BffUserInfo;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUserId", "Ljava/lang/Integer;", "getUserType", "getUsername", "getNickname", "getAvatar", "getGender", "getBirthday", "getAge", "getCountry", "getProvince", "getCity", "getCc", "getPhone", "getEmail", "getProfile", "Companion", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class BffUserInfo {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final int USER_TYPE_FORMAL = 1;
    public static final int USER_TYPE_GUEST = 0;
    public static final int USER_TYPE_MOCK = 2;
    @SerializedName("age")
    private final Integer age;
    @SerializedName("avatar")
    private final String avatar;
    @SerializedName("birthday")
    private final String birthday;
    @SerializedName("cc")

    /* renamed from: cc  reason: collision with root package name */
    private final String f69224cc;
    @SerializedName("city")
    private final String city;
    @SerializedName("country")
    private final String country;
    @SerializedName("mail")
    private final String email;
    @SerializedName("gender")
    private final Integer gender;
    @SerializedName("nickname")
    private final String nickname;
    @SerializedName("phone")
    private final String phone;
    @SerializedName("profile")
    private final String profile;
    @SerializedName("province")
    private final String province;
    @SerializedName("userId")
    private final String userId;
    @SerializedName("userType")
    private final Integer userType;
    @SerializedName("username")
    private final String username;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public BffUserInfo(String str, Integer num, String str2, String str3, String str4, Integer num2, String str5, Integer num3, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.userId = str;
        this.userType = num;
        this.username = str2;
        this.nickname = str3;
        this.avatar = str4;
        this.gender = num2;
        this.birthday = str5;
        this.age = num3;
        this.country = str6;
        this.province = str7;
        this.city = str8;
        this.f69224cc = str9;
        this.phone = str10;
        this.email = str11;
        this.profile = str12;
    }

    public static /* synthetic */ BffUserInfo copy$default(BffUserInfo bffUserInfo, String str, Integer num, String str2, String str3, String str4, Integer num2, String str5, Integer num3, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i11, Object obj) {
        BffUserInfo bffUserInfo2 = bffUserInfo;
        int i12 = i11;
        return bffUserInfo.copy((i12 & 1) != 0 ? bffUserInfo2.userId : str, (i12 & 2) != 0 ? bffUserInfo2.userType : num, (i12 & 4) != 0 ? bffUserInfo2.username : str2, (i12 & 8) != 0 ? bffUserInfo2.nickname : str3, (i12 & 16) != 0 ? bffUserInfo2.avatar : str4, (i12 & 32) != 0 ? bffUserInfo2.gender : num2, (i12 & 64) != 0 ? bffUserInfo2.birthday : str5, (i12 & 128) != 0 ? bffUserInfo2.age : num3, (i12 & 256) != 0 ? bffUserInfo2.country : str6, (i12 & 512) != 0 ? bffUserInfo2.province : str7, (i12 & 1024) != 0 ? bffUserInfo2.city : str8, (i12 & 2048) != 0 ? bffUserInfo2.f69224cc : str9, (i12 & 4096) != 0 ? bffUserInfo2.phone : str10, (i12 & 8192) != 0 ? bffUserInfo2.email : str11, (i12 & 16384) != 0 ? bffUserInfo2.profile : str12);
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
        return this.f69224cc;
    }

    public final String component13() {
        return this.phone;
    }

    public final String component14() {
        return this.email;
    }

    public final String component15() {
        return this.profile;
    }

    public final Integer component2() {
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

    public final Integer component6() {
        return this.gender;
    }

    public final String component7() {
        return this.birthday;
    }

    public final Integer component8() {
        return this.age;
    }

    public final String component9() {
        return this.country;
    }

    public final BffUserInfo copy(String str, Integer num, String str2, String str3, String str4, Integer num2, String str5, Integer num3, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        return new BffUserInfo(str, num, str2, str3, str4, num2, str5, num3, str6, str7, str8, str9, str10, str11, str12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BffUserInfo)) {
            return false;
        }
        BffUserInfo bffUserInfo = (BffUserInfo) obj;
        if (Intrinsics.c(this.userId, bffUserInfo.userId) && Intrinsics.c(this.userType, bffUserInfo.userType) && Intrinsics.c(this.username, bffUserInfo.username) && Intrinsics.c(this.nickname, bffUserInfo.nickname) && Intrinsics.c(this.avatar, bffUserInfo.avatar) && Intrinsics.c(this.gender, bffUserInfo.gender) && Intrinsics.c(this.birthday, bffUserInfo.birthday) && Intrinsics.c(this.age, bffUserInfo.age) && Intrinsics.c(this.country, bffUserInfo.country) && Intrinsics.c(this.province, bffUserInfo.province) && Intrinsics.c(this.city, bffUserInfo.city) && Intrinsics.c(this.f69224cc, bffUserInfo.f69224cc) && Intrinsics.c(this.phone, bffUserInfo.phone) && Intrinsics.c(this.email, bffUserInfo.email) && Intrinsics.c(this.profile, bffUserInfo.profile)) {
            return true;
        }
        return false;
    }

    public final Integer getAge() {
        return this.age;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final String getCc() {
        return this.f69224cc;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getEmail() {
        return this.email;
    }

    public final Integer getGender() {
        return this.gender;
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

    public final Integer getUserType() {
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
        int i22;
        int i23;
        int i24;
        String str = this.userId;
        int i25 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i26 = i11 * 31;
        Integer num = this.userType;
        if (num == null) {
            i12 = 0;
        } else {
            i12 = num.hashCode();
        }
        int i27 = (i26 + i12) * 31;
        String str2 = this.username;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int i28 = (i27 + i13) * 31;
        String str3 = this.nickname;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i29 = (i28 + i14) * 31;
        String str4 = this.avatar;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int i30 = (i29 + i15) * 31;
        Integer num2 = this.gender;
        if (num2 == null) {
            i16 = 0;
        } else {
            i16 = num2.hashCode();
        }
        int i31 = (i30 + i16) * 31;
        String str5 = this.birthday;
        if (str5 == null) {
            i17 = 0;
        } else {
            i17 = str5.hashCode();
        }
        int i32 = (i31 + i17) * 31;
        Integer num3 = this.age;
        if (num3 == null) {
            i18 = 0;
        } else {
            i18 = num3.hashCode();
        }
        int i33 = (i32 + i18) * 31;
        String str6 = this.country;
        if (str6 == null) {
            i19 = 0;
        } else {
            i19 = str6.hashCode();
        }
        int i34 = (i33 + i19) * 31;
        String str7 = this.province;
        if (str7 == null) {
            i20 = 0;
        } else {
            i20 = str7.hashCode();
        }
        int i35 = (i34 + i20) * 31;
        String str8 = this.city;
        if (str8 == null) {
            i21 = 0;
        } else {
            i21 = str8.hashCode();
        }
        int i36 = (i35 + i21) * 31;
        String str9 = this.f69224cc;
        if (str9 == null) {
            i22 = 0;
        } else {
            i22 = str9.hashCode();
        }
        int i37 = (i36 + i22) * 31;
        String str10 = this.phone;
        if (str10 == null) {
            i23 = 0;
        } else {
            i23 = str10.hashCode();
        }
        int i38 = (i37 + i23) * 31;
        String str11 = this.email;
        if (str11 == null) {
            i24 = 0;
        } else {
            i24 = str11.hashCode();
        }
        int i39 = (i38 + i24) * 31;
        String str12 = this.profile;
        if (str12 != null) {
            i25 = str12.hashCode();
        }
        return i39 + i25;
    }

    public String toString() {
        String str = this.userId;
        Integer num = this.userType;
        String str2 = this.username;
        String str3 = this.nickname;
        String str4 = this.avatar;
        Integer num2 = this.gender;
        String str5 = this.birthday;
        Integer num3 = this.age;
        String str6 = this.country;
        String str7 = this.province;
        String str8 = this.city;
        String str9 = this.f69224cc;
        String str10 = this.phone;
        String str11 = this.email;
        String str12 = this.profile;
        return "BffUserInfo(userId=" + str + ", userType=" + num + ", username=" + str2 + ", nickname=" + str3 + ", avatar=" + str4 + ", gender=" + num2 + ", birthday=" + str5 + ", age=" + num3 + ", country=" + str6 + ", province=" + str7 + ", city=" + str8 + ", cc=" + str9 + ", phone=" + str10 + ", email=" + str11 + ", profile=" + str12 + ")";
    }
}
