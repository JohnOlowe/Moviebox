/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean.ugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.ugc.UGCFilterItem;
import kotlin.jvm.internal.Intrinsics;

public final class UGCFilterItem$a
implements Parcelable.Creator {
    public final UGCFilterItem a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        String string5 = ((Parcel)object).readString();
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
        UGCFilterItem uGCFilterItem = new UGCFilterItem(string2, string3, string4, string5, (Boolean)object);
        return uGCFilterItem;
    }

    public final UGCFilterItem[] b(int n8) {
        return new UGCFilterItem[n8];
    }
}

