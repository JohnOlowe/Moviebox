package com.transsion.shorttv_pugc.ui.adapter.provider;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.ShortTvItemType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class r extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final String f66300e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f66301f;

    public r(String str, boolean z10) {
        Intrinsics.h(str, "pageName");
        this.f66300e = str;
        this.f66301f = z10;
    }

    public int l() {
        return ShortTvItemType.TRENDING.ordinal();
    }

    public int m() {
        return R$layout.pugc_short_tv_item_trending;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(operateItem, "data");
    }
}
