/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.Icon;
import kotlin.jvm.internal.Intrinsics;

public final class Icon$a
implements Parcelable.Creator {
    public final Icon a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        Icon icon = new Icon(string2, string3, string4, (String)object);
        return icon;
    }

    public final Icon[] b(int n8) {
        return new Icon[n8];
    }
}

