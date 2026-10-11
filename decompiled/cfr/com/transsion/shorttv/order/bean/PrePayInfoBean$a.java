/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv.order.bean.PrePayInfoBean;
import kotlin.jvm.internal.Intrinsics;

public final class PrePayInfoBean$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final PrePayInfoBean a(Parcel object) {
        PrePayInfoBean prePayInfoBean;
        Object object2;
        Object object3;
        Object object4;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        int bl = ((Parcel)object).readInt();
        Double d9 = null;
        if (bl == 0) {
            object4 = null;
        } else {
            double d10 = ((Parcel)object).readDouble();
            object4 = object3 = Double.valueOf(d10);
        }
        String string5 = ((Parcel)object).readString();
        Object object5 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object2 = null;
        } else {
            void var6_11;
            int n9 = ((Parcel)object).readInt();
            if (n9 != 0) {
                boolean bl2 = true;
            } else {
                boolean bl3 = false;
                object3 = null;
            }
            object2 = object3 = Boolean.valueOf((boolean)var6_11);
        }
        Object object6 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        object3 = prePayInfoBean;
        d9 = object4;
        object4 = string5;
        string5 = object5;
        object5 = object2;
        object2 = object6;
        object6 = object;
        prePayInfoBean = new PrePayInfoBean(string2, string3, string4, d9, (String)object4, string5, (Boolean)object5, (String)object2, (String)object);
        return prePayInfoBean;
    }

    public final PrePayInfoBean[] b(int n8) {
        return new PrePayInfoBean[n8];
    }
}

