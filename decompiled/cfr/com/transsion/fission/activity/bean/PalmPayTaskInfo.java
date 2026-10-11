/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.fission.activity.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.fission.activity.bean.PalmPayTaskInfo$a;
import kotlin.jvm.internal.Intrinsics;

public final class PalmPayTaskInfo
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private int progress;
    private int status;
    private String taskId;
    private int totalProgress;

    static {
        PalmPayTaskInfo$a palmPayTaskInfo$a = new PalmPayTaskInfo$a();
        CREATOR = palmPayTaskInfo$a;
    }

    public PalmPayTaskInfo(String string2, int n8, int n9, int n10) {
        Intrinsics.h(string2, "taskId");
        this.taskId = string2;
        this.progress = n8;
        this.totalProgress = n9;
        this.status = n10;
    }

    public static /* synthetic */ PalmPayTaskInfo copy$default(PalmPayTaskInfo palmPayTaskInfo, String string2, int n8, int n9, int n10, int n11, Object object) {
        int n12 = n11 & 1;
        if (n12 != 0) {
            string2 = palmPayTaskInfo.taskId;
        }
        if ((n12 = n11 & 2) != 0) {
            n8 = palmPayTaskInfo.progress;
        }
        if ((n12 = n11 & 4) != 0) {
            n9 = palmPayTaskInfo.totalProgress;
        }
        if ((n11 &= 8) != 0) {
            n10 = palmPayTaskInfo.status;
        }
        return palmPayTaskInfo.copy(string2, n8, n9, n10);
    }

    public final String component1() {
        return this.taskId;
    }

    public final int component2() {
        return this.progress;
    }

    public final int component3() {
        return this.totalProgress;
    }

    public final int component4() {
        return this.status;
    }

    public final PalmPayTaskInfo copy(String string2, int n8, int n9, int n10) {
        Intrinsics.h(string2, "taskId");
        PalmPayTaskInfo palmPayTaskInfo = new PalmPayTaskInfo(string2, n8, n9, n10);
        return palmPayTaskInfo;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof PalmPayTaskInfo;
        if (n8 == 0) {
            return false;
        }
        object = (PalmPayTaskInfo)object;
        String string2 = this.taskId;
        String string3 = ((PalmPayTaskInfo)object).taskId;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.progress;
        int n9 = ((PalmPayTaskInfo)object).progress;
        if (n8 != n9) {
            return false;
        }
        n8 = this.totalProgress;
        n9 = ((PalmPayTaskInfo)object).totalProgress;
        if (n8 != n9) {
            return false;
        }
        n8 = this.status;
        int n10 = ((PalmPayTaskInfo)object).status;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final int getTotalProgress() {
        return this.totalProgress;
    }

    public int hashCode() {
        int n8 = this.taskId.hashCode() * 31;
        int n9 = this.progress;
        n8 = (n8 + n9) * 31;
        n9 = this.totalProgress;
        n8 = (n8 + n9) * 31;
        n9 = this.status;
        return n8 + n9;
    }

    public final void setProgress(int n8) {
        this.progress = n8;
    }

    public final void setStatus(int n8) {
        this.status = n8;
    }

    public final void setTaskId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.taskId = string2;
    }

    public final void setTotalProgress(int n8) {
        this.totalProgress = n8;
    }

    public String toString() {
        String string2 = this.taskId;
        int n8 = this.progress;
        int n9 = this.totalProgress;
        int n10 = this.status;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PalmPayTaskInfo(taskId=");
        stringBuilder.append(string2);
        stringBuilder.append(", progress=");
        stringBuilder.append(n8);
        stringBuilder.append(", totalProgress=");
        stringBuilder.append(n9);
        stringBuilder.append(", status=");
        stringBuilder.append(n10);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.taskId;
        parcel.writeString(string2);
        n8 = this.progress;
        parcel.writeInt(n8);
        n8 = this.totalProgress;
        parcel.writeInt(n8);
        n8 = this.status;
        parcel.writeInt(n8);
    }
}

