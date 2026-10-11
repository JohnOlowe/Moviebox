/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import com.transsion.usercenter.kids.PinInputDialog$PinMode;

public abstract class PinInputDialog$b {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        PinInputDialog$PinMode pinInputDialog$PinMode;
        int n10 = PinInputDialog$PinMode.values().length;
        int[] nArray = new int[n10];
        try {
            pinInputDialog$PinMode = PinInputDialog$PinMode.VERIFY;
            n9 = pinInputDialog$PinMode.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            pinInputDialog$PinMode = PinInputDialog$PinMode.SET;
            n9 = pinInputDialog$PinMode.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

