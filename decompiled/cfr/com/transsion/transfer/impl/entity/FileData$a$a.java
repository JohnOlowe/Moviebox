/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.entity;

import com.transsion.transfer.impl.TaskState;

public abstract class FileData$a$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        TaskState taskState;
        int n10 = TaskState.values().length;
        int[] nArray = new int[n10];
        try {
            taskState = TaskState.CONNECTING;
            n9 = taskState.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            taskState = TaskState.TRANSFERRING;
            n9 = taskState.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            taskState = TaskState.ERROR;
            n9 = taskState.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            taskState = TaskState.FINISH;
            n9 = taskState.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            taskState = TaskState.CANCEL;
            n9 = taskState.ordinal();
            nArray[n9] = n8 = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            taskState = TaskState.DISCONNECT;
            n9 = taskState.ordinal();
            nArray[n9] = n8 = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            taskState = TaskState.NO_FILE;
            n9 = taskState.ordinal();
            nArray[n9] = n8 = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            taskState = TaskState.SPACE_LIMIT;
            n9 = taskState.ordinal();
            nArray[n9] = n8 = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

