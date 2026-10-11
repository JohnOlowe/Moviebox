/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.infras_config.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class InfrasSourceType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InfrasSourceType[] $VALUES;
    public static final /* enum */ InfrasSourceType ST_EMBEDDED;
    public static final /* enum */ InfrasSourceType ST_PROBER;
    public static final /* enum */ InfrasSourceType ST_PUSH;
    public static final /* enum */ InfrasSourceType ST_SNIFFER;
    public static final /* enum */ InfrasSourceType ST_UNKNOWN;

    private static final /* synthetic */ InfrasSourceType[] $values() {
        InfrasSourceType infrasSourceType = ST_UNKNOWN;
        infrasSourceType = ST_EMBEDDED;
        infrasSourceType = ST_PROBER;
        infrasSourceType = ST_PUSH;
        infrasSourceType = ST_SNIFFER;
        InfrasSourceType[] infrasSourceTypeArray = new InfrasSourceType[]{infrasSourceType, infrasSourceType, infrasSourceType, infrasSourceType, infrasSourceType};
        return infrasSourceTypeArray;
    }

    static {
        Enum[] enumArray = new InfrasSourceType("ST_UNKNOWN", 0);
        ST_UNKNOWN = enumArray;
        enumArray = new InfrasSourceType("ST_EMBEDDED", 1);
        ST_EMBEDDED = enumArray;
        enumArray = new InfrasSourceType("ST_PROBER", 2);
        ST_PROBER = enumArray;
        enumArray = new InfrasSourceType("ST_PUSH", 3);
        ST_PUSH = enumArray;
        enumArray = new InfrasSourceType("ST_SNIFFER", 4);
        ST_SNIFFER = enumArray;
        enumArray = InfrasSourceType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private InfrasSourceType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static InfrasSourceType valueOf(String string2) {
        return Enum.valueOf(InfrasSourceType.class, string2);
    }

    public static InfrasSourceType[] values() {
        return (InfrasSourceType[])$VALUES.clone();
    }
}

