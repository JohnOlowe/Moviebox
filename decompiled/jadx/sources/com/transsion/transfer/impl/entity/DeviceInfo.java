package com.transsion.transfer.impl.entity;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/transsion/transfer/impl/entity/DeviceInfo;", "", "deviceAvatar", "Lcom/transsion/transfer/impl/entity/FileData;", "deviceName", "", "<init>", "(Lcom/transsion/transfer/impl/entity/FileData;Ljava/lang/String;)V", "getDeviceAvatar", "()Lcom/transsion/transfer/impl/entity/FileData;", "setDeviceAvatar", "(Lcom/transsion/transfer/impl/entity/FileData;)V", "getDeviceName", "()Ljava/lang/String;", "setDeviceName", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Transfer_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class DeviceInfo {
    private FileData deviceAvatar;
    private String deviceName;

    public DeviceInfo() {
        this((FileData) null, (String) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ DeviceInfo copy$default(DeviceInfo deviceInfo, FileData fileData, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            fileData = deviceInfo.deviceAvatar;
        }
        if ((i11 & 2) != 0) {
            str = deviceInfo.deviceName;
        }
        return deviceInfo.copy(fileData, str);
    }

    public final FileData component1() {
        return this.deviceAvatar;
    }

    public final String component2() {
        return this.deviceName;
    }

    public final DeviceInfo copy(FileData fileData, String str) {
        return new DeviceInfo(fileData, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) obj;
        if (Intrinsics.c(this.deviceAvatar, deviceInfo.deviceAvatar) && Intrinsics.c(this.deviceName, deviceInfo.deviceName)) {
            return true;
        }
        return false;
    }

    public final FileData getDeviceAvatar() {
        return this.deviceAvatar;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public int hashCode() {
        int i11;
        FileData fileData = this.deviceAvatar;
        int i12 = 0;
        if (fileData == null) {
            i11 = 0;
        } else {
            i11 = fileData.hashCode();
        }
        int i13 = i11 * 31;
        String str = this.deviceName;
        if (str != null) {
            i12 = str.hashCode();
        }
        return i13 + i12;
    }

    public final void setDeviceAvatar(FileData fileData) {
        this.deviceAvatar = fileData;
    }

    public final void setDeviceName(String str) {
        this.deviceName = str;
    }

    public String toString() {
        FileData fileData = this.deviceAvatar;
        String str = this.deviceName;
        return "DeviceInfo(deviceAvatar=" + fileData + ", deviceName=" + str + ")";
    }

    public DeviceInfo(FileData fileData, String str) {
        this.deviceAvatar = fileData;
        this.deviceName = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DeviceInfo(FileData fileData, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : fileData, (i11 & 2) != 0 ? null : str);
    }
}
