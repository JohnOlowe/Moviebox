/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad;

import com.transsion.wrapperad.WrapperAdProvider;
import com.transsion.wrapperadapi.IWrapperAdApi;

public abstract class a {
    public static final IWrapperAdApi a() {
        WrapperAdProvider wrapperAdProvider = new WrapperAdProvider();
        return wrapperAdProvider;
    }
}

