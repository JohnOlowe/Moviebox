/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.aha;

import com.transsion.bean.GameLayoutType;

public abstract class AhaGameAllFragment$b$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        GameLayoutType gameLayoutType;
        int n10 = GameLayoutType.values().length;
        int[] nArray = new int[n10];
        try {
            gameLayoutType = GameLayoutType.ITEM_INFO;
            n9 = gameLayoutType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            gameLayoutType = GameLayoutType.PEOPLE_PLAYING;
            n9 = gameLayoutType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

