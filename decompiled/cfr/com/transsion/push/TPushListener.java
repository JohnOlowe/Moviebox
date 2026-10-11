/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import com.transsion.push.bean.PushMessage;

public interface TPushListener {
    public void onClickException(long var1, String var3);

    public void onMessageReceive(long var1, String var3, int var4);

    public void onNotificationShow(long var1, String var3);

    public void onPushReceive(long var1, PushMessage var3, int var4);

    public void onSdkInitSuccess(String var1, String var2);
}

