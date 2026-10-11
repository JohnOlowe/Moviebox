/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.UserItem$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UserItem
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final int age;
    private final String avatar;
    private final String birthday;
    private final String cc;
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

    static {
        UserItem$a userItem$a = new UserItem$a();
        CREATOR = userItem$a;
    }

    public UserItem() {
        this(null, 0, null, null, null, 0, null, 0, null, null, null, null, null, null, 16383, null);
    }

    public UserItem(String string2, int n8, String string3, String string4, String string5, int n9, String string6, int n10, String string7, String string8, String string9, String string10, String string11, String string12) {
        Intrinsics.h(string2, "userId");
        Intrinsics.h(string3, "username");
        Intrinsics.h(string4, "nickname");
        Intrinsics.h(string5, "avatar");
        Intrinsics.h(string6, "birthday");
        Intrinsics.h(string7, "country");
        Intrinsics.h(string8, "province");
        Intrinsics.h(string9, "city");
        Intrinsics.h(string10, "cc");
        Intrinsics.h(string11, "phone");
        Intrinsics.h(string12, "mail");
        this.userId = string2;
        this.userType = n8;
        this.username = string3;
        this.nickname = string4;
        this.avatar = string5;
        this.gender = n9;
        this.birthday = string6;
        this.age = n10;
        this.country = string7;
        this.province = string8;
        this.city = string9;
        this.cc = string10;
        this.phone = string11;
        this.mail = string12;
    }

    public /* synthetic */ UserItem(String object, int n8, String string2, String string3, String string4, int n9, String string5, int n10, String string6, String string7, String string8, String string9, String string10, String string11, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        int n12 = n11;
        int n13 = n11 & 1;
        String string12 = "";
        Object object2 = n13 != 0 ? string12 : object;
        int n14 = n12 & 2;
        int n15 = 0;
        n14 = n14 != 0 ? 0 : n8;
        int n16 = n12 & 4;
        String string13 = n16 != 0 ? string12 : string2;
        int n17 = n12 & 8;
        String string14 = n17 != 0 ? string12 : string3;
        int n18 = n12 & 0x10;
        String string15 = n18 != 0 ? string12 : string4;
        int n19 = n12 & 0x20;
        n19 = n19 != 0 ? 0 : n9;
        int n20 = n12 & 0x40;
        String string16 = n20 != 0 ? string12 : string5;
        int n21 = n12 & 0x80;
        if (n21 == 0) {
            n15 = n10;
        }
        n21 = n12 & 0x100;
        String string17 = n21 != 0 ? string12 : string6;
        int n22 = n12 & 0x200;
        String string18 = n22 != 0 ? string12 : string7;
        int n23 = n12 & 0x400;
        String string19 = n23 != 0 ? string12 : string8;
        int n24 = n12 & 0x800;
        String string20 = n24 != 0 ? string12 : string9;
        int n25 = n12 & 0x1000;
        String string21 = n25 != 0 ? string12 : string10;
        if ((n12 &= 0x2000) == 0) {
            string12 = string11;
        }
        object = this;
        string3 = string13;
        string4 = string14;
        string7 = string17;
        string8 = string18;
        string9 = string19;
        string10 = string20;
        string11 = string21;
        this((String)object2, n14, string13, string14, string15, n19, string16, n15, string17, string18, string19, string20, string21, string12);
    }

    public static /* synthetic */ UserItem copy$default(UserItem userItem, String string2, int n8, String string3, String string4, String string5, int n9, String string6, int n10, String string7, String string8, String string9, String string10, String string11, String string12, int n11, Object object) {
        UserItem userItem2 = userItem;
        int n12 = n11;
        int n13 = n11 & 1;
        String string13 = n13 != 0 ? userItem.userId : string2;
        int n14 = n12 & 2;
        n14 = n14 != 0 ? userItem2.userType : n8;
        int n15 = n12 & 4;
        String string14 = n15 != 0 ? userItem2.username : string3;
        int n16 = n12 & 8;
        String string15 = n16 != 0 ? userItem2.nickname : string4;
        int n17 = n12 & 0x10;
        String string16 = n17 != 0 ? userItem2.avatar : string5;
        int n18 = n12 & 0x20;
        n18 = n18 != 0 ? userItem2.gender : n9;
        int n19 = n12 & 0x40;
        String string17 = n19 != 0 ? userItem2.birthday : string6;
        int n20 = n12 & 0x80;
        n20 = n20 != 0 ? userItem2.age : n10;
        int n21 = n12 & 0x100;
        String string18 = n21 != 0 ? userItem2.country : string7;
        int n22 = n12 & 0x200;
        String string19 = n22 != 0 ? userItem2.province : string8;
        int n23 = n12 & 0x400;
        String string20 = n23 != 0 ? userItem2.city : string9;
        int n24 = n12 & 0x800;
        String string21 = n24 != 0 ? userItem2.cc : string10;
        int n25 = n12 & 0x1000;
        String string22 = n25 != 0 ? userItem2.phone : string11;
        String string23 = (n12 &= 0x2000) != 0 ? userItem2.mail : string12;
        string2 = string13;
        n8 = n14;
        string3 = string14;
        string4 = string15;
        string5 = string16;
        n9 = n18;
        string6 = string17;
        n10 = n20;
        string7 = string18;
        string8 = string19;
        string9 = string20;
        string10 = string21;
        string11 = string22;
        string12 = string23;
        return userItem.copy(string13, n14, string14, string15, string16, n18, string17, n20, string18, string19, string20, string21, string22, string23);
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
        return this.cc;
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

    public final UserItem copy(String string2, int n8, String string3, String string4, String string5, int n9, String string6, int n10, String string7, String string8, String string9, String string10, String string11, String string12) {
        Intrinsics.h(string2, "userId");
        Intrinsics.h(string3, "username");
        Intrinsics.h(string4, "nickname");
        Intrinsics.h(string5, "avatar");
        Intrinsics.h(string6, "birthday");
        Intrinsics.h(string7, "country");
        Intrinsics.h(string8, "province");
        Intrinsics.h(string9, "city");
        Intrinsics.h(string10, "cc");
        Intrinsics.h(string11, "phone");
        Intrinsics.h(string12, "mail");
        UserItem userItem = new UserItem(string2, n8, string3, string4, string5, n9, string6, n10, string7, string8, string9, string10, string11, string12);
        return userItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof UserItem;
        if (n8 == 0) {
            return false;
        }
        object = (UserItem)object;
        String string2 = this.userId;
        String string3 = ((UserItem)object).userId;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.userType;
        int n9 = ((UserItem)object).userType;
        if (n8 != n9) {
            return false;
        }
        string2 = this.username;
        string3 = ((UserItem)object).username;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.nickname;
        string3 = ((UserItem)object).nickname;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.avatar;
        string3 = ((UserItem)object).avatar;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.gender;
        n9 = ((UserItem)object).gender;
        if (n8 != n9) {
            return false;
        }
        string2 = this.birthday;
        string3 = ((UserItem)object).birthday;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.age;
        n9 = ((UserItem)object).age;
        if (n8 != n9) {
            return false;
        }
        string2 = this.country;
        string3 = ((UserItem)object).country;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.province;
        string3 = ((UserItem)object).province;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.city;
        string3 = ((UserItem)object).city;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.cc;
        string3 = ((UserItem)object).cc;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.phone;
        string3 = ((UserItem)object).phone;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.mail;
        object = ((UserItem)object).mail;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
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
        return this.cc;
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
        int n8 = this.userId.hashCode() * 31;
        int n9 = this.userType;
        n8 = (n8 + n9) * 31;
        n9 = this.username.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.nickname.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.avatar.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.gender;
        n8 = (n8 + n9) * 31;
        n9 = this.birthday.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.age;
        n8 = (n8 + n9) * 31;
        n9 = this.country.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.province.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.city.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.cc.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.phone.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.mail.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.userId;
        int n8 = this.userType;
        String string3 = this.username;
        String string4 = this.nickname;
        String string5 = this.avatar;
        int n9 = this.gender;
        String string6 = this.birthday;
        int n10 = this.age;
        String string7 = this.country;
        String string8 = this.province;
        String string9 = this.city;
        String string10 = this.cc;
        String string11 = this.phone;
        String string12 = this.mail;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UserItem(userId=");
        stringBuilder.append(string2);
        stringBuilder.append(", userType=");
        stringBuilder.append(n8);
        stringBuilder.append(", username=");
        stringBuilder.append(string3);
        stringBuilder.append(", nickname=");
        stringBuilder.append(string4);
        stringBuilder.append(", avatar=");
        stringBuilder.append(string5);
        stringBuilder.append(", gender=");
        stringBuilder.append(n9);
        stringBuilder.append(", birthday=");
        stringBuilder.append(string6);
        stringBuilder.append(", age=");
        stringBuilder.append(n10);
        stringBuilder.append(", country=");
        stringBuilder.append(string7);
        stringBuilder.append(", province=");
        stringBuilder.append(string8);
        stringBuilder.append(", city=");
        stringBuilder.append(string9);
        stringBuilder.append(", cc=");
        stringBuilder.append(string10);
        stringBuilder.append(", phone=");
        stringBuilder.append(string11);
        stringBuilder.append(", mail=");
        stringBuilder.append(string12);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.userId;
        parcel.writeString(string2);
        n8 = this.userType;
        parcel.writeInt(n8);
        string2 = this.username;
        parcel.writeString(string2);
        string2 = this.nickname;
        parcel.writeString(string2);
        string2 = this.avatar;
        parcel.writeString(string2);
        n8 = this.gender;
        parcel.writeInt(n8);
        string2 = this.birthday;
        parcel.writeString(string2);
        n8 = this.age;
        parcel.writeInt(n8);
        string2 = this.country;
        parcel.writeString(string2);
        string2 = this.province;
        parcel.writeString(string2);
        string2 = this.city;
        parcel.writeString(string2);
        string2 = this.cc;
        parcel.writeString(string2);
        string2 = this.phone;
        parcel.writeString(string2);
        string2 = this.mail;
        parcel.writeString(string2);
    }
}

