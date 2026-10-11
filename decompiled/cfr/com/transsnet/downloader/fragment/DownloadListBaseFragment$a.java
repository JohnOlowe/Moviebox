/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadListBaseFragment$a
extends DiffUtil$e {
    DownloadListBaseFragment$a() {
    }

    public boolean a(DownloadBean downloadBean, DownloadBean downloadBean2) {
        long l8;
        long l9;
        long l10;
        boolean bl;
        Intrinsics.h(downloadBean, "oldItem");
        String string2 = "newItem";
        Intrinsics.h(downloadBean2, string2);
        int n8 = downloadBean.getStatus();
        int n9 = downloadBean2.getStatus();
        if (n8 == n9 && !(bl = (l10 = (l9 = downloadBean.getProgress()) - (l8 = downloadBean2.getProgress())) == 0L ? 0 : (l10 < 0L ? -1 : 1))) {
            bl = true;
        } else {
            bl = false;
            downloadBean = null;
        }
        return bl;
    }

    public boolean b(DownloadBean object, DownloadBean object2) {
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        object = ((DownloadBean)object).getResourceId();
        object2 = ((DownloadBean)object2).getResourceId();
        return Intrinsics.c(object, object2);
    }
}

