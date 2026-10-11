package com.transsion.search_pugc.fragment.result.adapter;

import androidx.core.content.b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.search.R$drawable;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search_pugc.bean.SecondTab;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/transsion/search_pugc/fragment/result/adapter/c;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/search_pugc/bean/SecondTab;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "secondTab", "<init>", "(Lcom/transsion/search_pugc/bean/SecondTab;)V", "", "E1", "holder", "item", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/search_pugc/bean/SecondTab;)V", "F", "Lcom/transsion/search_pugc/bean/SecondTab;", "C1", "()Lcom/transsion/search_pugc/bean/SecondTab;", "D1", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class c extends BaseQuickAdapter {
    private SecondTab F;

    public c(SecondTab secondTab) {
        super(R$layout.item_search_result_tab_ugc, (List) null, 2, (DefaultConstructorMarker) null);
        this.F = secondTab;
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, SecondTab secondTab) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(secondTab, WebConstants.FIELD_ITEM);
        baseViewHolder.setText(R$id.tab_text, (CharSequence) secondTab.getTagValue());
        GradientTextView gradientTextView = (GradientTextView) baseViewHolder.getView(R$id.tab_text);
        if (Intrinsics.c(secondTab, this.F)) {
            baseViewHolder.setBackgroundResource(R$id.tab_root, R$drawable.bg_search_secondtab_seleted);
            gradientTextView.setGradientColors(b.getColor(getContext(), R$color.brand_new_gradient_start), b.getColor(getContext(), R$color.brand_new_gradient_center), b.getColor(getContext(), R$color.brand_new_gradient_end));
            return;
        }
        baseViewHolder.setBackgroundResource(R$id.tab_root, R$drawable.bg_search_secondtab_unseleted);
        gradientTextView.setGradientColors(b.getColor(getContext(), R$color.white_80), b.getColor(getContext(), R$color.white_80), b.getColor(getContext(), R$color.white_80));
    }

    public final SecondTab C1() {
        return this.F;
    }

    public final void D1(SecondTab secondTab) {
        this.F = secondTab;
    }

    public final void E1(SecondTab secondTab) {
        this.F = secondTab;
        notifyDataSetChanged();
    }
}
