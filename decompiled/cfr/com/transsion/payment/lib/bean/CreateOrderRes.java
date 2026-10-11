/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.payment.lib.bean.CreateOrderRes$a;
import com.transsion.payment.lib.bean.PrePayInfo;
import kotlin.jvm.internal.Intrinsics;

public final class CreateOrderRes
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private PrePayInfo prePayInfo;
    private String tradingOrderId;
    private String txnId;
    private String webUrl;

    static {
        CreateOrderRes$a createOrderRes$a = new CreateOrderRes$a();
        CREATOR = createOrderRes$a;
    }

    public CreateOrderRes(String string2, String string3, String string4, PrePayInfo prePayInfo) {
        Intrinsics.h(string3, "txnId");
        this.tradingOrderId = string2;
        this.txnId = string3;
        this.webUrl = string4;
        this.prePayInfo = prePayInfo;
    }

    public static /* synthetic */ CreateOrderRes copy$default(CreateOrderRes createOrderRes, String string2, String string3, String string4, PrePayInfo prePayInfo, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = createOrderRes.tradingOrderId;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = createOrderRes.txnId;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = createOrderRes.webUrl;
        }
        if ((n8 &= 8) != 0) {
            prePayInfo = createOrderRes.prePayInfo;
        }
        return createOrderRes.copy(string2, string3, string4, prePayInfo);
    }

    public final String component1() {
        return this.tradingOrderId;
    }

    public final String component2() {
        return this.txnId;
    }

    public final String component3() {
        return this.webUrl;
    }

    public final PrePayInfo component4() {
        return this.prePayInfo;
    }

    public final CreateOrderRes copy(String string2, String string3, String string4, PrePayInfo prePayInfo) {
        Intrinsics.h(string3, "txnId");
        CreateOrderRes createOrderRes = new CreateOrderRes(string2, string3, string4, prePayInfo);
        return createOrderRes;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CreateOrderRes;
        if (!bl2) {
            return false;
        }
        object = (CreateOrderRes)object;
        Object object2 = this.tradingOrderId;
        String string2 = ((CreateOrderRes)object).tradingOrderId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.txnId;
        string2 = ((CreateOrderRes)object).txnId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.webUrl;
        string2 = ((CreateOrderRes)object).webUrl;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.prePayInfo;
        object = ((CreateOrderRes)object).prePayInfo;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final PrePayInfo getPrePayInfo() {
        return this.prePayInfo;
    }

    public final String getTradingOrderId() {
        return this.tradingOrderId;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final String getWebUrl() {
        return this.webUrl;
    }

    public int hashCode() {
        int n8;
        String string2 = this.tradingOrderId;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        int n10 = this.txnId.hashCode();
        n8 = (n8 + n10) * 31;
        Object object = this.webUrl;
        if (object == null) {
            n10 = 0;
            object = null;
        } else {
            n10 = ((String)object).hashCode();
        }
        n8 = (n8 + n10) * 31;
        object = this.prePayInfo;
        if (object != null) {
            n9 = ((PrePayInfo)object).hashCode();
        }
        return n8 + n9;
    }

    public final void setPrePayInfo(PrePayInfo prePayInfo) {
        this.prePayInfo = prePayInfo;
    }

    public final void setTradingOrderId(String string2) {
        this.tradingOrderId = string2;
    }

    public final void setTxnId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.txnId = string2;
    }

    public final void setWebUrl(String string2) {
        this.webUrl = string2;
    }

    public String toString() {
        String string2 = this.tradingOrderId;
        String string3 = this.txnId;
        String string4 = this.webUrl;
        PrePayInfo prePayInfo = this.prePayInfo;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CreateOrderRes(tradingOrderId=");
        stringBuilder.append(string2);
        stringBuilder.append(", txnId=");
        stringBuilder.append(string3);
        stringBuilder.append(", webUrl=");
        stringBuilder.append(string4);
        stringBuilder.append(", prePayInfo=");
        stringBuilder.append(prePayInfo);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.tradingOrderId;
        parcel.writeString((String)object);
        object = this.txnId;
        parcel.writeString((String)object);
        object = this.webUrl;
        parcel.writeString((String)object);
        object = this.prePayInfo;
        if (object == null) {
            n8 = 0;
            parcel.writeInt(0);
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            ((PrePayInfo)object).writeToParcel(parcel, n8);
        }
    }
}

