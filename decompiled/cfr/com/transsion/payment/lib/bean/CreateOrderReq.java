/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.payment.lib.bean.CreateOrderReq$a;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CreateOrderReq
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String cpFrontPage;
    private Map extStrJson;
    private Double payAmount;
    private String productId;
    private boolean subscriptOrder;

    static {
        CreateOrderReq$a createOrderReq$a = new CreateOrderReq$a();
        CREATOR = createOrderReq$a;
    }

    public CreateOrderReq(String string2, String string3, boolean bl, Map map2, Double d9) {
        Intrinsics.h(string2, "productId");
        this.productId = string2;
        this.cpFrontPage = string3;
        this.subscriptOrder = bl;
        this.extStrJson = map2;
        this.payAmount = d9;
    }

    public /* synthetic */ CreateOrderReq(String string2, String string3, boolean bl, Map map2, Double d9, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 2;
        String string4 = n9 != 0 ? null : string3;
        int n10 = n8 & 4;
        if (n10 != 0) {
            bl = false;
        }
        boolean bl2 = bl;
        n10 = n8 & 8;
        Map map3 = n10 != 0 ? null : map2;
        n10 = n8 & 0x10;
        Double d10 = n10 != 0 ? null : d9;
        this(string2, string4, bl2, map3, d10);
    }

    public static /* synthetic */ CreateOrderReq copy$default(CreateOrderReq createOrderReq, String string2, String object, boolean bl, Map object2, Double d9, int n8, Object object3) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = createOrderReq.productId;
        }
        if ((n9 = n8 & 2) != 0) {
            object = createOrderReq.cpFrontPage;
        }
        object3 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            bl = createOrderReq.subscriptOrder;
        }
        boolean bl2 = bl;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = createOrderReq.extStrJson;
        }
        Map map2 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            d9 = createOrderReq.payAmount;
        }
        object = createOrderReq;
        object2 = object3;
        object3 = d9;
        return createOrderReq.copy(string2, (String)object2, bl2, map2, d9);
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

    public final Map component4() {
        return this.extStrJson;
    }

    public final Double component5() {
        return this.payAmount;
    }

    public final CreateOrderReq copy(String string2, String string3, boolean bl, Map map2, Double d9) {
        Intrinsics.h(string2, "productId");
        CreateOrderReq createOrderReq = new CreateOrderReq(string2, string3, bl, map2, d9);
        return createOrderReq;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CreateOrderReq;
        if (!bl2) {
            return false;
        }
        object = (CreateOrderReq)object;
        Object object2 = this.productId;
        Object object3 = ((CreateOrderReq)object).productId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.cpFrontPage;
        object3 = ((CreateOrderReq)object).cpFrontPage;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.subscriptOrder;
        boolean bl3 = ((CreateOrderReq)object).subscriptOrder;
        if (bl2 != bl3) {
            return false;
        }
        object2 = this.extStrJson;
        object3 = ((CreateOrderReq)object).extStrJson;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.payAmount;
        object = ((CreateOrderReq)object).payAmount;
        boolean bl4 = Intrinsics.c(object2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final String getCpFrontPage() {
        return this.cpFrontPage;
    }

    public final Map getExtStrJson() {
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
        int n8;
        String string2 = this.productId;
        int n9 = string2.hashCode() * 31;
        Object object = this.cpFrontPage;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.subscriptOrder);
        n9 = (n9 + n8) * 31;
        object = this.extStrJson;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.payAmount;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setCpFrontPage(String string2) {
        this.cpFrontPage = string2;
    }

    public final void setExtStrJson(Map map2) {
        this.extStrJson = map2;
    }

    public final void setPayAmount(Double d9) {
        this.payAmount = d9;
    }

    public final void setProductId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.productId = string2;
    }

    public final void setSubscriptOrder(boolean bl) {
        this.subscriptOrder = bl;
    }

    public String toString() {
        String string2 = this.productId;
        String string3 = this.cpFrontPage;
        boolean bl = this.subscriptOrder;
        Map map2 = this.extStrJson;
        Double d9 = this.payAmount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CreateOrderReq(productId=");
        stringBuilder.append(string2);
        stringBuilder.append(", cpFrontPage=");
        stringBuilder.append(string3);
        stringBuilder.append(", subscriptOrder=");
        stringBuilder.append(bl);
        stringBuilder.append(", extStrJson=");
        stringBuilder.append(map2);
        stringBuilder.append(", payAmount=");
        stringBuilder.append(d9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.productId;
        parcel.writeString((String)((Object)iterator));
        iterator = this.cpFrontPage;
        parcel.writeString((String)((Object)iterator));
        n8 = this.subscriptOrder ? 1 : 0;
        parcel.writeInt(n8);
        iterator = this.extStrJson;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = iterator.size();
            parcel.writeInt(n10);
            iterator = iterator.entrySet().iterator();
            while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                Object object = iterator.next();
                String string2 = (String)object.getKey();
                parcel.writeString(string2);
                object = (String)object.getValue();
                parcel.writeString((String)object);
            }
        }
        iterator = this.payAmount;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            double d9 = (Double)((Object)iterator);
            parcel.writeDouble(d9);
        }
    }
}

