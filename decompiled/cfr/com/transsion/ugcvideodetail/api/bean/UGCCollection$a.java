/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class UGCCollection$a
implements Parcelable.Creator {
    /*
     * Enabled aggressive block sorting
     */
    public final UGCCollection a(Parcel object) {
        Object object2;
        ArrayList arrayList;
        Serializable serializable;
        Serializable serializable2;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        Serializable serializable3 = serializable2 = ((Parcel)object).readSerializable();
        serializable3 = (Cover)serializable2;
        Serializable serializable4 = serializable2 = ((Parcel)object).readSerializable();
        serializable4 = (Cover)serializable2;
        Serializable serializable5 = serializable2 = ((Parcel)object).readSerializable();
        serializable5 = (UGCVideoCreator)serializable2;
        String string5 = ((Parcel)object).readString();
        ArrayList<String> arrayList2 = ((Parcel)object).createStringArrayList();
        int n8 = ((Parcel)object).readInt();
        Object object3 = null;
        if (n8 == 0) {
            serializable = null;
        } else {
            n8 = ((Parcel)object).readInt();
            serializable = serializable2 = Integer.valueOf(n8);
        }
        String string6 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            n8 = ((Parcel)object).readInt();
            object3 = new ArrayList(n8);
            arrayList = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                object2 = ((Parcel)object).readSerializable();
                ((ArrayList)object3).add(object2);
            }
        }
        arrayList = object3;
        object2 = ((Parcel)object).readString();
        object3 = object;
        return new UGCCollection(string2, string3, string4, (Cover)serializable3, (Cover)serializable4, (UGCVideoCreator)serializable5, string5, arrayList2, (Integer)serializable, string6, arrayList, (String)object2);
    }

    public final UGCCollection[] b(int n8) {
        return new UGCCollection[n8];
    }
}

