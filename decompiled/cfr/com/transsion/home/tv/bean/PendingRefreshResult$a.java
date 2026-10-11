/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.SubOperateData;
import com.transsion.home.tv.bean.PendingRefreshResult;
import com.transsion.home.tv.bean.TvChannelListDataBean;
import kotlin.jvm.internal.Intrinsics;

public final class PendingRefreshResult$a
implements Parcelable.Creator {
    public final PendingRefreshResult a(Parcel object) {
        PendingRefreshResult pendingRefreshResult;
        Object object2;
        boolean bl;
        float f9;
        boolean bl2;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        boolean bl3 = false;
        Object var6_6 = null;
        boolean bl4 = true;
        float f10 = Float.MIN_VALUE;
        boolean bl5 = n8 != 0 ? bl4 : false;
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            bl2 = bl4;
            f9 = f10;
        } else {
            bl2 = false;
            f9 = 0.0f;
        }
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            bl = bl4;
            float f11 = f10;
        } else {
            bl = false;
            float f12 = 0.0f;
        }
        n8 = ((Parcel)object).readInt();
        bl3 = false;
        var6_6 = null;
        if (n8 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            object2 = SubOperateData.CREATOR.createFromParcel((Parcel)object);
        }
        SubOperateData subOperateData = object2;
        subOperateData = (SubOperateData)object2;
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            object2 = TvChannelListDataBean.CREATOR;
            var6_6 = object2.createFromParcel((Parcel)object);
        }
        object = var6_6;
        object = var6_6;
        object2 = pendingRefreshResult;
        bl3 = bl5;
        bl4 = bl2;
        f10 = f9;
        bl5 = bl;
        pendingRefreshResult = new PendingRefreshResult(string2, bl3, bl2, bl, subOperateData, (TvChannelListDataBean)object);
        return pendingRefreshResult;
    }

    public final PendingRefreshResult[] b(int n8) {
        return new PendingRefreshResult[n8];
    }
}

