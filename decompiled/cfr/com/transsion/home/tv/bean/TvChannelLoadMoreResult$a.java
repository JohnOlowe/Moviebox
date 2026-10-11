/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.tv.bean.TvChannelLoadMoreResult;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class TvChannelLoadMoreResult$a
implements Parcelable.Creator {
    public final TvChannelLoadMoreResult a(Parcel object) {
        String string2 = "parcel";
        Intrinsics.h(object, string2);
        int n8 = ((Parcel)object).readInt();
        ArrayList arrayList = new ArrayList(n8);
        boolean bl = false;
        for (int i8 = 0; i8 != n8; ++i8) {
            Object t8 = OperateItem.CREATOR.createFromParcel((Parcel)object);
            arrayList.add(t8);
        }
        int n9 = ((Parcel)object).readInt();
        if (n9 != 0) {
            bl = true;
        }
        object = new TvChannelLoadMoreResult(arrayList, bl);
        return object;
    }

    public final TvChannelLoadMoreResult[] b(int n8) {
        return new TvChannelLoadMoreResult[n8];
    }
}

