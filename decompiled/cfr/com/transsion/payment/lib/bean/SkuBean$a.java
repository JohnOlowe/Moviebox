/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.payment.lib.bean.SkuBean;
import com.transsion.payment.lib.bean.SkuCategory;
import kotlin.jvm.internal.Intrinsics;

public final class SkuBean$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final SkuBean a(Parcel parcel) {
        SkuBean skuBean;
        void var10_11;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        int n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            Object var10_10 = null;
        } else {
            SkuCategory skuCategory = SkuCategory.valueOf(parcel.readString());
        }
        void var11_14 = var10_11;
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        SkuBean skuBean2 = skuBean;
        return new SkuBean(string2, string3, string4, string5, string6, string7, (SkuCategory)var11_14, string8, string9);
    }

    public final SkuBean[] b(int n8) {
        return new SkuBean[n8];
    }
}

