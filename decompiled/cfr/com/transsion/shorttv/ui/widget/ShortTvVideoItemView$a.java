/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import androidx.lifecycle.Lifecycle$Event;
import com.transsion.shorttv.ad.AdLoadState;

public abstract class ShortTvVideoItemView$a {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        AdLoadState adLoadState;
        int n8;
        Enum enum_;
        int n9;
        int n10;
        int n11;
        int n12;
        int n13 = Lifecycle$Event.values().length;
        int[] nArray = new int[n13];
        int n14 = 1;
        try {
            Lifecycle$Event lifecycle$Event = Lifecycle$Event.ON_PAUSE;
            n12 = lifecycle$Event.ordinal();
            nArray[n12] = n14;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        n12 = 2;
        try {
            Lifecycle$Event lifecycle$Event = Lifecycle$Event.ON_RESUME;
            n11 = lifecycle$Event.ordinal();
            nArray[n11] = n12;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        n11 = 3;
        try {
            Lifecycle$Event lifecycle$Event = Lifecycle$Event.ON_STOP;
            n10 = lifecycle$Event.ordinal();
            nArray[n10] = n11;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        n10 = 4;
        try {
            Lifecycle$Event lifecycle$Event = Lifecycle$Event.ON_START;
            n9 = lifecycle$Event.ordinal();
            nArray[n9] = n10;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        n9 = 5;
        try {
            enum_ = Lifecycle$Event.ON_DESTROY;
            n8 = enum_.ordinal();
            nArray[n8] = n9;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
        n13 = AdLoadState.values().length;
        nArray = new int[n13];
        try {
            enum_ = AdLoadState.IDLE;
            n8 = enum_.ordinal();
            nArray[n8] = n14;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            adLoadState = AdLoadState.LOADING;
            n14 = adLoadState.ordinal();
            nArray[n14] = n12;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            adLoadState = AdLoadState.FAILED;
            n14 = adLoadState.ordinal();
            nArray[n14] = n11;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            adLoadState = AdLoadState.CLOSED;
            n14 = adLoadState.ordinal();
            nArray[n14] = n10;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            adLoadState = AdLoadState.DESTROYED;
            n14 = adLoadState.ordinal();
            nArray[n14] = n9;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            adLoadState = AdLoadState.SUCCEED;
            n14 = adLoadState.ordinal();
            nArray[n14] = n12 = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        b = nArray;
    }
}

