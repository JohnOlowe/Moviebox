/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.hisavana.sdk.common.util.n0;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$drawable;
import com.transsion.member.R$id;
import com.transsion.member.R$layout;
import com.transsion.member.R$string;
import com.transsion.member.adapter.j;
import com.transsion.member.widget.StrokeLinearLayout;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberInfo;
import com.transsion.memberapi.MembershipDetailType;
import com.transsion.memberapi.SkuCategory;
import com.transsion.memberapi.SkuItem;
import dk.a;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.math.BigDecimal;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;

public final class k
extends BaseQuickAdapter {
    public static final int L = 8;
    private AppCompatTextView F;
    private ConstraintLayout G;
    private SkuItem H;
    private Function2 I;
    private int J;
    private boolean K;

    public k(List list2) {
        Intrinsics.h(list2, "dataList");
        int n8 = R$layout.item_sku_new;
        super(n8, list2);
        this.J = -1;
        this.K = true;
    }

    public static /* synthetic */ void B1(k k8, BaseViewHolder baseViewHolder, SkuItem skuItem, View view) {
        k.D1(k8, baseViewHolder, skuItem, view);
    }

    private static final void D1(k object, BaseViewHolder baseViewHolder, SkuItem skuItem, View view) {
        int n8;
        a$a a$a = lg.a.a;
        int n9 = 2;
        String string2 = "Should buy now";
        a$a.g(a$a, string2, false, n9, null);
        int n10 = ((k)object).J;
        ((k)object).J = n8 = baseViewHolder.getAdapterPosition();
        if (n10 != n8) {
            ((RecyclerView$Adapter)object).notifyItemChanged(n10);
        }
        n8 = ((k)object).J;
        ((RecyclerView$Adapter)object).notifyItemChanged(n8);
        object = ((k)object).I;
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
        this.K = bl;
    }

    private final void H1(MemberDetail object) {
        boolean bl = true;
        if (object != null) {
            Object object2 = MembershipDetailType.Companion;
            object = ((MemberDetail)object).getMemberInfo();
            if ((object = object2.a((MemberInfo)object)) == (object2 = MembershipDetailType.SUBSCRIPTION_MEMBER)) {
                boolean bl2;
                object = this.H;
                if (object != null) {
                    object = ((SkuItem)object).getCategory();
                } else {
                    bl2 = false;
                    object = null;
                }
                object2 = SkuCategory.AUTO_RENEW.getValue();
                bl2 = Intrinsics.c(object, object2);
                if (bl2) {
                    bl = false;
                }
            }
        }
        this.E1(bl);
    }

    /*
     * Enabled aggressive block sorting
     */
    protected void C1(BaseViewHolder object, SkuItem skuItem) {
        int n8;
        Intrinsics.h(object, "holder");
        Intrinsics.h(skuItem, "item");
        int n9 = R$id.title;
        AppCompatTextView appCompatTextView = (AppCompatTextView)((BaseViewHolder)object).getView(n9);
        Object object2 = skuItem.getDurationCount();
        Object object3 = skuItem.getDurationUnitDesc();
        Object object4 = appCompatTextView.getContext();
        int n10 = R$string.member_sku_set_title;
        int n11 = 2;
        Object object5 = new Object[n11];
        object5[0] = object2;
        int n12 = 1;
        float f9 = Float.MIN_VALUE;
        object5[n12] = object3;
        object3 = ((Context)object4).getString(n10, (Object[])object5);
        appCompatTextView.setText((CharSequence)object3);
        int n13 = ((RecyclerView$b0)object).getAbsoluteAdapterPosition();
        int n14 = this.J;
        if (n13 == n14) {
            object3 = Utils.a();
            n14 = R$color.yellow_dark_90;
        } else {
            object3 = Utils.a();
            n14 = R$color.white;
        }
        n13 = ((Context)object3).getColor(n14);
        appCompatTextView.setTextColor(n13);
        n13 = R$id.price;
        object3 = (AppCompatTextView)((BaseViewHolder)object).getView(n13);
        object4 = skuItem.getCurrencySymbol();
        double d9 = skuItem.getPrice();
        object5 = String.valueOf(d9);
        Object object6 = new BigDecimal((String)object5);
        object6 = n0.a((BigDecimal)object6).toPlainString();
        object5 = new StringBuilder();
        ((StringBuilder)object5).append((String)object4);
        ((StringBuilder)object5).append((String)object6);
        object4 = ((StringBuilder)object5).toString();
        ((TextView)object3).setText((CharSequence)object4);
        n14 = ((RecyclerView$b0)object).getAbsoluteAdapterPosition();
        n10 = this.J;
        if (n14 == n10) {
            object4 = Utils.a();
            n10 = R$color.yellow_dark_90;
        } else {
            object4 = Utils.a();
            n10 = R$color.white;
        }
        n14 = ((Context)object4).getColor(n10);
        ((TextView)object3).setTextColor(n14);
        n13 = R$id.tv_per_month_price;
        object3 = (AppCompatTextView)((BaseViewHolder)object).getView(n13);
        object4 = skuItem.getDuration();
        object6 = "y";
        n14 = StringsKt.F((String)object4, (String)object6, n12 != 0) ? 1 : 0;
        if (n14 == 0 && (n14 = (int)(StringsKt.F((String)(object4 = skuItem.getDuration()), (String)(object6 = "m"), n12 != 0) ? 1 : 0)) == 0) {
            n14 = 0;
            object4 = null;
        } else {
            double d10 = skuItem.getPrice();
            object5 = skuItem.getDurationCount();
            n8 = Integer.parseInt((String)object5);
            d9 = n8;
            n14 = (int)(d10 /= d9);
        }
        n10 = 8;
        if (n14 != 0) {
            object5 = skuItem.getCurrencySymbol();
            object4 = String.valueOf(n14);
            Comparable<BigDecimal> comparable = new Comparable<BigDecimal>((String)object4);
            object4 = n0.a((BigDecimal)comparable).toPlainString();
            comparable = new Comparable<BigDecimal>();
            ((StringBuilder)comparable).append((String)object5);
            ((StringBuilder)comparable).append((String)object4);
            ((StringBuilder)comparable).append(" / Mon");
            object4 = ((StringBuilder)comparable).toString();
            ((View)object3).setVisibility(0);
            ((TextView)object3).setText((CharSequence)object4);
        } else {
            ((View)object3).setVisibility(n10);
        }
        n14 = ((RecyclerView$b0)object).getAbsoluteAdapterPosition();
        n8 = this.J;
        if (n14 == n8) {
            object4 = Utils.a();
            n8 = R$color.yellow_dark_90;
        } else {
            object4 = Utils.a();
            n8 = R$color.white;
        }
        n14 = ((Context)object4).getColor(n8);
        ((TextView)object3).setTextColor(n14);
        n13 = R$id.sku_new_root;
        object3 = (StrokeLinearLayout)((BaseViewHolder)object).getView(n13);
        n14 = ((RecyclerView$b0)object).getAdapterPosition();
        n8 = this.J;
        if (n14 == n8) {
            n14 = n12;
        } else {
            n14 = 0;
            object4 = null;
        }
        ((View)object3).setSelected(n14 != 0);
        n14 = ((View)object3).isSelected();
        n12 = n14 != 0 ? a.b(n11) : a.b(n12);
        f9 = n12;
        ((StrokeLinearLayout)object3).setStrokeWidth(f9);
        object2 = new j(this, (BaseViewHolder)object, skuItem);
        ((View)object3).setOnClickListener((View.OnClickListener)object2);
        n12 = R$id.hot_container;
        object2 = (LinearLayout)((BaseViewHolder)object).getView(n12);
        object3 = skuItem.getHotIcon();
        if (object3 != null && (n13 = object3.length()) != 0) {
            ((View)object2).setVisibility(0);
            n13 = R$id.iv_hot_icon;
            object = (ImageView)((BaseViewHolder)object).getView(n13);
            object3 = f.a;
            object4 = ((View)object2).getContext();
            object6 = "getContext(...)";
            Intrinsics.g(object4, (String)object6);
            object3 = ((f$a)object3).m((Context)object4);
            object4 = skuItem.getHotIcon();
            object3 = ((f$b)object3).g((String)object4);
            n14 = R$drawable.ic_hot_white;
            object3 = ((f$b)object3).i(n14);
            ((f$b)object3).d((ImageView)object);
        } else {
            ((View)object2).setVisibility(n10);
        }
        int n15 = ((View)object2).getVisibility();
        n15 = n15 == 0 ? 10 : 28;
        n15 = a.b(n15);
        object2 = appCompatTextView.getLayoutParams();
        n13 = object2 instanceof LinearLayout.LayoutParams;
        if (n13 != 0) {
            object2 = (LinearLayout.LayoutParams)object2;
        } else {
            n12 = 0;
            f9 = 0.0f;
            object2 = null;
        }
        if (object2 != null) {
            ((LinearLayout.LayoutParams)object2).topMargin = n15;
            appCompatTextView.setLayoutParams((ViewGroup.LayoutParams)object2);
        }
        this.H = skuItem;
        object = skuItem.getMemberDetail();
        this.H1((MemberDetail)object);
    }

    public final void F1(Function2 function2) {
        Intrinsics.h(function2, "clickCallback");
        this.I = function2;
    }

    public final void G1(int n8) {
        this.J = n8;
    }

    public int getItemCount() {
        return this.getData().size();
    }
}

