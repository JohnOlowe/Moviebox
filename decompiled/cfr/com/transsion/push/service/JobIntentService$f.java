/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.service;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Log;
import androidx.core.app.i;
import androidx.core.app.j;
import com.transsion.push.service.JobIntentService;
import com.transsion.push.service.JobIntentService$b;
import com.transsion.push.service.JobIntentService$e;
import com.transsion.push.service.JobIntentService$f$a;
import com.transsion.push.service.a;

final class JobIntentService$f
extends JobServiceEngine
implements JobIntentService$b {
    final JobIntentService a;
    final Object b;
    JobParameters c;

    JobIntentService$f(JobIntentService jobIntentService) {
        super(jobIntentService);
        Object object;
        this.b = object = new Object();
        this.a = jobIntentService;
    }

    public IBinder a() {
        return com.transsion.push.service.a.a(this);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public JobIntentService$e b() {
        Object object = this.b;
        synchronized (object) {
            Throwable throwable2;
            block7: {
                Parcelable parcelable = this.c;
                ClassLoader classLoader = null;
                if (parcelable == null) {
                    return null;
                }
                {
                    catch (Throwable throwable2) {
                        break block7;
                    }
                    try {
                        parcelable = i.a(parcelable);
                    }
                    catch (SecurityException securityException) {}
                    // MONITOREXIT @DISABLED, blocks:[3, 5] lbl14 : MonitorExitStatement: MONITOREXIT : var1_1
                    if (parcelable == null) return null;
                    object = j.a((JobWorkItem)parcelable);
                    classLoader = ((Context)this.a).getClassLoader();
                    ((Intent)object).setExtrasClassLoader(classLoader);
                    return new JobIntentService$f$a(this, (JobWorkItem)parcelable);
                    String string2 = "JobServiceEngineImpl";
                    String string3 = "Failed to run mParams.dequeueWork()!";
                    {
                        Log.e(string2, string3, securityException);
                        return null;
                    }
                }
            }
            throw throwable2;
        }
    }

    public boolean onStartJob(JobParameters jobParameters) {
        this.c = jobParameters;
        this.a.c(false);
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean onStopJob(JobParameters object) {
        object = this.a;
        boolean bl = ((JobIntentService)object).b();
        Object object2 = this.b;
        synchronized (object2) {
            this.c = null;
            return bl;
        }
    }
}

