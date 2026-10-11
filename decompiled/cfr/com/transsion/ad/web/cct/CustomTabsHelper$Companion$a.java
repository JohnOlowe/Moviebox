/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.web.cct;

import com.transsion.ad.web.cct.CustomTabsHelper$Companion$Mode;

public abstract class CustomTabsHelper$Companion$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        CustomTabsHelper$Companion$Mode customTabsHelper$Companion$Mode;
        int n10 = CustomTabsHelper$Companion$Mode.values().length;
        int[] nArray = new int[n10];
        try {
            customTabsHelper$Companion$Mode = CustomTabsHelper$Companion$Mode.PRIORITY_CHROME;
            n9 = customTabsHelper$Companion$Mode.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            customTabsHelper$Companion$Mode = CustomTabsHelper$Companion$Mode.DEFAULT_BROWSER;
            n9 = customTabsHelper$Companion$Mode.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

