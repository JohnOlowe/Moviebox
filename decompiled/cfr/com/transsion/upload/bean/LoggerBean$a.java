/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.upload.bean.LoggerBean;
import kotlin.jvm.internal.Intrinsics;

public final class LoggerBean$a
implements Parcelable.Creator {
    public final LoggerBean a(Parcel object) {
        Intrinsics.h(object, "parcel");
        object = ((Parcel)object).readString();
        LoggerBean loggerBean = new LoggerBean((String)object);
        return loggerBean;
    }

    public final LoggerBean[] b(int n8) {
        return new LoggerBean[n8];
    }
}

