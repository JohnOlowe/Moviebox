/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.payment.lib.bean.SkuPartBean;
import kotlin.jvm.internal.Intrinsics;

public final class SkuPartBean$a
implements Parcelable.Creator {
    public final SkuPartBean a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        SkuPartBean skuPartBean = new SkuPartBean(string2, (String)object);
        return skuPartBean;
    }

    public final SkuPartBean[] b(int n8) {
        return new SkuPartBean[n8];
    }
}

