package com.transsion.shorttv.order.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J(\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\u0011¨\u0006!"}, d2 = {"Lcom/transsion/shorttv/order/bean/GetPaynicornOrderStatusRespEntity;", "Landroid/os/Parcelable;", "", "orderStatus", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/shorttv/order/bean/GetPaynicornOrderStatusRespEntity;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOrderStatus", "getDescription", "Companion", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class GetPaynicornOrderStatusRespEntity implements Parcelable {
    public static final Parcelable.Creator<GetPaynicornOrderStatusRespEntity> CREATOR = new b();
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final int ORDER_STATUS_0_PENDING_PAYMENT = 0;
    public static final int ORDER_STATUS_1_TO_BE_SHIPPED = 1;
    public static final int ORDER_STATUS_2_DONE = 2;
    public static final int ORDER_STATUS_3_CANCELLED = 3;
    public static final int ORDER_STATUS_4_PAYMENT = 4;
    public static final int ORDER_STATUS_5_SHIPMENT_FAILED = 5;
    private final String description;
    private final String orderStatus;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements Parcelable.Creator {
        /* renamed from: a */
        public final GetPaynicornOrderStatusRespEntity createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new GetPaynicornOrderStatusRespEntity(parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final GetPaynicornOrderStatusRespEntity[] newArray(int i11) {
            return new GetPaynicornOrderStatusRespEntity[i11];
        }
    }

    public GetPaynicornOrderStatusRespEntity() {
        this((String) null, (String) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ GetPaynicornOrderStatusRespEntity copy$default(GetPaynicornOrderStatusRespEntity getPaynicornOrderStatusRespEntity, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = getPaynicornOrderStatusRespEntity.orderStatus;
        }
        if ((i11 & 2) != 0) {
            str2 = getPaynicornOrderStatusRespEntity.description;
        }
        return getPaynicornOrderStatusRespEntity.copy(str, str2);
    }

    public final String component1() {
        return this.orderStatus;
    }

    public final String component2() {
        return this.description;
    }

    public final GetPaynicornOrderStatusRespEntity copy(String str, String str2) {
        return new GetPaynicornOrderStatusRespEntity(str, str2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetPaynicornOrderStatusRespEntity)) {
            return false;
        }
        GetPaynicornOrderStatusRespEntity getPaynicornOrderStatusRespEntity = (GetPaynicornOrderStatusRespEntity) obj;
        if (Intrinsics.c(this.orderStatus, getPaynicornOrderStatusRespEntity.orderStatus) && Intrinsics.c(this.description, getPaynicornOrderStatusRespEntity.description)) {
            return true;
        }
        return false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getOrderStatus() {
        return this.orderStatus;
    }

    public int hashCode() {
        int i11;
        String str = this.orderStatus;
        int i12 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i13 = i11 * 31;
        String str2 = this.description;
        if (str2 != null) {
            i12 = str2.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        String str = this.orderStatus;
        String str2 = this.description;
        return "GetPaynicornOrderStatusRespEntity(orderStatus=" + str + ", description=" + str2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.orderStatus);
        parcel.writeString(this.description);
    }

    public GetPaynicornOrderStatusRespEntity(String str, String str2) {
        this.orderStatus = str;
        this.description = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GetPaynicornOrderStatusRespEntity(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2);
    }
}
