/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ClaimReceiverRequest
implements Serializable {
    private final String address;
    private final String drawResultId;
    private final String email;
    private final List phone;
    private final String postCode;
    private final String receiverName;

    public ClaimReceiverRequest() {
        this(null, null, null, null, null, null, 63, null);
    }

    public ClaimReceiverRequest(String string2, String string3, List list2, String string4, String string5, String string6) {
        this.drawResultId = string2;
        this.receiverName = string3;
        this.phone = list2;
        this.email = string4;
        this.address = string5;
        this.postCode = string6;
    }

    public /* synthetic */ ClaimReceiverRequest(String object, String object2, List object3, String object4, String string2, String string3, int n8, DefaultConstructorMarker object5) {
        String string4;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object5 = null;
        } else {
            object5 = object;
        }
        int n10 = n8 & 2;
        Object object6 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        Object object7 = n10 != 0 ? null : object3;
        n10 = n8 & 8;
        Object object8 = n10 != 0 ? null : object4;
        n10 = n8 & 0x10;
        String string5 = n10 != 0 ? null : string2;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            n8 = 0;
            string4 = null;
        } else {
            string4 = string3;
        }
        object = this;
        object2 = object5;
        object3 = object6;
        object4 = object7;
        string2 = object8;
        string3 = string5;
        this((String)object5, (String)object6, (List)object7, (String)object8, string5, string4);
    }

    public static /* synthetic */ ClaimReceiverRequest copy$default(ClaimReceiverRequest claimReceiverRequest, String string2, String object, List object2, String object3, String object4, String string3, int n8, Object object5) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = claimReceiverRequest.drawResultId;
        }
        if ((n9 = n8 & 2) != 0) {
            object = claimReceiverRequest.receiverName;
        }
        object5 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = claimReceiverRequest.phone;
        }
        List list2 = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object3 = claimReceiverRequest.email;
        }
        String string4 = object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object4 = claimReceiverRequest.address;
        }
        String string5 = object4;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            string3 = claimReceiverRequest.postCode;
        }
        String string6 = string3;
        object = claimReceiverRequest;
        object2 = string2;
        object3 = object5;
        object4 = list2;
        string3 = string4;
        object5 = string6;
        return claimReceiverRequest.copy(string2, (String)object3, list2, string4, string5, string6);
    }

    public final String component1() {
        return this.drawResultId;
    }

    public final String component2() {
        return this.receiverName;
    }

    public final List component3() {
        return this.phone;
    }

    public final String component4() {
        return this.email;
    }

    public final String component5() {
        return this.address;
    }

    public final String component6() {
        return this.postCode;
    }

    public final ClaimReceiverRequest copy(String string2, String string3, List list2, String string4, String string5, String string6) {
        ClaimReceiverRequest claimReceiverRequest = new ClaimReceiverRequest(string2, string3, list2, string4, string5, string6);
        return claimReceiverRequest;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ClaimReceiverRequest;
        if (!bl2) {
            return false;
        }
        object = (ClaimReceiverRequest)object;
        Object object2 = this.drawResultId;
        Object object3 = ((ClaimReceiverRequest)object).drawResultId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.receiverName;
        object3 = ((ClaimReceiverRequest)object).receiverName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.phone;
        object3 = ((ClaimReceiverRequest)object).phone;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.email;
        object3 = ((ClaimReceiverRequest)object).email;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.address;
        object3 = ((ClaimReceiverRequest)object).address;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.postCode;
        object = ((ClaimReceiverRequest)object).postCode;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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
        String string2 = this.drawResultId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.receiverName;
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
        String string2 = this.drawResultId;
        String string3 = this.receiverName;
        List list2 = this.phone;
        String string4 = this.email;
        String string5 = this.address;
        String string6 = this.postCode;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ClaimReceiverRequest(drawResultId=");
        stringBuilder.append(string2);
        stringBuilder.append(", receiverName=");
        stringBuilder.append(string3);
        stringBuilder.append(", phone=");
        stringBuilder.append(list2);
        stringBuilder.append(", email=");
        stringBuilder.append(string4);
        stringBuilder.append(", address=");
        stringBuilder.append(string5);
        stringBuilder.append(", postCode=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

