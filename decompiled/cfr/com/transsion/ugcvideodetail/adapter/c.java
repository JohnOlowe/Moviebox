/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDetailFragment;
import com.transsion.ugcvideodetail.widget.UGCImmVideoItemView;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class c
extends BaseItemProvider {
    private final UGCImmVideoDetailFragment e;
    private final String f;
    private final String g;
    private final String h;
    private final int i;
    private final int j;

    public c(UGCImmVideoDetailFragment uGCImmVideoDetailFragment, String string2, String string3, String string4) {
        int n8;
        Intrinsics.h(uGCImmVideoDetailFragment, "fragment");
        Intrinsics.h(string2, "trackId");
        this.e = uGCImmVideoDetailFragment;
        this.f = string2;
        this.g = string3;
        this.h = string4;
        this.i = 1;
        this.j = n8 = R$layout.item_ugc_imm_video_detail;
    }

    public int l() {
        return this.i;
    }

    public int m() {
        return this.j;
    }

    public void y(BaseViewHolder object, UGCImmVideo uGCImmVideo) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(uGCImmVideo, "item");
        int n8 = R$id.viewImmVideoItem;
        Object object2 = object = ((BaseViewHolder)object).getView(n8);
        object2 = (UGCImmVideoItemView)object;
        object = this.g();
        if (object != null) {
            int n9 = ((BaseQuickAdapter)object).g0(uGCImmVideo);
            object = n9;
        } else {
            boolean bl = false;
            object = null;
        }
        UGCImmVideoDetailFragment uGCImmVideoDetailFragment = this.e;
        String string2 = this.f;
        String string3 = this.g;
        String string4 = this.h;
        ((UGCImmVideoItemView)object2).setData((Integer)object, uGCImmVideoDetailFragment, string2, string3, string4, uGCImmVideo);
    }

    public void z(BaseViewHolder object, UGCImmVideo object2, List list2) {
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        String string2 = "payloads";
        Intrinsics.h(list2, string2);
        super.f((BaseViewHolder)object, object2, list2);
        object2 = CollectionsKt.k0(list2);
        int n8 = R$id.viewImmVideoItem;
        object = (UGCImmVideoItemView)((BaseViewHolder)object).getView(n8);
        n8 = object2 instanceof Integer;
        if (n8 != 0) {
            object2 = (Number)object2;
            int n9 = ((Number)object2).intValue();
            ((UGCImmVideoItemView)object).setDownloadStatus(n9);
        }
    }
}

