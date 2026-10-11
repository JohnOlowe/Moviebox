/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.al.ka;

import com.transsion.al.ka.AppLockJobService;

public final class b
implements Runnable {
    public final /* synthetic */ AppLockJobService a;

    public /* synthetic */ b(AppLockJobService appLockJobService) {
        this.a = appLockJobService;
    }

    public final void run() {
        AppLockJobService.a(this.a);
    }
}

