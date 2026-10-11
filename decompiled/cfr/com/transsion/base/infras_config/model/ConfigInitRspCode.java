/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.infras_config.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ConfigInitRspCode
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ConfigInitRspCode[] $VALUES;
    public static final /* enum */ ConfigInitRspCode IRC_MODIFIED;
    public static final /* enum */ ConfigInitRspCode IRC_NOT_MODIFIED;
    public static final /* enum */ ConfigInitRspCode IRC_UNKNOWN;

    private static final /* synthetic */ ConfigInitRspCode[] $values() {
        ConfigInitRspCode configInitRspCode = IRC_UNKNOWN;
        configInitRspCode = IRC_NOT_MODIFIED;
        configInitRspCode = IRC_MODIFIED;
        ConfigInitRspCode[] configInitRspCodeArray = new ConfigInitRspCode[]{configInitRspCode, configInitRspCode, configInitRspCode};
        return configInitRspCodeArray;
    }

    static {
        Enum[] enumArray = new ConfigInitRspCode("IRC_UNKNOWN", 0);
        IRC_UNKNOWN = enumArray;
        enumArray = new ConfigInitRspCode("IRC_NOT_MODIFIED", 1);
        IRC_NOT_MODIFIED = enumArray;
        enumArray = new ConfigInitRspCode("IRC_MODIFIED", 2);
        IRC_MODIFIED = enumArray;
        enumArray = ConfigInitRspCode.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ConfigInitRspCode() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ConfigInitRspCode valueOf(String string2) {
        return Enum.valueOf(ConfigInitRspCode.class, string2);
    }

    public static ConfigInitRspCode[] values() {
        return (ConfigInitRspCode[])$VALUES.clone();
    }
}

