/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.al.ka;

import android.app.job.JobParameters;
import android.app.job.JobService;
import com.tn.lib.thread.ThreadPool;
import com.transsion.al.ka.JobUtils;
import com.transsion.al.ka.a;
import com.transsion.al.ka.b;

public class AppLockJobService
extends JobService {
    private static final String TAG = "AppLockJobService";
    private int kJobId = 2;

    public static /* synthetic */ void a(AppLockJobService appLockJobService) {
        appLockJobService.lambda$onStopJob$1();
    }

    public static /* synthetic */ void b(AppLockJobService appLockJobService) {
        appLockJobService.lambda$onStartJob$0();
    }

    private /* synthetic */ void lambda$onStartJob$0() {
        JobUtils.startAppLockJobService(this);
    }

    private /* synthetic */ void lambda$onStopJob$1() {
        JobUtils.startAppLockJobService(this);
    }

    public boolean onStartJob(JobParameters object) {
        object = ThreadPool.e();
        a a9 = new a(this);
        ((ThreadPool)object).d(a9);
        return false;
    }

    public boolean onStopJob(JobParameters object) {
        object = ThreadPool.e();
        b b9 = new b(this);
        ((ThreadPool)object).d(b9);
        return true;
    }
}

