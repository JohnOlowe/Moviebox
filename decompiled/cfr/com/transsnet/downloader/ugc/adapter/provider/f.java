/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.adapter.provider;

import android.view.ViewGroup;
import androidx.recyclerview.widget.StaggeredGridLayoutManager$b;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter$ItemType;
import com.transsnet.downloader.ugc.adapter.c;
import com.transsnet.downloader.ugc.adapter.c$c;
import kotlin.jvm.internal.Intrinsics;
import ly.i;

public final class f
extends BaseItemProvider {
    private final i e;

    public f() {
        i i8;
        this.e = i8 = new i();
    }

    public int l() {
        return UGCDownloadStaggeredAdapter$ItemType.MORE_WAITING.ordinal();
    }

    public int m() {
        return R$layout.adapter_ugc_more_waiting_item;
    }

    public void y(BaseViewHolder baseViewHolder, c object) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(object, "item");
        ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
        boolean bl = layoutParams instanceof StaggeredGridLayoutManager$b;
        if (bl) {
            layoutParams = (StaggeredGridLayoutManager$b)layoutParams;
            bl = true;
            ((StaggeredGridLayoutManager$b)layoutParams).c(bl);
        }
        object = ((c$c)object).b();
        this.e.y(baseViewHolder, (DownloadBean)object);
    }
}

