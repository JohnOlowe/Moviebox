/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.DisplayMeta;
import kotlin.jvm.internal.Intrinsics;

public final class DisplayMeta$a
implements Parcelable.Creator {
    public final DisplayMeta a(Parcel object) {
        Intrinsics.h(object, "parcel");
        object = ((Parcel)object).readString();
        DisplayMeta displayMeta = new DisplayMeta((String)object);
        return displayMeta;
    }

    public final DisplayMeta[] b(int n8) {
        return new DisplayMeta[n8];
    }
}

