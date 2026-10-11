/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.UGCPager;
import kotlin.jvm.internal.Intrinsics;

public final class UGCPager$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final UGCPager a(Parcel parcel) {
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
        long l8 = parcel.readLong();
        UGCPager uGCPager = new UGCPager((boolean)var3_5, string2, string3, n8, l8);
        return uGCPager;
    }

    public final UGCPager[] b(int n8) {
        return new UGCPager[n8];
    }
}

