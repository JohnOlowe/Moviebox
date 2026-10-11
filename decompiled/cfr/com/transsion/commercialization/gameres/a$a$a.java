/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres;

import com.transsion.bean.GameInfoType;

public abstract class a$a$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        GameInfoType gameInfoType;
        int n10 = GameInfoType.values().length;
        int[] nArray = new int[n10];
        try {
            gameInfoType = GameInfoType.AHA;
            n9 = gameInfoType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            gameInfoType = GameInfoType.PS;
            n9 = gameInfoType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

