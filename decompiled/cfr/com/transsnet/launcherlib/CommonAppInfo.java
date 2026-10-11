/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.launcherlib;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsnet.launcherlib.CommonAppInfo$a;

public class CommonAppInfo
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private int category;
    private int descVersion;
    private String description;
    private String downloadUrl;
    private String iconUrl;
    private String pkgName;
    private long size;
    private String starLevel;
    private String subDescription;
    private String title;
    private int versionCode;
    private String versionName;

    static {
        CommonAppInfo$a commonAppInfo$a = new CommonAppInfo$a();
        CREATOR = commonAppInfo$a;
    }

    public CommonAppInfo() {
    }

    protected CommonAppInfo(Parcel object) {
        long l8;
        int n8;
        String string2;
        this.title = string2 = ((Parcel)object).readString();
        this.descVersion = n8 = ((Parcel)object).readInt();
        this.description = string2 = ((Parcel)object).readString();
        this.subDescription = string2 = ((Parcel)object).readString();
        this.iconUrl = string2 = ((Parcel)object).readString();
        this.category = n8 = ((Parcel)object).readInt();
        this.downloadUrl = string2 = ((Parcel)object).readString();
        this.pkgName = string2 = ((Parcel)object).readString();
        this.versionName = string2 = ((Parcel)object).readString();
        this.versionCode = n8 = ((Parcel)object).readInt();
        this.size = l8 = ((Parcel)object).readLong();
        this.starLevel = object = ((Parcel)object).readString();
    }

    public int describeContents() {
        return 0;
    }

    public int getCategory() {
        return this.category;
    }

    public int getDescVersion() {
        return this.descVersion;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getPkgName() {
        return this.pkgName;
    }

    public long getSize() {
        return this.size;
    }

    public String getStarLevel() {
        return this.starLevel;
    }

    public String getSubDescription() {
        return this.subDescription;
    }

    public String getTitle() {
        return this.title;
    }

    public int getVersionCode() {
        return this.versionCode;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public void setCategory(int n8) {
        this.category = n8;
    }

    public void setDescVersion(int n8) {
        this.descVersion = n8;
    }

    public void setDescription(String string2) {
        this.description = string2;
    }

    public void setDownloadUrl(String string2) {
        this.downloadUrl = string2;
    }

    public void setIconUrl(String string2) {
        this.iconUrl = string2;
    }

    public void setPkgName(String string2) {
        this.pkgName = string2;
    }

    public void setSize(long l8) {
        this.size = l8;
    }

    public void setStarLevel(String string2) {
        this.starLevel = string2;
    }

    public void setSubDescription(String string2) {
        this.subDescription = string2;
    }

    public void setTitle(String string2) {
        this.title = string2;
    }

    public void setVersionCode(int n8) {
        this.versionCode = n8;
    }

    public void setVersionName(String string2) {
        this.versionName = string2;
    }

    public void writeToParcel(Parcel parcel, int n8) {
        String string2 = this.title;
        parcel.writeString(string2);
        n8 = this.descVersion;
        parcel.writeInt(n8);
        string2 = this.description;
        parcel.writeString(string2);
        string2 = this.subDescription;
        parcel.writeString(string2);
        string2 = this.iconUrl;
        parcel.writeString(string2);
        n8 = this.category;
        parcel.writeInt(n8);
        string2 = this.downloadUrl;
        parcel.writeString(string2);
        string2 = this.pkgName;
        parcel.writeString(string2);
        string2 = this.versionName;
        parcel.writeString(string2);
        n8 = this.versionCode;
        parcel.writeInt(n8);
        long l8 = this.size;
        parcel.writeLong(l8);
        string2 = this.starLevel;
        parcel.writeString(string2);
    }
}

