package com.transsnet.downloader.ugc.adapter.provider;

import android.view.ViewGroup;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.ugc.adapter.UGCDownloadStaggeredAdapter;
import com.transsnet.downloader.ugc.adapter.c;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ly.g;

/* compiled from: source */
public final class c extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final g f71606e = new g();

    public int l() {
        return UGCDownloadStaggeredAdapter.ItemType.DOWNLOADING.ordinal();
    }

    public int m() {
        return R$layout.adapter_downloading_item;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, com.transsnet.downloader.ugc.adapter.c cVar) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(cVar, WebConstants.FIELD_ITEM);
        ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) layoutParams).c(true);
        }
        this.f71606e.b(baseViewHolder, ((c.C0772c) cVar).b());
    }

    /* renamed from: z */
    public void f(BaseViewHolder baseViewHolder, com.transsnet.downloader.ugc.adapter.c cVar, List list) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(cVar, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) layoutParams).c(true);
        }
        this.f71606e.f(baseViewHolder, ((c.C0772c) cVar).b(), list);
    }
}
