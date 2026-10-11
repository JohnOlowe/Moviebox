/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.service;

import android.content.Intent;
import com.transsion.push.service.JobIntentService;
import com.transsion.push.service.PushServiceHelper;
import com.transsion.push.utils.PushLogUtils;

public class PushJobIntentService
extends JobIntentService {
    public void e(Intent intent) {
        PushServiceHelper.f(intent);
    }

    public void onCreate() {
        super.onCreate();
        PushLogUtils.LOG.g("PushJobIntentService---------->onCreate");
    }

    public void onDestroy() {
        PushLogUtils.LOG.g("PushJobIntentService---------->onDestroy");
        super.onDestroy();
    }
}

