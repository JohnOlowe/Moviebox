/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean.ugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.ugc.UGCFilterGrade;
import kotlin.jvm.internal.Intrinsics;

public final class UGCFilterGrade$a
implements Parcelable.Creator {
    public final UGCFilterGrade a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        UGCFilterGrade uGCFilterGrade = new UGCFilterGrade(string2, (String)object);
        return uGCFilterGrade;
    }

    public final UGCFilterGrade[] b(int n8) {
        return new UGCFilterGrade[n8];
    }
}

