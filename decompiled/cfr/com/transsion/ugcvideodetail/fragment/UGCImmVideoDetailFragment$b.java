/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import ny.d;

public final class UGCImmVideoDetailFragment$b
extends d {
    final /* synthetic */ UGCImmVideoDetailFragment a;

    UGCImmVideoDetailFragment$b(UGCImmVideoDetailFragment uGCImmVideoDetailFragment) {
        this.a = uGCImmVideoDetailFragment;
    }

    public void h(DownloadBean downloadBean, int n8) {
        Intrinsics.h(downloadBean, "bean");
        Iterator iterator = UGCImmVideoDetailFragment.v0(this.a);
        int n9 = -1;
        if (iterator != null && (iterator = ((BaseQuickAdapter)((Object)iterator)).getData()) != null) {
            boolean bl;
            iterator = iterator.iterator();
            int n10 = 0;
            while (bl = iterator.hasNext()) {
                Object object = ((UGCImmVideo)iterator.next()).getUgcVideo();
                if (object != null) {
                    object = ((UGCVideo)object).getUgcVideoId();
                } else {
                    bl = false;
                    object = null;
                }
                String string2 = downloadBean.getUgcVideoId();
                bl = Intrinsics.c(object, string2);
                if (bl) {
                    n9 = n10;
                    break;
                }
                ++n10;
            }
        }
        if (n9 >= 0 && (iterator = UGCImmVideoDetailFragment.v0(this.a)) != null) {
            Integer n11 = n8;
            ((RecyclerView$Adapter)((Object)iterator)).notifyItemChanged(n9, n11);
        }
        UGCImmVideoDetailFragment.w0(this.a, downloadBean);
    }
}

