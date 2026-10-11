/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.service.JobIntentService;
import com.transsion.push.service.PushJobIntentService;
import com.transsion.push.service.PushServiceHelper;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.ServiceUtils$1;
import com.transsion.push.utils.ThreadManager;

public final class ServiceUtils {
    static /* synthetic */ void a(Context context, Intent intent) {
        ServiceUtils.c(context, intent);
    }

    private static void b(Context context, Intent object) {
        Object object2 = PushJobIntentService.class;
        Object object3 = new ComponentName(context, (Class<?>)object2);
        object = ((Intent)object).setComponent((ComponentName)object3);
        int n8 = 1003;
        try {
            JobIntentService.enqueueWork(context, (Class)object2, n8, (Intent)object);
        }
        catch (Exception exception) {
            object = PushLogUtils.LOG;
            object2 = new StringBuilder();
            object3 = "start job intent service exception, e:";
            ((StringBuilder)object2).append((String)object3);
            String string2 = exception.getMessage();
            ((StringBuilder)object2).append(string2);
            string2 = ((StringBuilder)object2).toString();
            ((ObjectLogUtils)object).i(string2);
        }
    }

    private static void c(Context context, Intent object) {
        try {
            PushServiceHelper.f((Intent)object);
        }
        catch (Exception exception) {
            object = PushLogUtils.LOG;
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "start job intent service exception, e:";
            stringBuilder.append(string2);
            String string3 = exception.getMessage();
            stringBuilder.append(string3);
            string3 = stringBuilder.toString();
            ((ObjectLogUtils)object).i(string3);
        }
    }

    public static void startJobThread(Context context, Bundle bundle) {
        ServiceUtils$1 serviceUtils$1 = new ServiceUtils$1(bundle, context);
        ThreadManager.executeInBackground(serviceUtils$1);
    }

    public static void startTargetIntentService(Context context, Bundle bundle) {
        Intent intent = new Intent();
        intent.putExtras(bundle);
        ServiceUtils.b(context, intent);
    }

    public static void startTargetIntentService(PushMessage pushMessage) {
    }
}

