/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.UserItemFollowings$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UserItemFollowings
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private int age;
    private String avatar;
    private String birthday;
    private String cc;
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

    static {
        UserItemFollowings$a userItemFollowings$a = new UserItemFollowings$a();
        CREATOR = userItemFollowings$a;
    }

    public UserItemFollowings() {
        this(null, 0, null, null, null, 0, null, 0, null, null, null, null, null, null, null, Short.MAX_VALUE, null);
    }

    public UserItemFollowings(String string2, int n8, String string3, String string4, String string5, int n9, String string6, int n10, String string7, String string8, String string9, String string10, String string11, String string12, String string13) {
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
        this.profile = string13;
    }

    public /* synthetic */ UserItemFollowings(String object, int n8, String string2, String string3, String string4, int n9, String string5, int n10, String string6, String string7, String string8, String string9, String string10, String string11, String string12, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        String string13;
        String string14;
        String string15;
        String string16;
        String string17;
        String string18;
        String string19;
        String string20;
        String string21;
        String string22;
        String string23;
        int n12 = n11;
        int n13 = n11 & 1;
        String string24 = null;
        if (n13 != 0) {
            n13 = 0;
            string23 = null;
        } else {
            string23 = object;
        }
        int n14 = n12 & 2;
        int n15 = 0;
        n14 = n14 != 0 ? 0 : n8;
        int n16 = n12 & 4;
        if (n16 != 0) {
            n16 = 0;
            string22 = null;
        } else {
            string22 = string2;
        }
        int n17 = n12 & 8;
        if (n17 != 0) {
            n17 = 0;
            string21 = null;
        } else {
            string21 = string3;
        }
        int n18 = n12 & 0x10;
        if (n18 != 0) {
            n18 = 0;
            string20 = null;
        } else {
            string20 = string4;
        }
        int n19 = n12 & 0x20;
        n19 = n19 != 0 ? 0 : n9;
        int n20 = n12 & 0x40;
        if (n20 != 0) {
            n20 = 0;
            string19 = null;
        } else {
            string19 = string5;
        }
        int n21 = n12 & 0x80;
        if (n21 == 0) {
            n15 = n10;
        }
        n21 = n12 & 0x100;
        if (n21 != 0) {
            n21 = 0;
            string18 = null;
        } else {
            string18 = string6;
        }
        int n22 = n12 & 0x200;
        if (n22 != 0) {
            n22 = 0;
            string17 = null;
        } else {
            string17 = string7;
        }
        int n23 = n12 & 0x400;
        if (n23 != 0) {
            n23 = 0;
            string16 = null;
        } else {
            string16 = string8;
        }
        int n24 = n12 & 0x800;
        if (n24 != 0) {
            n24 = 0;
            string15 = null;
        } else {
            string15 = string9;
        }
        int n25 = n12 & 0x1000;
        if (n25 != 0) {
            n25 = 0;
            string14 = null;
        } else {
            string14 = string10;
        }
        int n26 = n12 & 0x2000;
        if (n26 != 0) {
            n26 = 0;
            string13 = null;
        } else {
            string13 = string11;
        }
        if ((n12 &= 0x4000) == 0) {
            string24 = string12;
        }
        object = this;
        string3 = string22;
        string4 = string21;
        string7 = string18;
        string8 = string17;
        string9 = string16;
        string10 = string15;
        string11 = string14;
        string12 = string13;
        this(string23, n14, string22, string21, string20, n19, string19, n15, string18, string17, string16, string15, string14, string13, string24);
    }

    public static /* synthetic */ UserItemFollowings copy$default(UserItemFollowings userItemFollowings, String string2, int n8, String string3, String string4, String string5, int n9, String string6, int n10, String string7, String string8, String string9, String string10, String string11, String string12, String string13, int n11, Object object) {
        UserItemFollowings userItemFollowings2 = userItemFollowings;
        int n12 = n11;
        int n13 = n11 & 1;
        String string14 = n13 != 0 ? userItemFollowings.userId : string2;
        int n14 = n12 & 2;
        n14 = n14 != 0 ? userItemFollowings2.userType : n8;
        int n15 = n12 & 4;
        String string15 = n15 != 0 ? userItemFollowings2.username : string3;
        int n16 = n12 & 8;
        String string16 = n16 != 0 ? userItemFollowings2.nickname : string4;
        int n17 = n12 & 0x10;
        String string17 = n17 != 0 ? userItemFollowings2.avatar : string5;
        int n18 = n12 & 0x20;
        n18 = n18 != 0 ? userItemFollowings2.gender : n9;
        int n19 = n12 & 0x40;
        String string18 = n19 != 0 ? userItemFollowings2.birthday : string6;
        int n20 = n12 & 0x80;
        n20 = n20 != 0 ? userItemFollowings2.age : n10;
        int n21 = n12 & 0x100;
        String string19 = n21 != 0 ? userItemFollowings2.country : string7;
        int n22 = n12 & 0x200;
        String string20 = n22 != 0 ? userItemFollowings2.province : string8;
        int n23 = n12 & 0x400;
        String string21 = n23 != 0 ? userItemFollowings2.city : string9;
        int n24 = n12 & 0x800;
        String string22 = n24 != 0 ? userItemFollowings2.cc : string10;
        int n25 = n12 & 0x1000;
        String string23 = n25 != 0 ? userItemFollowings2.phone : string11;
        int n26 = n12 & 0x2000;
        String string24 = n26 != 0 ? userItemFollowings2.mail : string12;
        String string25 = (n12 &= 0x4000) != 0 ? userItemFollowings2.profile : string13;
        string2 = string14;
        n8 = n14;
        string3 = string15;
        string4 = string16;
        string5 = string17;
        n9 = n18;
        string6 = string18;
        n10 = n20;
        string7 = string19;
        string8 = string20;
        string9 = string21;
        string10 = string22;
        string11 = string23;
        string12 = string24;
        string13 = string25;
        return userItemFollowings.copy(string14, n14, string15, string16, string17, n18, string18, n20, string19, string20, string21, string22, string23, string24, string25);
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

    public final UserItemFollowings copy(String string2, int n8, String string3, String string4, String string5, int n9, String string6, int n10, String string7, String string8, String string9, String string10, String string11, String string12, String string13) {
        UserItemFollowings userItemFollowings = new UserItemFollowings(string2, n8, string3, string4, string5, n9, string6, n10, string7, string8, string9, string10, string11, string12, string13);
        return userItemFollowings;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof UserItemFollowings;
        if (n8 == 0) {
            return false;
        }
        object = (UserItemFollowings)object;
        String string2 = this.userId;
        String string3 = ((UserItemFollowings)object).userId;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.userType;
        int n9 = ((UserItemFollowings)object).userType;
        if (n8 != n9) {
            return false;
        }
        string2 = this.username;
        string3 = ((UserItemFollowings)object).username;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.nickname;
        string3 = ((UserItemFollowings)object).nickname;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.avatar;
        string3 = ((UserItemFollowings)object).avatar;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.gender;
        n9 = ((UserItemFollowings)object).gender;
        if (n8 != n9) {
            return false;
        }
        string2 = this.birthday;
        string3 = ((UserItemFollowings)object).birthday;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.age;
        n9 = ((UserItemFollowings)object).age;
        if (n8 != n9) {
            return false;
        }
        string2 = this.country;
        string3 = ((UserItemFollowings)object).country;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.province;
        string3 = ((UserItemFollowings)object).province;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.city;
        string3 = ((UserItemFollowings)object).city;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.cc;
        string3 = ((UserItemFollowings)object).cc;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.phone;
        string3 = ((UserItemFollowings)object).phone;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.mail;
        string3 = ((UserItemFollowings)object).mail;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.profile;
        object = ((UserItemFollowings)object).profile;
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
        int n8;
        String string2 = this.userId;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        int n10 = this.userType;
        n8 = (n8 + n10) * 31;
        String string3 = this.username;
        if (string3 == null) {
            n10 = 0;
            string3 = null;
        } else {
            n10 = string3.hashCode();
        }
        n8 = (n8 + n10) * 31;
        string3 = this.nickname;
        if (string3 == null) {
            n10 = 0;
            string3 = null;
        } else {
            n10 = string3.hashCode();
        }
        n8 = (n8 + n10) * 31;
        string3 = this.avatar;
        if (string3 == null) {
            n10 = 0;
            string3 = null;
        } else {
            n10 = string3.hashCode();
        }
        n8 = (n8 + n10) * 31;
        n10 = this.gender;
        n8 = (n8 + n10) * 31;
        string3 = this.birthday;
        if (string3 == null) {
            n10 = 0;
            string3 = null;
        } else {
            n10 = string3.hashCode();
        }
        n8 = (n8 + n10) * 31;
        n10 = this.age;
        n8 = (n8 + n10) * 31;
        string3 = this.country;
        if (string3 == null) {
            n10 = 0;
            string3 = null;
        } else {
            n10 = string3.hashCode();
        }
        n8 = (n8 + n10) * 31;
        string3 = this.province;
        if (string3 == null) {
            n10 = 0;
            string3 = null;
        } else {
            n10 = string3.hashCode();
        }
        n8 = (n8 + n10) * 31;
        string3 = this.city;
        if (string3 == null) {
            n10 = 0;
            string3 = null;
        } else {
            n10 = string3.hashCode();
        }
        n8 = (n8 + n10) * 31;
        string3 = this.cc;
        if (string3 == null) {
            n10 = 0;
            string3 = null;
        } else {
            n10 = string3.hashCode();
        }
        n8 = (n8 + n10) * 31;
        string3 = this.phone;
        if (string3 == null) {
            n10 = 0;
            string3 = null;
        } else {
            n10 = string3.hashCode();
        }
        n8 = (n8 + n10) * 31;
        string3 = this.mail;
        if (string3 == null) {
            n10 = 0;
            string3 = null;
        } else {
            n10 = string3.hashCode();
        }
        n8 = (n8 + n10) * 31;
        string3 = this.profile;
        if (string3 != null) {
            n9 = string3.hashCode();
        }
        return n8 + n9;
    }

    public final void setAge(int n8) {
        this.age = n8;
    }

    public final void setAvatar(String string2) {
        this.avatar = string2;
    }

    public final void setBirthday(String string2) {
        this.birthday = string2;
    }

    public final void setCc(String string2) {
        this.cc = string2;
    }

    public final void setCity(String string2) {
        this.city = string2;
    }

    public final void setCountry(String string2) {
        this.country = string2;
    }

    public final void setGender(int n8) {
        this.gender = n8;
    }

    public final void setMail(String string2) {
        this.mail = string2;
    }

    public final void setNickname(String string2) {
        this.nickname = string2;
    }

    public final void setPhone(String string2) {
        this.phone = string2;
    }

    public final void setProfile(String string2) {
        this.profile = string2;
    }

    public final void setProvince(String string2) {
        this.province = string2;
    }

    public final void setUserId(String string2) {
        this.userId = string2;
    }

    public final void setUserType(int n8) {
        this.userType = n8;
    }

    public final void setUsername(String string2) {
        this.username = string2;
    }

    public String toString() {
        Object object = this;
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
        String string13 = this.profile;
        object = new StringBuilder();
        ((StringBuilder)object).append("UserItemFollowings(userId=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(", userType=");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", username=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(", nickname=");
        ((StringBuilder)object).append(string4);
        ((StringBuilder)object).append(", avatar=");
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(", gender=");
        ((StringBuilder)object).append(n9);
        ((StringBuilder)object).append(", birthday=");
        ((StringBuilder)object).append(string6);
        ((StringBuilder)object).append(", age=");
        ((StringBuilder)object).append(n10);
        ((StringBuilder)object).append(", country=");
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append(", province=");
        ((StringBuilder)object).append(string8);
        ((StringBuilder)object).append(", city=");
        ((StringBuilder)object).append(string9);
        ((StringBuilder)object).append(", cc=");
        ((StringBuilder)object).append(string10);
        ((StringBuilder)object).append(", phone=");
        ((StringBuilder)object).append(string11);
        ((StringBuilder)object).append(", mail=");
        ((StringBuilder)object).append(string12);
        ((StringBuilder)object).append(", profile=");
        string2 = string13;
        ((StringBuilder)object).append(string13);
        ((StringBuilder)object).append(")");
        return ((StringBuilder)object).toString();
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
        string2 = this.profile;
        parcel.writeString(string2);
    }
}

