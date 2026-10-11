/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean.favorite;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.postdetail.bean.favorite.Pager;
import kotlin.jvm.internal.Intrinsics;

public final class Pager$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final Pager a(Parcel parcel) {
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
        Pager pager = new Pager((boolean)var3_5, string2, string3, n8, n9);
        return pager;
    }

    public final Pager[] b(int n8) {
        return new Pager[n8];
    }
}

