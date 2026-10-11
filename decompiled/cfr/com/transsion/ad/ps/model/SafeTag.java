/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.ps.model.SafeTag$a;
import kotlin.jvm.internal.Intrinsics;

public final class SafeTag
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String icon;
    private Integer id;
    private Integer isDeleted;
    private String name;
    private Integer priority;
    private Integer type;

    static {
        SafeTag$a safeTag$a = new SafeTag$a();
        CREATOR = safeTag$a;
    }

    public SafeTag(String string2, Integer n8, Integer n9, String string3, Integer n10, Integer n11) {
        this.icon = string2;
        this.id = n8;
        this.isDeleted = n9;
        this.name = string3;
        this.priority = n10;
        this.type = n11;
    }

    public static /* synthetic */ SafeTag copy$default(SafeTag safeTag, String string2, Integer object, Integer object2, String object3, Integer n8, Integer object4, int n9, Object object5) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = safeTag.icon;
        }
        if ((n10 = n9 & 2) != 0) {
            object = safeTag.id;
        }
        object5 = object;
        int n11 = n9 & 4;
        if (n11 != 0) {
            object2 = safeTag.isDeleted;
        }
        Integer n12 = object2;
        n11 = n9 & 8;
        if (n11 != 0) {
            object3 = safeTag.name;
        }
        String string3 = object3;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            n8 = safeTag.priority;
        }
        Integer n13 = n8;
        n11 = n9 & 0x20;
        if (n11 != 0) {
            object4 = safeTag.type;
        }
        Integer n14 = object4;
        object = safeTag;
        object2 = string2;
        object3 = object5;
        n8 = n12;
        object4 = string3;
        object5 = n14;
        return safeTag.copy(string2, (Integer)object3, n12, string3, n13, n14);
    }

    public final String component1() {
        return this.icon;
    }

    public final Integer component2() {
        return this.id;
    }

    public final Integer component3() {
        return this.isDeleted;
    }

    public final String component4() {
        return this.name;
    }

    public final Integer component5() {
        return this.priority;
    }

    public final Integer component6() {
        return this.type;
    }

    public final SafeTag copy(String string2, Integer n8, Integer n9, String string3, Integer n10, Integer n11) {
        SafeTag safeTag = new SafeTag(string2, n8, n9, string3, n10, n11);
        return safeTag;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SafeTag;
        if (!bl2) {
            return false;
        }
        object = (SafeTag)object;
        Object object2 = this.icon;
        Object object3 = ((SafeTag)object).icon;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.id;
        object3 = ((SafeTag)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.isDeleted;
        object3 = ((SafeTag)object).isDeleted;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        object3 = ((SafeTag)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.priority;
        object3 = ((SafeTag)object).priority;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.type;
        object = ((SafeTag)object).type;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final Integer getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final Integer getType() {
        return this.type;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.icon;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.id;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.isDeleted;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.name;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.priority;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.type;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final Integer isDeleted() {
        return this.isDeleted;
    }

    public final void setDeleted(Integer n8) {
        this.isDeleted = n8;
    }

    public final void setIcon(String string2) {
        this.icon = string2;
    }

    public final void setId(Integer n8) {
        this.id = n8;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setPriority(Integer n8) {
        this.priority = n8;
    }

    public final void setType(Integer n8) {
        this.type = n8;
    }

    public String toString() {
        String string2 = this.icon;
        Integer n8 = this.id;
        Integer n9 = this.isDeleted;
        String string3 = this.name;
        Integer n10 = this.priority;
        Integer n11 = this.type;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SafeTag(icon=");
        stringBuilder.append(string2);
        stringBuilder.append(", id=");
        stringBuilder.append(n8);
        stringBuilder.append(", isDeleted=");
        stringBuilder.append(n9);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", priority=");
        stringBuilder.append(n10);
        stringBuilder.append(", type=");
        stringBuilder.append(n11);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.icon;
        parcel.writeString((String)object);
        object = this.id;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.isDeleted;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.name;
        parcel.writeString((String)object);
        object = this.priority;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.type;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
    }
}

