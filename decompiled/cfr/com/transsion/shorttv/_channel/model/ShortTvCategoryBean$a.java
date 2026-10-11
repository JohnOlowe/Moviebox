/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv._channel.model.ShortTvCategoryBean;
import com.transsion.shorttv._channel.model.ShortTvCategoryItemBean;
import com.transsion.shorttv.bean.Pager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvCategoryBean$a
implements Parcelable.Creator {
    public final ShortTvCategoryBean a(Parcel object) {
        ShortTvCategoryBean shortTvCategoryBean;
        Serializable serializable;
        Serializable serializable2;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            serializable2 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            serializable = new ArrayList(n8);
            shortTvCategoryBean = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = ShortTvCategoryItemBean.CREATOR.createFromParcel((Parcel)object);
                ((ArrayList)serializable).add(t8);
            }
            serializable2 = serializable;
        }
        serializable = (Pager)((Parcel)object).readSerializable();
        object = ((Parcel)object).readString();
        shortTvCategoryBean = new ShortTvCategoryBean(string2, (List)((Object)serializable2), (Pager)serializable, (String)object);
        return shortTvCategoryBean;
    }

    public final ShortTvCategoryBean[] b(int n8) {
        return new ShortTvCategoryBean[n8];
    }
}

