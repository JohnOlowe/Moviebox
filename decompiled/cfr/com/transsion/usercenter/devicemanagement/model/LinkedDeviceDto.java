/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.devicemanagement.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class LinkedDeviceDto {
    private final String deviceId;
    private final String deviceName;
    private final String icon;
    private final Long loginTimestamp;

    public LinkedDeviceDto() {
        this(null, null, null, null, 15, null);
    }

    public LinkedDeviceDto(String string2, Long l8, String string3, String string4) {
        this.deviceName = string2;
        this.loginTimestamp = l8;
        this.icon = string3;
        this.deviceId = string4;
    }

    public /* synthetic */ LinkedDeviceDto(String string2, Long l8, String string3, String string4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            l8 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            string3 = null;
        }
        if ((n8 &= 8) != 0) {
            string4 = null;
        }
        this(string2, l8, string3, string4);
    }

    public static /* synthetic */ LinkedDeviceDto copy$default(LinkedDeviceDto linkedDeviceDto, String string2, Long l8, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = linkedDeviceDto.deviceName;
        }
        if ((n9 = n8 & 2) != 0) {
            l8 = linkedDeviceDto.loginTimestamp;
        }
        if ((n9 = n8 & 4) != 0) {
            string3 = linkedDeviceDto.icon;
        }
        if ((n8 &= 8) != 0) {
            string4 = linkedDeviceDto.deviceId;
        }
        return linkedDeviceDto.copy(string2, l8, string3, string4);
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

    public final LinkedDeviceDto copy(String string2, Long l8, String string3, String string4) {
        LinkedDeviceDto linkedDeviceDto = new LinkedDeviceDto(string2, l8, string3, string4);
        return linkedDeviceDto;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LinkedDeviceDto;
        if (!bl2) {
            return false;
        }
        object = (LinkedDeviceDto)object;
        Object object2 = this.deviceName;
        Object object3 = ((LinkedDeviceDto)object).deviceName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.loginTimestamp;
        object3 = ((LinkedDeviceDto)object).loginTimestamp;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.icon;
        object3 = ((LinkedDeviceDto)object).icon;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.deviceId;
        object = ((LinkedDeviceDto)object).deviceId;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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
        int n8;
        int n9;
        String string2 = this.deviceName;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.loginTimestamp;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.icon;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.deviceId;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.deviceName;
        Long l8 = this.loginTimestamp;
        String string3 = this.icon;
        String string4 = this.deviceId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LinkedDeviceDto(deviceName=");
        stringBuilder.append(string2);
        stringBuilder.append(", loginTimestamp=");
        stringBuilder.append(l8);
        stringBuilder.append(", icon=");
        stringBuilder.append(string3);
        stringBuilder.append(", deviceId=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

