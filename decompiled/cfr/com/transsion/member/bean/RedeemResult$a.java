/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.member.bean.RedeemResult;
import kotlin.jvm.internal.Intrinsics;

public final class RedeemResult$a
implements Parcelable.Creator {
    public final RedeemResult a(Parcel object) {
        Intrinsics.h(object, "parcel");
        int n8 = ((Parcel)object).readInt();
        object = ((Parcel)object).readString();
        RedeemResult redeemResult = new RedeemResult(n8, (String)object);
        return redeemResult;
    }

    public final RedeemResult[] b(int n8) {
        return new RedeemResult[n8];
    }
}

