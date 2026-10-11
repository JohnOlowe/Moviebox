/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.service;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.content.Intent;
import android.util.Log;
import androidx.core.app.j;
import androidx.core.app.k;
import com.transsion.push.service.JobIntentService$e;
import com.transsion.push.service.JobIntentService$f;

final class JobIntentService$f$a
implements JobIntentService$e {
    final JobWorkItem a;
    final /* synthetic */ JobIntentService$f b;

    JobIntentService$f$a(JobIntentService$f jobIntentService$f, JobWorkItem jobWorkItem) {
        this.b = jobIntentService$f;
        this.a = jobWorkItem;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a() {
        Object object = this.b.b;
        synchronized (object) {
            Throwable throwable2;
            block9: {
                block6: {
                    SecurityException securityException2;
                    block8: {
                        IllegalArgumentException illegalArgumentException2;
                        try {
                            Object object2 = this.b;
                            object2 = ((JobIntentService$f)object2).c;
                            if (object2 == null) break block6;
                            try {
                                JobWorkItem jobWorkItem = this.a;
                                k.a((JobParameters)object2, jobWorkItem);
                                break block6;
                            }
                            catch (IllegalArgumentException illegalArgumentException2) {
                            }
                            catch (SecurityException securityException2) {
                                break block8;
                            }
                        }
                        catch (Throwable throwable2) {
                            break block9;
                        }
                        String string2 = "JobServiceEngineImpl";
                        String string3 = "IllegalArgumentException: Failed to run mParams.completeWork(mJobWork)!";
                        Log.e(string2, string3, illegalArgumentException2);
                        break block6;
                    }
                    String string4 = "JobServiceEngineImpl";
                    String string5 = "SecurityException: Failed to run mParams.completeWork(mJobWork)!";
                    Log.e(string4, string5, securityException2);
                }
                return;
            }
            throw throwable2;
        }
    }

    public Intent getIntent() {
        return j.a(this.a);
    }
}

