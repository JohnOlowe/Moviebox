package com.transsion.shorttv.ui.adapter.provider;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$layout;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;
import xs.a;

/* compiled from: source */
public final class b extends BaseItemProvider {
    public int l() {
        return -1;
    }

    public int m() {
        return R$layout.layout_view_container;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, a aVar) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(aVar, WebConstants.FIELD_ITEM);
    }
}
