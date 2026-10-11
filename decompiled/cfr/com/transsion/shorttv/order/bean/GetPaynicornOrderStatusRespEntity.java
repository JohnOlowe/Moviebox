/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity$a;
import com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity$b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class GetPaynicornOrderStatusRespEntity
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final GetPaynicornOrderStatusRespEntity$a Companion;
    public static final int ORDER_STATUS_0_PENDING_PAYMENT = 0;
    public static final int ORDER_STATUS_1_TO_BE_SHIPPED = 1;
    public static final int ORDER_STATUS_2_DONE = 2;
    public static final int ORDER_STATUS_3_CANCELLED = 3;
    public static final int ORDER_STATUS_4_PAYMENT = 4;
    public static final int ORDER_STATUS_5_SHIPMENT_FAILED = 5;
    private final String description;
    private final String orderStatus;

    static {
        Object object = new GetPaynicornOrderStatusRespEntity$a(null);
        Companion = object;
        CREATOR = object = new GetPaynicornOrderStatusRespEntity$b();
    }

    public GetPaynicornOrderStatusRespEntity() {
        this(null, null, 3, null);
    }

    public GetPaynicornOrderStatusRespEntity(String string2, String string3) {
        this.orderStatus = string2;
        this.description = string3;
    }

    public /* synthetic */ GetPaynicornOrderStatusRespEntity(String string2, String string3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n8 &= 2) != 0) {
            string3 = null;
        }
        this(string2, string3);
    }

    public static /* synthetic */ GetPaynicornOrderStatusRespEntity copy$default(GetPaynicornOrderStatusRespEntity getPaynicornOrderStatusRespEntity, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = getPaynicornOrderStatusRespEntity.orderStatus;
        }
        if ((n8 &= 2) != 0) {
            string3 = getPaynicornOrderStatusRespEntity.description;
        }
        return getPaynicornOrderStatusRespEntity.copy(string2, string3);
    }

    public final String component1() {
        return this.orderStatus;
    }

    public final String component2() {
        return this.description;
    }

    public final GetPaynicornOrderStatusRespEntity copy(String string2, String string3) {
        GetPaynicornOrderStatusRespEntity getPaynicornOrderStatusRespEntity = new GetPaynicornOrderStatusRespEntity(string2, string3);
        return getPaynicornOrderStatusRespEntity;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof GetPaynicornOrderStatusRespEntity;
        if (!bl2) {
            return false;
        }
        object = (GetPaynicornOrderStatusRespEntity)object;
        String string2 = this.orderStatus;
        String string3 = ((GetPaynicornOrderStatusRespEntity)object).orderStatus;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.description;
        object = ((GetPaynicornOrderStatusRespEntity)object).description;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getOrderStatus() {
        return this.orderStatus;
    }

    public int hashCode() {
        int n8;
        String string2 = this.orderStatus;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        String string3 = this.description;
        if (string3 != null) {
            n9 = string3.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.orderStatus;
        String string3 = this.description;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GetPaynicornOrderStatusRespEntity(orderStatus=");
        stringBuilder.append(string2);
        stringBuilder.append(", description=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.orderStatus;
        parcel.writeString(string2);
        string2 = this.description;
        parcel.writeString(string2);
    }
}

