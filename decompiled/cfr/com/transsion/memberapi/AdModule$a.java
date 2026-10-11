/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.AdModule;
import kotlin.jvm.internal.Intrinsics;

public final class AdModule$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final AdModule a(Parcel object) {
        Boolean bl;
        Intrinsics.h(object, "parcel");
        int bl2 = ((Parcel)object).readInt();
        if (bl2 == 0) {
            boolean bl3 = false;
            bl = null;
        } else {
            void var3_8;
            int n8 = ((Parcel)object).readInt();
            if (n8 != 0) {
                boolean bl4 = true;
            } else {
                boolean bl5 = false;
                bl = null;
            }
            bl = (boolean)var3_8;
        }
        object = ((Parcel)object).readString();
        AdModule adModule = new AdModule(bl, (String)object);
        return adModule;
    }

    public final AdModule[] b(int n8) {
        return new AdModule[n8];
    }
}

