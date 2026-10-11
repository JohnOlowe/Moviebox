package com.transsion.ugcvideodetail.adapter;

import android.content.Context;
import androidx.core.content.b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.ugcvideodetail.R$id;
import com.transsion.ugcvideodetail.R$layout;
import com.transsion.web.api.WebConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fR*\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/transsion/ugcvideodetail/adapter/d;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "data", "<init>", "(Ljava/util/List;)V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ljava/lang/String;)V", "", "value", "F", "I", "C1", "()I", "D1", "(I)V", "selectedIndex", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class d extends BaseQuickAdapter {
    private int F;

    public d() {
        this((List) null, 1, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: B1 */
    public void F(BaseViewHolder baseViewHolder, String str) {
        boolean z10;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(str, WebConstants.FIELD_ITEM);
        int adapterPosition = baseViewHolder.getAdapterPosition();
        boolean z11 = false;
        if (adapterPosition == this.F) {
            z10 = true;
        } else {
            z10 = false;
        }
        GradientTextView gradientTextView = (GradientTextView) baseViewHolder.getView(R$id.tvQuality);
        gradientTextView.setText(str);
        Context context = gradientTextView.getContext();
        if (z10) {
            gradientTextView.setGradientColors(b.getColor(context, R$color.brand_new_gradient_start), b.getColor(context, R$color.brand_new_gradient_center), b.getColor(context, R$color.brand_new_gradient_end));
        } else {
            int color = b.getColor(context, R$color.white_80);
            gradientTextView.setGradientColors(color, color, color);
        }
        int i11 = R$id.vQualityLine;
        if (adapterPosition != getItemCount() - 1) {
            z11 = true;
        }
        baseViewHolder.setVisible(i11, z11);
    }

    public final int C1() {
        return this.F;
    }

    public final void D1(int i11) {
        int i12 = this.F;
        if (i12 != i11) {
            this.F = i11;
            if (i12 >= 0 && i12 < getItemCount()) {
                notifyItemChanged(i12);
            }
            if (i11 >= 0 && i11 < getItemCount()) {
                notifyItemChanged(i11);
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new ArrayList() : list);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(List<String> list) {
        super(R$layout.item_ugc_imm_video_quality, list);
        Intrinsics.h(list, "data");
        this.F = -1;
    }
}
