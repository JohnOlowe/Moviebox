/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.Gif;
import kotlin.jvm.internal.Intrinsics;

public final class Gif$a
implements Parcelable.Creator {
    public final Gif a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        Gif gif = new Gif(string2, (String)object);
        return gif;
    }

    public final Gif[] b(int n8) {
        return new Gif[n8];
    }
}

