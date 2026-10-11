/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.service;

import android.app.job.JobWorkItem;
import android.content.Intent;

public abstract class c {
    public static /* synthetic */ JobWorkItem a(Intent intent) {
        JobWorkItem jobWorkItem = new JobWorkItem(intent);
        return jobWorkItem;
    }
}

