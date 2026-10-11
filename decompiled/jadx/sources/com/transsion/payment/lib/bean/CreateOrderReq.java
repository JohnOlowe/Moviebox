package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\u0017\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001cJR\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010&J\u0006\u0010'\u001a\u00020(J\u0013\u0010)\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020(HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020(R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u00063"}, d2 = {"Lcom/transsion/payment/lib/bean/CreateOrderReq;", "Landroid/os/Parcelable;", "productId", "", "cpFrontPage", "subscriptOrder", "", "extStrJson", "", "payAmount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;Ljava/lang/Double;)V", "getProductId", "()Ljava/lang/String;", "setProductId", "(Ljava/lang/String;)V", "getCpFrontPage", "setCpFrontPage", "getSubscriptOrder", "()Z", "setSubscriptOrder", "(Z)V", "getExtStrJson", "()Ljava/util/Map;", "setExtStrJson", "(Ljava/util/Map;)V", "getPayAmount", "()Ljava/lang/Double;", "setPayAmount", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;Ljava/lang/Double;)Lcom/transsion/payment/lib/bean/CreateOrderReq;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "LibPayment_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class CreateOrderReq implements Parcelable {
    public static final Parcelable.Creator<CreateOrderReq> CREATOR = new a();
    private String cpFrontPage;
    private Map<String, String> extStrJson;
    private Double payAmount;
    private String productId;
    private boolean subscriptOrder;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final CreateOrderReq createFromParcel(Parcel parcel) {
            boolean z10;
            LinkedHashMap linkedHashMap;
            Double d11;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int readInt = parcel.readInt();
                linkedHashMap = new LinkedHashMap(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
            }
            if (parcel.readInt() == 0) {
                d11 = null;
            } else {
                d11 = Double.valueOf(parcel.readDouble());
            }
            return new CreateOrderReq(readString, readString2, z10, linkedHashMap, d11);
        }

        /* renamed from: b */
        public final CreateOrderReq[] newArray(int i11) {
            return new CreateOrderReq[i11];
        }
    }

    public CreateOrderReq(String str, String str2, boolean z10, Map<String, String> map, Double d11) {
        Intrinsics.h(str, "productId");
        this.productId = str;
        this.cpFrontPage = str2;
        this.subscriptOrder = z10;
        this.extStrJson = map;
        this.payAmount = d11;
    }

    public static /* synthetic */ CreateOrderReq copy$default(CreateOrderReq createOrderReq, String str, String str2, boolean z10, Map<String, String> map, Double d11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = createOrderReq.productId;
        }
        if ((i11 & 2) != 0) {
            str2 = createOrderReq.cpFrontPage;
        }
        String str3 = str2;
        if ((i11 & 4) != 0) {
            z10 = createOrderReq.subscriptOrder;
        }
        boolean z11 = z10;
        if ((i11 & 8) != 0) {
            map = createOrderReq.extStrJson;
        }
        Map<String, String> map2 = map;
        if ((i11 & 16) != 0) {
            d11 = createOrderReq.payAmount;
        }
        return createOrderReq.copy(str, str3, z11, map2, d11);
    }

    public final String component1() {
        return this.productId;
    }

    public final String component2() {
        return this.cpFrontPage;
    }

    public final boolean component3() {
        return this.subscriptOrder;
    }

    public final Map<String, String> component4() {
        return this.extStrJson;
    }

    public final Double component5() {
        return this.payAmount;
    }

    public final CreateOrderReq copy(String str, String str2, boolean z10, Map<String, String> map, Double d11) {
        Intrinsics.h(str, "productId");
        return new CreateOrderReq(str, str2, z10, map, d11);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateOrderReq)) {
            return false;
        }
        CreateOrderReq createOrderReq = (CreateOrderReq) obj;
        if (Intrinsics.c(this.productId, createOrderReq.productId) && Intrinsics.c(this.cpFrontPage, createOrderReq.cpFrontPage) && this.subscriptOrder == createOrderReq.subscriptOrder && Intrinsics.c(this.extStrJson, createOrderReq.extStrJson) && Intrinsics.c(this.payAmount, createOrderReq.payAmount)) {
            return true;
        }
        return false;
    }

    public final String getCpFrontPage() {
        return this.cpFrontPage;
    }

    public final Map<String, String> getExtStrJson() {
        return this.extStrJson;
    }

    public final Double getPayAmount() {
        return this.payAmount;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final boolean getSubscriptOrder() {
        return this.subscriptOrder;
    }

    public int hashCode() {
        int i11;
        int i12;
        int hashCode = this.productId.hashCode() * 31;
        String str = this.cpFrontPage;
        int i13 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int a11 = (((hashCode + i11) * 31) + e.a(this.subscriptOrder)) * 31;
        Map<String, String> map = this.extStrJson;
        if (map == null) {
            i12 = 0;
        } else {
            i12 = map.hashCode();
        }
        int i14 = (a11 + i12) * 31;
        Double d11 = this.payAmount;
        if (d11 != null) {
            i13 = d11.hashCode();
        }
        return i14 + i13;
    }

    public final void setCpFrontPage(String str) {
        this.cpFrontPage = str;
    }

    public final void setExtStrJson(Map<String, String> map) {
        this.extStrJson = map;
    }

    public final void setPayAmount(Double d11) {
        this.payAmount = d11;
    }

    public final void setProductId(String str) {
        Intrinsics.h(str, "<set-?>");
        this.productId = str;
    }

    public final void setSubscriptOrder(boolean z10) {
        this.subscriptOrder = z10;
    }

    public String toString() {
        String str = this.productId;
        String str2 = this.cpFrontPage;
        boolean z10 = this.subscriptOrder;
        Map<String, String> map = this.extStrJson;
        Double d11 = this.payAmount;
        return "CreateOrderReq(productId=" + str + ", cpFrontPage=" + str2 + ", subscriptOrder=" + z10 + ", extStrJson=" + map + ", payAmount=" + d11 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.productId);
        parcel.writeString(this.cpFrontPage);
        parcel.writeInt(this.subscriptOrder ? 1 : 0);
        Map<String, String> map = this.extStrJson;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            for (Map.Entry next : map.entrySet()) {
                parcel.writeString((String) next.getKey());
                parcel.writeString((String) next.getValue());
            }
        }
        Double d11 = this.payAmount;
        if (d11 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeDouble(d11.doubleValue());
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CreateOrderReq(String str, String str2, boolean z10, Map map, Double d11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? false : z10, (i11 & 8) != 0 ? null : map, (i11 & 16) != 0 ? null : d11);
    }
}
