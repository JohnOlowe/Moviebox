/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.tv.bean.Pager;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.home.tv.bean.TvChannelListDataBean;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class TvChannelListDataBean$a
implements Parcelable.Creator {
    public final TvChannelListDataBean a(Parcel object) {
        Object object2 = "parcel";
        Intrinsics.h(object, (String)object2);
        int n8 = ((Parcel)object).readInt();
        int n9 = 0;
        ArrayList arrayList = null;
        if (n8 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            object2 = Pager.CREATOR.createFromParcel((Parcel)object);
        }
        object2 = (Pager)object2;
        int n10 = ((Parcel)object).readInt();
        if (n10 != 0) {
            n9 = ((Parcel)object).readInt();
            ArrayList arrayList2 = new ArrayList(n9);
            for (int i8 = 0; i8 != n9; ++i8) {
                Object t8 = TvChannelItem.CREATOR.createFromParcel((Parcel)object);
                arrayList2.add(t8);
            }
            arrayList = arrayList2;
        }
        object = new TvChannelListDataBean((Pager)object2, arrayList);
        return object;
    }

    public final TvChannelListDataBean[] b(int n8) {
        return new TvChannelListDataBean[n8];
    }
}

