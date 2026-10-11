/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

public final class DownloadPanelFragment$f
extends DiffUtil$e {
    DownloadPanelFragment$f() {
    }

    public boolean a(a a9, a a10) {
        long l8;
        long l9;
        long l10;
        long l11;
        int n8;
        Intrinsics.h(a9, "oldItem");
        String string2 = "newItem";
        Intrinsics.h(a10, string2);
        int n9 = a9 instanceof DownloadBean;
        boolean bl = false;
        if (n9 != 0 && (n9 = a10 instanceof DownloadBean) != 0 && (n9 = ((DownloadBean)(a9 = (DownloadBean)a9)).getStatus()) == (n8 = ((DownloadBean)(a10 = (DownloadBean)a10)).getStatus()) && (l11 = (l10 = (l9 = ((DownloadBean)a9).getProgress()) - (l8 = ((DownloadBean)a10).getProgress())) == 0L ? 0 : (l10 < 0L ? -1 : 1)) == false) {
            bl = true;
        }
        return bl;
    }

    public boolean b(a object, a object2) {
        Intrinsics.h(object, "oldItem");
        String string2 = "newItem";
        Intrinsics.h(object2, string2);
        boolean bl = object instanceof DownloadBean;
        if (bl && (bl = object2 instanceof DownloadBean)) {
            object = ((DownloadBean)object).getResourceId();
            object2 = ((DownloadBean)object2).getResourceId();
            return Intrinsics.c(object, object2);
        }
        return false;
    }
}

