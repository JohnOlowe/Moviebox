/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback.sender;

import androidx.work.WorkInfo$State;

public abstract class FBSender$a$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        WorkInfo$State workInfo$State;
        int n10 = WorkInfo$State.values().length;
        int[] nArray = new int[n10];
        try {
            workInfo$State = WorkInfo$State.SUCCEEDED;
            n9 = workInfo$State.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            workInfo$State = WorkInfo$State.FAILED;
            n9 = workInfo$State.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            workInfo$State = WorkInfo$State.CANCELLED;
            n9 = workInfo$State.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

