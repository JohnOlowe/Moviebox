package com.transsion.search.fragment.values.adapter;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.bean.SearchValuesRelatedCollectionEntity;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class d extends BaseItemProvider {
    public int l() {
        return 0;
    }

    public int m() {
        return R$layout.item_search_values_title_layout;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, SearchValuesRelatedCollectionEntity searchValuesRelatedCollectionEntity) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(searchValuesRelatedCollectionEntity, WebConstants.FIELD_ITEM);
        baseViewHolder.setText(R$id.tvTopTitle, (CharSequence) searchValuesRelatedCollectionEntity.getTitle());
    }
}
