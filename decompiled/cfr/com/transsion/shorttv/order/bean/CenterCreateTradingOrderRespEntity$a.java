/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv.order.bean.CenterCreateTradingOrderRespEntity;
import com.transsion.shorttv.order.bean.PrePayInfoBean;
import kotlin.jvm.internal.Intrinsics;

public final class CenterCreateTradingOrderRespEntity$a
implements Parcelable.Creator {
    public final CenterCreateTradingOrderRespEntity a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object = null;
        } else {
            Parcelable.Creator creator = PrePayInfoBean.CREATOR;
            object = creator.createFromParcel((Parcel)object);
        }
        object = (PrePayInfoBean)object;
        CenterCreateTradingOrderRespEntity centerCreateTradingOrderRespEntity = new CenterCreateTradingOrderRespEntity(string2, string3, string4, (PrePayInfoBean)object);
        return centerCreateTradingOrderRespEntity;
    }

    public final CenterCreateTradingOrderRespEntity[] b(int n8) {
        return new CenterCreateTradingOrderRespEntity[n8];
    }
}

