/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.Text;
import kotlin.jvm.internal.Intrinsics;

public final class Text$a
implements Parcelable.Creator {
    public final Text a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        Text text = new Text(string2, (String)object);
        return text;
    }

    public final Text[] b(int n8) {
        return new Text[n8];
    }
}

