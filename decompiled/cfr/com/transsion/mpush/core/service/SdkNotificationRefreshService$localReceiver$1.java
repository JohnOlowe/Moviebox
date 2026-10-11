/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.transsion.mpush.core.service.SdkNotificationRefreshService;
import lg.a;
import lg.a$a;

public final class SdkNotificationRefreshService$localReceiver$1
extends BroadcastReceiver {
    final /* synthetic */ SdkNotificationRefreshService a;

    SdkNotificationRefreshService$localReceiver$1(SdkNotificationRefreshService sdkNotificationRefreshService) {
        this.a = sdkNotificationRefreshService;
    }

    public void onReceive(Context context, Intent object) {
        context = object != null ? ((Intent)object).getParcelableExtra("message") : null;
        a$a a$a = lg.a.a;
        object = new StringBuilder();
        ((StringBuilder)object).append("[SdkNotificationRefreshService] onReceive -> Msg: ");
        ((StringBuilder)object).append(context);
        String string2 = ((StringBuilder)object).toString();
        a$a.f(a$a, "SdkNoticeRefresh", string2, false, 4, null);
        SdkNotificationRefreshService.f(this.a, context);
    }
}

