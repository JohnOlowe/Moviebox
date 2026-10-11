/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class TaskState
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TaskState[] $VALUES;
    public static final /* enum */ TaskState CANCEL;
    public static final /* enum */ TaskState CONNECTING;
    public static final /* enum */ TaskState DISCONNECT;
    public static final /* enum */ TaskState ERROR;
    public static final /* enum */ TaskState FINISH;
    public static final /* enum */ TaskState NO_FILE;
    public static final /* enum */ TaskState SPACE_LIMIT;
    public static final /* enum */ TaskState TRANSFERRING;

    private static final /* synthetic */ TaskState[] $values() {
        TaskState taskState = DISCONNECT;
        taskState = ERROR;
        taskState = NO_FILE;
        taskState = FINISH;
        taskState = CANCEL;
        taskState = TRANSFERRING;
        taskState = CONNECTING;
        taskState = SPACE_LIMIT;
        TaskState[] taskStateArray = new TaskState[]{taskState, taskState, taskState, taskState, taskState, taskState, taskState, taskState};
        return taskStateArray;
    }

    static {
        Enum[] enumArray = new TaskState("DISCONNECT", 0);
        DISCONNECT = enumArray;
        enumArray = new TaskState("ERROR", 1);
        ERROR = enumArray;
        enumArray = new TaskState("NO_FILE", 2);
        NO_FILE = enumArray;
        enumArray = new TaskState("FINISH", 3);
        FINISH = enumArray;
        enumArray = new TaskState("CANCEL", 4);
        CANCEL = enumArray;
        enumArray = new TaskState("TRANSFERRING", 5);
        TRANSFERRING = enumArray;
        enumArray = new TaskState("CONNECTING", 6);
        CONNECTING = enumArray;
        enumArray = new TaskState("SPACE_LIMIT", 7);
        SPACE_LIMIT = enumArray;
        enumArray = TaskState.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TaskState() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TaskState valueOf(String string2) {
        return Enum.valueOf(TaskState.class, string2);
    }

    public static TaskState[] values() {
        return (TaskState[])$VALUES.clone();
    }
}

