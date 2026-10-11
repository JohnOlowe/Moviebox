/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.dada;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class DadaTaskState
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DadaTaskState[] $VALUES;
    public static final /* enum */ DadaTaskState CLAIMED_STAGE1;
    public static final /* enum */ DadaTaskState COMPLETED;
    public static final /* enum */ DadaTaskState DOWNLOADING;
    public static final /* enum */ DadaTaskState INSTALLED;
    public static final /* enum */ DadaTaskState NORMAL;
    public static final /* enum */ DadaTaskState SETTING;
    public static final /* enum */ DadaTaskState SET_DEFAULT;

    private static final /* synthetic */ DadaTaskState[] $values() {
        DadaTaskState dadaTaskState = NORMAL;
        dadaTaskState = DOWNLOADING;
        dadaTaskState = INSTALLED;
        dadaTaskState = CLAIMED_STAGE1;
        dadaTaskState = SETTING;
        dadaTaskState = SET_DEFAULT;
        dadaTaskState = COMPLETED;
        DadaTaskState[] dadaTaskStateArray = new DadaTaskState[]{dadaTaskState, dadaTaskState, dadaTaskState, dadaTaskState, dadaTaskState, dadaTaskState, dadaTaskState};
        return dadaTaskStateArray;
    }

    static {
        Enum[] enumArray = new DadaTaskState("NORMAL", 0);
        NORMAL = enumArray;
        enumArray = new DadaTaskState("DOWNLOADING", 1);
        DOWNLOADING = enumArray;
        enumArray = new DadaTaskState("INSTALLED", 2);
        INSTALLED = enumArray;
        enumArray = new DadaTaskState("CLAIMED_STAGE1", 3);
        CLAIMED_STAGE1 = enumArray;
        enumArray = new DadaTaskState("SETTING", 4);
        SETTING = enumArray;
        enumArray = new DadaTaskState("SET_DEFAULT", 5);
        SET_DEFAULT = enumArray;
        enumArray = new DadaTaskState("COMPLETED", 6);
        COMPLETED = enumArray;
        enumArray = DadaTaskState.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DadaTaskState() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DadaTaskState valueOf(String string2) {
        return Enum.valueOf(DadaTaskState.class, string2);
    }

    public static DadaTaskState[] values() {
        return (DadaTaskState[])$VALUES.clone();
    }
}

