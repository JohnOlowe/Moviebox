/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.net;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.usercenter.net.CreateModifyUserInfoRequestEntity$a;
import kotlin.jvm.internal.Intrinsics;

public final class CreateModifyUserInfoRequestEntity
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String avatar;
    private String birthday;
    private String city;
    private String country;
    private int gender;
    private String newAvatarPath;
    private String nickname;
    private String province;

    static {
        CreateModifyUserInfoRequestEntity$a createModifyUserInfoRequestEntity$a = new CreateModifyUserInfoRequestEntity$a();
        CREATOR = createModifyUserInfoRequestEntity$a;
    }

    public CreateModifyUserInfoRequestEntity(String string2, String string3, String string4, int n8, String string5, String string6, String string7, String string8) {
        Intrinsics.h(string2, "nickname");
        Intrinsics.h(string3, "avatar");
        Intrinsics.h(string4, "newAvatarPath");
        Intrinsics.h(string5, "birthday");
        Intrinsics.h(string6, "country");
        Intrinsics.h(string7, "province");
        Intrinsics.h(string8, "city");
        this.nickname = string2;
        this.avatar = string3;
        this.newAvatarPath = string4;
        this.gender = n8;
        this.birthday = string5;
        this.country = string6;
        this.province = string7;
        this.city = string8;
    }

    public static /* synthetic */ CreateModifyUserInfoRequestEntity copy$default(CreateModifyUserInfoRequestEntity createModifyUserInfoRequestEntity, String string2, String string3, String string4, int n8, String string5, String string6, String string7, String string8, int n9, Object object) {
        CreateModifyUserInfoRequestEntity createModifyUserInfoRequestEntity2 = createModifyUserInfoRequestEntity;
        int n10 = n9;
        int n11 = n9 & 1;
        String string9 = n11 != 0 ? createModifyUserInfoRequestEntity.nickname : string2;
        int n12 = n10 & 2;
        String string10 = n12 != 0 ? createModifyUserInfoRequestEntity2.avatar : string3;
        int n13 = n10 & 4;
        String string11 = n13 != 0 ? createModifyUserInfoRequestEntity2.newAvatarPath : string4;
        int n14 = n10 & 8;
        n14 = n14 != 0 ? createModifyUserInfoRequestEntity2.gender : n8;
        int n15 = n10 & 0x10;
        String string12 = n15 != 0 ? createModifyUserInfoRequestEntity2.birthday : string5;
        int n16 = n10 & 0x20;
        String string13 = n16 != 0 ? createModifyUserInfoRequestEntity2.country : string6;
        int n17 = n10 & 0x40;
        String string14 = n17 != 0 ? createModifyUserInfoRequestEntity2.province : string7;
        String string15 = (n10 &= 0x80) != 0 ? createModifyUserInfoRequestEntity2.city : string8;
        string2 = string9;
        string3 = string10;
        string4 = string11;
        n8 = n14;
        string5 = string12;
        string6 = string13;
        string7 = string14;
        string8 = string15;
        return createModifyUserInfoRequestEntity.copy(string9, string10, string11, n14, string12, string13, string14, string15);
    }

    public final String component1() {
        return this.nickname;
    }

    public final String component2() {
        return this.avatar;
    }

    public final String component3() {
        return this.newAvatarPath;
    }

    public final int component4() {
        return this.gender;
    }

    public final String component5() {
        return this.birthday;
    }

    public final String component6() {
        return this.country;
    }

    public final String component7() {
        return this.province;
    }

    public final String component8() {
        return this.city;
    }

    public final CreateModifyUserInfoRequestEntity copy(String string2, String string3, String string4, int n8, String string5, String string6, String string7, String string8) {
        Intrinsics.h(string2, "nickname");
        Intrinsics.h(string3, "avatar");
        Intrinsics.h(string4, "newAvatarPath");
        Intrinsics.h(string5, "birthday");
        Intrinsics.h(string6, "country");
        Intrinsics.h(string7, "province");
        Intrinsics.h(string8, "city");
        CreateModifyUserInfoRequestEntity createModifyUserInfoRequestEntity = new CreateModifyUserInfoRequestEntity(string2, string3, string4, n8, string5, string6, string7, string8);
        return createModifyUserInfoRequestEntity;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof CreateModifyUserInfoRequestEntity;
        if (n8 == 0) {
            return false;
        }
        object = (CreateModifyUserInfoRequestEntity)object;
        String string2 = this.nickname;
        String string3 = ((CreateModifyUserInfoRequestEntity)object).nickname;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.avatar;
        string3 = ((CreateModifyUserInfoRequestEntity)object).avatar;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.newAvatarPath;
        string3 = ((CreateModifyUserInfoRequestEntity)object).newAvatarPath;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.gender;
        int n9 = ((CreateModifyUserInfoRequestEntity)object).gender;
        if (n8 != n9) {
            return false;
        }
        string2 = this.birthday;
        string3 = ((CreateModifyUserInfoRequestEntity)object).birthday;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.country;
        string3 = ((CreateModifyUserInfoRequestEntity)object).country;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.province;
        string3 = ((CreateModifyUserInfoRequestEntity)object).province;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.city;
        object = ((CreateModifyUserInfoRequestEntity)object).city;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getBirthday() {
        return this.birthday;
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

    public final String getNewAvatarPath() {
        return this.newAvatarPath;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getProvince() {
        return this.province;
    }

    public int hashCode() {
        int n8 = this.nickname.hashCode() * 31;
        int n9 = this.avatar.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.newAvatarPath.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.gender;
        n8 = (n8 + n9) * 31;
        n9 = this.birthday.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.country.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.province.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.city.hashCode();
        return n8 + n9;
    }

    public final void setAvatar(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.avatar = string2;
    }

    public final void setBirthday(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.birthday = string2;
    }

    public final void setCity(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.city = string2;
    }

    public final void setCountry(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.country = string2;
    }

    public final void setGender(int n8) {
        this.gender = n8;
    }

    public final void setNewAvatarPath(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.newAvatarPath = string2;
    }

    public final void setNickname(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.nickname = string2;
    }

    public final void setProvince(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.province = string2;
    }

    public String toString() {
        String string2 = this.nickname;
        String string3 = this.avatar;
        String string4 = this.newAvatarPath;
        int n8 = this.gender;
        String string5 = this.birthday;
        String string6 = this.country;
        String string7 = this.province;
        String string8 = this.city;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CreateModifyUserInfoRequestEntity(nickname=");
        stringBuilder.append(string2);
        stringBuilder.append(", avatar=");
        stringBuilder.append(string3);
        stringBuilder.append(", newAvatarPath=");
        stringBuilder.append(string4);
        stringBuilder.append(", gender=");
        stringBuilder.append(n8);
        stringBuilder.append(", birthday=");
        stringBuilder.append(string5);
        stringBuilder.append(", country=");
        stringBuilder.append(string6);
        stringBuilder.append(", province=");
        stringBuilder.append(string7);
        stringBuilder.append(", city=");
        stringBuilder.append(string8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.nickname;
        parcel.writeString(string2);
        string2 = this.avatar;
        parcel.writeString(string2);
        string2 = this.newAvatarPath;
        parcel.writeString(string2);
        n8 = this.gender;
        parcel.writeInt(n8);
        string2 = this.birthday;
        parcel.writeString(string2);
        string2 = this.country;
        parcel.writeString(string2);
        string2 = this.province;
        parcel.writeString(string2);
        string2 = this.city;
        parcel.writeString(string2);
    }
}

