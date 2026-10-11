/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PlayListBean;
import com.transsion.moviedetailapi.bean.PlayListItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class PlayListBean$a
implements Parcelable.Creator {
    public final PlayListBean a(Parcel object) {
        PlayListBean playListBean;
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
            playListBean = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = PlayListItem.CREATOR.createFromParcel((Parcel)object);
                ((ArrayList)serializable).add(t8);
            }
            object2 = serializable;
        }
        serializable = (Pager)((Parcel)object).readSerializable();
        object = ((Parcel)object).readString();
        playListBean = new PlayListBean((List)object2, (Pager)serializable, (String)object);
        return playListBean;
    }

    public final PlayListBean[] b(int n8) {
        return new PlayListBean[n8];
    }
}

