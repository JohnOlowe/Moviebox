/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.likes;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.likes.LikeUgcVideoBean;
import kotlin.jvm.internal.Intrinsics;

public final class LikeUgcVideoBean$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final LikeUgcVideoBean a(Parcel parcel) {
        void var3_6;
        Intrinsics.h(parcel, "parcel");
        int bl = parcel.readInt();
        if (bl != 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
        }
        int n8 = parcel.readInt();
        LikeUgcVideoBean likeUgcVideoBean = new LikeUgcVideoBean((boolean)var3_6, n8);
        return likeUgcVideoBean;
    }

    public final LikeUgcVideoBean[] b(int n8) {
        return new LikeUgcVideoBean[n8];
    }
}

