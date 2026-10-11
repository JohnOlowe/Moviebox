/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVerticalRank$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final UGCVerticalRank a(Parcel object) {
        ArrayList<Serializable> arrayList;
        Serializable serializable;
        Serializable serializable2;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        Serializable serializable3 = serializable2 = ((Parcel)object).readSerializable();
        serializable3 = (Cover)serializable2;
        String string5 = ((Parcel)object).readString();
        int bl = ((Parcel)object).readInt();
        int n8 = 0;
        if (bl == 0) {
            serializable = null;
        } else {
            int n9 = ((Parcel)object).readInt();
            serializable = serializable2 = Integer.valueOf(n9);
        }
        int n10 = ((Parcel)object).readInt();
        int n11 = 0;
        if (n10 == 0) {
            boolean bl2 = false;
            serializable2 = null;
        } else {
            void var8_15;
            int n12 = ((Parcel)object).readInt();
            if (n12 != 0) {
                boolean bl3 = true;
            } else {
                boolean bl4 = false;
                serializable2 = null;
            }
            serializable2 = Boolean.valueOf((boolean)var8_15);
        }
        int n13 = ((Parcel)object).readInt();
        if (n13 == 0) {
            n13 = 0;
            arrayList = null;
        } else {
            n8 = ((Parcel)object).readInt();
            arrayList = new ArrayList<Serializable>(n8);
            while (n11 != n8) {
                Serializable serializable4 = ((Parcel)object).readSerializable();
                arrayList.add(serializable4);
                ++n11;
            }
        }
        object = new UGCVerticalRank(string2, string3, string4, (Cover)serializable3, string5, (Integer)serializable, (Boolean)serializable2, arrayList);
        return object;
    }

    public final UGCVerticalRank[] b(int n8) {
        return new UGCVerticalRank[n8];
    }
}

