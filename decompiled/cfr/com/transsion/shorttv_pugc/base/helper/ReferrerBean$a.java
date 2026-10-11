/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.helper;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.base.helper.ReferrerBean;
import kotlin.jvm.internal.Intrinsics;

public final class ReferrerBean$a
implements Parcelable.Creator {
    public final ReferrerBean a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        ReferrerBean referrerBean = new ReferrerBean(string2, string3, string4, string5, string6);
        return referrerBean;
    }

    public final ReferrerBean[] b(int n8) {
        return new ReferrerBean[n8];
    }
}

