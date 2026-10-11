/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.control;

import androidx.lifecycle.Lifecycle$Event;

public abstract class a$b {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8 = Lifecycle$Event.values().length;
        int[] nArray = new int[n8];
        try {
            int n9;
            Lifecycle$Event lifecycle$Event = Lifecycle$Event.ON_DESTROY;
            int n10 = lifecycle$Event.ordinal();
            nArray[n10] = n9 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

