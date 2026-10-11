/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv._channel.model.ShortTvPlayListResp;
import com.transsion.shorttv.bean.Pager;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvPlayListResp$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final ShortTvPlayListResp a(Parcel object) {
        Object object2;
        Object object3;
        ArrayList<Object> arrayList;
        ArrayList<Object> arrayList2;
        Serializable serializable;
        Intrinsics.h(object, "parcel");
        Serializable serializable2 = serializable = ((Parcel)object).readSerializable();
        serializable2 = (Pager)serializable;
        int bl = ((Parcel)object).readInt();
        int n8 = 0;
        int n9 = 0;
        if (bl == 0) {
            boolean bl2 = false;
            serializable = null;
        } else {
            void var4_9;
            int n10 = ((Parcel)object).readInt();
            if (n10 != 0) {
                boolean bl3 = true;
            } else {
                boolean bl4 = false;
                serializable = null;
            }
            serializable = Boolean.valueOf((boolean)var4_9);
        }
        int n11 = ((Parcel)object).readInt();
        if (n11 == 0) {
            n11 = 0;
            arrayList2 = null;
        } else {
            n11 = ((Parcel)object).readInt();
            arrayList = new ArrayList<Object>(n11);
            object3 = null;
            for (int i8 = 0; i8 != n11; ++i8) {
                object2 = ((Parcel)object).readSerializable();
                arrayList.add(object2);
            }
            arrayList2 = arrayList;
        }
        int n12 = ((Parcel)object).readInt();
        if (n12 == 0) {
            n12 = 0;
            arrayList = null;
        } else {
            n9 = ((Parcel)object).readInt();
            arrayList = new ArrayList<Object>(n9);
            while (n8 != n9) {
                object3 = ((Parcel)object).readSerializable();
                arrayList.add(object3);
                ++n8;
            }
        }
        object3 = ((Parcel)object).readString();
        object2 = ((Parcel)object).readString();
        object = new ShortTvPlayListResp((Pager)serializable2, (Boolean)serializable, arrayList2, arrayList, (String)object3, (String)object2);
        return object;
    }

    public final ShortTvPlayListResp[] b(int n8) {
        return new ShortTvPlayListResp[n8];
    }
}

