package com.transsion.home.adapter;

import androidx.core.content.b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.CategoryType;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/transsion/home/adapter/f;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/home/bean/CategoryType;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "<init>", "()V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/home/bean/CategoryType;)V", "", "position", "E1", "(I)V", "D1", "()I", "C1", "()Lcom/transsion/home/bean/CategoryType;", "F", "I", "currentSelectedPosition", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class f extends BaseQuickAdapter {
    public static final int G = 8;
    private int F;

    public f() {
        super(R$layout.item_ranking_category, (List) null, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, CategoryType categoryType) {
        boolean z10;
        boolean z11;
        int i11;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(categoryType, WebConstants.FIELD_ITEM);
        int layoutPosition = baseViewHolder.getLayoutPosition();
        boolean z12 = false;
        if (layoutPosition == this.F) {
            z10 = true;
        } else {
            z10 = false;
        }
        GradientTextView gradientTextView = (GradientTextView) baseViewHolder.getView(R$id.ranking_category_name);
        String name = categoryType.getName();
        if (name == null) {
            name = "";
        }
        gradientTextView.setText(name);
        if (z10) {
            gradientTextView.setGradientColors(b.getColor(getContext(), R$color.brand_new_gradient_start), b.getColor(getContext(), R$color.brand_new_gradient_center), b.getColor(getContext(), R$color.brand_new_gradient_end));
        } else {
            gradientTextView.setGradientColors(b.getColor(getContext(), R$color.white_60), b.getColor(getContext(), R$color.white_60), b.getColor(getContext(), R$color.white_60));
        }
        int i12 = this.F;
        if (layoutPosition == i12 - 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (layoutPosition == i12 + 1) {
            z12 = true;
        }
        if (z10) {
            i11 = R$drawable.bg_ranking_category_selected;
        } else if (z11) {
            i11 = R$drawable.bg_ranking_category_above_selected;
        } else if (z12) {
            i11 = R$drawable.bg_ranking_category_below_selected;
        } else {
            i11 = R$drawable.bg_ranking_category_normal;
        }
        a.C0299a.f(a.f27369a, "RankingCategory", "position=" + layoutPosition + ", selected=" + i12 + ", isAbove=" + z11 + ", isBelow=" + z12 + ", bg=" + i11, false, 4, (Object) null);
        baseViewHolder.itemView.setBackgroundResource(i11);
    }

    public final CategoryType C1() {
        return (CategoryType) CollectionsKt.l0(getData(), this.F);
    }

    public final int D1() {
        return this.F;
    }

    public final void E1(int i11) {
        int i12 = this.F;
        if (i11 != i12) {
            this.F = i11;
            notifyItemChanged(i12);
            if (i12 > 0) {
                notifyItemChanged(i12 - 1);
            }
            if (i12 < getData().size() - 1) {
                notifyItemChanged(i12 + 1);
            }
            notifyItemChanged(this.F);
            int i13 = this.F;
            if (i13 > 0) {
                notifyItemChanged(i13 - 1);
            }
            if (this.F < getData().size() - 1) {
                notifyItemChanged(this.F + 1);
            }
        }
    }
}
