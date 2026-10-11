/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.SecondTab;
import kotlin.jvm.internal.Intrinsics;

public final class SecondTab$a
implements Parcelable.Creator {
    public final SecondTab a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        SecondTab secondTab = new SecondTab(string2, (String)object);
        return secondTab;
    }

    public final SecondTab[] b(int n8) {
        return new SecondTab[n8];
    }
}

