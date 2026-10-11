package com.transsnet.downloader.ugc.adapter.provider;

import android.view.ViewGroup;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter;
import com.transsnet.downloader.ugc.adapter.c;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class e extends BaseItemProvider {
    public int l() {
        return UGCDownloadStaggeredAdapter.ItemType.FOR_YOU_TITLE.ordinal();
    }

    public int m() {
        return R$layout.adapter_ugc_foryou_title_item;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, c cVar) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(cVar, WebConstants.FIELD_ITEM);
        ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) layoutParams).c(true);
        }
    }
}
