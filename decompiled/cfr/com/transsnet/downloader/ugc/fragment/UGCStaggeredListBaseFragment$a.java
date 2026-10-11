/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import androidx.recyclerview.widget.DiffUtil$e;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.ugc.adapter.c;
import com.transsnet.downloader.ugc.adapter.c$b;
import com.transsnet.downloader.ugc.adapter.c$c;
import com.transsnet.downloader.ugc.adapter.c$e;
import kotlin.jvm.internal.Intrinsics;

public final class UGCStaggeredListBaseFragment$a
extends DiffUtil$e {
    UGCStaggeredListBaseFragment$a() {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean a(c object, c object2) {
        Intrinsics.h(object, "oldItem");
        Object object3 = "newItem";
        Intrinsics.h(object2, (String)object3);
        int n8 = object instanceof c$c;
        boolean bl = true;
        if (n8 != 0 && (n8 = object2 instanceof c$c) != 0) {
            long l8;
            DownloadBean downloadBean;
            int n9;
            object3 = ((c$c)(object = (c$c)object)).b();
            n8 = ((DownloadBean)object3).getStatus();
            if (n8 != (n9 = (downloadBean = ((c$c)(object2 = (c$c)object2)).b()).getStatus())) return false;
            long l9 = ((c$c)object).b().getProgress();
            long l10 = l9 - (l8 = ((DownloadBean)(object = ((c$c)object2).b())).getProgress());
            long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (l11 != false) return false;
            return bl;
        } else {
            n8 = object instanceof c$b;
            if (n8 != 0 && (n8 = object2 instanceof c$b) != 0) {
                long l12;
                DownloadBean downloadBean;
                int n10;
                object3 = ((c$b)(object = (c$b)object)).b();
                n8 = ((DownloadBean)object3).getStatus();
                if (n8 != (n10 = (downloadBean = ((c$b)(object2 = (c$b)object2)).b()).getStatus())) return false;
                long l13 = ((c$b)object).b().getProgress();
                long l14 = l13 - (l12 = ((DownloadBean)(object = ((c$b)object2).b())).getProgress());
                long l15 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
                if (l15 != false) return false;
                return bl;
            } else {
                n8 = object instanceof c$e;
                if (n8 == 0) return false;
                n8 = object2 instanceof c$e;
                if (n8 == 0) return false;
                object = ((c$e)object).a().getUgcVideoId();
                object2 = ((c$e)object2).a().getUgcVideoId();
                return Intrinsics.c(object, object2);
            }
        }
    }

    public boolean b(c object, c object2) {
        boolean bl;
        Intrinsics.h(object, "oldItem");
        String string2 = "newItem";
        Intrinsics.h(object2, string2);
        boolean bl2 = object instanceof c$c;
        if (bl2 && (bl2 = object2 instanceof c$c)) {
            object = ((c$c)object).b().getResourceId();
            object2 = ((c$c)object2).b().getResourceId();
            bl = Intrinsics.c(object, object2);
        } else {
            bl2 = object instanceof c$b;
            if (bl2 && (bl2 = object2 instanceof c$b)) {
                object = ((c$b)object).b().getResourceId();
                object2 = ((c$b)object2).b().getResourceId();
                bl = Intrinsics.c(object, object2);
            } else {
                bl2 = object instanceof c$e;
                if (bl2 && (bl2 = object2 instanceof c$e)) {
                    object = ((c$e)object).a().getUgcVideoId();
                    object2 = ((c$e)object2).a().getUgcVideoId();
                    bl = Intrinsics.c(object, object2);
                } else {
                    bl = false;
                    object = null;
                }
            }
        }
        return bl;
    }
}

