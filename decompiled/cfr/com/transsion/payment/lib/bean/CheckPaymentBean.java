/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.payment.lib.bean.CheckPaymentBean$a;
import kotlin.jvm.internal.Intrinsics;

public final class CheckPaymentBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String addCoin;
    private String balanceCoin;

    static {
        CheckPaymentBean$a checkPaymentBean$a = new CheckPaymentBean$a();
        CREATOR = checkPaymentBean$a;
    }

    public CheckPaymentBean(String string2, String string3) {
        this.addCoin = string2;
        this.balanceCoin = string3;
    }

    public static /* synthetic */ CheckPaymentBean copy$default(CheckPaymentBean checkPaymentBean, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = checkPaymentBean.addCoin;
        }
        if ((n8 &= 2) != 0) {
            string3 = checkPaymentBean.balanceCoin;
        }
        return checkPaymentBean.copy(string2, string3);
    }

    public final String component1() {
        return this.addCoin;
    }

    public final String component2() {
        return this.balanceCoin;
    }

    public final CheckPaymentBean copy(String string2, String string3) {
        CheckPaymentBean checkPaymentBean = new CheckPaymentBean(string2, string3);
        return checkPaymentBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CheckPaymentBean;
        if (!bl2) {
            return false;
        }
        object = (CheckPaymentBean)object;
        String string2 = this.addCoin;
        String string3 = ((CheckPaymentBean)object).addCoin;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.balanceCoin;
        object = ((CheckPaymentBean)object).balanceCoin;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAddCoin() {
        return this.addCoin;
    }

    public final String getBalanceCoin() {
        return this.balanceCoin;
    }

    public int hashCode() {
        int n8;
        String string2 = this.addCoin;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        String string3 = this.balanceCoin;
        if (string3 != null) {
            n9 = string3.hashCode();
        }
        return n8 + n9;
    }

    public final void setAddCoin(String string2) {
        this.addCoin = string2;
    }

    public final void setBalanceCoin(String string2) {
        this.balanceCoin = string2;
    }

    public String toString() {
        String string2 = this.addCoin;
        String string3 = this.balanceCoin;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CheckPaymentBean(addCoin=");
        stringBuilder.append(string2);
        stringBuilder.append(", balanceCoin=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.addCoin;
        parcel.writeString(string2);
        string2 = this.balanceCoin;
        parcel.writeString(string2);
    }
}

