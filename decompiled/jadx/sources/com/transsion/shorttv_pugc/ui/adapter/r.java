package com.transsion.shorttv_pugc.ui.adapter;

import androidx.core.content.b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$drawable;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.base.widget.ShortTvGradientTextView;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/adapter/r;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lkotlin/ranges/IntRange;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "range", "<init>", "(Lkotlin/ranges/IntRange;)V", "", "E1", "holder", "item", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lkotlin/ranges/IntRange;)V", "F", "Lkotlin/ranges/IntRange;", "C1", "()Lkotlin/ranges/IntRange;", "D1", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class r extends BaseQuickAdapter {
    private IntRange F;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public r(IntRange intRange) {
        super(R$layout.short_tv_tab_list_item, (List) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(intRange, "range");
        this.F = intRange;
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, IntRange intRange) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(intRange, WebConstants.FIELD_ITEM);
        ShortTvGradientTextView shortTvGradientTextView = (ShortTvGradientTextView) baseViewHolder.getView(R$id.tab_text);
        int f11 = intRange.f();
        int h11 = intRange.h();
        shortTvGradientTextView.setText(f11 + "-" + h11);
        if (intRange.f() == this.F.f()) {
            baseViewHolder.setBackgroundResource(R$id.tab_root, R$drawable.short_tv_bg_video_list_tab_seleted);
            shortTvGradientTextView.setGradientColors(b.getColor(getContext(), R$color.short_tv_main_gradient_start), b.getColor(getContext(), R$color.short_tv_main_gradient_center), b.getColor(getContext(), R$color.short_tv_main_gradient_end));
            return;
        }
        baseViewHolder.setBackgroundResource(R$id.tab_root, R$drawable.shott_tv_bg_video_list_tab_unseleted);
        shortTvGradientTextView.setGradientColors(b.getColor(getContext(), R$color.short_tv_white_80), b.getColor(getContext(), R$color.short_tv_white_80), b.getColor(getContext(), R$color.short_tv_white_80));
    }

    public final IntRange C1() {
        return this.F;
    }

    public final void D1(IntRange intRange) {
        Intrinsics.h(intRange, "<set-?>");
        this.F = intRange;
    }

    public final void E1(IntRange intRange) {
        Intrinsics.h(intRange, "range");
        this.F = intRange;
        notifyDataSetChanged();
    }
}
