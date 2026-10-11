/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.attribution;

import com.transsion.ad.db.pslink.AttributionPoint$AttributionType;

public abstract class AttributionProduceManager$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        AttributionPoint$AttributionType attributionPoint$AttributionType;
        int n10 = AttributionPoint$AttributionType.values().length;
        int[] nArray = new int[n10];
        try {
            attributionPoint$AttributionType = AttributionPoint$AttributionType.DISPLAY;
            n9 = attributionPoint$AttributionType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            attributionPoint$AttributionType = AttributionPoint$AttributionType.CLICK;
            n9 = attributionPoint$AttributionType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            attributionPoint$AttributionType = AttributionPoint$AttributionType.GP_CLICK;
            n9 = attributionPoint$AttributionType.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

