/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv.order.bean.HttpErrorBodyBean;
import kotlin.jvm.internal.Intrinsics;

public final class HttpErrorBodyBean$b
implements Parcelable.Creator {
    public final HttpErrorBodyBean a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        HttpErrorBodyBean httpErrorBodyBean = new HttpErrorBodyBean(string2, string3, (String)object);
        return httpErrorBodyBean;
    }

    public final HttpErrorBodyBean[] b(int n8) {
        return new HttpErrorBodyBean[n8];
    }
}

