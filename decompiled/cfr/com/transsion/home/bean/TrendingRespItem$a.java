/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.DisplayMeta;
import com.transsion.home.bean.TrendingRespItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import kotlin.jvm.internal.Intrinsics;

public final class TrendingRespItem$a
implements Parcelable.Creator {
    public final TrendingRespItem a(Parcel object) {
        Integer n8;
        Intrinsics.h(object, "parcel");
        int n9 = ((Parcel)object).readInt();
        DisplayMeta displayMeta = null;
        if (n9 == 0) {
            n9 = 0;
            n8 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            n8 = n9;
        }
        Subject subject = (Subject)((Parcel)object).readSerializable();
        int n10 = ((Parcel)object).readInt();
        if (n10 != 0) {
            displayMeta = DisplayMeta.CREATOR.createFromParcel((Parcel)object);
        }
        displayMeta = displayMeta;
        ClassLoader classLoader = TrendingRespItem.class.getClassLoader();
        object = (UGCContent)((Parcel)object).readParcelable(classLoader);
        TrendingRespItem trendingRespItem = new TrendingRespItem(n8, subject, displayMeta, (UGCContent)object);
        return trendingRespItem;
    }

    public final TrendingRespItem[] b(int n8) {
        return new TrendingRespItem[n8];
    }
}

