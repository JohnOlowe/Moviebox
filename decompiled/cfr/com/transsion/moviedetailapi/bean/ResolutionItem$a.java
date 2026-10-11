/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.ResolutionItem;
import kotlin.jvm.internal.Intrinsics;

public final class ResolutionItem$a
implements Parcelable.Creator {
    public final ResolutionItem a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        int n8 = parcel.readInt();
        int n9 = parcel.readInt();
        ResolutionItem resolutionItem = new ResolutionItem(n8, n9);
        return resolutionItem;
    }

    public final ResolutionItem[] b(int n8) {
        return new ResolutionItem[n8];
    }
}

