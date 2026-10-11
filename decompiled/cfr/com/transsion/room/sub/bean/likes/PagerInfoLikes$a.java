/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.likes;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.likes.PagerInfoLikes;
import kotlin.jvm.internal.Intrinsics;

public final class PagerInfoLikes$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final PagerInfoLikes a(Parcel parcel) {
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
        PagerInfoLikes pagerInfoLikes = new PagerInfoLikes((boolean)var3_5, string2, string3, n8, n9);
        return pagerInfoLikes;
    }

    public final PagerInfoLikes[] b(int n8) {
        return new PagerInfoLikes[n8];
    }
}

