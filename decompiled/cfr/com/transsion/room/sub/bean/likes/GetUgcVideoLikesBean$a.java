/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.likes;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.likes.GetUgcVideoLikesBean;
import com.transsion.room.sub.bean.likes.PagerInfoLikes;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class GetUgcVideoLikesBean$a
implements Parcelable.Creator {
    public final GetUgcVideoLikesBean a(Parcel object) {
        Intrinsics.h(object, "parcel");
        PagerInfoLikes pagerInfoLikes = (PagerInfoLikes)PagerInfoLikes.CREATOR.createFromParcel((Parcel)object);
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object = null;
        } else {
            n8 = ((Parcel)object).readInt();
            ArrayList<Serializable> arrayList = new ArrayList<Serializable>(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                Serializable serializable = ((Parcel)object).readSerializable();
                arrayList.add(serializable);
            }
            object = arrayList;
        }
        GetUgcVideoLikesBean getUgcVideoLikesBean2 = new GetUgcVideoLikesBean(pagerInfoLikes, (List)object);
        return getUgcVideoLikesBean2;
    }

    public final GetUgcVideoLikesBean[] b(int n8) {
        return new GetUgcVideoLikesBean[n8];
    }
}

