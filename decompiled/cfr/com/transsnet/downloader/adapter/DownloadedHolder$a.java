/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import com.blankj.utilcode.util.PermissionUtils$b;
import com.transsnet.downloader.viewmodel.a0;

public final class DownloadedHolder$a
implements PermissionUtils$b {
    final /* synthetic */ long a;

    DownloadedHolder$a(long l8) {
        this.a = l8;
    }

    public void onDenied() {
        long l8 = System.currentTimeMillis();
        long l9 = this.a;
        long l10 = (l8 -= l9) - (l9 = 500L);
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 < 0) {
            a0 a02 = a0.a;
            a02.x();
        }
    }

    public void onGranted() {
    }
}

