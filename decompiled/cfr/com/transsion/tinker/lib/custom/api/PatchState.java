/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.tinker.lib.custom.api;

public final class PatchState
extends Enum {
    private static final /* synthetic */ PatchState[] $VALUES;
    public static final /* enum */ PatchState BLACKLISTED;
    public static final /* enum */ PatchState DOWNLOADING;
    public static final /* enum */ PatchState EXPIRED;
    public static final /* enum */ PatchState INSTALLED;
    public static final /* enum */ PatchState NONE;
    public static final /* enum */ PatchState READY;
    public static final /* enum */ PatchState ROLLBACK;

    private static /* synthetic */ PatchState[] $values() {
        PatchState patchState = NONE;
        patchState = DOWNLOADING;
        patchState = READY;
        patchState = INSTALLED;
        patchState = ROLLBACK;
        patchState = BLACKLISTED;
        patchState = EXPIRED;
        PatchState[] patchStateArray = new PatchState[]{patchState, patchState, patchState, patchState, patchState, patchState, patchState};
        return patchStateArray;
    }

    static {
        PatchState patchState;
        NONE = patchState = new PatchState("NONE", 0);
        DOWNLOADING = patchState = new PatchState("DOWNLOADING", 1);
        READY = patchState = new PatchState("READY", 2);
        INSTALLED = patchState = new PatchState("INSTALLED", 3);
        ROLLBACK = patchState = new PatchState("ROLLBACK", 4);
        BLACKLISTED = patchState = new PatchState("BLACKLISTED", 5);
        EXPIRED = patchState = new PatchState("EXPIRED", 6);
        $VALUES = PatchState.$values();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PatchState() {
        void var2_-1;
        void var1_-1;
    }

    public static PatchState valueOf(String string2) {
        return Enum.valueOf(PatchState.class, string2);
    }

    public static PatchState[] values() {
        return (PatchState[])$VALUES.clone();
    }
}

