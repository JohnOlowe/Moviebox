/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result.provider;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$n;
import com.blankj.utilcode.util.i;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search.R$layout;
import com.transsion.search_pugc.constant.ResultCollectItemWrapper;
import com.transsion.search_pugc.constant.ResultCollectItemWrapper$Type;
import kotlin.jvm.internal.Intrinsics;

public final class a
extends BaseItemProvider {
    private final int e;

    public a() {
        int n8;
        this.e = n8 = ResultCollectItemWrapper$Type.FOOTER.ordinal();
    }

    public int l() {
        return this.e;
    }

    public int m() {
        return R$layout.search_collection_footer;
    }

    public void y(BaseViewHolder baseViewHolder, ResultCollectItemWrapper object) {
        int n8;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(object, "item");
        object = baseViewHolder.itemView.getLayoutParams();
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        object = (RecyclerView$n)object;
        ((ViewGroup.MarginLayoutParams)object).width = n8 = i.e(26.0f);
        ((ViewGroup.MarginLayoutParams)object).height = n8 = i.e(102.0f);
        baseViewHolder.itemView.setLayoutParams((ViewGroup.LayoutParams)object);
    }
}

