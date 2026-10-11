/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.guard;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadGuard$a
implements ServiceConnection {
    DownloadGuard$a() {
    }

    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Intrinsics.h(componentName, "name");
        Intrinsics.h(iBinder, "service");
    }

    public void onServiceDisconnected(ComponentName componentName) {
        Intrinsics.h(componentName, "name");
    }
}

