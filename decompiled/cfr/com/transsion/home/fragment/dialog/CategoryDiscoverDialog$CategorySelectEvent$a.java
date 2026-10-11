/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.dialog;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.fragment.dialog.CategoryDiscoverDialog$CategorySelectEvent;
import kotlin.jvm.internal.Intrinsics;

public final class CategoryDiscoverDialog$CategorySelectEvent$a
implements Parcelable.Creator {
    public final CategoryDiscoverDialog$CategorySelectEvent a(Parcel object) {
        Intrinsics.h(object, "parcel");
        object = ((Parcel)object).readString();
        CategoryDiscoverDialog$CategorySelectEvent categoryDiscoverDialog$CategorySelectEvent = new CategoryDiscoverDialog$CategorySelectEvent((String)object);
        return categoryDiscoverDialog$CategorySelectEvent;
    }

    public final CategoryDiscoverDialog$CategorySelectEvent[] b(int n8) {
        return new CategoryDiscoverDialog$CategorySelectEvent[n8];
    }
}

