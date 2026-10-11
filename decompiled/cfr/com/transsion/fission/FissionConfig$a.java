/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.fission;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.fission.FissionConfig;
import kotlin.jvm.internal.Intrinsics;

public final class FissionConfig$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final FissionConfig a(Parcel parcel) {
        void var6_9;
        Intrinsics.h(parcel, "parcel");
        int n8 = parcel.readInt();
        int n9 = parcel.readInt();
        int n10 = parcel.readInt();
        int bl = parcel.readInt();
        if (bl != 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
            parcel = null;
        }
        FissionConfig fissionConfig = new FissionConfig(n8, n9, n10, (boolean)var6_9);
        return fissionConfig;
    }

    public final FissionConfig[] b(int n8) {
        return new FissionConfig[n8];
    }
}

