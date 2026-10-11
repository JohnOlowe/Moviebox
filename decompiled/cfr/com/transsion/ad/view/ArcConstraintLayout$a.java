/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view;

import com.transsion.ad.view.ArcConstraintLayout$ArcSide;

public abstract class ArcConstraintLayout$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        ArcConstraintLayout$ArcSide arcConstraintLayout$ArcSide;
        int n10 = ArcConstraintLayout$ArcSide.values().length;
        int[] nArray = new int[n10];
        try {
            arcConstraintLayout$ArcSide = ArcConstraintLayout$ArcSide.NONE;
            n9 = arcConstraintLayout$ArcSide.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            arcConstraintLayout$ArcSide = ArcConstraintLayout$ArcSide.TOP;
            n9 = arcConstraintLayout$ArcSide.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            arcConstraintLayout$ArcSide = ArcConstraintLayout$ArcSide.BOTTOM;
            n9 = arcConstraintLayout$ArcSide.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            arcConstraintLayout$ArcSide = ArcConstraintLayout$ArcSide.LEFT;
            n9 = arcConstraintLayout$ArcSide.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            arcConstraintLayout$ArcSide = ArcConstraintLayout$ArcSide.RIGHT;
            n9 = arcConstraintLayout$ArcSide.ordinal();
            nArray[n9] = n8 = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

