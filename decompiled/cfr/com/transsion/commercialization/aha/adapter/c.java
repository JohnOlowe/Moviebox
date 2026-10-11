/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.aha.adapter;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.bean.AhaGameAllGames;
import com.transsion.bean.GameLayoutType;
import com.transsion.commercialization.R$id;
import com.transsion.commercialization.R$layout;
import kotlin.jvm.internal.Intrinsics;

public final class c
extends BaseItemProvider {
    private final int e;

    public c() {
        int n8;
        this.e = n8 = GameLayoutType.ITEM_TITLE.ordinal();
    }

    public int l() {
        return this.e;
    }

    public int m() {
        return R$layout.item_aha_game_title;
    }

    public void y(BaseViewHolder baseViewHolder, AhaGameAllGames object) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(object, "item");
        int n8 = R$id.tv_title;
        object = ((AhaGameAllGames)object).getTitle();
        baseViewHolder.setText(n8, (CharSequence)object);
    }
}

