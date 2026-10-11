/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ClaimRedeemInfo
implements Serializable {
    private final String activityId;
    private final String address;
    private final String drawResultId;
    private final String email;
    private final String id;
    private final List phone;
    private final String postCode;
    private final String receiverName;

    public ClaimRedeemInfo() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public ClaimRedeemInfo(String string2, String string3, String string4, String string5, List list2, String string6, String string7, String string8) {
        this.id = string2;
        this.activityId = string3;
        this.drawResultId = string4;
        this.receiverName = string5;
        this.phone = list2;
        this.email = string6;
        this.address = string7;
        this.postCode = string8;
    }

    public /* synthetic */ ClaimRedeemInfo(String object, String string2, String string3, String string4, List object2, String object3, String string5, String string6, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        String string7;
        String string8;
        List list2;
        String string9;
        String string10;
        String string11;
        String string12;
        int n9 = n8;
        int n10 = n8 & 1;
        String string13 = null;
        if (n10 != 0) {
            n10 = 0;
            string12 = null;
        } else {
            string12 = object;
        }
        int n11 = n9 & 2;
        if (n11 != 0) {
            n11 = 0;
            string11 = null;
        } else {
            string11 = string2;
        }
        int n12 = n9 & 4;
        if (n12 != 0) {
            n12 = 0;
            string10 = null;
        } else {
            string10 = string3;
        }
        int n13 = n9 & 8;
        if (n13 != 0) {
            n13 = 0;
            string9 = null;
        } else {
            string9 = string4;
        }
        int n14 = n9 & 0x10;
        if (n14 != 0) {
            n14 = 0;
            list2 = null;
        } else {
            list2 = object2;
        }
        int n15 = n9 & 0x20;
        if (n15 != 0) {
            n15 = 0;
            string8 = null;
        } else {
            string8 = object3;
        }
        int n16 = n9 & 0x40;
        if (n16 != 0) {
            n16 = 0;
            string7 = null;
        } else {
            string7 = string5;
        }
        if ((n9 &= 0x80) == 0) {
            string13 = string6;
        }
        object = this;
        string2 = string12;
        string3 = string11;
        string4 = string10;
        object2 = string9;
        object3 = list2;
        string5 = string8;
        string6 = string7;
        this(string12, string11, string10, string9, list2, string8, string7, string13);
    }

    public static /* synthetic */ ClaimRedeemInfo copy$default(ClaimRedeemInfo claimRedeemInfo, String string2, String string3, String string4, String string5, List list2, String string6, String string7, String string8, int n8, Object object) {
        ClaimRedeemInfo claimRedeemInfo2 = claimRedeemInfo;
        int n9 = n8;
        int n10 = n8 & 1;
        String string9 = n10 != 0 ? claimRedeemInfo.id : string2;
        int n11 = n9 & 2;
        String string10 = n11 != 0 ? claimRedeemInfo2.activityId : string3;
        int n12 = n9 & 4;
        String string11 = n12 != 0 ? claimRedeemInfo2.drawResultId : string4;
        int n13 = n9 & 8;
        String string12 = n13 != 0 ? claimRedeemInfo2.receiverName : string5;
        int n14 = n9 & 0x10;
        List list3 = n14 != 0 ? claimRedeemInfo2.phone : list2;
        int n15 = n9 & 0x20;
        String string13 = n15 != 0 ? claimRedeemInfo2.email : string6;
        int n16 = n9 & 0x40;
        String string14 = n16 != 0 ? claimRedeemInfo2.address : string7;
        String string15 = (n9 &= 0x80) != 0 ? claimRedeemInfo2.postCode : string8;
        string2 = string9;
        string3 = string10;
        string4 = string11;
        string5 = string12;
        list2 = list3;
        string6 = string13;
        string7 = string14;
        string8 = string15;
        return claimRedeemInfo.copy(string9, string10, string11, string12, list3, string13, string14, string15);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.activityId;
    }

    public final String component3() {
        return this.drawResultId;
    }

    public final String component4() {
        return this.receiverName;
    }

    public final List component5() {
        return this.phone;
    }

    public final String component6() {
        return this.email;
    }

    public final String component7() {
        return this.address;
    }

    public final String component8() {
        return this.postCode;
    }

    public final ClaimRedeemInfo copy(String string2, String string3, String string4, String string5, List list2, String string6, String string7, String string8) {
        ClaimRedeemInfo claimRedeemInfo = new ClaimRedeemInfo(string2, string3, string4, string5, list2, string6, string7, string8);
        return claimRedeemInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ClaimRedeemInfo;
        if (!bl2) {
            return false;
        }
        object = (ClaimRedeemInfo)object;
        Object object2 = this.id;
        Object object3 = ((ClaimRedeemInfo)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.activityId;
        object3 = ((ClaimRedeemInfo)object).activityId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.drawResultId;
        object3 = ((ClaimRedeemInfo)object).drawResultId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.receiverName;
        object3 = ((ClaimRedeemInfo)object).receiverName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.phone;
        object3 = ((ClaimRedeemInfo)object).phone;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.email;
        object3 = ((ClaimRedeemInfo)object).email;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.address;
        object3 = ((ClaimRedeemInfo)object).address;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.postCode;
        object = ((ClaimRedeemInfo)object).postCode;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getDrawResultId() {
        return this.drawResultId;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getId() {
        return this.id;
    }

    public final List getPhone() {
        return this.phone;
    }

    public final String getPostCode() {
        return this.postCode;
    }

    public final String getReceiverName() {
        return this.receiverName;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.id;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.activityId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.drawResultId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.receiverName;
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
            n8 = object.hashCode();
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
        object = this.address;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.postCode;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.activityId;
        String string4 = this.drawResultId;
        String string5 = this.receiverName;
        List list2 = this.phone;
        String string6 = this.email;
        String string7 = this.address;
        String string8 = this.postCode;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ClaimRedeemInfo(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", activityId=");
        stringBuilder.append(string3);
        stringBuilder.append(", drawResultId=");
        stringBuilder.append(string4);
        stringBuilder.append(", receiverName=");
        stringBuilder.append(string5);
        stringBuilder.append(", phone=");
        stringBuilder.append(list2);
        stringBuilder.append(", email=");
        stringBuilder.append(string6);
        stringBuilder.append(", address=");
        stringBuilder.append(string7);
        stringBuilder.append(", postCode=");
        stringBuilder.append(string8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

