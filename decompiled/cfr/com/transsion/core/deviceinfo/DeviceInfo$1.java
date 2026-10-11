/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.deviceinfo;

import android.content.Context;
import com.transsion.core.deviceinfo.DeviceInfo;
import com.transsion.core.deviceinfo.a;
import com.transsion.core.deviceinfo.a$b;
import com.transsion.core.log.LogUtils;

final class DeviceInfo$1
implements Runnable {
    DeviceInfo$1() {
    }

    public void run() {
        Object object = qk.a.a();
        object = a.a((Context)object);
        object = ((a$b)object).a();
        DeviceInfo.b((String)object);
        object = new StringBuilder();
        String string2 = "advertisingId is ";
        ((StringBuilder)object).append(string2);
        string2 = DeviceInfo.a();
        ((StringBuilder)object).append(string2);
        object = ((StringBuilder)object).toString();
        try {
            LogUtils.g(object);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}

