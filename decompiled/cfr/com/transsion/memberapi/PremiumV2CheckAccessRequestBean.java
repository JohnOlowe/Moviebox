/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.PremiumV2CheckAccessRequestBean$a;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PremiumV2CheckAccessRequestBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String entitlementKey;
    private final String entitlementProperty;
    private final Integer ep;
    private final List eps;
    private final Integer resolution;
    private final Integer se;
    private final String subjectId;
    private final String verifyValue;

    static {
        PremiumV2CheckAccessRequestBean$a premiumV2CheckAccessRequestBean$a = new PremiumV2CheckAccessRequestBean$a();
        CREATOR = premiumV2CheckAccessRequestBean$a;
    }

    public PremiumV2CheckAccessRequestBean(String string2, String string3, String string4, String string5, Integer n8, Integer n9, List list2, Integer n10) {
        this.subjectId = string2;
        this.entitlementKey = string3;
        this.entitlementProperty = string4;
        this.verifyValue = string5;
        this.se = n8;
        this.ep = n9;
        this.eps = list2;
        this.resolution = n10;
    }

    public /* synthetic */ PremiumV2CheckAccessRequestBean(String string2, String object, String string3, String string4, Integer object2, Integer object3, List object4, Integer n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        List list2;
        Integer n10;
        Integer n11;
        String string5;
        String string6;
        String string7;
        int n12 = n9;
        int n13 = n9 & 2;
        Integer n14 = null;
        if (n13 != 0) {
            n13 = 0;
            string7 = null;
        } else {
            string7 = object;
        }
        int n15 = n12 & 4;
        if (n15 != 0) {
            n15 = 0;
            string6 = null;
        } else {
            string6 = string3;
        }
        int n16 = n12 & 8;
        if (n16 != 0) {
            n16 = 0;
            string5 = null;
        } else {
            string5 = string4;
        }
        int n17 = n12 & 0x10;
        if (n17 != 0) {
            n17 = 0;
            n11 = null;
        } else {
            n11 = object2;
        }
        int n18 = n12 & 0x20;
        if (n18 != 0) {
            n18 = 0;
            n10 = null;
        } else {
            n10 = object3;
        }
        int n19 = n12 & 0x40;
        if (n19 != 0) {
            n19 = 0;
            list2 = null;
        } else {
            list2 = object4;
        }
        if ((n12 &= 0x80) == 0) {
            n14 = n8;
        }
        object = this;
        string3 = string2;
        string4 = string7;
        object2 = string6;
        object3 = string5;
        object4 = n11;
        n8 = n10;
        this(string2, string7, string6, string5, n11, n10, list2, n14);
    }

    public static /* synthetic */ PremiumV2CheckAccessRequestBean copy$default(PremiumV2CheckAccessRequestBean premiumV2CheckAccessRequestBean, String string2, String string3, String string4, String string5, Integer n8, Integer n9, List list2, Integer n10, int n11, Object object) {
        PremiumV2CheckAccessRequestBean premiumV2CheckAccessRequestBean2 = premiumV2CheckAccessRequestBean;
        int n12 = n11;
        int n13 = n11 & 1;
        String string6 = n13 != 0 ? premiumV2CheckAccessRequestBean.subjectId : string2;
        int n14 = n12 & 2;
        String string7 = n14 != 0 ? premiumV2CheckAccessRequestBean2.entitlementKey : string3;
        int n15 = n12 & 4;
        String string8 = n15 != 0 ? premiumV2CheckAccessRequestBean2.entitlementProperty : string4;
        int n16 = n12 & 8;
        String string9 = n16 != 0 ? premiumV2CheckAccessRequestBean2.verifyValue : string5;
        int n17 = n12 & 0x10;
        Integer n18 = n17 != 0 ? premiumV2CheckAccessRequestBean2.se : n8;
        int n19 = n12 & 0x20;
        Integer n20 = n19 != 0 ? premiumV2CheckAccessRequestBean2.ep : n9;
        int n21 = n12 & 0x40;
        List list3 = n21 != 0 ? premiumV2CheckAccessRequestBean2.eps : list2;
        Integer n22 = (n12 &= 0x80) != 0 ? premiumV2CheckAccessRequestBean2.resolution : n10;
        string2 = string6;
        string3 = string7;
        string4 = string8;
        string5 = string9;
        n8 = n18;
        n9 = n20;
        list2 = list3;
        n10 = n22;
        return premiumV2CheckAccessRequestBean.copy(string6, string7, string8, string9, n18, n20, list3, n22);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final String component2() {
        return this.entitlementKey;
    }

    public final String component3() {
        return this.entitlementProperty;
    }

    public final String component4() {
        return this.verifyValue;
    }

    public final Integer component5() {
        return this.se;
    }

    public final Integer component6() {
        return this.ep;
    }

    public final List component7() {
        return this.eps;
    }

    public final Integer component8() {
        return this.resolution;
    }

    public final PremiumV2CheckAccessRequestBean copy(String string2, String string3, String string4, String string5, Integer n8, Integer n9, List list2, Integer n10) {
        PremiumV2CheckAccessRequestBean premiumV2CheckAccessRequestBean = new PremiumV2CheckAccessRequestBean(string2, string3, string4, string5, n8, n9, list2, n10);
        return premiumV2CheckAccessRequestBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PremiumV2CheckAccessRequestBean;
        if (!bl2) {
            return false;
        }
        object = (PremiumV2CheckAccessRequestBean)object;
        Object object2 = this.subjectId;
        Object object3 = ((PremiumV2CheckAccessRequestBean)object).subjectId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.entitlementKey;
        object3 = ((PremiumV2CheckAccessRequestBean)object).entitlementKey;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.entitlementProperty;
        object3 = ((PremiumV2CheckAccessRequestBean)object).entitlementProperty;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.verifyValue;
        object3 = ((PremiumV2CheckAccessRequestBean)object).verifyValue;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.se;
        object3 = ((PremiumV2CheckAccessRequestBean)object).se;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ep;
        object3 = ((PremiumV2CheckAccessRequestBean)object).ep;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.eps;
        object3 = ((PremiumV2CheckAccessRequestBean)object).eps;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.resolution;
        object = ((PremiumV2CheckAccessRequestBean)object).resolution;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getEntitlementKey() {
        return this.entitlementKey;
    }

    public final String getEntitlementProperty() {
        return this.entitlementProperty;
    }

    public final Integer getEp() {
        return this.ep;
    }

    public final List getEps() {
        return this.eps;
    }

    public final Integer getResolution() {
        return this.resolution;
    }

    public final Integer getSe() {
        return this.se;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getVerifyValue() {
        return this.verifyValue;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.subjectId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.entitlementKey;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.entitlementProperty;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.verifyValue;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.se;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ep;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.eps;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.resolution;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.subjectId;
        String string3 = this.entitlementKey;
        String string4 = this.entitlementProperty;
        String string5 = this.verifyValue;
        Integer n8 = this.se;
        Integer n9 = this.ep;
        List list2 = this.eps;
        Integer n10 = this.resolution;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PremiumV2CheckAccessRequestBean(subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(", entitlementKey=");
        stringBuilder.append(string3);
        stringBuilder.append(", entitlementProperty=");
        stringBuilder.append(string4);
        stringBuilder.append(", verifyValue=");
        stringBuilder.append(string5);
        stringBuilder.append(", se=");
        stringBuilder.append(n8);
        stringBuilder.append(", ep=");
        stringBuilder.append(n9);
        stringBuilder.append(", eps=");
        stringBuilder.append(list2);
        stringBuilder.append(", resolution=");
        stringBuilder.append(n10);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.subjectId;
        parcel.writeString((String)((Object)iterator));
        iterator = this.entitlementKey;
        parcel.writeString((String)((Object)iterator));
        iterator = this.entitlementProperty;
        parcel.writeString((String)((Object)iterator));
        iterator = this.verifyValue;
        parcel.writeString((String)((Object)iterator));
        iterator = this.se;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)((Object)iterator);
            parcel.writeInt(n8);
        }
        iterator = this.ep;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)((Object)iterator);
            parcel.writeInt(n8);
        }
        iterator = this.eps;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = iterator.size();
            parcel.writeInt(n10);
            iterator = iterator.iterator();
            while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                Number number = (Number)iterator.next();
                n10 = number.intValue();
                parcel.writeInt(n10);
            }
        }
        iterator = this.resolution;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)((Object)iterator);
            parcel.writeInt(n8);
        }
    }
}

