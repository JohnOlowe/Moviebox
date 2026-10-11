/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.kids;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.kids.KidsProfile$a;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class KidsProfile
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final Integer age;
    private final String avatarLocalPath;
    private final int avatarResId;
    private final String birthday;
    private final List favorites;
    private final Integer gender;
    private final String kidsId;
    private final String name;
    private final String pinHash;

    static {
        KidsProfile$a kidsProfile$a = new KidsProfile$a();
        CREATOR = kidsProfile$a;
    }

    public KidsProfile(String string2, String string3, int n8, Integer n9, String string4, String string5, String string6, List list2, Integer n10) {
        Intrinsics.h(string2, "kidsId");
        Intrinsics.h(string3, "name");
        Intrinsics.h(list2, "favorites");
        this.kidsId = string2;
        this.name = string3;
        this.avatarResId = n8;
        this.gender = n9;
        this.birthday = string4;
        this.pinHash = string5;
        this.avatarLocalPath = string6;
        this.favorites = list2;
        this.age = n10;
    }

    public /* synthetic */ KidsProfile(String string2, String string3, int n8, Integer n9, String string4, String string5, String string6, List list2, Integer n10, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        List list3;
        int n12 = n11;
        int n13 = n11 & 8;
        Integer n14 = n13 != 0 ? null : n9;
        n13 = n12 & 0x10;
        String string7 = n13 != 0 ? null : string4;
        n13 = n12 & 0x20;
        String string8 = n13 != 0 ? null : string5;
        n13 = n12 & 0x40;
        String string9 = n13 != 0 ? null : string6;
        n13 = n12 & 0x80;
        List list4 = n13 != 0 ? (list3 = CollectionsKt.l()) : list2;
        Integer n15 = (n12 &= 0x100) != 0 ? null : n10;
        this(string2, string3, n8, n14, string7, string8, string9, list4, n15);
    }

    public static /* synthetic */ KidsProfile copy$default(KidsProfile kidsProfile, String string2, String string3, int n8, Integer n9, String string4, String string5, String string6, List list2, Integer n10, int n11, Object object) {
        KidsProfile kidsProfile2 = kidsProfile;
        int n12 = n11;
        int n13 = n11 & 1;
        String string7 = n13 != 0 ? kidsProfile.kidsId : string2;
        int n14 = n12 & 2;
        String string8 = n14 != 0 ? kidsProfile2.name : string3;
        int n15 = n12 & 4;
        n15 = n15 != 0 ? kidsProfile2.avatarResId : n8;
        int n16 = n12 & 8;
        Integer n17 = n16 != 0 ? kidsProfile2.gender : n9;
        int n18 = n12 & 0x10;
        String string9 = n18 != 0 ? kidsProfile2.birthday : string4;
        int n19 = n12 & 0x20;
        String string10 = n19 != 0 ? kidsProfile2.pinHash : string5;
        int n20 = n12 & 0x40;
        String string11 = n20 != 0 ? kidsProfile2.avatarLocalPath : string6;
        int n21 = n12 & 0x80;
        List list3 = n21 != 0 ? kidsProfile2.favorites : list2;
        Integer n22 = (n12 &= 0x100) != 0 ? kidsProfile2.age : n10;
        string2 = string7;
        string3 = string8;
        n8 = n15;
        n9 = n17;
        string4 = string9;
        string5 = string10;
        string6 = string11;
        list2 = list3;
        n10 = n22;
        return kidsProfile.copy(string7, string8, n15, n17, string9, string10, string11, list3, n22);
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

    public final List component8() {
        return this.favorites;
    }

    public final Integer component9() {
        return this.age;
    }

    public final KidsProfile copy(String string2, String string3, int n8, Integer n9, String string4, String string5, String string6, List list2, Integer n10) {
        Intrinsics.h(string2, "kidsId");
        Intrinsics.h(string3, "name");
        Intrinsics.h(list2, "favorites");
        KidsProfile kidsProfile = new KidsProfile(string2, string3, n8, n9, string4, string5, string6, list2, n10);
        return kidsProfile;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof KidsProfile;
        if (n8 == 0) {
            return false;
        }
        object = (KidsProfile)object;
        Object object2 = this.kidsId;
        Object object3 = ((KidsProfile)object).kidsId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.name;
        object3 = ((KidsProfile)object).name;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.avatarResId;
        int n9 = ((KidsProfile)object).avatarResId;
        if (n8 != n9) {
            return false;
        }
        object2 = this.gender;
        object3 = ((KidsProfile)object).gender;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.birthday;
        object3 = ((KidsProfile)object).birthday;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.pinHash;
        object3 = ((KidsProfile)object).pinHash;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.avatarLocalPath;
        object3 = ((KidsProfile)object).avatarLocalPath;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.favorites;
        object3 = ((KidsProfile)object).favorites;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.age;
        object = ((KidsProfile)object).age;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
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

    public final List getFavorites() {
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
        String string2 = this.kidsId;
        int n8 = string2.hashCode() * 31;
        int n9 = this.name.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.avatarResId;
        n8 = (n8 + n9) * 31;
        Object object = this.gender;
        int n10 = 0;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.birthday;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.pinHash;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.avatarLocalPath;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = ((Object)this.favorites).hashCode();
        n8 = (n8 + n9) * 31;
        object = this.age;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n8 + n10;
    }

    public String toString() {
        String string2 = this.kidsId;
        String string3 = this.name;
        int n8 = this.avatarResId;
        Integer n9 = this.gender;
        String string4 = this.birthday;
        String string5 = this.pinHash;
        String string6 = this.avatarLocalPath;
        List list2 = this.favorites;
        Integer n10 = this.age;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("KidsProfile(kidsId=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", avatarResId=");
        stringBuilder.append(n8);
        stringBuilder.append(", gender=");
        stringBuilder.append(n9);
        stringBuilder.append(", birthday=");
        stringBuilder.append(string4);
        stringBuilder.append(", pinHash=");
        stringBuilder.append(string5);
        stringBuilder.append(", avatarLocalPath=");
        stringBuilder.append(string6);
        stringBuilder.append(", favorites=");
        stringBuilder.append(list2);
        stringBuilder.append(", age=");
        stringBuilder.append(n10);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.kidsId;
        parcel.writeString((String)object);
        object = this.name;
        parcel.writeString((String)object);
        n8 = this.avatarResId;
        parcel.writeInt(n8);
        object = this.gender;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.birthday;
        parcel.writeString((String)object);
        object = this.pinHash;
        parcel.writeString((String)object);
        object = this.avatarLocalPath;
        parcel.writeString((String)object);
        object = this.favorites;
        parcel.writeStringList((List<String>)object);
        object = this.age;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
    }
}

