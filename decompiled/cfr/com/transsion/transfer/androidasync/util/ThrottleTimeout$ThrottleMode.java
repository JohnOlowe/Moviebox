/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.util;

public final class ThrottleTimeout$ThrottleMode
extends Enum {
    private static final /* synthetic */ ThrottleTimeout$ThrottleMode[] $VALUES;
    public static final /* enum */ ThrottleTimeout$ThrottleMode Collect;
    public static final /* enum */ ThrottleTimeout$ThrottleMode Meter;

    private static /* synthetic */ ThrottleTimeout$ThrottleMode[] $values() {
        ThrottleTimeout$ThrottleMode throttleTimeout$ThrottleMode = Collect;
        throttleTimeout$ThrottleMode = Meter;
        ThrottleTimeout$ThrottleMode[] throttleTimeout$ThrottleModeArray = new ThrottleTimeout$ThrottleMode[]{throttleTimeout$ThrottleMode, throttleTimeout$ThrottleMode};
        return throttleTimeout$ThrottleModeArray;
    }

    static {
        ThrottleTimeout$ThrottleMode throttleTimeout$ThrottleMode;
        Collect = throttleTimeout$ThrottleMode = new ThrottleTimeout$ThrottleMode("Collect", 0);
        Meter = throttleTimeout$ThrottleMode = new ThrottleTimeout$ThrottleMode("Meter", 1);
        $VALUES = ThrottleTimeout$ThrottleMode.$values();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ThrottleTimeout$ThrottleMode() {
        void var2_-1;
        void var1_-1;
    }

    public static ThrottleTimeout$ThrottleMode valueOf(String string2) {
        return Enum.valueOf(ThrottleTimeout$ThrottleMode.class, string2);
    }

    public static ThrottleTimeout$ThrottleMode[] values() {
        return (ThrottleTimeout$ThrottleMode[])$VALUES.clone();
    }
}

