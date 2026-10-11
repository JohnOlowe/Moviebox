/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv._channel.model.ShortTvCategoryItemBean;
import com.transsion.shorttv.bean.Subject;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvCategoryItemBean$a
implements Parcelable.Creator {
    public final ShortTvCategoryItemBean a(Parcel object) {
        Integer n8;
        Intrinsics.h(object, "parcel");
        int n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            n9 = 0;
            n8 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            n8 = n9;
        }
        String string2 = ((Parcel)object).readString();
        object = (Subject)((Parcel)object).readSerializable();
        ShortTvCategoryItemBean shortTvCategoryItemBean = new ShortTvCategoryItemBean(n8, string2, (Subject)object);
        return shortTvCategoryItemBean;
    }

    public final ShortTvCategoryItemBean[] b(int n8) {
        return new ShortTvCategoryItemBean[n8];
    }
}

