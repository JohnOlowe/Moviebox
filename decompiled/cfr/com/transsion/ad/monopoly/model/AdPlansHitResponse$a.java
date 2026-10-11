/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.monopoly.model.AdPlansHitResponse;
import kotlin.jvm.internal.Intrinsics;

public final class AdPlansHitResponse$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final AdPlansHitResponse a(Parcel object) {
        void var3_6;
        Intrinsics.h(object, "parcel");
        int bl = ((Parcel)object).readInt();
        if (bl != 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
        }
        object = ((Parcel)object).readString();
        AdPlansHitResponse adPlansHitResponse = new AdPlansHitResponse((boolean)var3_6, (String)object);
        return adPlansHitResponse;
    }

    public final AdPlansHitResponse[] b(int n8) {
        return new AdPlansHitResponse[n8];
    }
}

