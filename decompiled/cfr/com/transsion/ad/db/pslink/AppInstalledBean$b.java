/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.pslink;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.db.pslink.AppInstalledBean;
import kotlin.jvm.internal.Intrinsics;

public final class AppInstalledBean$b
implements Parcelable.Creator {
    public final AppInstalledBean a(Parcel object) {
        AppInstalledBean appInstalledBean;
        Object object2;
        Object object3;
        Double d9;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        String string5 = ((Parcel)object).readString();
        String string6 = ((Parcel)object).readString();
        String string7 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        Double d10 = null;
        if (n8 == 0) {
            d9 = null;
        } else {
            double d11 = ((Parcel)object).readDouble();
            object3 = d11;
            d9 = object3;
        }
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object2 = null;
        } else {
            long l8 = ((Parcel)object).readLong();
            object2 = object3 = Long.valueOf(l8);
        }
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object = null;
        } else {
            long l9 = ((Parcel)object).readLong();
            object = l9;
        }
        object3 = appInstalledBean;
        d10 = d9;
        d9 = object2;
        object2 = object;
        appInstalledBean = new AppInstalledBean(string2, string3, string4, string5, string6, string7, d10, (Long)((Object)d9), (Long)object);
        return appInstalledBean;
    }

    public final AppInstalledBean[] b(int n8) {
        return new AppInstalledBean[n8];
    }
}

