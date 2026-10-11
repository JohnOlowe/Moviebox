package com.transsion.usercenter.setting.adapter;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.TnTextView;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;
import vw.b;

/* compiled from: source */
public final class h extends BaseItemProvider {
    public int l() {
        return 2;
    }

    public int m() {
        return R$layout.user_item_title_setting;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, b bVar) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(bVar, WebConstants.FIELD_ITEM);
        ((TnTextView) baseViewHolder.getView(R$id.tvTitle)).setTextById(bVar.i());
    }
}
