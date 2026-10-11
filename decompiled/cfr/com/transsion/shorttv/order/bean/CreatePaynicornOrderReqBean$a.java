/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv.order.EnumPayChannel;
import com.transsion.shorttv.order.bean.CreatePaynicornOrderReqBean;
import java.util.AbstractMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

public final class CreatePaynicornOrderReqBean$a
implements Parcelable.Creator {
    public final CreatePaynicornOrderReqBean a(Parcel object) {
        boolean bl;
        Object object2;
        boolean bl2;
        LinkedHashMap<String, String> linkedHashMap;
        String string2 = "parcel";
        Intrinsics.h(object, string2);
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        String string5 = ((Parcel)object).readString();
        String string6 = ((Parcel)object).readString();
        String string7 = ((Parcel)object).readString();
        String string8 = ((Parcel)object).readString();
        int bl22 = ((Parcel)object).readInt();
        if (bl22 == 0) {
            boolean bl3 = false;
            string2 = null;
            linkedHashMap = null;
        } else {
            boolean bl4 = ((Parcel)object).readInt();
            linkedHashMap = new LinkedHashMap<String, String>(bl4 ? 1 : 0);
            for (bl2 = false; bl2 != bl4; bl2 += 1) {
                object2 = ((Parcel)object).readString();
                String string9 = ((Parcel)object).readString();
                ((AbstractMap)linkedHashMap).put(object2, string9);
            }
        }
        int n8 = ((Parcel)object).readInt();
        bl2 = n8 != 0 ? (bl = true) : false;
        object2 = EnumPayChannel.valueOf(((Parcel)object).readString());
        object = new CreatePaynicornOrderReqBean(string3, string4, string5, string6, string7, string8, linkedHashMap, bl2, (EnumPayChannel)((Object)object2));
        return object;
    }

    public final CreatePaynicornOrderReqBean[] b(int n8) {
        return new CreatePaynicornOrderReqBean[n8];
    }
}

