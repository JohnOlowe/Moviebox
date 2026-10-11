/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.payment.lib.bean.SkuPartBean$a;
import kotlin.jvm.internal.Intrinsics;

public final class SkuPartBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String coin;
    private String skuId;

    static {
        SkuPartBean$a skuPartBean$a = new SkuPartBean$a();
        CREATOR = skuPartBean$a;
    }

    public SkuPartBean(String string2, String string3) {
        this.skuId = string2;
        this.coin = string3;
    }

    public static /* synthetic */ SkuPartBean copy$default(SkuPartBean skuPartBean, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = skuPartBean.skuId;
        }
        if ((n8 &= 2) != 0) {
            string3 = skuPartBean.coin;
        }
        return skuPartBean.copy(string2, string3);
    }

    public final String component1() {
        return this.skuId;
    }

    public final String component2() {
        return this.coin;
    }

    public final SkuPartBean copy(String string2, String string3) {
        SkuPartBean skuPartBean = new SkuPartBean(string2, string3);
        return skuPartBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SkuPartBean;
        if (!bl2) {
            return false;
        }
        object = (SkuPartBean)object;
        String string2 = this.skuId;
        String string3 = ((SkuPartBean)object).skuId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.coin;
        object = ((SkuPartBean)object).coin;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCoin() {
        return this.coin;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public int hashCode() {
        int n8;
        String string2 = this.skuId;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        String string3 = this.coin;
        if (string3 != null) {
            n9 = string3.hashCode();
        }
        return n8 + n9;
    }

    public final void setCoin(String string2) {
        this.coin = string2;
    }

    public final void setSkuId(String string2) {
        this.skuId = string2;
    }

    public String toString() {
        String string2 = this.skuId;
        String string3 = this.coin;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SkuPartBean(skuId=");
        stringBuilder.append(string2);
        stringBuilder.append(", coin=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.skuId;
        parcel.writeString(string2);
        string2 = this.coin;
        parcel.writeString(string2);
    }
}

