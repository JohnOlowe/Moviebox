/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.mpush.core.config.PermanentConfig;
import kotlin.jvm.internal.Intrinsics;

public final class PermanentConfig$Creator
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final PermanentConfig createFromParcel(Parcel object) {
        void var3_6;
        Intrinsics.h(object, "parcel");
        int bl = ((Parcel)object).readInt();
        if (bl != 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
        }
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        object = ((Parcel)object).readString();
        PermanentConfig permanentConfig = new PermanentConfig((boolean)var3_6, string2, n8, (String)object);
        return permanentConfig;
    }

    public final PermanentConfig[] newArray(int n8) {
        return new PermanentConfig[n8];
    }
}

