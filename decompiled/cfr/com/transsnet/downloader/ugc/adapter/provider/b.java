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
import com.transsnet.downloader.ugc.adapter.c$b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ly.f;

public final class b
extends BaseItemProvider {
    private final f e;

    public b() {
        f f9;
        this.e = f9 = new f();
    }

    public int l() {
        return UGCDownloadStaggeredAdapter$ItemType.DOWNLOADED.ordinal();
    }

    public int m() {
        return R$layout.adapter_downloaded_item;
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
        object = ((c$b)object).b();
        this.e.A(baseViewHolder, (DownloadBean)object);
    }

    public void z(BaseViewHolder baseViewHolder, c object, List list2) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(object, "item");
        Intrinsics.h(list2, "payloads");
        ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
        boolean bl = layoutParams instanceof StaggeredGridLayoutManager$b;
        if (bl) {
            layoutParams = (StaggeredGridLayoutManager$b)layoutParams;
            bl = true;
            ((StaggeredGridLayoutManager$b)layoutParams).c(bl);
        }
        object = ((c$b)object).b();
        this.e.B(baseViewHolder, (DownloadBean)object, list2);
    }
}

