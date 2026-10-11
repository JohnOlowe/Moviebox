/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoHasTag;
import kotlin.jvm.internal.Intrinsics;

public final class ShorttvModel$UGCVideoHasTag$a
implements Parcelable.Creator {
    public final ShorttvModel$UGCVideoHasTag a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        ShorttvModel$UGCVideoHasTag shorttvModel$UGCVideoHasTag = new ShorttvModel$UGCVideoHasTag(string2, string3, string4, (String)object);
        return shorttvModel$UGCVideoHasTag;
    }

    public final ShorttvModel$UGCVideoHasTag[] b(int n8) {
        return new ShorttvModel$UGCVideoHasTag[n8];
    }
}

