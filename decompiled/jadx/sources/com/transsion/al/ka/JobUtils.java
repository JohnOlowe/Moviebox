package com.transsion.al.ka;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;

/* compiled from: source */
public class JobUtils {
    private static final String TAG = "JobUtils";

    public static void startAppLockJobService(Context context) {
        JobInfo.Builder builder = new JobInfo.Builder(101, new ComponentName(context.getPackageName(), AppLockJobService.class.getName()));
        builder.setRequiredNetworkType(1);
        builder.setPersisted(false);
        builder.setMinimumLatency(60000);
        builder.setOverrideDeadline(75000);
        JobInfo build = builder.build();
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        jobScheduler.cancel(101);
        try {
            jobScheduler.schedule(build);
        } catch (Exception e11) {
            c.c(TAG, e11.getCause(), "");
        }
    }
}
