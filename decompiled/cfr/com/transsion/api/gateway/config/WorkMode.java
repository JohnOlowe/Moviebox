/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.config;

public final class WorkMode
extends Enum {
    private static final /* synthetic */ WorkMode[] $VALUES;
    public static final /* enum */ WorkMode MODE_ONLINE;
    public static final /* enum */ WorkMode MODE_TEST;
    private int mode;

    static {
        WorkMode workMode;
        WorkMode workMode2;
        int n8 = 1;
        MODE_TEST = workMode2 = new WorkMode("MODE_TEST", 0, n8);
        MODE_ONLINE = workMode = new WorkMode("MODE_ONLINE", n8, 3);
        WorkMode[] workModeArray = new WorkMode[2];
        workModeArray[0] = workMode2;
        workModeArray[n8] = workMode;
        $VALUES = workModeArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private WorkMode() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.mode = var3_2;
    }

    public static WorkMode valueOf(String string2) {
        return Enum.valueOf(WorkMode.class, string2);
    }

    public static WorkMode[] values() {
        return (WorkMode[])$VALUES.clone();
    }

    public int getMode() {
        return this.mode;
    }
}

