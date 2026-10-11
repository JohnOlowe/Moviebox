package com.transsion.ugcvideodetail.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;
import com.transsion.ugcvideodetail.widget.UGCImmVideoItemView;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final UGCImmVideoDetailFragment f68133e;

    /* renamed from: f  reason: collision with root package name */
    private final String f68134f;

    /* renamed from: g  reason: collision with root package name */
    private final String f68135g;

    /* renamed from: h  reason: collision with root package name */
    private final String f68136h;

    /* renamed from: i  reason: collision with root package name */
    private final int f68137i = 1;

    /* renamed from: j  reason: collision with root package name */
    private final int f68138j = R$layout.item_ugc_imm_video_detail;

    public c(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, String str, String str2, String str3) {
        Intrinsics.h(uGCImmVideoDetailFragment, "fragment");
        Intrinsics.h(str, "trackId");
        this.f68133e = uGCImmVideoDetailFragment;
        this.f68134f = str;
        this.f68135g = str2;
        this.f68136h = str3;
    }

    public int l() {
        return this.f68137i;
    }

    public int m() {
        return this.f68138j;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, UGCImmVideo uGCImmVideo) {
        Integer num;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(uGCImmVideo, WebConstants.FIELD_ITEM);
        UGCImmVideoItemView uGCImmVideoItemView = (UGCImmVideoItemView) baseViewHolder.getView(R$id.viewImmVideoItem);
        BaseProviderMultiAdapter g11 = g();
        if (g11 != null) {
            num = Integer.valueOf(g11.g0(uGCImmVideo));
        } else {
            num = null;
        }
        uGCImmVideoItemView.setData(num, this.f68133e, this.f68134f, this.f68135g, this.f68136h, uGCImmVideo);
    }

    /* renamed from: z */
    public void f(BaseViewHolder baseViewHolder, UGCImmVideo uGCImmVideo, List list) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(uGCImmVideo, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.f(baseViewHolder, uGCImmVideo, list);
        Object k02 = CollectionsKt.k0(list);
        UGCImmVideoItemView uGCImmVideoItemView = (UGCImmVideoItemView) baseViewHolder.getView(R$id.viewImmVideoItem);
        if (k02 instanceof Integer) {
            uGCImmVideoItemView.setDownloadStatus(((Number) k02).intValue());
        }
    }
}
