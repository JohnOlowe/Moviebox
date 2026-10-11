/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.mcc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.mcc.LocalMcc;
import kotlin.jvm.internal.Intrinsics;

public final class LocalMcc$a
implements Parcelable.Creator {
    public final LocalMcc a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        int n8 = parcel.readInt();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        LocalMcc localMcc = new LocalMcc(n8, string2, string3, string4, string5);
        return localMcc;
    }

    public final LocalMcc[] b(int n8) {
        return new LocalMcc[n8];
    }
}

