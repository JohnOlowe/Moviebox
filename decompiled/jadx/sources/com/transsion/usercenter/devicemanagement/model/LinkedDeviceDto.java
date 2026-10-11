package com.transsion.usercenter.devicemanagement.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/transsion/usercenter/devicemanagement/model/LinkedDeviceDto;", "", "deviceName", "", "loginTimestamp", "", "icon", "deviceId", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceName", "()Ljava/lang/String;", "getLoginTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getIcon", "getDeviceId", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/transsion/usercenter/devicemanagement/model/LinkedDeviceDto;", "equals", "", "other", "hashCode", "", "toString", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class LinkedDeviceDto {
    @SerializedName("deviceId")
    private final String deviceId;
    @SerializedName("deviceName")
    private final String deviceName;
    @SerializedName("deviceIcon")
    private final String icon;
    @SerializedName("loginTimestamp")
    private final Long loginTimestamp;

    public LinkedDeviceDto() {
        this((String) null, (Long) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ LinkedDeviceDto copy$default(LinkedDeviceDto linkedDeviceDto, String str, Long l11, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = linkedDeviceDto.deviceName;
        }
        if ((i11 & 2) != 0) {
            l11 = linkedDeviceDto.loginTimestamp;
        }
        if ((i11 & 4) != 0) {
            str2 = linkedDeviceDto.icon;
        }
        if ((i11 & 8) != 0) {
            str3 = linkedDeviceDto.deviceId;
        }
        return linkedDeviceDto.copy(str, l11, str2, str3);
    }

    public final String component1() {
        return this.deviceName;
    }

    public final Long component2() {
        return this.loginTimestamp;
    }

    public final String component3() {
        return this.icon;
    }

    public final String component4() {
        return this.deviceId;
    }

    public final LinkedDeviceDto copy(String str, Long l11, String str2, String str3) {
        return new LinkedDeviceDto(str, l11, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinkedDeviceDto)) {
            return false;
        }
        LinkedDeviceDto linkedDeviceDto = (LinkedDeviceDto) obj;
        if (Intrinsics.c(this.deviceName, linkedDeviceDto.deviceName) && Intrinsics.c(this.loginTimestamp, linkedDeviceDto.loginTimestamp) && Intrinsics.c(this.icon, linkedDeviceDto.icon) && Intrinsics.c(this.deviceId, linkedDeviceDto.deviceId)) {
            return true;
        }
        return false;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final Long getLoginTimestamp() {
        return this.loginTimestamp;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        String str = this.deviceName;
        int i14 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i15 = i11 * 31;
        Long l11 = this.loginTimestamp;
        if (l11 == null) {
            i12 = 0;
        } else {
            i12 = l11.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        String str2 = this.icon;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        String str3 = this.deviceId;
        if (str3 != null) {
            i14 = str3.hashCode();
        }
        return i17 + i14;
    }

    public String toString() {
        String str = this.deviceName;
        Long l11 = this.loginTimestamp;
        String str2 = this.icon;
        String str3 = this.deviceId;
        return "LinkedDeviceDto(deviceName=" + str + ", loginTimestamp=" + l11 + ", icon=" + str2 + ", deviceId=" + str3 + ")";
    }

    public LinkedDeviceDto(String str, Long l11, String str2, String str3) {
        this.deviceName = str;
        this.loginTimestamp = l11;
        this.icon = str2;
        this.deviceId = str3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LinkedDeviceDto(String str, Long l11, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : l11, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3);
    }
}
