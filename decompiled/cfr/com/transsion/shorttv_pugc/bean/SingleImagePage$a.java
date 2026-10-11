/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.bean.Image;
import com.transsion.shorttv_pugc.bean.SingleImagePage;
import kotlin.jvm.internal.Intrinsics;

public final class SingleImagePage$a
implements Parcelable.Creator {
    public final SingleImagePage a(Parcel object) {
        Intrinsics.h(object, "parcel");
        Image image = (Image)((Parcel)object).readSerializable();
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        SingleImagePage singleImagePage = new SingleImagePage(image, string2, string3, (String)object);
        return singleImagePage;
    }

    public final SingleImagePage[] b(int n8) {
        return new SingleImagePage[n8];
    }
}

