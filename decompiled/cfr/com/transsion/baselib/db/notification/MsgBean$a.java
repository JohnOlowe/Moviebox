/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.notification;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.notification.MsgBean;
import kotlin.jvm.internal.Intrinsics;

public final class MsgBean$a
implements Parcelable.Creator {
    /*
     * Enabled aggressive block sorting
     */
    public final MsgBean a(Parcel parcel) {
        Long l8;
        Intrinsics.h(parcel, "parcel");
        int n8 = parcel.readInt();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        int n9 = parcel.readInt();
        int n10 = 0;
        Long l9 = null;
        if (n9 == 0) {
            n9 = 0;
            l8 = null;
        } else {
            long l10 = parcel.readLong();
            l8 = l10;
        }
        int n11 = parcel.readInt();
        int n12 = parcel.readInt();
        if (n12 != 0) {
            long l11 = parcel.readLong();
            l9 = l11;
        }
        Long l12 = l9;
        n10 = parcel.readInt();
        boolean bl = true;
        float f9 = Float.MIN_VALUE;
        boolean bl2 = n10 != 0 ? bl : false;
        n10 = parcel.readInt();
        boolean bl3 = n10 != 0 ? bl : false;
        n10 = parcel.readInt();
        if (n10 == 0) {
            bl = false;
            f9 = 0.0f;
        }
        int n13 = parcel.readInt();
        n10 = n11;
        boolean bl4 = bl2;
        return new MsgBean(n8, string2, string3, string4, string5, string6, string7, string8, string9, l8, n11, l12, bl2, bl3, bl, n13);
    }

    public final MsgBean[] b(int n8) {
        return new MsgBean[n8];
    }
}

