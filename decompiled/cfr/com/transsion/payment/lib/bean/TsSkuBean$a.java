/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.payment.lib.bean.SkuCategory;
import com.transsion.payment.lib.bean.TsSkuBean;
import kotlin.jvm.internal.Intrinsics;

public final class TsSkuBean$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final TsSkuBean a(Parcel parcel) {
        TsSkuBean tsSkuBean;
        void var9_10;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        int n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            Object var9_9 = null;
        } else {
            SkuCategory skuCategory = SkuCategory.valueOf(parcel.readString());
        }
        void var10_13 = var9_10;
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        TsSkuBean tsSkuBean2 = tsSkuBean;
        return new TsSkuBean(string2, string3, string4, string5, string6, (SkuCategory)var10_13, string7, string8, string9);
    }

    public final TsSkuBean[] b(int n8) {
        return new TsSkuBean[n8];
    }
}

