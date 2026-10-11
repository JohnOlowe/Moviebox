package com.transsion.member.adapter;

import ak.k;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.member.R$drawable;
import com.transsion.member.R$id;
import com.transsion.member.R$layout;
import com.transsion.member.R$mipmap;
import com.transsion.member.h;
import com.transsion.member.i;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J?\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/transsion/member/adapter/c;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/member/h;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "dataList", "<init>", "(Ljava/util/List;)V", "Landroid/widget/LinearLayout;", "container", "Landroid/widget/ImageView;", "iconView", "Landroidx/appcompat/widget/AppCompatTextView;", "textView", "Lcom/transsion/member/i;", "value", "", "isBasic", "", "position", "", "C1", "(Landroid/widget/LinearLayout;Landroid/widget/ImageView;Landroidx/appcompat/widget/AppCompatTextView;Lcom/transsion/member/i;ZI)V", "Landroid/view/View;", "view", "F1", "(Landroid/view/View;ZI)V", "holder", "G1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;I)V", "item", "D1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/member/h;)V", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class c extends BaseQuickAdapter {
    public static final int F = 8;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(List<h> list) {
        super(R$layout.item_member_feature, list);
        Intrinsics.h(list, "dataList");
    }

    private final void C1(LinearLayout linearLayout, ImageView imageView, AppCompatTextView appCompatTextView, i iVar, boolean z10, int i11) {
        int i12;
        F1(linearLayout, z10, i11);
        if (Intrinsics.c(iVar, i.b.f55497b)) {
            imageView.setVisibility(0);
            appCompatTextView.setVisibility(8);
            imageView.setImageResource(R$mipmap.icon_feature_fail);
        } else if (Intrinsics.c(iVar, i.d.f55499b)) {
            imageView.setVisibility(0);
            appCompatTextView.setVisibility(8);
            if (z10) {
                i12 = R$mipmap.icon_feature_basic_support;
            } else {
                i12 = R$mipmap.icon_feature_pro_support;
            }
            imageView.setImageResource(i12);
        } else if (iVar instanceof i.c) {
            imageView.setVisibility(8);
            appCompatTextView.setVisibility(0);
            appCompatTextView.setText(String.valueOf(((i.c) iVar).a()));
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* access modifiers changed from: private */
    public static final void E1(h hVar, View view) {
        if (!TextUtils.isEmpty(hVar.e())) {
            k.g(hVar.e(), "");
        }
    }

    private final void F1(View view, boolean z10, int i11) {
        int i12;
        int i13;
        if (i11 == getItemCount() - 1) {
            if (z10) {
                i13 = R$drawable.bg_feature_basic_btm;
            } else {
                i13 = R$drawable.bg_feature_pro_btm;
            }
            view.setBackgroundResource(i13);
            return;
        }
        if (z10) {
            i12 = R$drawable.bg_feature_basic_mid;
        } else {
            i12 = R$drawable.bg_feature_pro_mid;
        }
        view.setBackgroundResource(i12);
    }

    private final void G1(BaseViewHolder baseViewHolder, int i11) {
        int a11 = a0.a(12.0f);
        int a12 = a0.a(16.0f);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R$id.layout_info);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        LinearLayout linearLayout2 = (LinearLayout) baseViewHolder.getView(R$id.fl_basic_value);
        LinearLayout linearLayout3 = (LinearLayout) baseViewHolder.getView(R$id.fl_pro_value);
        if (i11 == getItemCount() - 1) {
            layoutParams2.bottomMargin = a11;
            linearLayout.requestLayout();
            linearLayout2.setPadding(0, a12, 0, a11);
            linearLayout3.setPadding(0, a12, 0, a11);
            return;
        }
        layoutParams2.bottomMargin = 0;
        linearLayout.requestLayout();
        linearLayout2.setPadding(0, a12, 0, 0);
        linearLayout3.setPadding(0, a12, 0, 0);
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public void F(BaseViewHolder baseViewHolder, h hVar) {
        boolean z10;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(hVar, WebConstants.FIELD_ITEM);
        ((AppCompatTextView) baseViewHolder.getView(R$id.tv_feature_name)).setText(hVar.c());
        View view = baseViewHolder.getView(R$id.iv_feature_question);
        int i11 = 0;
        if (hVar.e().length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            i11 = 8;
        }
        view.setVisibility(i11);
        f.f61182a.m(getContext()).g(hVar.b()).d((ImageView) baseViewHolder.getView(R$id.iv_feature_icon));
        C1((LinearLayout) baseViewHolder.getView(R$id.fl_basic_value), (ImageView) baseViewHolder.getView(R$id.iv_basic_value), (AppCompatTextView) baseViewHolder.getView(R$id.tv_basic_value), hVar.a(), true, baseViewHolder.getAbsoluteAdapterPosition());
        C1((LinearLayout) baseViewHolder.getView(R$id.fl_pro_value), (ImageView) baseViewHolder.getView(R$id.iv_pro_value), (AppCompatTextView) baseViewHolder.getView(R$id.tv_pro_value), hVar.d(), false, baseViewHolder.getAbsoluteAdapterPosition());
        G1(baseViewHolder, baseViewHolder.getAbsoluteAdapterPosition());
        ((ImageView) baseViewHolder.getView(R$id.iv_feature_question)).setOnClickListener(new b(hVar));
    }
}
