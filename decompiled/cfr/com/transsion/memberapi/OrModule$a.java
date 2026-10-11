/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.OrModule;
import kotlin.jvm.internal.Intrinsics;

public final class OrModule$a
implements Parcelable.Creator {
    public final OrModule a(Parcel object) {
        Intrinsics.h(object, "parcel");
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            boolean bl = false;
            object = null;
        } else {
            int n9 = ((Parcel)object).readInt();
            if (n9) {
                n9 = 1;
            } else {
                n9 = 0;
                object = null;
            }
            object = n9 != 0;
        }
        OrModule orModule = new OrModule((Boolean)object);
        return orModule;
    }

    public final OrModule[] b(int n8) {
        return new OrModule[n8];
    }
}

