/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.payment.lib.bean.CheckPaymentBean;
import kotlin.jvm.internal.Intrinsics;

public final class CheckPaymentBean$a
implements Parcelable.Creator {
    public final CheckPaymentBean a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        CheckPaymentBean checkPaymentBean = new CheckPaymentBean(string2, (String)object);
        return checkPaymentBean;
    }

    public final CheckPaymentBean[] b(int n8) {
        return new CheckPaymentBean[n8];
    }
}

