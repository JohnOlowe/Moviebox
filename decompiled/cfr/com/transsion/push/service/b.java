/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.service;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.app.job.JobWorkItem;

public abstract class b {
    public static /* bridge */ /* synthetic */ int a(JobScheduler jobScheduler, JobInfo jobInfo, JobWorkItem jobWorkItem) {
        return jobScheduler.enqueue(jobInfo, jobWorkItem);
    }
}

