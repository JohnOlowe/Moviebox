/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean;
import kotlin.jvm.internal.Intrinsics;

public final class ShowedTimesMemoryBean$a
implements Parcelable.Creator {
    public final ShowedTimesMemoryBean a(Parcel object) {
        Intrinsics.h(object, "parcel");
        int n8 = ((Parcel)object).readInt();
        object = ((Parcel)object).readString();
        ShowedTimesMemoryBean showedTimesMemoryBean = new ShowedTimesMemoryBean(n8, (String)object);
        return showedTimesMemoryBean;
    }

    public final ShowedTimesMemoryBean[] b(int n8) {
        return new ShowedTimesMemoryBean[n8];
    }
}

