/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.fission;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.fission.FissionConfig$a;
import com.transsion.fission.WebViewCacheConfigData;
import kotlin.jvm.internal.Intrinsics;

public final class FissionConfig
extends WebViewCacheConfigData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private int intervalDays;
    private boolean inviteCodeReg;
    private int inviteNum;
    private int moneyNum;

    static {
        FissionConfig$a fissionConfig$a = new FissionConfig$a();
        CREATOR = fissionConfig$a;
    }

    public FissionConfig(int n8, int n9, int n10, boolean bl) {
        super(null, null, null, 7, null);
        this.inviteNum = n8;
        this.moneyNum = n9;
        this.intervalDays = n10;
        this.inviteCodeReg = bl;
    }

    public static /* synthetic */ FissionConfig copy$default(FissionConfig fissionConfig, int n8, int n9, int n10, boolean bl, int n11, Object object) {
        int n12 = n11 & 1;
        if (n12 != 0) {
            n8 = fissionConfig.inviteNum;
        }
        if ((n12 = n11 & 2) != 0) {
            n9 = fissionConfig.moneyNum;
        }
        if ((n12 = n11 & 4) != 0) {
            n10 = fissionConfig.intervalDays;
        }
        if ((n11 &= 8) != 0) {
            bl = fissionConfig.inviteCodeReg;
        }
        return fissionConfig.copy(n8, n9, n10, bl);
    }

    public final int component1() {
        return this.inviteNum;
    }

    public final int component2() {
        return this.moneyNum;
    }

    public final int component3() {
        return this.intervalDays;
    }

    public final boolean component4() {
        return this.inviteCodeReg;
    }

    public final FissionConfig copy(int n8, int n9, int n10, boolean bl) {
        FissionConfig fissionConfig = new FissionConfig(n8, n9, n10, bl);
        return fissionConfig;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof FissionConfig;
        if (n8 == 0) {
            return false;
        }
        object = (FissionConfig)object;
        n8 = this.inviteNum;
        int n9 = ((FissionConfig)object).inviteNum;
        if (n8 != n9) {
            return false;
        }
        n8 = this.moneyNum;
        n9 = ((FissionConfig)object).moneyNum;
        if (n8 != n9) {
            return false;
        }
        n8 = this.intervalDays;
        n9 = ((FissionConfig)object).intervalDays;
        if (n8 != n9) {
            return false;
        }
        n8 = this.inviteCodeReg ? 1 : 0;
        int n10 = ((FissionConfig)object).inviteCodeReg;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int getIntervalDays() {
        return this.intervalDays;
    }

    public final boolean getInviteCodeReg() {
        return this.inviteCodeReg;
    }

    public final int getInviteNum() {
        return this.inviteNum;
    }

    public final int getMoneyNum() {
        return this.moneyNum;
    }

    public int hashCode() {
        int n8 = this.inviteNum * 31;
        int n9 = this.moneyNum;
        n8 = (n8 + n9) * 31;
        n9 = this.intervalDays;
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.inviteCodeReg);
        return n8 + n9;
    }

    public final void setIntervalDays(int n8) {
        this.intervalDays = n8;
    }

    public final void setInviteCodeReg(boolean bl) {
        this.inviteCodeReg = bl;
    }

    public final void setInviteNum(int n8) {
        this.inviteNum = n8;
    }

    public final void setMoneyNum(int n8) {
        this.moneyNum = n8;
    }

    public String toString() {
        int n8 = this.inviteNum;
        int n9 = this.moneyNum;
        int n10 = this.intervalDays;
        boolean bl = this.inviteCodeReg;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FissionConfig(inviteNum=");
        stringBuilder.append(n8);
        stringBuilder.append(", moneyNum=");
        stringBuilder.append(n9);
        stringBuilder.append(", intervalDays=");
        stringBuilder.append(n10);
        stringBuilder.append(", inviteCodeReg=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.inviteNum;
        parcel.writeInt(n8);
        n8 = this.moneyNum;
        parcel.writeInt(n8);
        n8 = this.intervalDays;
        parcel.writeInt(n8);
        n8 = this.inviteCodeReg ? 1 : 0;
        parcel.writeInt(n8);
    }
}

