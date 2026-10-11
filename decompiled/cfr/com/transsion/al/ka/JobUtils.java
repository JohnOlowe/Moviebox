/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.al.ka;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import com.transsion.al.ka.AppLockJobService;
import com.transsion.al.ka.c;

public class JobUtils {
    private static final String TAG = "JobUtils";

    public static void startAppLockJobService(Context object) {
        String string2 = ((Context)object).getPackageName();
        String string3 = AppLockJobService.class.getName();
        Object object2 = new ComponentName(string2, string3);
        int n8 = 101;
        Object object3 = new JobInfo.Builder(n8, (ComponentName)object2);
        ((JobInfo.Builder)object3).setRequiredNetworkType(1);
        ((JobInfo.Builder)object3).setPersisted(false);
        ((JobInfo.Builder)object3).setMinimumLatency(60000L);
        long l8 = 75000L;
        ((JobInfo.Builder)object3).setOverrideDeadline(l8);
        object3 = ((JobInfo.Builder)object3).build();
        object2 = "jobscheduler";
        object = (JobScheduler)((Context)object).getSystemService((String)object2);
        ((JobScheduler)object).cancel(n8);
        try {
            ((JobScheduler)object).schedule((JobInfo)object3);
        }
        catch (Exception exception) {
            object = exception.getCause();
            object3 = "";
            object2 = TAG;
            c.c((String)object2, (Throwable)object, (String)object3);
        }
    }
}

