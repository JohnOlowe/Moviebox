/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.upload.bean.LoggerSwitchBean;
import kotlin.jvm.internal.Intrinsics;

public final class LoggerSwitchBean$a
implements Parcelable.Creator {
    public final LoggerSwitchBean a(Parcel object) {
        Intrinsics.h(object, "parcel");
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            boolean bl = false;
            object = null;
        } else {
            int n9 = ((Parcel)object).readInt();
            if (n9) {
                n9 = 1;
            } else {
                n9 = 0;
                object = null;
            }
            object = n9 != 0;
        }
        LoggerSwitchBean loggerSwitchBean = new LoggerSwitchBean((Boolean)object);
        return loggerSwitchBean;
    }

    public final LoggerSwitchBean[] b(int n8) {
        return new LoggerSwitchBean[n8];
    }
}

