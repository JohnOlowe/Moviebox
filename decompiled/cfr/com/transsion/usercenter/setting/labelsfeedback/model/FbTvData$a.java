/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.usercenter.setting.labelsfeedback.model.FbTvData;
import kotlin.jvm.internal.Intrinsics;

public final class FbTvData$a
implements Parcelable.Creator {
    public final FbTvData a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        int n8 = parcel.readInt();
        int n9 = parcel.readInt();
        FbTvData fbTvData = new FbTvData(string2, n8, n9);
        return fbTvData;
    }

    public final FbTvData[] b(int n8) {
        return new FbTvData[n8];
    }
}

