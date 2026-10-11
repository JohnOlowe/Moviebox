/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.al.ka;

import com.transsion.al.ka.AppLockJobService;

public final class a
implements Runnable {
    public final /* synthetic */ AppLockJobService a;

    public /* synthetic */ a(AppLockJobService appLockJobService) {
        this.a = appLockJobService;
    }

    public final void run() {
        AppLockJobService.b(this.a);
    }
}

