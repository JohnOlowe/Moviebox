/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import com.transsion.shorttv_pugc.base.widget.DefaultView$DefaultViewStyle;

public abstract class DefaultView$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        DefaultView$DefaultViewStyle defaultView$DefaultViewStyle;
        int n10 = DefaultView$DefaultViewStyle.values().length;
        int[] nArray = new int[n10];
        try {
            defaultView$DefaultViewStyle = DefaultView$DefaultViewStyle.STYLE_ALL;
            n9 = defaultView$DefaultViewStyle.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            defaultView$DefaultViewStyle = DefaultView$DefaultViewStyle.STYLE_NO_BTN;
            n9 = defaultView$DefaultViewStyle.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            defaultView$DefaultViewStyle = DefaultView$DefaultViewStyle.STYLE_IMAGE_DESC_TIP;
            n9 = defaultView$DefaultViewStyle.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            defaultView$DefaultViewStyle = DefaultView$DefaultViewStyle.STYLE_IMAGE_DESC_BTN;
            n9 = defaultView$DefaultViewStyle.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            defaultView$DefaultViewStyle = DefaultView$DefaultViewStyle.STYLE_NO_IMAGE;
            n9 = defaultView$DefaultViewStyle.ordinal();
            nArray[n9] = n8 = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            defaultView$DefaultViewStyle = DefaultView$DefaultViewStyle.STYLE_TITLE_DESC_TIP;
            n9 = defaultView$DefaultViewStyle.ordinal();
            nArray[n9] = n8 = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            defaultView$DefaultViewStyle = DefaultView$DefaultViewStyle.STYLE_DESC_TIP;
            n9 = defaultView$DefaultViewStyle.ordinal();
            nArray[n9] = n8 = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            defaultView$DefaultViewStyle = DefaultView$DefaultViewStyle.STYLE_DESC14SP_TIP;
            n9 = defaultView$DefaultViewStyle.ordinal();
            nArray[n9] = n8 = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            defaultView$DefaultViewStyle = DefaultView$DefaultViewStyle.STYLE_TIP;
            n9 = defaultView$DefaultViewStyle.ordinal();
            nArray[n9] = n8 = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            defaultView$DefaultViewStyle = DefaultView$DefaultViewStyle.STYLE_IMAGE_DES;
            n9 = defaultView$DefaultViewStyle.ordinal();
            nArray[n9] = n8 = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            defaultView$DefaultViewStyle = DefaultView$DefaultViewStyle.STYLE_DES;
            n9 = defaultView$DefaultViewStyle.ordinal();
            nArray[n9] = n8 = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            defaultView$DefaultViewStyle = DefaultView$DefaultViewStyle.STYLE_DES_BTN;
            n9 = defaultView$DefaultViewStyle.ordinal();
            nArray[n9] = n8 = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

