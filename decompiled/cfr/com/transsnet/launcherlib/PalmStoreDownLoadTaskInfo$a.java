/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.launcherlib;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsnet.launcherlib.PalmStoreDownLoadTaskInfo;

class PalmStoreDownLoadTaskInfo$a
implements Parcelable.Creator {
    PalmStoreDownLoadTaskInfo$a() {
    }

    public PalmStoreDownLoadTaskInfo a(Parcel parcel) {
        PalmStoreDownLoadTaskInfo palmStoreDownLoadTaskInfo = new PalmStoreDownLoadTaskInfo(parcel);
        return palmStoreDownLoadTaskInfo;
    }

    public PalmStoreDownLoadTaskInfo[] b(int n8) {
        return new PalmStoreDownLoadTaskInfo[n8];
    }
}

