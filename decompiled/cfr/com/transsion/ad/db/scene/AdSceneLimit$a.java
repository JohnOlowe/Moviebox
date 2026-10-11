/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.scene;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.db.scene.AdSceneLimit;
import kotlin.jvm.internal.Intrinsics;

public final class AdSceneLimit$a
implements Parcelable.Creator {
    public final AdSceneLimit a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        long l8 = parcel.readLong();
        int n8 = parcel.readInt();
        AdSceneLimit adSceneLimit = new AdSceneLimit(string2, string3, l8, n8);
        return adSceneLimit;
    }

    public final AdSceneLimit[] b(int n8) {
        return new AdSceneLimit[n8];
    }
}

