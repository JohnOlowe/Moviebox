/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.infras_config;

import com.transsion.base.infras_config.model.ConfigInitRspCode;

public abstract class InfraInitManager$b$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        ConfigInitRspCode configInitRspCode;
        int n10 = ConfigInitRspCode.values().length;
        int[] nArray = new int[n10];
        try {
            configInitRspCode = ConfigInitRspCode.IRC_MODIFIED;
            n9 = configInitRspCode.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            configInitRspCode = ConfigInitRspCode.IRC_NOT_MODIFIED;
            n9 = configInitRspCode.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            configInitRspCode = ConfigInitRspCode.IRC_UNKNOWN;
            n9 = configInitRspCode.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

