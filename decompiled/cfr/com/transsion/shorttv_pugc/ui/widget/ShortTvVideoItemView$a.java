/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import androidx.lifecycle.Lifecycle$Event;

public abstract class ShortTvVideoItemView$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        Lifecycle$Event lifecycle$Event;
        int n10 = Lifecycle$Event.values().length;
        int[] nArray = new int[n10];
        try {
            lifecycle$Event = Lifecycle$Event.ON_PAUSE;
            n9 = lifecycle$Event.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            lifecycle$Event = Lifecycle$Event.ON_RESUME;
            n9 = lifecycle$Event.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            lifecycle$Event = Lifecycle$Event.ON_STOP;
            n9 = lifecycle$Event.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            lifecycle$Event = Lifecycle$Event.ON_START;
            n9 = lifecycle$Event.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            lifecycle$Event = Lifecycle$Event.ON_DESTROY;
            n9 = lifecycle$Event.ordinal();
            nArray[n9] = n8 = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

