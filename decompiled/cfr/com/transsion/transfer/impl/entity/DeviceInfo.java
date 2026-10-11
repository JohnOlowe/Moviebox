/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.entity;

import com.transsion.transfer.impl.entity.FileData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class DeviceInfo {
    private FileData deviceAvatar;
    private String deviceName;

    public DeviceInfo() {
        this(null, null, 3, null);
    }

    public DeviceInfo(FileData fileData, String string2) {
        this.deviceAvatar = fileData;
        this.deviceName = string2;
    }

    public /* synthetic */ DeviceInfo(FileData fileData, String string2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            fileData = null;
        }
        if ((n8 &= 2) != 0) {
            string2 = null;
        }
        this(fileData, string2);
    }

    public static /* synthetic */ DeviceInfo copy$default(DeviceInfo deviceInfo, FileData fileData, String string2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            fileData = deviceInfo.deviceAvatar;
        }
        if ((n8 &= 2) != 0) {
            string2 = deviceInfo.deviceName;
        }
        return deviceInfo.copy(fileData, string2);
    }

    public final FileData component1() {
        return this.deviceAvatar;
    }

    public final String component2() {
        return this.deviceName;
    }

    public final DeviceInfo copy(FileData fileData, String string2) {
        DeviceInfo deviceInfo = new DeviceInfo(fileData, string2);
        return deviceInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof DeviceInfo;
        if (!bl2) {
            return false;
        }
        object = (DeviceInfo)object;
        Object object2 = this.deviceAvatar;
        FileData fileData = ((DeviceInfo)object).deviceAvatar;
        bl2 = Intrinsics.c(object2, fileData);
        if (!bl2) {
            return false;
        }
        object2 = this.deviceName;
        object = ((DeviceInfo)object).deviceName;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final FileData getDeviceAvatar() {
        return this.deviceAvatar;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public int hashCode() {
        int n8;
        FileData fileData = this.deviceAvatar;
        int n9 = 0;
        if (fileData == null) {
            n8 = 0;
            fileData = null;
        } else {
            n8 = fileData.hashCode();
        }
        n8 *= 31;
        String string2 = this.deviceName;
        if (string2 != null) {
            n9 = string2.hashCode();
        }
        return n8 + n9;
    }

    public final void setDeviceAvatar(FileData fileData) {
        this.deviceAvatar = fileData;
    }

    public final void setDeviceName(String string2) {
        this.deviceName = string2;
    }

    public String toString() {
        FileData fileData = this.deviceAvatar;
        String string2 = this.deviceName;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DeviceInfo(deviceAvatar=");
        stringBuilder.append(fileData);
        stringBuilder.append(", deviceName=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

