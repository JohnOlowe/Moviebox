/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.notification;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.notification.PermanentMsgBean;
import kotlin.jvm.internal.Intrinsics;

public final class PermanentMsgBean$a
implements Parcelable.Creator {
    public final PermanentMsgBean a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        int n8 = parcel.readInt();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        PermanentMsgBean permanentMsgBean = new PermanentMsgBean(n8, string2, string3, string4, string5, string6, string7);
        return permanentMsgBean;
    }

    public final PermanentMsgBean[] b(int n8) {
        return new PermanentMsgBean[n8];
    }
}

