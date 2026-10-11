package com.transsion.member.adapter;

import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.hisavana.sdk.common.util.n0;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$drawable;
import com.transsion.member.R$id;
import com.transsion.member.R$layout;
import com.transsion.member.R$string;
import com.transsion.member.widget.StrokeLinearLayout;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MembershipDetailType;
import com.transsion.memberapi.SkuCategory;
import com.transsion.memberapi.SkuItem;
import com.transsion.web.api.WebConstants;
import ej.f;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg.a;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014JI\u0010\u001c\u001a\u00020\n2:\u0010\u001b\u001a6\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\n0\u0015j\u0002`\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)RN\u0010\u001b\u001a:\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\n\u0018\u00010\u0015j\u0004\u0018\u0001`\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010*R$\u00104\u001a\u00020.2\u0006\u0010/\u001a\u00020.8\u0002@BX\u000e¢\u0006\f\n\u0004\b0\u00101\"\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/transsion/member/adapter/k;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/memberapi/SkuItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "dataList", "<init>", "(Ljava/util/List;)V", "Lcom/transsion/memberapi/MemberDetail;", "detail", "", "H1", "(Lcom/transsion/memberapi/MemberDetail;)V", "holder", "item", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/memberapi/SkuItem;)V", "", "defaultSelectedPosition", "G1", "(I)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Landroid/view/View;", "view", "Lcom/transsion/member/adapter/SkuItemCallback;", "clickCallback", "F1", "(Lkotlin/jvm/functions/Function2;)V", "getItemCount", "()I", "Landroidx/appcompat/widget/AppCompatTextView;", "F", "Landroidx/appcompat/widget/AppCompatTextView;", "redeemBtn", "Landroidx/constraintlayout/widget/ConstraintLayout;", "G", "Landroidx/constraintlayout/widget/ConstraintLayout;", "redeemContainer", "H", "Lcom/transsion/memberapi/SkuItem;", "I", "Lkotlin/jvm/functions/Function2;", "J", "selectedPosition", "", "value", "K", "Z", "E1", "(Z)V", "canRedeem", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class k extends BaseQuickAdapter {
    public static final int L = 8;
    private AppCompatTextView F;
    private ConstraintLayout G;
    private SkuItem H;
    private Function2<? super SkuItem, ? super View, Unit> I;
    private int J = -1;
    private boolean K = true;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(List<SkuItem> list) {
        super(R$layout.item_sku_new, list);
        Intrinsics.h(list, "dataList");
    }

    /* access modifiers changed from: private */
    public static final void D1(k kVar, BaseViewHolder baseViewHolder, SkuItem skuItem, View view) {
        a.C0299a.g(a.f27369a, "Should buy now", false, 2, (Object) null);
        int i11 = kVar.J;
        int adapterPosition = baseViewHolder.getAdapterPosition();
        kVar.J = adapterPosition;
        if (i11 != adapterPosition) {
            kVar.notifyItemChanged(i11);
        }
        kVar.notifyItemChanged(kVar.J);
        Function2<? super SkuItem, ? super View, Unit> function2 = kVar.I;
        if (function2 != null) {
            Intrinsics.e(view);
            function2.invoke(skuItem, view);
        }
    }

    private final void E1(boolean z10) {
        float f11;
        ConstraintLayout constraintLayout = this.G;
        if (constraintLayout != null) {
            if (z10) {
                f11 = 1.0f;
            } else {
                f11 = 0.4f;
            }
            constraintLayout.setAlpha(f11);
        }
        AppCompatTextView appCompatTextView = this.F;
        if (appCompatTextView != null) {
            appCompatTextView.setEnabled(z10);
        }
        this.K = z10;
    }

    private final void H1(MemberDetail memberDetail) {
        String str;
        boolean z10 = true;
        if (memberDetail != null && MembershipDetailType.Companion.a(memberDetail.getMemberInfo()) == MembershipDetailType.SUBSCRIPTION_MEMBER) {
            SkuItem skuItem = this.H;
            if (skuItem != null) {
                str = skuItem.getCategory();
            } else {
                str = null;
            }
            if (Intrinsics.c(str, SkuCategory.AUTO_RENEW.getValue())) {
                z10 = false;
            }
        }
        E1(z10);
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void F(BaseViewHolder baseViewHolder, SkuItem skuItem) {
        Application a11;
        int i11;
        Application a12;
        int i12;
        int i13;
        Application a13;
        int i14;
        boolean z10;
        int b11;
        int i15;
        LinearLayout.LayoutParams layoutParams;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(skuItem, WebConstants.FIELD_ITEM);
        AppCompatTextView appCompatTextView = (AppCompatTextView) baseViewHolder.getView(R$id.title);
        appCompatTextView.setText(appCompatTextView.getContext().getString(R$string.member_sku_set_title, new Object[]{skuItem.getDurationCount(), skuItem.getDurationUnitDesc()}));
        if (baseViewHolder.getAbsoluteAdapterPosition() == this.J) {
            a11 = Utils.a();
            i11 = R$color.yellow_dark_90;
        } else {
            a11 = Utils.a();
            i11 = R$color.white;
        }
        appCompatTextView.setTextColor(a11.getColor(i11));
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) baseViewHolder.getView(R$id.price);
        appCompatTextView2.setText(skuItem.getCurrencySymbol() + n0.a(new BigDecimal(String.valueOf(skuItem.getPrice()))).toPlainString());
        if (baseViewHolder.getAbsoluteAdapterPosition() == this.J) {
            a12 = Utils.a();
            i12 = R$color.yellow_dark_90;
        } else {
            a12 = Utils.a();
            i12 = R$color.white;
        }
        appCompatTextView2.setTextColor(a12.getColor(i12));
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) baseViewHolder.getView(R$id.tv_per_month_price);
        if (StringsKt.F(skuItem.getDuration(), "y", true) || StringsKt.F(skuItem.getDuration(), "m", true)) {
            i13 = (int) (skuItem.getPrice() / ((double) Integer.parseInt(skuItem.getDurationCount())));
        } else {
            i13 = 0;
        }
        if (i13 != 0) {
            appCompatTextView3.setVisibility(0);
            appCompatTextView3.setText(skuItem.getCurrencySymbol() + n0.a(new BigDecimal(String.valueOf(i13))).toPlainString() + " / Mon");
        } else {
            appCompatTextView3.setVisibility(8);
        }
        if (baseViewHolder.getAbsoluteAdapterPosition() == this.J) {
            a13 = Utils.a();
            i14 = R$color.yellow_dark_90;
        } else {
            a13 = Utils.a();
            i14 = R$color.white;
        }
        appCompatTextView3.setTextColor(a13.getColor(i14));
        StrokeLinearLayout strokeLinearLayout = (StrokeLinearLayout) baseViewHolder.getView(R$id.sku_new_root);
        if (baseViewHolder.getAdapterPosition() == this.J) {
            z10 = true;
        } else {
            z10 = false;
        }
        strokeLinearLayout.setSelected(z10);
        if (strokeLinearLayout.isSelected()) {
            b11 = dk.a.b(2);
        } else {
            b11 = dk.a.b(1);
        }
        strokeLinearLayout.setStrokeWidth((float) b11);
        strokeLinearLayout.setOnClickListener(new j(this, baseViewHolder, skuItem));
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R$id.hot_container);
        String hotIcon = skuItem.getHotIcon();
        if (hotIcon == null || hotIcon.length() == 0) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            f.a aVar = f.f61182a;
            Context context = linearLayout.getContext();
            Intrinsics.g(context, "getContext(...)");
            aVar.m(context).g(skuItem.getHotIcon()).i(R$drawable.ic_hot_white).d((ImageView) baseViewHolder.getView(R$id.iv_hot_icon));
        }
        if (linearLayout.getVisibility() == 0) {
            i15 = 10;
        } else {
            i15 = 28;
        }
        int b12 = dk.a.b(i15);
        ViewGroup.LayoutParams layoutParams2 = appCompatTextView.getLayoutParams();
        if (layoutParams2 instanceof LinearLayout.LayoutParams) {
            layoutParams = (LinearLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.topMargin = b12;
            appCompatTextView.setLayoutParams(layoutParams);
        }
        this.H = skuItem;
        H1(skuItem.getMemberDetail());
    }

    public final void F1(Function2<? super SkuItem, ? super View, Unit> function2) {
        Intrinsics.h(function2, "clickCallback");
        this.I = function2;
    }

    public final void G1(int i11) {
        this.J = i11;
    }

    public int getItemCount() {
        return getData().size();
    }
}
