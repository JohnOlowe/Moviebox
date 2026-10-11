/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.payment.lib.bean.CreateOrderReq;
import java.util.AbstractMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

public final class CreateOrderReq$a
implements Parcelable.Creator {
    public final CreateOrderReq a(Parcel object) {
        Object object2;
        Object object3 = "parcel";
        Intrinsics.h(object, (String)object3);
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        int n9 = n8 != 0 ? (n8 = 1) : 0;
        n8 = ((Parcel)object).readInt();
        LinkedHashMap linkedHashMap = null;
        if (n8 == 0) {
            object2 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object2 = new LinkedHashMap(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                String string4 = ((Parcel)object).readString();
                String string5 = ((Parcel)object).readString();
                ((AbstractMap)object2).put(string4, string5);
            }
        }
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object = null;
        } else {
            double d9 = ((Parcel)object).readDouble();
            object = d9;
        }
        linkedHashMap = object2;
        object2 = object;
        object3 = new CreateOrderReq(string2, string3, n9 != 0, linkedHashMap, (Double)object);
        return object3;
    }

    public final CreateOrderReq[] b(int n8) {
        return new CreateOrderReq[n8];
    }
}

