/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.values.adapter;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.bean.SearchValuesRelatedCollectionEntity;
import kotlin.jvm.internal.Intrinsics;

public final class d
extends BaseItemProvider {
    public int l() {
        return 0;
    }

    public int m() {
        return R$layout.item_search_values_title_layout;
    }

    public void y(BaseViewHolder baseViewHolder, SearchValuesRelatedCollectionEntity object) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(object, "item");
        int n8 = R$id.tvTopTitle;
        object = ((SearchValuesRelatedCollectionEntity)object).getTitle();
        baseViewHolder.setText(n8, (CharSequence)object);
    }
}

