/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.home.bean.SubOperateData;
import com.transsion.home.tv.bean.PendingRefreshResult$a;
import com.transsion.home.tv.bean.TvChannelListDataBean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PendingRefreshResult
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private TvChannelListDataBean channelData;
    private boolean channelDone;
    private boolean channelFailed;
    private final String countryCode;
    private SubOperateData operateData;
    private boolean operateDone;

    static {
        PendingRefreshResult$a pendingRefreshResult$a = new PendingRefreshResult$a();
        CREATOR = pendingRefreshResult$a;
        $stable = 8;
    }

    public PendingRefreshResult(String string2, boolean bl, boolean bl2, boolean bl3, SubOperateData subOperateData, TvChannelListDataBean tvChannelListDataBean) {
        Intrinsics.h(string2, "countryCode");
        this.countryCode = string2;
        this.operateDone = bl;
        this.channelDone = bl2;
        this.channelFailed = bl3;
        this.operateData = subOperateData;
        this.channelData = tvChannelListDataBean;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ PendingRefreshResult(String string2, boolean bl, boolean bl2, boolean bl3, SubOperateData subOperateData, TvChannelListDataBean tvChannelListDataBean, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        void var11_17;
        void var9_12;
        SubOperateData subOperateData2;
        int bl4 = n8 & 2;
        boolean bl5 = false;
        if (bl4 != 0) {
            boolean bl6 = false;
        } else {
            boolean bl7 = bl;
        }
        int n9 = n8 & 4;
        if (n9 != 0) {
            boolean bl8 = false;
        } else {
            boolean bl9 = bl2;
        }
        int n10 = n8 & 8;
        if (n10 == 0) {
            bl5 = bl3;
        }
        n10 = n8 & 0x10;
        TvChannelListDataBean tvChannelListDataBean2 = null;
        if (n10 != 0) {
            n10 = 0;
            subOperateData2 = null;
        } else {
            subOperateData2 = subOperateData;
        }
        int n11 = n8 & 0x20;
        if (n11 == 0) {
            tvChannelListDataBean2 = tvChannelListDataBean;
        }
        bl3 = var9_12;
        this(string2, (boolean)var9_12, (boolean)var11_17, bl5, subOperateData2, tvChannelListDataBean2);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ PendingRefreshResult copy$default(PendingRefreshResult pendingRefreshResult, String string2, boolean bl, boolean bl2, boolean bl3, SubOperateData subOperateData, TvChannelListDataBean tvChannelListDataBean, int n8, Object object) {
        TvChannelListDataBean tvChannelListDataBean2;
        SubOperateData subOperateData2;
        boolean bl4;
        boolean bl5;
        boolean bl6;
        void var7_14;
        int n9 = var7_14 & 1;
        if (n9) {
            string2 = pendingRefreshResult.countryCode;
        }
        if (n9 = var7_14 & 2) {
            bl6 = pendingRefreshResult.operateDone;
        }
        n9 = bl6;
        int n10 = var7_14 & 4;
        if (n10 != 0) {
            bl5 = pendingRefreshResult.channelDone;
        }
        void var10_17 = bl5;
        int n11 = var7_14 & 8;
        if (n11 != 0) {
            bl4 = pendingRefreshResult.channelFailed;
        }
        void var11_18 = bl4;
        int n12 = var7_14 & 0x10;
        if (n12 != 0) {
            subOperateData2 = pendingRefreshResult.operateData;
        }
        void var12_19 = subOperateData2;
        int n13 = var7_14 & 0x20;
        if (n13 != 0) {
            tvChannelListDataBean2 = pendingRefreshResult.channelData;
        }
        int n14 = n9;
        return pendingRefreshResult.copy(string2, n9 != 0, (boolean)var10_17, (boolean)var11_18, (SubOperateData)var12_19, tvChannelListDataBean2);
    }

    public final String component1() {
        return this.countryCode;
    }

    public final boolean component2() {
        return this.operateDone;
    }

    public final boolean component3() {
        return this.channelDone;
    }

    public final boolean component4() {
        return this.channelFailed;
    }

    public final SubOperateData component5() {
        return this.operateData;
    }

    public final TvChannelListDataBean component6() {
        return this.channelData;
    }

    public final PendingRefreshResult copy(String string2, boolean bl, boolean bl2, boolean bl3, SubOperateData subOperateData, TvChannelListDataBean tvChannelListDataBean) {
        Intrinsics.h(string2, "countryCode");
        PendingRefreshResult pendingRefreshResult = new PendingRefreshResult(string2, bl, bl2, bl3, subOperateData, tvChannelListDataBean);
        return pendingRefreshResult;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PendingRefreshResult;
        if (!bl2) {
            return false;
        }
        object = (PendingRefreshResult)object;
        Object object2 = this.countryCode;
        Object object3 = ((PendingRefreshResult)object).countryCode;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.operateDone;
        boolean bl3 = ((PendingRefreshResult)object).operateDone;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.channelDone;
        bl3 = ((PendingRefreshResult)object).channelDone;
        if (bl2 != bl3) {
            return false;
        }
        bl2 = this.channelFailed;
        bl3 = ((PendingRefreshResult)object).channelFailed;
        if (bl2 != bl3) {
            return false;
        }
        object2 = this.operateData;
        object3 = ((PendingRefreshResult)object).operateData;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.channelData;
        object = ((PendingRefreshResult)object).channelData;
        boolean bl4 = Intrinsics.c(object2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final TvChannelListDataBean getChannelData() {
        return this.channelData;
    }

    public final boolean getChannelDone() {
        return this.channelDone;
    }

    public final boolean getChannelFailed() {
        return this.channelFailed;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final SubOperateData getOperateData() {
        return this.operateData;
    }

    public final boolean getOperateDone() {
        return this.operateDone;
    }

    public int hashCode() {
        String string2 = this.countryCode;
        int n8 = string2.hashCode() * 31;
        int n9 = e.a(this.operateDone);
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.channelDone);
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.channelFailed);
        n8 = (n8 + n9) * 31;
        Parcelable parcelable = this.operateData;
        int n10 = 0;
        if (parcelable == null) {
            n9 = 0;
            parcelable = null;
        } else {
            n9 = ((SubOperateData)parcelable).hashCode();
        }
        n8 = (n8 + n9) * 31;
        parcelable = this.channelData;
        if (parcelable != null) {
            n10 = ((TvChannelListDataBean)parcelable).hashCode();
        }
        return n8 + n10;
    }

    public final void setChannelData(TvChannelListDataBean tvChannelListDataBean) {
        this.channelData = tvChannelListDataBean;
    }

    public final void setChannelDone(boolean bl) {
        this.channelDone = bl;
    }

    public final void setChannelFailed(boolean bl) {
        this.channelFailed = bl;
    }

    public final void setOperateData(SubOperateData subOperateData) {
        this.operateData = subOperateData;
    }

    public final void setOperateDone(boolean bl) {
        this.operateDone = bl;
    }

    public String toString() {
        String string2 = this.countryCode;
        boolean bl = this.operateDone;
        boolean bl2 = this.channelDone;
        boolean bl3 = this.channelFailed;
        SubOperateData subOperateData = this.operateData;
        TvChannelListDataBean tvChannelListDataBean = this.channelData;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PendingRefreshResult(countryCode=");
        stringBuilder.append(string2);
        stringBuilder.append(", operateDone=");
        stringBuilder.append(bl);
        stringBuilder.append(", channelDone=");
        stringBuilder.append(bl2);
        stringBuilder.append(", channelFailed=");
        stringBuilder.append(bl3);
        stringBuilder.append(", operateData=");
        stringBuilder.append(subOperateData);
        stringBuilder.append(", channelData=");
        stringBuilder.append(tvChannelListDataBean);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.countryCode;
        parcel.writeString((String)object);
        int n9 = this.operateDone;
        parcel.writeInt(n9);
        int n10 = this.channelDone;
        parcel.writeInt(n10);
        int n11 = this.channelFailed;
        parcel.writeInt(n11);
        object = this.operateData;
        int n12 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n12);
            ((SubOperateData)object).writeToParcel(parcel, n8);
        }
        object = this.channelData;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n12);
            ((TvChannelListDataBean)object).writeToParcel(parcel, n8);
        }
    }
}

