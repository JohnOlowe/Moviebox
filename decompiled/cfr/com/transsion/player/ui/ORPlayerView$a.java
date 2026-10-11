/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.ui;

import com.transsion.player.config.RenderType;

public abstract class ORPlayerView$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        RenderType renderType;
        int n10 = RenderType.values().length;
        int[] nArray = new int[n10];
        try {
            renderType = RenderType.SURFACE_VIEW;
            n9 = renderType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            renderType = RenderType.TEXTURE_VIEW;
            n9 = renderType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

