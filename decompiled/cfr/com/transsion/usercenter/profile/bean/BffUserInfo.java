/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import com.transsion.usercenter.profile.bean.BffUserInfo$a;
import kotlin.jvm.internal.Intrinsics;

public final class BffUserInfo {
    public static final BffUserInfo$a Companion;
    public static final int USER_TYPE_FORMAL = 1;
    public static final int USER_TYPE_GUEST = 0;
    public static final int USER_TYPE_MOCK = 2;
    private final Integer age;
    private final String avatar;
    private final String birthday;
    private final String cc;
    private final String city;
    private final String country;
    private final String email;
    private final Integer gender;
    private final String nickname;
    private final String phone;
    private final String profile;
    private final String province;
    private final String userId;
    private final Integer userType;
    private final String username;

    static {
        BffUserInfo$a bffUserInfo$a;
        Companion = bffUserInfo$a = new BffUserInfo$a(null);
    }

    public BffUserInfo(String string2, Integer n8, String string3, String string4, String string5, Integer n9, String string6, Integer n10, String string7, String string8, String string9, String string10, String string11, String string12, String string13) {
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
        this.email = string12;
        this.profile = string13;
    }

    public static /* synthetic */ BffUserInfo copy$default(BffUserInfo bffUserInfo, String string2, Integer n8, String string3, String string4, String string5, Integer n9, String string6, Integer n10, String string7, String string8, String string9, String string10, String string11, String string12, String string13, int n11, Object object) {
        BffUserInfo bffUserInfo2 = bffUserInfo;
        int n12 = n11;
        int n13 = n11 & 1;
        String string14 = n13 != 0 ? bffUserInfo.userId : string2;
        int n14 = n12 & 2;
        Integer n15 = n14 != 0 ? bffUserInfo2.userType : n8;
        int n16 = n12 & 4;
        String string15 = n16 != 0 ? bffUserInfo2.username : string3;
        int n17 = n12 & 8;
        String string16 = n17 != 0 ? bffUserInfo2.nickname : string4;
        int n18 = n12 & 0x10;
        String string17 = n18 != 0 ? bffUserInfo2.avatar : string5;
        int n19 = n12 & 0x20;
        Integer n20 = n19 != 0 ? bffUserInfo2.gender : n9;
        int n21 = n12 & 0x40;
        String string18 = n21 != 0 ? bffUserInfo2.birthday : string6;
        int n22 = n12 & 0x80;
        Integer n23 = n22 != 0 ? bffUserInfo2.age : n10;
        int n24 = n12 & 0x100;
        String string19 = n24 != 0 ? bffUserInfo2.country : string7;
        int n25 = n12 & 0x200;
        String string20 = n25 != 0 ? bffUserInfo2.province : string8;
        int n26 = n12 & 0x400;
        String string21 = n26 != 0 ? bffUserInfo2.city : string9;
        int n27 = n12 & 0x800;
        String string22 = n27 != 0 ? bffUserInfo2.cc : string10;
        int n28 = n12 & 0x1000;
        String string23 = n28 != 0 ? bffUserInfo2.phone : string11;
        int n29 = n12 & 0x2000;
        String string24 = n29 != 0 ? bffUserInfo2.email : string12;
        String string25 = (n12 &= 0x4000) != 0 ? bffUserInfo2.profile : string13;
        string2 = string14;
        n8 = n15;
        string3 = string15;
        string4 = string16;
        string5 = string17;
        n9 = n20;
        string6 = string18;
        n10 = n23;
        string7 = string19;
        string8 = string20;
        string9 = string21;
        string10 = string22;
        string11 = string23;
        string12 = string24;
        string13 = string25;
        return bffUserInfo.copy(string14, n15, string15, string16, string17, n20, string18, n23, string19, string20, string21, string22, string23, string24, string25);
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

    public final BffUserInfo copy(String string2, Integer n8, String string3, String string4, String string5, Integer n9, String string6, Integer n10, String string7, String string8, String string9, String string10, String string11, String string12, String string13) {
        BffUserInfo bffUserInfo = new BffUserInfo(string2, n8, string3, string4, string5, n9, string6, n10, string7, string8, string9, string10, string11, string12, string13);
        return bffUserInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof BffUserInfo;
        if (!bl2) {
            return false;
        }
        object = (BffUserInfo)object;
        Object object2 = this.userId;
        Object object3 = ((BffUserInfo)object).userId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.userType;
        object3 = ((BffUserInfo)object).userType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.username;
        object3 = ((BffUserInfo)object).username;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.nickname;
        object3 = ((BffUserInfo)object).nickname;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.avatar;
        object3 = ((BffUserInfo)object).avatar;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.gender;
        object3 = ((BffUserInfo)object).gender;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.birthday;
        object3 = ((BffUserInfo)object).birthday;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.age;
        object3 = ((BffUserInfo)object).age;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.country;
        object3 = ((BffUserInfo)object).country;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.province;
        object3 = ((BffUserInfo)object).province;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.city;
        object3 = ((BffUserInfo)object).city;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.cc;
        object3 = ((BffUserInfo)object).cc;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.phone;
        object3 = ((BffUserInfo)object).phone;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.email;
        object3 = ((BffUserInfo)object).email;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.profile;
        object = ((BffUserInfo)object).profile;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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
        return this.cc;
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
        int n8;
        int n9;
        String string2 = this.userId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.userType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.username;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.nickname;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.avatar;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.gender;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.birthday;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.age;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.country;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.province;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.city;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.cc;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.phone;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.email;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.profile;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        Object object = this;
        String string2 = this.userId;
        Integer n8 = this.userType;
        String string3 = this.username;
        String string4 = this.nickname;
        String string5 = this.avatar;
        Integer n9 = this.gender;
        String string6 = this.birthday;
        Integer n10 = this.age;
        String string7 = this.country;
        String string8 = this.province;
        String string9 = this.city;
        String string10 = this.cc;
        String string11 = this.phone;
        String string12 = this.email;
        String string13 = this.profile;
        object = new StringBuilder();
        ((StringBuilder)object).append("BffUserInfo(userId=");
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
        ((StringBuilder)object).append(", email=");
        ((StringBuilder)object).append(string12);
        ((StringBuilder)object).append(", profile=");
        string2 = string13;
        ((StringBuilder)object).append(string13);
        ((StringBuilder)object).append(")");
        return ((StringBuilder)object).toString();
    }
}

