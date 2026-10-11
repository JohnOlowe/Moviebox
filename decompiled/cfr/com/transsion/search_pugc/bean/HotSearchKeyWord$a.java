/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.HotSearchKeyWord;
import kotlin.jvm.internal.Intrinsics;

public final class HotSearchKeyWord$a
implements Parcelable.Creator {
    public final HotSearchKeyWord a(Parcel object) {
        Intrinsics.h(object, "parcel");
        object = ((Parcel)object).readString();
        HotSearchKeyWord hotSearchKeyWord = new HotSearchKeyWord((String)object);
        return hotSearchKeyWord;
    }

    public final HotSearchKeyWord[] b(int n8) {
        return new HotSearchKeyWord[n8];
    }
}

