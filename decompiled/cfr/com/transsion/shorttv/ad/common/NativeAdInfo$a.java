/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv.ad.common.NativeAdInfo;
import kotlin.jvm.internal.Intrinsics;

public final class NativeAdInfo$a
implements Parcelable.Creator {
    public final NativeAdInfo a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        NativeAdInfo nativeAdInfo = new NativeAdInfo(string2, string3, (String)object);
        return nativeAdInfo;
    }

    public final NativeAdInfo[] b(int n8) {
        return new NativeAdInfo[n8];
    }
}

