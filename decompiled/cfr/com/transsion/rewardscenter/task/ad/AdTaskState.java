/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class AdTaskState
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdTaskState[] $VALUES;
    public static final /* enum */ AdTaskState CLAIMED_STAGE1;
    public static final /* enum */ AdTaskState COMPLETED;
    public static final /* enum */ AdTaskState DOWNLOADING;
    public static final /* enum */ AdTaskState INSTALLED;
    public static final /* enum */ AdTaskState NORMAL;
    public static final /* enum */ AdTaskState PLAYED;
    public static final /* enum */ AdTaskState PLAYING;

    private static final /* synthetic */ AdTaskState[] $values() {
        AdTaskState adTaskState = NORMAL;
        adTaskState = DOWNLOADING;
        adTaskState = INSTALLED;
        adTaskState = CLAIMED_STAGE1;
        adTaskState = PLAYING;
        adTaskState = PLAYED;
        adTaskState = COMPLETED;
        AdTaskState[] adTaskStateArray = new AdTaskState[]{adTaskState, adTaskState, adTaskState, adTaskState, adTaskState, adTaskState, adTaskState};
        return adTaskStateArray;
    }

    static {
        Enum[] enumArray = new AdTaskState("NORMAL", 0);
        NORMAL = enumArray;
        enumArray = new AdTaskState("DOWNLOADING", 1);
        DOWNLOADING = enumArray;
        enumArray = new AdTaskState("INSTALLED", 2);
        INSTALLED = enumArray;
        enumArray = new AdTaskState("CLAIMED_STAGE1", 3);
        CLAIMED_STAGE1 = enumArray;
        enumArray = new AdTaskState("PLAYING", 4);
        PLAYING = enumArray;
        enumArray = new AdTaskState("PLAYED", 5);
        PLAYED = enumArray;
        enumArray = new AdTaskState("COMPLETED", 6);
        COMPLETED = enumArray;
        enumArray = AdTaskState.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private AdTaskState() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static AdTaskState valueOf(String string2) {
        return Enum.valueOf(AdTaskState.class, string2);
    }

    public static AdTaskState[] values() {
        return (AdTaskState[])$VALUES.clone();
    }
}

