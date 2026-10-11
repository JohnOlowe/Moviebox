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
import ly.i;

/* compiled from: source */
public final class f extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final i f71609e = new i();

    public int l() {
        return UGCDownloadStaggeredAdapter.ItemType.MORE_WAITING.ordinal();
    }

    public int m() {
        return R$layout.adapter_ugc_more_waiting_item;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, c cVar) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(cVar, WebConstants.FIELD_ITEM);
        ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) layoutParams).c(true);
        }
        this.f71609e.b(baseViewHolder, ((c.C0772c) cVar).b());
    }
}
