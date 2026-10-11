/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.fission.activity.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.fission.activity.bean.PalmPayTaskInfo;
import kotlin.jvm.internal.Intrinsics;

public final class PalmPayTaskInfo$a
implements Parcelable.Creator {
    public final PalmPayTaskInfo a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        int n8 = parcel.readInt();
        int n9 = parcel.readInt();
        int n10 = parcel.readInt();
        PalmPayTaskInfo palmPayTaskInfo = new PalmPayTaskInfo(string2, n8, n9, n10);
        return palmPayTaskInfo;
    }

    public final PalmPayTaskInfo[] b(int n8) {
        return new PalmPayTaskInfo[n8];
    }
}

