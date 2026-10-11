/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.tv.bean.TvChannelRefreshResult;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class TvChannelRefreshResult$a
implements Parcelable.Creator {
    public final TvChannelRefreshResult a(Parcel object) {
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
        object = new TvChannelRefreshResult(arrayList, bl);
        return object;
    }

    public final TvChannelRefreshResult[] b(int n8) {
        return new TvChannelRefreshResult[n8];
    }
}

