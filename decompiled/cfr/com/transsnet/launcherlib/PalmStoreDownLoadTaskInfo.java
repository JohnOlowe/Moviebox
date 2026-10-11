/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.launcherlib;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsnet.launcherlib.PalmStoreDownLoadTaskInfo$a;

public class PalmStoreDownLoadTaskInfo
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String fromPage;
    private String iconUrl;
    private String name;
    private String pkgName;
    private float progress;
    private int status;
    private String taskId;

    static {
        PalmStoreDownLoadTaskInfo$a palmStoreDownLoadTaskInfo$a = new PalmStoreDownLoadTaskInfo$a();
        CREATOR = palmStoreDownLoadTaskInfo$a;
    }

    public PalmStoreDownLoadTaskInfo() {
    }

    protected PalmStoreDownLoadTaskInfo(Parcel parcel) {
        int n8;
        float f9;
        String string2;
        this.taskId = string2 = parcel.readString();
        this.pkgName = string2 = parcel.readString();
        this.iconUrl = string2 = parcel.readString();
        this.name = string2 = parcel.readString();
        this.progress = f9 = parcel.readFloat();
        this.status = n8 = parcel.readInt();
    }

    public int describeContents() {
        return 0;
    }

    public String getFromPage() {
        return this.fromPage;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getName() {
        return this.name;
    }

    public String getPkgName() {
        return this.pkgName;
    }

    public float getProgress() {
        return this.progress;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public void setFromPage(String string2) {
        this.fromPage = string2;
    }

    public void setIconUrl(String string2) {
        this.iconUrl = string2;
    }

    public void setName(String string2) {
        this.name = string2;
    }

    public void setPkgName(String string2) {
        this.pkgName = string2;
    }

    public void setProgress(float f9) {
        this.progress = f9;
    }

    public void setStatus(int n8) {
        this.status = n8;
    }

    public void setTaskId(String string2) {
        this.taskId = string2;
    }

    public void writeToParcel(Parcel parcel, int n8) {
        String string2 = this.taskId;
        parcel.writeString(string2);
        string2 = this.pkgName;
        parcel.writeString(string2);
        string2 = this.iconUrl;
        parcel.writeString(string2);
        string2 = this.name;
        parcel.writeString(string2);
        float f9 = this.progress;
        parcel.writeFloat(f9);
        n8 = this.status;
        parcel.writeInt(n8);
    }
}

