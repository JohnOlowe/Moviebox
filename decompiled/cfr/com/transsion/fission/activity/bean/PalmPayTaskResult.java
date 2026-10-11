/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.fission.activity.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.HomePopupInfo;
import com.transsion.fission.activity.bean.PalmPayTaskInfo;
import com.transsion.fission.activity.bean.PalmPayTaskResult$a;
import kotlin.jvm.internal.Intrinsics;

public final class PalmPayTaskResult
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private HomePopupInfo popup;
    private PalmPayTaskInfo taskInfo;

    static {
        PalmPayTaskResult$a palmPayTaskResult$a = new PalmPayTaskResult$a();
        CREATOR = palmPayTaskResult$a;
    }

    public PalmPayTaskResult(PalmPayTaskInfo palmPayTaskInfo, HomePopupInfo homePopupInfo) {
        this.taskInfo = palmPayTaskInfo;
        this.popup = homePopupInfo;
    }

    public static /* synthetic */ PalmPayTaskResult copy$default(PalmPayTaskResult palmPayTaskResult, PalmPayTaskInfo palmPayTaskInfo, HomePopupInfo homePopupInfo, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            palmPayTaskInfo = palmPayTaskResult.taskInfo;
        }
        if ((n8 &= 2) != 0) {
            homePopupInfo = palmPayTaskResult.popup;
        }
        return palmPayTaskResult.copy(palmPayTaskInfo, homePopupInfo);
    }

    public final PalmPayTaskInfo component1() {
        return this.taskInfo;
    }

    public final HomePopupInfo component2() {
        return this.popup;
    }

    public final PalmPayTaskResult copy(PalmPayTaskInfo palmPayTaskInfo, HomePopupInfo homePopupInfo) {
        PalmPayTaskResult palmPayTaskResult = new PalmPayTaskResult(palmPayTaskInfo, homePopupInfo);
        return palmPayTaskResult;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PalmPayTaskResult;
        if (!bl2) {
            return false;
        }
        object = (PalmPayTaskResult)object;
        Parcelable parcelable = this.taskInfo;
        PalmPayTaskInfo palmPayTaskInfo = ((PalmPayTaskResult)object).taskInfo;
        bl2 = Intrinsics.c(parcelable, palmPayTaskInfo);
        if (!bl2) {
            return false;
        }
        parcelable = this.popup;
        object = ((PalmPayTaskResult)object).popup;
        boolean bl3 = Intrinsics.c(parcelable, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final HomePopupInfo getPopup() {
        return this.popup;
    }

    public final PalmPayTaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    public int hashCode() {
        int n8;
        PalmPayTaskInfo palmPayTaskInfo = this.taskInfo;
        int n9 = 0;
        if (palmPayTaskInfo == null) {
            n8 = 0;
            palmPayTaskInfo = null;
        } else {
            n8 = palmPayTaskInfo.hashCode();
        }
        n8 *= 31;
        HomePopupInfo homePopupInfo = this.popup;
        if (homePopupInfo != null) {
            n9 = homePopupInfo.hashCode();
        }
        return n8 + n9;
    }

    public final void setPopup(HomePopupInfo homePopupInfo) {
        this.popup = homePopupInfo;
    }

    public final void setTaskInfo(PalmPayTaskInfo palmPayTaskInfo) {
        this.taskInfo = palmPayTaskInfo;
    }

    public String toString() {
        PalmPayTaskInfo palmPayTaskInfo = this.taskInfo;
        HomePopupInfo homePopupInfo = this.popup;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PalmPayTaskResult(taskInfo=");
        stringBuilder.append(palmPayTaskInfo);
        stringBuilder.append(", popup=");
        stringBuilder.append(homePopupInfo);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Parcelable parcelable = this.taskInfo;
        if (parcelable == null) {
            parcelable = null;
            parcel.writeInt(0);
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            parcelable.writeToParcel(parcel, n8);
        }
        parcelable = this.popup;
        parcel.writeParcelable(parcelable, n8);
    }
}

