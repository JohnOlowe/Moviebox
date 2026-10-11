/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.mpush.core.config.PagerConfig;
import kotlin.jvm.internal.Intrinsics;

public final class PagerConfig$Creator
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final PagerConfig createFromParcel(Parcel parcel) {
        void var3_5;
        Intrinsics.h(parcel, "parcel");
        int bl = parcel.readInt();
        if (bl != 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
        }
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        int n8 = parcel.readInt();
        int n9 = parcel.readInt();
        PagerConfig pagerConfig = new PagerConfig((boolean)var3_5, string2, string3, n8, n9);
        return pagerConfig;
    }

    public final PagerConfig[] newArray(int n8) {
        return new PagerConfig[n8];
    }
}

