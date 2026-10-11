/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view;

import com.transsion.ad.view.ArcEdgeLayout$ArcPosition;

public abstract class ArcEdgeLayout$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        ArcEdgeLayout$ArcPosition arcEdgeLayout$ArcPosition;
        int n10 = ArcEdgeLayout$ArcPosition.values().length;
        int[] nArray = new int[n10];
        try {
            arcEdgeLayout$ArcPosition = ArcEdgeLayout$ArcPosition.TOP;
            n9 = arcEdgeLayout$ArcPosition.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            arcEdgeLayout$ArcPosition = ArcEdgeLayout$ArcPosition.RIGHT;
            n9 = arcEdgeLayout$ArcPosition.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            arcEdgeLayout$ArcPosition = ArcEdgeLayout$ArcPosition.BOTTOM;
            n9 = arcEdgeLayout$ArcPosition.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            arcEdgeLayout$ArcPosition = ArcEdgeLayout$ArcPosition.LEFT;
            n9 = arcEdgeLayout$ArcPosition.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

