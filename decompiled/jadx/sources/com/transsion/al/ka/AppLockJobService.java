package com.transsion.al.ka;

import android.app.job.JobParameters;
import android.app.job.JobService;
import com.tn.lib.thread.ThreadPool;

/* compiled from: source */
public class AppLockJobService extends JobService {
    private static final String TAG = "AppLockJobService";
    private int kJobId = 2;

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onStartJob$0() {
        JobUtils.startAppLockJobService(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onStopJob$1() {
        JobUtils.startAppLockJobService(this);
    }

    public boolean onStartJob(JobParameters jobParameters) {
        ThreadPool.e().d(new a(this));
        return false;
    }

    public boolean onStopJob(JobParameters jobParameters) {
        ThreadPool.e().d(new b(this));
        return true;
    }
}
