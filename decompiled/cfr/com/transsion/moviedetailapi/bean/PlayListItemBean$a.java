/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.PlayListItemBean;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class PlayListItemBean$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final PlayListItemBean a(Parcel object) {
        void var6_13;
        String string2;
        ArrayList<Serializable> arrayList;
        float f9;
        String string3 = "parcel";
        Intrinsics.h(object, string3);
        String string4 = ((Parcel)object).readString();
        String string5 = ((Parcel)object).readString();
        String string6 = ((Parcel)object).readString();
        int bl = ((Parcel)object).readInt();
        if (bl == 0) {
            boolean bl2 = false;
            f9 = 0.0f;
            string3 = null;
            arrayList = null;
        } else {
            int n8 = ((Parcel)object).readInt();
            arrayList = new ArrayList<Serializable>(n8);
            string2 = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                Serializable serializable = ((Parcel)object).readSerializable();
                arrayList.add(serializable);
            }
        }
        string2 = ((Parcel)object).readString();
        int n9 = ((Parcel)object).readInt();
        boolean bl3 = true;
        float f10 = Float.MIN_VALUE;
        if (n9 != 0) {
            boolean bl4 = bl3;
            f9 = f10;
        } else {
            boolean bl5 = false;
            string3 = null;
            f9 = 0.0f;
        }
        String string7 = ((Parcel)object).readString();
        int n10 = ((Parcel)object).readInt();
        boolean bl6 = n10 != 0 ? bl3 : false;
        bl3 = var6_13;
        f10 = f9;
        object = new PlayListItemBean(string4, string5, string6, arrayList, string2, (boolean)var6_13, string7, bl6);
        return object;
    }

    public final PlayListItemBean[] b(int n8) {
        return new PlayListItemBean[n8];
    }
}

