/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib;

import com.tn.tranpay.logger.LogLevel;

public abstract class PayLoggerPlugin$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        LogLevel logLevel;
        int n10 = LogLevel.values().length;
        int[] nArray = new int[n10];
        try {
            logLevel = LogLevel.DEBUG;
            n9 = logLevel.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            logLevel = LogLevel.INFO;
            n9 = logLevel.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            logLevel = LogLevel.WARNING;
            n9 = logLevel.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            logLevel = LogLevel.ERROR;
            n9 = logLevel.ordinal();
            nArray[n9] = n8 = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

