/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv.order.bean.GetPaynicornOrderStatusRespEntity;
import kotlin.jvm.internal.Intrinsics;

public final class GetPaynicornOrderStatusRespEntity$b
implements Parcelable.Creator {
    public final GetPaynicornOrderStatusRespEntity a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        GetPaynicornOrderStatusRespEntity getPaynicornOrderStatusRespEntity = new GetPaynicornOrderStatusRespEntity(string2, (String)object);
        return getPaynicornOrderStatusRespEntity;
    }

    public final GetPaynicornOrderStatusRespEntity[] b(int n8) {
        return new GetPaynicornOrderStatusRespEntity[n8];
    }
}

