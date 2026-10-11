/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.version.update;

import com.transsion.version.update.UpdateManager;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class UpdateManager$a {
    private UpdateManager$a() {
    }

    public /* synthetic */ UpdateManager$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UpdateManager a() {
        UpdateManager updateManager = UpdateManager.a();
        if (updateManager == null) {
            synchronized (this) {
                updateManager = new UpdateManager();
                UpdateManager.b(updateManager);
            }
        }
        return updateManager;
    }
}

