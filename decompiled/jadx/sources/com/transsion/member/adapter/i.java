package com.transsion.member.adapter;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.hisavana.sdk.common.util.n0;
import com.transsion.member.R$id;
import com.transsion.member.R$layout;
import com.transsion.member.R$string;
import com.transsion.memberapi.SkuItem;
import com.transsion.web.api.WebConstants;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010JI\u0010\u0018\u001a\u00020\n2:\u0010\u0017\u001a6\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\n0\u0011j\u0002`\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%RN\u0010\u0017\u001a:\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R$\u0010.\u001a\u00020(2\u0006\u0010)\u001a\u00020(8\u0002@BX\u000e¢\u0006\f\n\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/transsion/member/adapter/i;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/memberapi/SkuItem;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "dataList", "<init>", "(Ljava/util/List;)V", "", "points", "", "G1", "(I)V", "holder", "item", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/memberapi/SkuItem;)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Landroid/view/View;", "view", "Lcom/transsion/member/adapter/SkuItemCallback;", "clickCallback", "F1", "(Lkotlin/jvm/functions/Function2;)V", "getItemCount", "()I", "Landroidx/appcompat/widget/AppCompatTextView;", "F", "Landroidx/appcompat/widget/AppCompatTextView;", "redeemBtn", "Landroidx/constraintlayout/widget/ConstraintLayout;", "G", "Landroidx/constraintlayout/widget/ConstraintLayout;", "redeemContainer", "H", "Lcom/transsion/memberapi/SkuItem;", "I", "Lkotlin/jvm/functions/Function2;", "", "value", "J", "Z", "E1", "(Z)V", "canRedeem", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class i extends BaseQuickAdapter {
    public static final int K = 8;
    private AppCompatTextView F;
    private ConstraintLayout G;
    private SkuItem H;
    private Function2<? super SkuItem, ? super View, Unit> I;
    private boolean J = true;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(List<SkuItem> list) {
        super(R$layout.item_redeem, list);
        Intrinsics.h(list, "dataList");
    }

    /* access modifiers changed from: private */
    public static final void D1(i iVar, SkuItem skuItem, View view) {
        a.C0299a.g(a.f27369a, "Should redeem", false, 2, (Object) null);
        Function2<? super SkuItem, ? super View, Unit> function2 = iVar.I;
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
        this.J = z10;
    }

    private final void G1(int i11) {
        double d11;
        boolean z10;
        SkuItem skuItem = this.H;
        if (skuItem != null) {
            d11 = skuItem.getPrice();
        } else {
            d11 = 0.0d;
        }
        if (d11 <= ((double) i11)) {
            z10 = true;
        } else {
            z10 = false;
        }
        E1(z10);
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void F(BaseViewHolder baseViewHolder, SkuItem skuItem) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(skuItem, WebConstants.FIELD_ITEM);
        AppCompatTextView appCompatTextView = (AppCompatTextView) baseViewHolder.getView(R$id.title);
        String durationCount = skuItem.getDurationCount();
        String durationUnitDesc = skuItem.getDurationUnitDesc();
        int i11 = 0;
        appCompatTextView.setText(appCompatTextView.getContext().getString(R$string.member_sku_set_title, new Object[]{durationCount, durationUnitDesc}));
        ((AppCompatTextView) baseViewHolder.getView(R$id.price)).setText(n0.a(new BigDecimal(String.valueOf(skuItem.getPrice()))).toPlainString());
        this.F = (AppCompatTextView) baseViewHolder.getView(R$id.btn_redeem);
        this.G = (ConstraintLayout) baseViewHolder.getView(R$id.iv_redeem_container);
        this.H = skuItem;
        Integer userPoints = skuItem.getUserPoints();
        if (userPoints != null) {
            i11 = userPoints.intValue();
        }
        G1(i11);
        AppCompatTextView appCompatTextView2 = this.F;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setOnClickListener(new h(this, skuItem));
        }
    }

    public final void F1(Function2<? super SkuItem, ? super View, Unit> function2) {
        Intrinsics.h(function2, "clickCallback");
        this.I = function2;
    }

    public int getItemCount() {
        return getData().size();
    }
}
