/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.service;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.transsion.push.service.JobIntentService$h;
import com.transsion.push.service.b;
import com.transsion.push.service.c;

final class JobIntentService$g
extends JobIntentService$h {
    private final JobInfo d;
    private final JobScheduler e;

    JobIntentService$g(Context object, ComponentName object2, int n8) {
        super((ComponentName)object2);
        this.b(n8);
        ComponentName componentName = this.a;
        object2 = new JobInfo.Builder(n8, componentName);
        this.d = object2 = ((JobInfo.Builder)object2).setOverrideDeadline(0L).build();
        this.e = object = (JobScheduler)((Context)object).getApplicationContext().getSystemService("jobscheduler");
    }

    void a(Intent parcelable) {
        JobScheduler jobScheduler = this.e;
        JobInfo jobInfo = this.d;
        parcelable = com.transsion.push.service.c.a(parcelable);
        com.transsion.push.service.b.a(jobScheduler, jobInfo, (JobWorkItem)parcelable);
    }
}

