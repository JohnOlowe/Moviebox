/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.domain;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class LoadStatus
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LoadStatus[] $VALUES;
    public static final /* enum */ LoadStatus FAILED;
    public static final /* enum */ LoadStatus INIT;
    public static final /* enum */ LoadStatus LOADING;
    public static final /* enum */ LoadStatus SUBSEQUENT;
    public static final /* enum */ LoadStatus SUCCESS;

    private static final /* synthetic */ LoadStatus[] $values() {
        LoadStatus loadStatus = INIT;
        loadStatus = LOADING;
        loadStatus = SUCCESS;
        loadStatus = FAILED;
        loadStatus = SUBSEQUENT;
        LoadStatus[] loadStatusArray = new LoadStatus[]{loadStatus, loadStatus, loadStatus, loadStatus, loadStatus};
        return loadStatusArray;
    }

    static {
        Enum[] enumArray = new LoadStatus("INIT", 0);
        INIT = enumArray;
        enumArray = new LoadStatus("LOADING", 1);
        LOADING = enumArray;
        enumArray = new LoadStatus("SUCCESS", 2);
        SUCCESS = enumArray;
        enumArray = new LoadStatus("FAILED", 3);
        FAILED = enumArray;
        enumArray = new LoadStatus("SUBSEQUENT", 4);
        SUBSEQUENT = enumArray;
        enumArray = LoadStatus.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private LoadStatus() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LoadStatus valueOf(String string2) {
        return Enum.valueOf(LoadStatus.class, string2);
    }

    public static LoadStatus[] values() {
        return (LoadStatus[])$VALUES.clone();
    }
}

