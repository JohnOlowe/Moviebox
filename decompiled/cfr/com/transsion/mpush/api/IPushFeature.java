/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.api;

import android.content.Context;

public interface IPushFeature {
    public void destroy();

    public void init(Context var1);

    public void onMessageReceive(String var1, Object var2);

    public void onTrigger(int var1);

    public boolean refreshMessage(Object var1);
}

