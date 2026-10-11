/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.g;

public abstract class g$a {
    public static /* synthetic */ void a(g object, DownloadBean downloadBean, boolean bl, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                bl = false;
            }
            object.t(downloadBean, bl);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resume");
        throw object;
    }
}

