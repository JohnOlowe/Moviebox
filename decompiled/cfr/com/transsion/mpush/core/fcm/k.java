/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.fcm;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.transsion.mpush.core.fcm.m;

public final class k
implements OnCompleteListener {
    public final /* synthetic */ String a;

    public /* synthetic */ k(String string2) {
        this.a = string2;
    }

    public final void onComplete(Task task2) {
        m.c(this.a, task2);
    }
}

