/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.service;

import android.content.Intent;
import com.transsion.push.service.JobIntentService;
import com.transsion.push.service.JobIntentService$e;

final class JobIntentService$d
implements JobIntentService$e {
    final Intent a;
    final int b;
    final /* synthetic */ JobIntentService c;

    JobIntentService$d(JobIntentService jobIntentService, Intent intent, int n8) {
        this.c = jobIntentService;
        this.a = intent;
        this.b = n8;
    }

    public void a() {
        JobIntentService jobIntentService = this.c;
        int n8 = this.b;
        jobIntentService.stopSelf(n8);
    }

    public Intent getIntent() {
        return this.a;
    }
}

