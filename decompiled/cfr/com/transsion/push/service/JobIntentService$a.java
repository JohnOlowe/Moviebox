/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.service;

import android.content.Intent;
import android.os.AsyncTask;
import com.transsion.push.service.JobIntentService;

final class JobIntentService$a
extends AsyncTask {
    final /* synthetic */ JobIntentService a;

    JobIntentService$a(JobIntentService jobIntentService) {
        this.a = jobIntentService;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected Void a(Void ... object) {
        while ((object = this.a.a()) != null) {
            JobIntentService jobIntentService;
            try {
                jobIntentService = this.a;
            }
            catch (Exception exception) {
                continue;
            }
            Intent intent = object.getIntent();
            jobIntentService.e(intent);
            object.a();
        }
        return null;
    }

    protected void b(Void void_) {
        this.a.f();
    }

    protected void c(Void void_) {
        this.a.f();
    }
}

