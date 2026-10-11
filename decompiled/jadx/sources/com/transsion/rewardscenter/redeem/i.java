package com.transsion.rewardscenter.redeem;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.redeem.e;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class i extends BaseItemProvider {
    public int l() {
        return 0;
    }

    public int m() {
        return R$layout.redeem_title_item;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, e eVar) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(eVar, WebConstants.FIELD_ITEM);
        if (eVar instanceof e.c) {
            baseViewHolder.setText(R$id.tv_title, (CharSequence) ((e.c) eVar).a());
        }
    }
}
