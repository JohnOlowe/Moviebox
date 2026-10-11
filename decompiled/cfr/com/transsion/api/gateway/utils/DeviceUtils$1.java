/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import android.content.Context;
import com.transsion.api.gateway.utils.AdvertisingIdClient;
import com.transsion.api.gateway.utils.AdvertisingIdClient$AdInfo;
import com.transsion.api.gateway.utils.ContextUtils;
import com.transsion.api.gateway.utils.DeviceUtils;
import com.transsion.api.gateway.utils.GatewayUtils;
import com.transsion.api.gateway.utils.ObjectLogUtils;

public final class DeviceUtils$1
implements Runnable {
    public void run() {
        Object object = ContextUtils.getContext();
        object = AdvertisingIdClient.getAdvertisingIdInfo((Context)object);
        object = ((AdvertisingIdClient$AdInfo)object).getId();
        DeviceUtils.access$002((String)object);
        object = GatewayUtils.L;
        CharSequence charSequence = new StringBuilder();
        String string2 = "advertisingId is ";
        charSequence.append(string2);
        string2 = DeviceUtils.access$000();
        charSequence.append(string2);
        charSequence = charSequence.toString();
        try {
            ((ObjectLogUtils)object).d(charSequence);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}

