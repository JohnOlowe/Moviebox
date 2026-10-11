/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.upload.bean.LoggerSwitchBean$a;
import kotlin.jvm.internal.Intrinsics;

public final class LoggerSwitchBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private Boolean retrieve;

    static {
        LoggerSwitchBean$a loggerSwitchBean$a = new LoggerSwitchBean$a();
        CREATOR = loggerSwitchBean$a;
    }

    public LoggerSwitchBean(Boolean bl) {
        this.retrieve = bl;
    }

    public static /* synthetic */ LoggerSwitchBean copy$default(LoggerSwitchBean loggerSwitchBean, Boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = loggerSwitchBean.retrieve;
        }
        return loggerSwitchBean.copy(bl);
    }

    public final Boolean component1() {
        return this.retrieve;
    }

    public final LoggerSwitchBean copy(Boolean bl) {
        LoggerSwitchBean loggerSwitchBean = new LoggerSwitchBean(bl);
        return loggerSwitchBean;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LoggerSwitchBean;
        if (!bl2) {
            return false;
        }
        object = (LoggerSwitchBean)object;
        Boolean bl3 = this.retrieve;
        object = ((LoggerSwitchBean)object).retrieve;
        boolean bl4 = Intrinsics.c(bl3, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final Boolean getRetrieve() {
        return this.retrieve;
    }

    public int hashCode() {
        int n8;
        Boolean bl = this.retrieve;
        if (bl == null) {
            n8 = 0;
            bl = null;
        } else {
            n8 = ((Object)bl).hashCode();
        }
        return n8;
    }

    public final void setRetrieve(Boolean bl) {
        this.retrieve = bl;
    }

    public String toString() {
        Boolean bl = this.retrieve;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LoggerSwitchBean(retrieve=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "out");
        Boolean bl = this.retrieve;
        if (bl == null) {
            n8 = 0;
            bl = null;
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            n8 = bl.booleanValue() ? 1 : 0;
        }
        parcel.writeInt(n8);
    }
}

