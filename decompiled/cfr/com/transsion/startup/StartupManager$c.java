/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup;

import android.app.Application;
import com.transsion.baselib.report.l$a;
import com.transsion.startup.StartupManager;
import kotlin.jvm.internal.Intrinsics;
import yt.a;

public final class StartupManager$c
implements l$a {
    final /* synthetic */ StartupManager a;

    StartupManager$c(StartupManager startupManager) {
        this.a = startupManager;
    }

    public void onBackgroundStatusChange(boolean bl) {
        if (bl) {
            a a9 = StartupManager.h(this.a);
            Application application = StartupManager.f(this.a);
            if (application == null) {
                Intrinsics.z("app");
                application = null;
            }
            a9.b(application);
        }
    }
}

