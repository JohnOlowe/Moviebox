/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.CtxAttributeConfig;
import com.transsion.ad.monopoly.model.MbAdImage;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class AdPlans$a
implements Parcelable.Creator {
    public final AdPlans a(Parcel parcel) {
        boolean bl;
        Serializable serializable;
        Serializable serializable2;
        boolean bl2;
        boolean bl3;
        float f9;
        Object object;
        Object object2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Object object3 = parcel;
        ArrayList<ArrayList<Object>> arrayList4 = "parcel";
        Intrinsics.h(parcel, (String)((Object)arrayList4));
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        int bl4 = parcel.readInt();
        if (bl4 == 0) {
            arrayList3 = null;
        } else {
            int n8 = parcel.readInt();
            arrayList3 = arrayList4 = Integer.valueOf(n8);
        }
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        int n9 = parcel.readInt();
        if (n9 == 0) {
            arrayList2 = null;
        } else {
            int n10 = parcel.readInt();
            arrayList2 = arrayList4 = Integer.valueOf(n10);
        }
        String string7 = parcel.readString();
        ArrayList<String> arrayList5 = parcel.createStringArrayList();
        int n11 = parcel.readInt();
        if (n11 == 0) {
            arrayList = null;
        } else {
            int n12 = parcel.readInt();
            arrayList = arrayList4 = Integer.valueOf(n12);
        }
        ArrayList<String> arrayList6 = parcel.createStringArrayList();
        ArrayList<String> arrayList7 = parcel.createStringArrayList();
        ArrayList<String> arrayList8 = parcel.createStringArrayList();
        ArrayList<String> arrayList9 = parcel.createStringArrayList();
        ArrayList<String> arrayList10 = parcel.createStringArrayList();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        String string10 = parcel.readString();
        String string11 = parcel.readString();
        int n13 = parcel.readInt();
        if (n13 == 0) {
            object2 = arrayList8;
            boolean bl5 = false;
            arrayList4 = null;
        } else {
            boolean bl6 = parcel.readInt();
            object = new ArrayList(bl6 ? 1 : 0);
            object2 = arrayList8;
            arrayList8 = null;
            f9 = 0.0f;
            for (bl3 = false; bl3 != bl6; bl3 += 1) {
                arrayList4 = AdMaterialList.CREATOR.createFromParcel((Parcel)object3);
                ((ArrayList)object).add(arrayList4);
            }
            arrayList4 = object;
        }
        String string12 = parcel.readString();
        String string13 = parcel.readString();
        String string14 = parcel.readString();
        String string15 = parcel.readString();
        String string16 = parcel.readString();
        Object object4 = parcel.readString();
        String string17 = parcel.readString();
        int n14 = parcel.readInt();
        if (n14 == 0) {
            n14 = 0;
            object = null;
        } else {
            object = CtxAttributeConfig.CREATOR.createFromParcel((Parcel)object3);
        }
        Object object5 = object;
        object5 = (CtxAttributeConfig)object;
        String string18 = parcel.readString();
        String string19 = parcel.readString();
        Object object6 = parcel.readString();
        String string20 = parcel.readString();
        n14 = parcel.readInt();
        if (n14 == 0) {
            n14 = 0;
            object = null;
        } else {
            object = MbAdImage.CREATOR.createFromParcel((Parcel)object3);
        }
        Serializable serializable3 = object;
        serializable3 = (MbAdImage)object;
        Object object7 = parcel.readString();
        n14 = parcel.readInt();
        if (n14 == 0) {
            bl2 = false;
            serializable2 = null;
        } else {
            double d9 = parcel.readDouble();
            object = d9;
            serializable2 = object;
        }
        n14 = parcel.readInt();
        if (n14 == 0) {
            serializable = null;
        } else {
            long l8 = parcel.readLong();
            object = l8;
            serializable = object;
        }
        n14 = parcel.readInt();
        bl3 = true;
        f9 = Float.MIN_VALUE;
        boolean bl7 = n14 != 0 ? bl3 : false;
        n14 = parcel.readInt();
        boolean bl8 = n14 != 0 ? bl3 : false;
        n14 = parcel.readInt();
        if (n14 != 0) {
            bl = bl3;
            float f10 = f9;
        } else {
            bl = false;
            float f11 = 0.0f;
        }
        String string21 = parcel.readString();
        object = object3;
        arrayList8 = object2;
        String string22 = string12;
        object2 = string13;
        string12 = string14;
        string13 = string15;
        string14 = string16;
        string15 = object4;
        string16 = string17;
        object4 = object5;
        string17 = string18;
        object5 = string19;
        string18 = object6;
        string19 = string20;
        object6 = serializable3;
        string20 = object7;
        serializable3 = serializable2;
        object7 = serializable;
        bl2 = bl7;
        bl7 = bl;
        object3 = new AdPlans(string2, string3, (Integer)((Object)arrayList3), string4, string5, string6, (Integer)((Object)arrayList2), string7, arrayList5, (Integer)((Object)arrayList), arrayList6, arrayList7, arrayList8, arrayList9, arrayList10, string8, string9, string10, string11, arrayList4, string22, (String)object2, string12, string13, string14, string15, string16, (CtxAttributeConfig)object4, string17, (String)object5, string18, string19, (MbAdImage)object6, string20, (Double)serializable2, (Long)serializable, bl2, bl8, bl, string21);
        return object3;
    }

    public final AdPlans[] b(int n8) {
        return new AdPlans[n8];
    }
}

