/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.ShorttvModel$StreamInfo;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCollection;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCreator;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoHasTag;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoInteractiveInfo;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoResourceInfo;
import com.transsion.shorttv_pugc.bean.Cover;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ShorttvModel$UGCVideo$a
implements Parcelable.Creator {
    public final ShorttvModel$UGCVideo a(Parcel parcel) {
        ShorttvModel$UGCVideo shorttvModel$UGCVideo;
        ShorttvModel$UGCVideoCreator shorttvModel$UGCVideoCreator;
        ArrayList<Object> arrayList;
        Object object;
        int n8;
        Long l8;
        Long l9;
        String string2;
        Object object2;
        Parcel parcel2 = parcel;
        Object object3 = "parcel";
        Intrinsics.h(parcel, (String)object3);
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        int n9 = parcel.readInt();
        ArrayList<Object> arrayList2 = null;
        if (n9 == 0) {
            object2 = null;
        } else {
            n9 = parcel.readInt();
            object2 = new ArrayList(n9);
            string2 = null;
            for (int i8 = 0; i8 != n9; ++i8) {
                l9 = (Long)ShorttvModel$UGCVideoHasTag.CREATOR.createFromParcel(parcel2);
                ((ArrayList)object2).add(l9);
            }
        }
        object3 = (Cover)parcel.readSerializable();
        string2 = parcel.readString();
        int n10 = parcel.readInt();
        if (n10 == 0) {
            n10 = 0;
            l9 = null;
        } else {
            long l10 = parcel.readLong();
            l9 = l10;
        }
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        int n11 = parcel.readInt();
        if (n11 == 0) {
            n11 = 0;
            l8 = null;
        } else {
            long l11 = parcel.readLong();
            l8 = l11;
        }
        String string8 = parcel.readString();
        ArrayList<String> arrayList3 = parcel.createStringArrayList();
        ShorttvModel$UGCVideoCreator shorttvModel$UGCVideoCreator2 = (ShorttvModel$UGCVideoCreator)parcel.readSerializable();
        ShorttvModel$UGCVideoInteractiveInfo shorttvModel$UGCVideoInteractiveInfo = (ShorttvModel$UGCVideoInteractiveInfo)parcel.readSerializable();
        int n12 = parcel.readInt();
        if (n12 == 0) {
            n8 = 0;
            object = null;
        } else {
            object = ShorttvModel$UGCVideoCollection.CREATOR.createFromParcel(parcel2);
        }
        Object object4 = object;
        object4 = (ShorttvModel$UGCVideoCollection)object;
        Object object5 = parcel.readString();
        Object object6 = parcel.createStringArrayList();
        Object object7 = parcel.readString();
        Object object8 = object = parcel.readSerializable();
        object8 = (ShorttvModel$UGCVideoResourceInfo)object;
        String string9 = parcel.readString();
        int bl = parcel.readInt();
        n8 = parcel.readInt();
        boolean bl2 = true;
        float f9 = Float.MIN_VALUE;
        boolean bl3 = n8 != 0 ? bl2 : false;
        n8 = parcel.readInt();
        if (n8 == 0) {
            arrayList = null;
            shorttvModel$UGCVideoCreator = shorttvModel$UGCVideoCreator2;
        } else {
            n8 = parcel.readInt();
            arrayList2 = new ArrayList<Object>(n8);
            shorttvModel$UGCVideoCreator = shorttvModel$UGCVideoCreator2;
            shorttvModel$UGCVideoCreator2 = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                object = ShorttvModel$StreamInfo.CREATOR.createFromParcel(parcel2);
                arrayList2.add(object);
            }
            arrayList = arrayList2;
        }
        boolean bl4 = parcel.readInt();
        if (bl4) {
            bl4 = bl2;
            float f11 = f9;
        } else {
            bl4 = false;
            float f10 = 0.0f;
            parcel2 = null;
        }
        object = shorttvModel$UGCVideo;
        arrayList2 = object2;
        object2 = object3;
        shorttvModel$UGCVideoCreator2 = shorttvModel$UGCVideoCreator;
        ShorttvModel$UGCVideoCollection shorttvModel$UGCVideoCollection = object4;
        object4 = object5;
        object5 = object6;
        object6 = object7;
        object7 = object8;
        object8 = string9;
        int n13 = bl;
        boolean bl5 = bl3;
        bl3 = bl4;
        shorttvModel$UGCVideo = new ShorttvModel$UGCVideo(string3, string4, string5, arrayList2, (Cover)object3, string2, l9, string6, string7, l8, string8, arrayList3, shorttvModel$UGCVideoCreator, shorttvModel$UGCVideoInteractiveInfo, shorttvModel$UGCVideoCollection, (String)object4, (List)object5, (String)object6, (ShorttvModel$UGCVideoResourceInfo)object7, string9, n13, bl5, arrayList, bl4);
        return shorttvModel$UGCVideo;
    }

    public final ShorttvModel$UGCVideo[] b(int n8) {
        return new ShorttvModel$UGCVideo[n8];
    }
}

