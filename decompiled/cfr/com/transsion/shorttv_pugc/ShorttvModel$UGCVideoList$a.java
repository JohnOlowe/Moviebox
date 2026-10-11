/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoList;
import com.transsion.shorttv_pugc.bean.Pager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ShorttvModel$UGCVideoList$a
implements Parcelable.Creator {
    public final ShorttvModel$UGCVideoList a(Parcel object) {
        ShorttvModel$UGCVideoList shorttvModel$UGCVideoList;
        String string2;
        Serializable serializable;
        Object object2 = "parcel";
        Intrinsics.h(object, (String)object2);
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            serializable = new ArrayList(n8);
            string2 = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                shorttvModel$UGCVideoList = ShorttvModel$UGCVideo.CREATOR.createFromParcel((Parcel)object);
                ((ArrayList)serializable).add(shorttvModel$UGCVideoList);
            }
            object2 = serializable;
        }
        serializable = (Pager)((Parcel)object).readSerializable();
        string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        shorttvModel$UGCVideoList = new ShorttvModel$UGCVideoList((List)object2, (Pager)serializable, string2, (String)object);
        return shorttvModel$UGCVideoList;
    }

    public final ShorttvModel$UGCVideoList[] b(int n8) {
        return new ShorttvModel$UGCVideoList[n8];
    }
}

