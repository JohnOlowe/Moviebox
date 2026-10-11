/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.constants;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class TaskType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TaskType[] $VALUES;
    public static final /* enum */ TaskType CHECK_IN;
    public static final /* enum */ TaskType DOWNLOAD_APP;
    public static final /* enum */ TaskType DOWNLOAD_MOVIE;
    public static final /* enum */ TaskType GAME_RES_APP_DOWNLOAD;
    public static final /* enum */ TaskType GAME_RES_BROWSE;
    public static final /* enum */ TaskType INVITE_USER;
    public static final /* enum */ TaskType OPEN_APP;
    public static final /* enum */ TaskType PALM_PAY;
    public static final /* enum */ TaskType PLAY_GAME;
    public static final /* enum */ TaskType TITLE;
    public static final /* enum */ TaskType WATCH;
    public static final /* enum */ TaskType WATCH_AD;
    private final int value;

    private static final /* synthetic */ TaskType[] $values() {
        TaskType taskType = TITLE;
        taskType = WATCH_AD;
        taskType = INVITE_USER;
        taskType = WATCH;
        taskType = DOWNLOAD_APP;
        taskType = OPEN_APP;
        taskType = PLAY_GAME;
        taskType = DOWNLOAD_MOVIE;
        taskType = CHECK_IN;
        taskType = PALM_PAY;
        taskType = GAME_RES_BROWSE;
        taskType = GAME_RES_APP_DOWNLOAD;
        TaskType[] taskTypeArray = new TaskType[]{taskType, taskType, taskType, taskType, taskType, taskType, taskType, taskType, taskType, taskType, taskType, taskType};
        return taskTypeArray;
    }

    static {
        Enum[] enumArray = new TaskType("TITLE", 0, 0);
        TITLE = enumArray;
        int n8 = 1;
        enumArray = new TaskType("WATCH_AD", n8, n8);
        WATCH_AD = enumArray;
        n8 = 2;
        enumArray = new TaskType("INVITE_USER", n8, n8);
        INVITE_USER = enumArray;
        n8 = 3;
        enumArray = new TaskType("WATCH", n8, n8);
        WATCH = enumArray;
        n8 = 4;
        enumArray = new TaskType("DOWNLOAD_APP", n8, n8);
        DOWNLOAD_APP = enumArray;
        n8 = 5;
        enumArray = new TaskType("OPEN_APP", n8, n8);
        OPEN_APP = enumArray;
        n8 = 6;
        enumArray = new TaskType("PLAY_GAME", n8, n8);
        PLAY_GAME = enumArray;
        n8 = 7;
        enumArray = new TaskType("DOWNLOAD_MOVIE", n8, n8);
        DOWNLOAD_MOVIE = enumArray;
        n8 = 8;
        enumArray = new TaskType("CHECK_IN", n8, n8);
        CHECK_IN = enumArray;
        int n9 = 10;
        enumArray = new TaskType("PALM_PAY", 9, n9);
        PALM_PAY = enumArray;
        n8 = 11;
        enumArray = new TaskType("GAME_RES_BROWSE", n9, n8);
        GAME_RES_BROWSE = enumArray;
        enumArray = new TaskType("GAME_RES_APP_DOWNLOAD", n8, 12);
        GAME_RES_APP_DOWNLOAD = enumArray;
        enumArray = TaskType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TaskType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TaskType valueOf(String string2) {
        return Enum.valueOf(TaskType.class, string2);
    }

    public static TaskType[] values() {
        return (TaskType[])$VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}

