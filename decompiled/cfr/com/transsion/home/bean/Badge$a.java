/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.Badge;
import kotlin.jvm.internal.Intrinsics;

public final class Badge$a
implements Parcelable.Creator {
    public final Badge a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        Badge badge = new Badge(string2, (String)object);
        return badge;
    }

    public final Badge[] b(int n8) {
        return new Badge[n8];
    }
}

