/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.InteractiveInfoFeed;
import kotlin.jvm.internal.Intrinsics;

public final class InteractiveInfoFeed$a
implements Parcelable.Creator {
    public final InteractiveInfoFeed a(Parcel object) {
        boolean bl;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        boolean bl2 = false;
        boolean bl3 = true;
        float f9 = Float.MIN_VALUE;
        boolean bl4 = n8 != 0 ? bl3 : false;
        String string3 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            bl = bl3;
            float f10 = f9;
        } else {
            bl = false;
            float f11 = 0.0f;
        }
        Object object2 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        bl2 = bl4;
        String string5 = string3;
        bl4 = bl;
        string3 = object2;
        object2 = object;
        InteractiveInfoFeed interactiveInfoFeed = new InteractiveInfoFeed(string2, bl2, string5, bl, string3, string4, (String)object);
        return interactiveInfoFeed;
    }

    public final InteractiveInfoFeed[] b(int n8) {
        return new InteractiveInfoFeed[n8];
    }
}

