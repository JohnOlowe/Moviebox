/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv.order.bean.CenterCreateTradingOrderRespEntity$a;
import com.transsion.shorttv.order.bean.PrePayInfoBean;
import kotlin.jvm.internal.Intrinsics;

public final class CenterCreateTradingOrderRespEntity
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final PrePayInfoBean prePayInfo;
    private final String tradingOrderId;
    private final String txnId;
    private final String webUrl;

    static {
        CenterCreateTradingOrderRespEntity$a centerCreateTradingOrderRespEntity$a = new CenterCreateTradingOrderRespEntity$a();
        CREATOR = centerCreateTradingOrderRespEntity$a;
    }

    public CenterCreateTradingOrderRespEntity(String string2, String string3, String string4, PrePayInfoBean prePayInfoBean) {
        this.tradingOrderId = string2;
        this.txnId = string3;
        this.webUrl = string4;
        this.prePayInfo = prePayInfoBean;
    }

    public static /* synthetic */ CenterCreateTradingOrderRespEntity copy$default(CenterCreateTradingOrderRespEntity centerCreateTradingOrderRespEntity, String string2, String string3, String string4, PrePayInfoBean prePayInfoBean, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = centerCreateTradingOrderRespEntity.tradingOrderId;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = centerCreateTradingOrderRespEntity.txnId;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = centerCreateTradingOrderRespEntity.webUrl;
        }
        if ((n8 &= 8) != 0) {
            prePayInfoBean = centerCreateTradingOrderRespEntity.prePayInfo;
        }
        return centerCreateTradingOrderRespEntity.copy(string2, string3, string4, prePayInfoBean);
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

    public final PrePayInfoBean component4() {
        return this.prePayInfo;
    }

    public final CenterCreateTradingOrderRespEntity copy(String string2, String string3, String string4, PrePayInfoBean prePayInfoBean) {
        CenterCreateTradingOrderRespEntity centerCreateTradingOrderRespEntity = new CenterCreateTradingOrderRespEntity(string2, string3, string4, prePayInfoBean);
        return centerCreateTradingOrderRespEntity;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CenterCreateTradingOrderRespEntity;
        if (!bl2) {
            return false;
        }
        object = (CenterCreateTradingOrderRespEntity)object;
        Object object2 = this.tradingOrderId;
        String string2 = ((CenterCreateTradingOrderRespEntity)object).tradingOrderId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.txnId;
        string2 = ((CenterCreateTradingOrderRespEntity)object).txnId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.webUrl;
        string2 = ((CenterCreateTradingOrderRespEntity)object).webUrl;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.prePayInfo;
        object = ((CenterCreateTradingOrderRespEntity)object).prePayInfo;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final PrePayInfoBean getPrePayInfo() {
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
        int n9;
        String string2 = this.tradingOrderId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.txnId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.webUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.prePayInfo;
        if (object != null) {
            n10 = ((PrePayInfoBean)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.tradingOrderId;
        String string3 = this.txnId;
        String string4 = this.webUrl;
        PrePayInfoBean prePayInfoBean = this.prePayInfo;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CenterCreateTradingOrderRespEntity(tradingOrderId=");
        stringBuilder.append(string2);
        stringBuilder.append(", txnId=");
        stringBuilder.append(string3);
        stringBuilder.append(", webUrl=");
        stringBuilder.append(string4);
        stringBuilder.append(", prePayInfo=");
        stringBuilder.append(prePayInfoBean);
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
            ((PrePayInfoBean)object).writeToParcel(parcel, n8);
        }
    }
}

