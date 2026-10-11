/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup;

import com.google.firebase.remoteconfig.a;
import com.transsion.startup.StartupManager;
import kotlin.jvm.functions.Function2;

public final class e
implements Function2 {
    public final /* synthetic */ StartupManager a;

    public /* synthetic */ e(StartupManager startupManager) {
        this.a = startupManager;
    }

    public final Object invoke(Object object, Object object2) {
        StartupManager startupManager = this.a;
        boolean bl = (Boolean)object;
        object2 = (a)object2;
        return StartupManager.c(startupManager, bl, (a)object2);
    }
}

