/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.net;

import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;

public interface PushNetworkApi {
    public Object getLocalNotifications(String var1, String var2, Continuation var3);

    public Object getPermanentPushData(String var1, String var2, String var3, String var4, Continuation var5);

    public Object pushRegister(String var1, String var2, RequestBody var3, Continuation var4);
}

