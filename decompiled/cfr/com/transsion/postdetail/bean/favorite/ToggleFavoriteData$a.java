/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean.favorite;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.postdetail.bean.favorite.ToggleFavoriteData;
import kotlin.jvm.internal.Intrinsics;

public final class ToggleFavoriteData$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final ToggleFavoriteData a(Parcel parcel) {
        void var3_6;
        Intrinsics.h(parcel, "parcel");
        int bl = parcel.readInt();
        if (bl != 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
            parcel = null;
        }
        ToggleFavoriteData toggleFavoriteData = new ToggleFavoriteData((boolean)var3_6);
        return toggleFavoriteData;
    }

    public final ToggleFavoriteData[] b(int n8) {
        return new ToggleFavoriteData[n8];
    }
}

