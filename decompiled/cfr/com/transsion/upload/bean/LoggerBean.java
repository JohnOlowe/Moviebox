/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.upload.bean.LoggerBean$a;
import kotlin.jvm.internal.Intrinsics;

public final class LoggerBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String logId;

    static {
        LoggerBean$a loggerBean$a = new LoggerBean$a();
        CREATOR = loggerBean$a;
    }

    public LoggerBean(String string2) {
        this.logId = string2;
    }

    public static /* synthetic */ LoggerBean copy$default(LoggerBean loggerBean, String string2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = loggerBean.logId;
        }
        return loggerBean.copy(string2);
    }

    public final String component1() {
        return this.logId;
    }

    public final LoggerBean copy(String string2) {
        LoggerBean loggerBean = new LoggerBean(string2);
        return loggerBean;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LoggerBean;
        if (!bl2) {
            return false;
        }
        object = (LoggerBean)object;
        String string2 = this.logId;
        object = ((LoggerBean)object).logId;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getLogId() {
        return this.logId;
    }

    public int hashCode() {
        int n8;
        String string2 = this.logId;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        return n8;
    }

    public final void setLogId(String string2) {
        this.logId = string2;
    }

    public String toString() {
        String string2 = this.logId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LoggerBean(logId=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "out");
        String string2 = this.logId;
        parcel.writeString(string2);
    }
}

