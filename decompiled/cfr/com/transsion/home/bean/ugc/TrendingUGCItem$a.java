/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean.ugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.ugc.TrendingUGCItem;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.jvm.internal.Intrinsics;

public final class TrendingUGCItem$a
implements Parcelable.Creator {
    public final TrendingUGCItem a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        UGCVideo uGCVideo = (UGCVideo)((Parcel)object).readSerializable();
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object = null;
        } else {
            Parcelable.Creator creator = OperateItem.CREATOR;
            object = creator.createFromParcel((Parcel)object);
        }
        object = (OperateItem)object;
        TrendingUGCItem trendingUGCItem = new TrendingUGCItem(string2, uGCVideo, (OperateItem)object);
        return trendingUGCItem;
    }

    public final TrendingUGCItem[] b(int n8) {
        return new TrendingUGCItem[n8];
    }
}

