/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.payment.lib.bean.CreateOrderRes;
import com.transsion.payment.lib.bean.PrePayInfo;
import kotlin.jvm.internal.Intrinsics;

public final class CreateOrderRes$a
implements Parcelable.Creator {
    public final CreateOrderRes a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object = null;
        } else {
            Parcelable.Creator creator = PrePayInfo.CREATOR;
            object = creator.createFromParcel((Parcel)object);
        }
        object = (PrePayInfo)object;
        CreateOrderRes createOrderRes = new CreateOrderRes(string2, string3, string4, (PrePayInfo)object);
        return createOrderRes;
    }

    public final CreateOrderRes[] b(int n8) {
        return new CreateOrderRes[n8];
    }
}

