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
public final class a extends BaseItemProvider {
    public int l() {
        return UGCDownloadStaggeredAdapter.ItemType.ALL_EP_BTN.ordinal();
    }

    public int m() {
        return R$layout.adapter_download_item_all_ep;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, c cVar) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(cVar, WebConstants.FIELD_ITEM);
        ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) layoutParams).c(true);
        }
        ((c.a) cVar).a();
    }
}
