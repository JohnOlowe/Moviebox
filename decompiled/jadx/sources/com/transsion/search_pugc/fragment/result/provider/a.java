package com.transsion.search_pugc.fragment.result.provider;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.i;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search.R$layout;
import com.transsion.search_pugc.constant.ResultCollectItemWrapper;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f64650e = ResultCollectItemWrapper.Type.FOOTER.ordinal();

    public int l() {
        return this.f64650e;
    }

    public int m() {
        return R$layout.search_collection_footer;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, ResultCollectItemWrapper resultCollectItemWrapper) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(resultCollectItemWrapper, WebConstants.FIELD_ITEM);
        ViewGroup.LayoutParams layoutParams = baseViewHolder.itemView.getLayoutParams();
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.n nVar = (RecyclerView.n) layoutParams;
        nVar.width = i.e(26.0f);
        nVar.height = i.e(102.0f);
        baseViewHolder.itemView.setLayoutParams(nVar);
    }
}
