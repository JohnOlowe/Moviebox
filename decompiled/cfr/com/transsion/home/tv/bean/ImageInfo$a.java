/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.tv.bean.ImageInfo;
import kotlin.jvm.internal.Intrinsics;

public final class ImageInfo$a
implements Parcelable.Creator {
    public final ImageInfo a(Parcel object) {
        ImageInfo imageInfo;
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
        Object object4 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        object3 = imageInfo;
        n11 = n9;
        n9 = n8;
        n8 = object2;
        object2 = string4;
        string4 = string5;
        string5 = object4;
        object4 = object;
        imageInfo = new ImageInfo(string2, string3, n11, n9, n8, (String)object2, string4, string5, (String)object);
        return imageInfo;
    }

    public final ImageInfo[] b(int n8) {
        return new ImageInfo[n8];
    }
}

