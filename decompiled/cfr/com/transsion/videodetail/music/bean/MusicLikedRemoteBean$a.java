/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.videodetail.music.bean.MusicLikedRemoteBean;
import com.transsion.videodetail.music.bean.MusicLikedRemoteItemBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class MusicLikedRemoteBean$a
implements Parcelable.Creator {
    public final MusicLikedRemoteBean a(Parcel object) {
        Object object2;
        Object object3 = "parcel";
        Intrinsics.h(object, (String)object3);
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object3 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object2 = new ArrayList(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = MusicLikedRemoteItemBean.CREATOR.createFromParcel((Parcel)object);
                ((ArrayList)object2).add(t8);
            }
            object3 = object2;
        }
        object = (Pager)((Parcel)object).readSerializable();
        object2 = new MusicLikedRemoteBean((List)object3, (Pager)object);
        return object2;
    }

    public final MusicLikedRemoteBean[] b(int n8) {
        return new MusicLikedRemoteBean[n8];
    }
}

