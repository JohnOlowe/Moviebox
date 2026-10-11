/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.install.open;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class ChangeType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ChangeType[] $VALUES;
    public static final /* enum */ ChangeType INSTALLED;
    public static final /* enum */ ChangeType UNINSTALLED;
    public static final /* enum */ ChangeType UPDATED;

    private static final /* synthetic */ ChangeType[] $values() {
        ChangeType changeType = INSTALLED;
        changeType = UNINSTALLED;
        changeType = UPDATED;
        ChangeType[] changeTypeArray = new ChangeType[]{changeType, changeType, changeType};
        return changeTypeArray;
    }

    static {
        Enum[] enumArray = new ChangeType("INSTALLED", 0);
        INSTALLED = enumArray;
        enumArray = new ChangeType("UNINSTALLED", 1);
        UNINSTALLED = enumArray;
        enumArray = new ChangeType("UPDATED", 2);
        UPDATED = enumArray;
        enumArray = ChangeType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ChangeType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ChangeType valueOf(String string2) {
        return Enum.valueOf(ChangeType.class, string2);
    }

    public static ChangeType[] values() {
        return (ChangeType[])$VALUES.clone();
    }
}

