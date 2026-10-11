/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsnet.downloader.bean.StartResponseBean$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class StartResponseBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private Integer nextDlType;

    static {
        StartResponseBean$a startResponseBean$a = new StartResponseBean$a();
        CREATOR = startResponseBean$a;
    }

    public StartResponseBean() {
        this(null, 1, null);
    }

    public StartResponseBean(Integer n8) {
        this.nextDlType = n8;
    }

    public /* synthetic */ StartResponseBean(Integer n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = 0;
        }
        this(n8);
    }

    public static /* synthetic */ StartResponseBean copy$default(StartResponseBean startResponseBean, Integer n8, int n9, Object object) {
        if ((n9 &= 1) != 0) {
            n8 = startResponseBean.nextDlType;
        }
        return startResponseBean.copy(n8);
    }

    public final Integer component1() {
        return this.nextDlType;
    }

    public final StartResponseBean copy(Integer n8) {
        StartResponseBean startResponseBean = new StartResponseBean(n8);
        return startResponseBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof StartResponseBean;
        if (!bl2) {
            return false;
        }
        object = (StartResponseBean)object;
        Integer n8 = this.nextDlType;
        object = ((StartResponseBean)object).nextDlType;
        boolean bl3 = Intrinsics.c(n8, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getNextDlType() {
        return this.nextDlType;
    }

    public int hashCode() {
        int n8;
        Integer n9 = this.nextDlType;
        if (n9 == null) {
            n8 = 0;
            n9 = null;
        } else {
            n8 = ((Object)n9).hashCode();
        }
        return n8;
    }

    public final void setNextDlType(Integer n8) {
        this.nextDlType = n8;
    }

    public String toString() {
        Integer n8 = this.nextDlType;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("StartResponseBean(nextDlType=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Integer n9 = this.nextDlType;
        if (n9 == null) {
            n8 = 0;
            n9 = null;
        } else {
            int n10 = 1;
            parcel.writeInt(n10);
            n8 = n9;
        }
        parcel.writeInt(n8);
    }
}

