/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.tinker.lib.custom.config;

public final class PatchInfoLoader$LoadStatus
extends Enum {
    private static final /* synthetic */ PatchInfoLoader$LoadStatus[] $VALUES;
    public static final /* enum */ PatchInfoLoader$LoadStatus AVAILABLE;
    public static final /* enum */ PatchInfoLoader$LoadStatus NETWORK_ERROR;
    public static final /* enum */ PatchInfoLoader$LoadStatus REVOKED_BY_SERVER;

    private static /* synthetic */ PatchInfoLoader$LoadStatus[] $values() {
        PatchInfoLoader$LoadStatus patchInfoLoader$LoadStatus = AVAILABLE;
        patchInfoLoader$LoadStatus = REVOKED_BY_SERVER;
        patchInfoLoader$LoadStatus = NETWORK_ERROR;
        PatchInfoLoader$LoadStatus[] patchInfoLoader$LoadStatusArray = new PatchInfoLoader$LoadStatus[]{patchInfoLoader$LoadStatus, patchInfoLoader$LoadStatus, patchInfoLoader$LoadStatus};
        return patchInfoLoader$LoadStatusArray;
    }

    static {
        PatchInfoLoader$LoadStatus patchInfoLoader$LoadStatus;
        AVAILABLE = patchInfoLoader$LoadStatus = new PatchInfoLoader$LoadStatus("AVAILABLE", 0);
        REVOKED_BY_SERVER = patchInfoLoader$LoadStatus = new PatchInfoLoader$LoadStatus("REVOKED_BY_SERVER", 1);
        NETWORK_ERROR = patchInfoLoader$LoadStatus = new PatchInfoLoader$LoadStatus("NETWORK_ERROR", 2);
        $VALUES = PatchInfoLoader$LoadStatus.$values();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PatchInfoLoader$LoadStatus() {
        void var2_-1;
        void var1_-1;
    }

    public static PatchInfoLoader$LoadStatus valueOf(String string2) {
        return Enum.valueOf(PatchInfoLoader$LoadStatus.class, string2);
    }

    public static PatchInfoLoader$LoadStatus[] values() {
        return (PatchInfoLoader$LoadStatus[])$VALUES.clone();
    }
}

