/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.tv.bean.Pager;
import kotlin.jvm.internal.Intrinsics;

public final class Pager$a
implements Parcelable.Creator {
    public final Pager a(Parcel object) {
        Pager pager;
        Object object2;
        Object object3;
        Object object4;
        Intrinsics.h(object, "parcel");
        int n8 = ((Parcel)object).readInt();
        Boolean bl = null;
        if (n8 == 0) {
            object4 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            if (n8 != 0) {
                n8 = 1;
            } else {
                n8 = 0;
                object3 = null;
            }
            object4 = object3 = Boolean.valueOf(n8 != 0);
        }
        String string2 = ((Parcel)object).readString();
        Object object5 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object2 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object2 = object3 = Integer.valueOf(n8);
        }
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            boolean bl2 = false;
            object = null;
        } else {
            int n9 = ((Parcel)object).readInt();
            object = n9;
        }
        object3 = pager;
        bl = object4;
        object4 = string2;
        string2 = object5;
        object5 = object2;
        object2 = object;
        pager = new Pager(bl, (String)object4, string2, (Integer)object5, (Integer)object);
        return pager;
    }

    public final Pager[] b(int n8) {
        return new Pager[n8];
    }
}

