/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.adapter.provider;

import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.StaggeredGridLayoutManager$b;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter$ItemType;
import com.transsnet.downloader.ugc.adapter.c;
import com.transsnet.downloader.ugc.adapter.c$a;
import kotlin.jvm.internal.Intrinsics;

public final class a
extends BaseItemProvider {
    public int l() {
        return UGCDownloadStaggeredAdapter$ItemType.ALL_EP_BTN.ordinal();
    }

    public int m() {
        return R$layout.adapter_download_item_all_ep;
    }

    public void y(BaseViewHolder object, c c9) {
        Intrinsics.h(object, "helper");
        String string2 = "item";
        Intrinsics.h(c9, string2);
        object = ((RecyclerView$b0)object).itemView.getLayoutParams();
        boolean bl = object instanceof StaggeredGridLayoutManager$b;
        if (bl) {
            object = (StaggeredGridLayoutManager$b)object;
            bl = true;
            ((StaggeredGridLayoutManager$b)object).c(bl);
        }
        ((c$a)c9).a();
    }
}

