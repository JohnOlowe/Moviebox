/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.devicemanagement.model;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class LinkedDeviceListDto {
    private final List devices;

    public LinkedDeviceListDto() {
        this(null, 1, null);
    }

    public LinkedDeviceListDto(List list2) {
        this.devices = list2;
    }

    public /* synthetic */ LinkedDeviceListDto(List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            list2 = null;
        }
        this(list2);
    }

    public static /* synthetic */ LinkedDeviceListDto copy$default(LinkedDeviceListDto linkedDeviceListDto, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = linkedDeviceListDto.devices;
        }
        return linkedDeviceListDto.copy(list2);
    }

    public final List component1() {
        return this.devices;
    }

    public final LinkedDeviceListDto copy(List list2) {
        LinkedDeviceListDto linkedDeviceListDto = new LinkedDeviceListDto(list2);
        return linkedDeviceListDto;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LinkedDeviceListDto;
        if (!bl2) {
            return false;
        }
        object = (LinkedDeviceListDto)object;
        List list2 = this.devices;
        object = ((LinkedDeviceListDto)object).devices;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getDevices() {
        return this.devices;
    }

    public int hashCode() {
        int n8;
        List list2 = this.devices;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n8;
    }

    public String toString() {
        List list2 = this.devices;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LinkedDeviceListDto(devices=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

