/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.os.Handler;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.ugc.adapter.c;
import com.transsnet.downloader.ugc.adapter.c$c;
import com.transsnet.downloader.ugc.fragment.UGCDownloadingListFragment;
import com.transsnet.downloader.ugc.fragment.f0;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import ny.d;

public final class UGCDownloadingListFragment$b
extends d {
    final /* synthetic */ UGCDownloadingListFragment a;

    UGCDownloadingListFragment$b(UGCDownloadingListFragment uGCDownloadingListFragment) {
        this.a = uGCDownloadingListFragment;
    }

    public static /* synthetic */ void i(UGCDownloadingListFragment uGCDownloadingListFragment) {
        UGCDownloadingListFragment$b.j(uGCDownloadingListFragment);
    }

    private static final void j(UGCDownloadingListFragment uGCDownloadingListFragment) {
        uGCDownloadingListFragment.x0().H();
    }

    public void h(DownloadBean object, int n8) {
        Object object2 = "bean";
        Intrinsics.h(object, (String)object2);
        int n9 = 5;
        if (n8 == n9) {
            a$a a$a = lg.a.a;
            String string2 = this.a.getTAG();
            int n10 = 4;
            String string3 = "onRefresh completed -> refresh all";
            a$a.f(a$a, string2, string3, false, n10, null);
            object = UGCDownloadingListFragment.p1(this.a);
            UGCDownloadingListFragment uGCDownloadingListFragment = this.a;
            object2 = new f0(uGCDownloadingListFragment);
            long l8 = 500L;
            ((Handler)object).postDelayed((Runnable)object2, l8);
        } else {
            boolean bl;
            Object object3;
            int n11;
            Object object4 = this.a.D0();
            n9 = -1;
            if (object4 != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null) {
                object4 = object4.iterator();
                n11 = 0;
                object3 = null;
                while (bl = object4.hasNext()) {
                    String string4;
                    Object object5 = (c)object4.next();
                    boolean bl2 = object5 instanceof c$c;
                    if (bl2 && (bl = Intrinsics.c(object5 = ((c$c)object5).b().getResourceId(), string4 = ((DownloadBean)object).getResourceId()))) {
                        n9 = n11;
                        break;
                    }
                    ++n11;
                }
            }
            if (n9 >= 0) {
                object4 = this.a.D0();
                n11 = 0;
                object3 = null;
                if (object4 != null) {
                    object4 = (c)((BaseQuickAdapter)object4).getItem(n9);
                } else {
                    n8 = 0;
                    object4 = null;
                }
                bl = object4 instanceof c$c;
                if (bl) {
                    object3 = object4;
                    object3 = (c$c)object4;
                }
                if (object3 != null) {
                    object4 = ((c$c)object3).a((DownloadBean)object);
                    object3 = this.a.D0();
                    if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
                        object4 = (c)object3.set(n9, object4);
                    }
                    if ((object4 = this.a.D0()) != null) {
                        ((RecyclerView$Adapter)object4).notifyItemChanged(n9, object);
                    }
                }
            }
        }
    }
}

