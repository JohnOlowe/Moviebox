/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.launcherlib;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsnet.launcherlib.CommonAppInfo;

class CommonAppInfo$a
implements Parcelable.Creator {
    CommonAppInfo$a() {
    }

    public CommonAppInfo a(Parcel parcel) {
        CommonAppInfo commonAppInfo = new CommonAppInfo(parcel);
        return commonAppInfo;
    }

    public CommonAppInfo[] b(int n8) {
        return new CommonAppInfo[n8];
    }
}

