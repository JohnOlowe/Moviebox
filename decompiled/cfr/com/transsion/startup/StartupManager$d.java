/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup;

import com.therouter.TheRouter;
import com.transsion.fissionapi.IFissionProvider;
import com.transsion.fissionapi.IFissionProvider$a;
import com.transsion.startup.StartupManager;
import com.transsion.upload.log.UploadLoggerManager;
import rm.b;

public final class StartupManager$d
implements b {
    final /* synthetic */ StartupManager a;

    StartupManager$d(StartupManager startupManager) {
        this.a = startupManager;
    }

    public void a() {
        StartupManager.x(this.a, true);
        StartupManager.u(this.a);
    }

    public void b() {
        Object object = new Object[]{};
        Class<IFissionProvider> clazz = IFissionProvider.class;
        object = (IFissionProvider)TheRouter.d(clazz, object);
        boolean bl = true;
        if (object != null) {
            IFissionProvider$a.a((IFissionProvider)object, false, bl ? 1 : 0, null);
        }
        UploadLoggerManager.a.g();
        StartupManager.w(this.a);
        StartupManager.x(this.a, bl);
        StartupManager.u(this.a);
    }
}

