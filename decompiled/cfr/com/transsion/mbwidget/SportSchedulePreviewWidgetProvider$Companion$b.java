/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget;

import com.transsion.mbwidget.data.SportType;

public abstract class SportSchedulePreviewWidgetProvider$Companion$b {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        SportType sportType;
        int n10 = SportType.values().length;
        int[] nArray = new int[n10];
        try {
            sportType = SportType.FOOTBALL;
            n9 = sportType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            sportType = SportType.BASKETBALL;
            n9 = sportType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            sportType = SportType.CRICKET;
            n9 = sportType.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

