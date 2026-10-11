/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.service;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import com.transsion.push.PushManager;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.ServiceUtils;

public class JobHandleService
extends JobService {
    public boolean onStartJob(JobParameters object) {
        PushLogUtils.LOG.g("onStartJob JobHandleService");
        object = PushManager.getInstance();
        Context context = ((Context)this).getApplicationContext();
        ((PushManager)object).init(context);
        object = new Bundle();
        ((BaseBundle)object).putString("service_type", "sync_config");
        ServiceUtils.startTargetIntentService(((Context)this).getApplicationContext(), (Bundle)object);
        return false;
    }

    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }
}

