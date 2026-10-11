/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.ThreeInOnePopupTitle;
import kotlin.jvm.internal.Intrinsics;

public final class ThreeInOnePopupTitle$a
implements Parcelable.Creator {
    public final ThreeInOnePopupTitle a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        ThreeInOnePopupTitle threeInOnePopupTitle = new ThreeInOnePopupTitle(string2, (String)object);
        return threeInOnePopupTitle;
    }

    public final ThreeInOnePopupTitle[] b(int n8) {
        return new ThreeInOnePopupTitle[n8];
    }
}

