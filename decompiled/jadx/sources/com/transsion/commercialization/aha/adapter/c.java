package com.transsion.commercialization.aha.adapter;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.bean.AhaGameAllGames;
import com.transsion.bean.GameLayoutType;
import com.transsion.commercialization.R$id;
import com.transsion.commercialization.R$layout;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f52944e = GameLayoutType.ITEM_TITLE.ordinal();

    public int l() {
        return this.f52944e;
    }

    public int m() {
        return R$layout.item_aha_game_title;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, AhaGameAllGames ahaGameAllGames) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(ahaGameAllGames, WebConstants.FIELD_ITEM);
        baseViewHolder.setText(R$id.tv_title, (CharSequence) ahaGameAllGames.getTitle());
    }
}
