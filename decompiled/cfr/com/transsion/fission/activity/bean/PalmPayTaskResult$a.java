/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.fission.activity.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.HomePopupInfo;
import com.transsion.fission.activity.bean.PalmPayTaskInfo;
import com.transsion.fission.activity.bean.PalmPayTaskResult;
import kotlin.jvm.internal.Intrinsics;

public final class PalmPayTaskResult$a
implements Parcelable.Creator {
    public final PalmPayTaskResult a(Parcel object) {
        PalmPayTaskInfo palmPayTaskInfo;
        Intrinsics.h(object, "parcel");
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            palmPayTaskInfo = null;
        } else {
            palmPayTaskInfo = (PalmPayTaskInfo)PalmPayTaskInfo.CREATOR.createFromParcel((Parcel)object);
        }
        palmPayTaskInfo = palmPayTaskInfo;
        ClassLoader classLoader = PalmPayTaskResult.class.getClassLoader();
        object = (HomePopupInfo)((Parcel)object).readParcelable(classLoader);
        PalmPayTaskResult palmPayTaskResult = new PalmPayTaskResult(palmPayTaskInfo, (HomePopupInfo)object);
        return palmPayTaskResult;
    }

    public final PalmPayTaskResult[] b(int n8) {
        return new PalmPayTaskResult[n8];
    }
}

