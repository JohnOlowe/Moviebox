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
import ly.f;

/* compiled from: source */
public final class b extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final f f71605e = new f();

    public int l() {
        return UGCDownloadStaggeredAdapter.ItemType.DOWNLOADED.ordinal();
    }

    public int m() {
        return R$layout.adapter_downloaded_item;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, c cVar) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(cVar, WebConstants.FIELD_ITEM);
        ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) layoutParams).c(true);
        }
        this.f71605e.b(baseViewHolder, ((c.b) cVar).b());
    }

    /* renamed from: z */
    public void f(BaseViewHolder baseViewHolder, c cVar, List list) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(cVar, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) layoutParams).c(true);
        }
        this.f71605e.f(baseViewHolder, ((c.b) cVar).b(), list);
    }
}
