/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.MemberSource;
import kotlin.jvm.internal.Intrinsics;

public final class MemberSource$a
implements Parcelable.Creator {
    public final MemberSource a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        return MemberSource.valueOf(parcel.readString());
    }

    public final MemberSource[] b(int n8) {
        return new MemberSource[n8];
    }
}

