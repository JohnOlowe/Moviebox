/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.monopoly.model.MbAdImage;
import kotlin.jvm.internal.Intrinsics;

public final class MbAdImage$a
implements Parcelable.Creator {
    public final MbAdImage a(Parcel object) {
        MbAdImage mbAdImage;
        Object object2;
        Integer n8;
        Object object3;
        Integer n9;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        int n10 = ((Parcel)object).readInt();
        Integer n11 = null;
        if (n10 == 0) {
            n9 = null;
        } else {
            n10 = ((Parcel)object).readInt();
            object3 = n10;
            n9 = object3;
        }
        n10 = ((Parcel)object).readInt();
        if (n10 == 0) {
            n8 = null;
        } else {
            n10 = ((Parcel)object).readInt();
            object3 = n10;
            n8 = object3;
        }
        n10 = ((Parcel)object).readInt();
        if (n10 == 0) {
            object2 = null;
        } else {
            n10 = ((Parcel)object).readInt();
            object2 = object3 = Integer.valueOf(n10);
        }
        String string4 = ((Parcel)object).readString();
        String string5 = ((Parcel)object).readString();
        String string6 = ((Parcel)object).readString();
        String string7 = ((Parcel)object).readString();
        String string8 = ((Parcel)object).readString();
        Object object4 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        object3 = mbAdImage;
        n11 = n9;
        n9 = n8;
        n8 = object2;
        object2 = string4;
        string4 = string5;
        string5 = string6;
        string6 = string7;
        string7 = string8;
        string8 = object4;
        object4 = object;
        mbAdImage = new MbAdImage(string2, string3, n11, n9, n8, (String)object2, string4, string5, string6, string7, string8, (String)object);
        return mbAdImage;
    }

    public final MbAdImage[] b(int n8) {
        return new MbAdImage[n8];
    }
}

