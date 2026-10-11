/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.hisavana.sdk.common.util.n0;
import com.transsion.member.R$id;
import com.transsion.member.R$layout;
import com.transsion.member.R$string;
import com.transsion.member.adapter.h;
import com.transsion.memberapi.SkuItem;
import java.math.BigDecimal;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class i
extends BaseQuickAdapter {
    public static final int K = 8;
    private AppCompatTextView F;
    private ConstraintLayout G;
    private SkuItem H;
    private Function2 I;
    private boolean J;

    public i(List list2) {
        Intrinsics.h(list2, "dataList");
        int n8 = R$layout.item_redeem;
        super(n8, list2);
        this.J = true;
    }

    public static /* synthetic */ void B1(i i8, SkuItem skuItem, View view) {
        i.D1(i8, skuItem, view);
    }

    private static final void D1(i object, SkuItem skuItem, View view) {
        a$a a$a = a.a;
        int n8 = 2;
        String string2 = "Should redeem";
        a$a.g(a$a, string2, false, n8, null);
        object = ((i)object).I;
        if (object != null) {
            Intrinsics.e(view);
            object.invoke(skuItem, view);
        }
    }

    private final void E1(boolean bl) {
        View view = this.G;
        if (view != null) {
            float f9 = bl ? 1.0f : 0.4f;
            view.setAlpha(f9);
        }
        if ((view = this.F) != null) {
            view.setEnabled(bl);
        }
        this.J = bl;
    }

    private final void G1(int n8) {
        SkuItem skuItem = this.H;
        double d9 = skuItem != null ? skuItem.getPrice() : 0.0;
        double d10 = n8;
        n8 = d9 == d10 ? 0 : (d9 < d10 ? -1 : 1);
        n8 = n8 <= 0 ? 1 : 0;
        this.E1(n8 != 0);
    }

    protected void C1(BaseViewHolder object, SkuItem skuItem) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(skuItem, "item");
        int n8 = R$id.title;
        Object object2 = (AppCompatTextView)((BaseViewHolder)object).getView(n8);
        Object object3 = skuItem.getDurationCount();
        String string2 = skuItem.getDurationUnitDesc();
        Context context = ((View)object2).getContext();
        int n9 = R$string.member_sku_set_title;
        int n10 = 2;
        Object[] objectArray = new Object[n10];
        int n11 = 0;
        objectArray[0] = object3;
        int n12 = 1;
        objectArray[n12] = string2;
        object3 = context.getString(n9, objectArray);
        ((TextView)object2).setText((CharSequence)object3);
        n8 = R$id.price;
        object2 = (AppCompatTextView)((BaseViewHolder)object).getView(n8);
        double d9 = skuItem.getPrice();
        string2 = String.valueOf(d9);
        object3 = new BigDecimal(string2);
        object3 = n0.a((BigDecimal)object3).toPlainString();
        ((TextView)object2).setText((CharSequence)object3);
        n8 = R$id.btn_redeem;
        object2 = (AppCompatTextView)((BaseViewHolder)object).getView(n8);
        this.F = object2;
        n8 = R$id.iv_redeem_container;
        this.G = object = (ConstraintLayout)((BaseViewHolder)object).getView(n8);
        this.H = skuItem;
        object = skuItem.getUserPoints();
        if (object != null) {
            n11 = (Integer)object;
        }
        this.G1(n11);
        object = this.F;
        if (object != null) {
            object2 = new h(this, skuItem);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public final void F1(Function2 function2) {
        Intrinsics.h(function2, "clickCallback");
        this.I = function2;
    }

    public int getItemCount() {
        return this.getData().size();
    }
}

