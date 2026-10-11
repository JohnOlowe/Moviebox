/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.pref.consume;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.startup.pref.consume.AppStartDotState;
import kotlin.jvm.internal.Intrinsics;

public final class AppStartDotState$b
implements Parcelable.Creator {
    public final AppStartDotState a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        long l8 = parcel.readLong();
        AppStartDotState appStartDotState = new AppStartDotState(string2, l8);
        return appStartDotState;
    }

    public final AppStartDotState[] b(int n8) {
        return new AppStartDotState[n8];
    }
}

