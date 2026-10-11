/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class PermissionState
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PermissionState[] $VALUES;
    public static final /* enum */ PermissionState PERMISSION_DENIED;
    public static final /* enum */ PermissionState PERMISSION_GRANTED;
    public static final /* enum */ PermissionState PERMISSION_REQUEST;
    private final String state;

    private static final /* synthetic */ PermissionState[] $values() {
        PermissionState permissionState = PERMISSION_GRANTED;
        permissionState = PERMISSION_DENIED;
        permissionState = PERMISSION_REQUEST;
        PermissionState[] permissionStateArray = new PermissionState[]{permissionState, permissionState, permissionState};
        return permissionStateArray;
    }

    static {
        Enum[] enumArray = new PermissionState("PERMISSION_GRANTED", 0, "granted");
        PERMISSION_GRANTED = enumArray;
        enumArray = new PermissionState("PERMISSION_DENIED", 1, "denied");
        PERMISSION_DENIED = enumArray;
        enumArray = new PermissionState("PERMISSION_REQUEST", 2, "request");
        PERMISSION_REQUEST = enumArray;
        enumArray = PermissionState.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PermissionState() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.state = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PermissionState valueOf(String string2) {
        return Enum.valueOf(PermissionState.class, string2);
    }

    public static PermissionState[] values() {
        return (PermissionState[])$VALUES.clone();
    }

    public final String getState() {
        return this.state;
    }
}

