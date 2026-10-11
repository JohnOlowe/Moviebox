/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.internal.Intrinsics;

public final class LocalVideoMiddleSeriesListFragment$b
extends DiffUtil$e {
    LocalVideoMiddleSeriesListFragment$b() {
    }

    public boolean a(DownloadBean object, DownloadBean object2) {
        boolean bl;
        long l8;
        long l9;
        long l10;
        int n8;
        Intrinsics.h(object, "oldItem");
        Intrinsics.h(object2, "newItem");
        String string2 = ((DownloadBean)object).getResourceId();
        String string3 = ((DownloadBean)object2).getResourceId();
        int n9 = Intrinsics.c(string2, string3);
        if (n9 != 0 && (n9 = ((DownloadBean)object).getStatus()) == (n8 = ((DownloadBean)object2).getStatus()) && (n9 = (int)((l10 = (l9 = ((DownloadBean)object).getProgress()) - (l8 = ((DownloadBean)object2).getProgress())) == 0L ? 0 : (l10 < 0L ? -1 : 1))) == 0 && (bl = Intrinsics.c(object = ((DownloadBean)object).getUpdateTimeStamp(), object2 = ((DownloadBean)object2).getUpdateTimeStamp()))) {
            bl = true;
        } else {
            bl = false;
            object = null;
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

