/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.ps.model.SafeTag;
import kotlin.jvm.internal.Intrinsics;

public final class SafeTag$a
implements Parcelable.Creator {
    public final SafeTag a(Parcel object) {
        SafeTag safeTag;
        Object object2;
        Object object3;
        Object object4;
        Integer n8;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n9 = ((Parcel)object).readInt();
        Integer n10 = null;
        if (n9 == 0) {
            n8 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object4 = n9;
            n8 = object4;
        }
        n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            object3 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object3 = object4 = Integer.valueOf(n9);
        }
        Object object5 = ((Parcel)object).readString();
        n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            object2 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object2 = object4 = Integer.valueOf(n9);
        }
        n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            boolean bl = false;
            object = null;
        } else {
            int n11 = ((Parcel)object).readInt();
            object = n11;
        }
        object4 = safeTag;
        n10 = n8;
        n8 = object3;
        object3 = object5;
        object5 = object2;
        object2 = object;
        safeTag = new SafeTag(string2, n10, n8, (String)object3, (Integer)object5, (Integer)object);
        return safeTag;
    }

    public final SafeTag[] b(int n8) {
        return new SafeTag[n8];
    }
}

