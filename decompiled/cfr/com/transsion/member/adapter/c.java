/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.adapter;

import ak.k;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.member.R$drawable;
import com.transsion.member.R$id;
import com.transsion.member.R$layout;
import com.transsion.member.R$mipmap;
import com.transsion.member.adapter.b;
import com.transsion.member.h;
import com.transsion.member.i;
import com.transsion.member.i$b;
import com.transsion.member.i$c;
import com.transsion.member.i$d;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

public final class c
extends BaseQuickAdapter {
    public static final int F = 8;

    public c(List list2) {
        Intrinsics.h(list2, "dataList");
        int n8 = R$layout.item_member_feature;
        super(n8, list2);
    }

    public static /* synthetic */ void B1(h h9, View view) {
        c.E1(h9, view);
    }

    private final void C1(LinearLayout object, ImageView imageView, AppCompatTextView appCompatTextView, i i8, boolean bl, int n8) {
        block5: {
            block3: {
                int n9;
                block4: {
                    block2: {
                        this.F1((View)object, bl, n8);
                        object = i$b.b;
                        n9 = Intrinsics.c(i8, object);
                        n8 = 8;
                        if (n9 == 0) break block2;
                        ((View)imageView).setVisibility(0);
                        appCompatTextView.setVisibility(n8);
                        n9 = R$mipmap.icon_feature_fail;
                        imageView.setImageResource(n9);
                        break block3;
                    }
                    object = i$d.b;
                    n9 = Intrinsics.c(i8, object);
                    if (n9 == 0) break block4;
                    ((View)imageView).setVisibility(0);
                    appCompatTextView.setVisibility(n8);
                    n9 = bl ? R$mipmap.icon_feature_basic_support : R$mipmap.icon_feature_pro_support;
                    imageView.setImageResource(n9);
                    break block3;
                }
                n9 = i8 instanceof i$c;
                if (n9 == 0) break block5;
                ((View)imageView).setVisibility(n8);
                appCompatTextView.setVisibility(0);
                i8 = (i$c)i8;
                n9 = ((i$c)i8).a();
                object = String.valueOf(n9);
                appCompatTextView.setText((CharSequence)object);
            }
            return;
        }
        object = new NoWhenBranchMatchedException();
        throw object;
    }

    private static final void E1(h object, View object2) {
        object2 = ((h)object).e();
        boolean bl = TextUtils.isEmpty((CharSequence)object2);
        if (!bl) {
            object = ((h)object).e();
            object2 = "";
            k.g((String)object, (String)object2);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void F1(View view, boolean bl, int n8) {
        void var3_9;
        int n9 = this.getItemCount() + -1;
        if (var3_9 == n9) {
            void var2_5;
            if (bl) {
                int n10 = R$drawable.bg_feature_basic_btm;
            } else {
                int n11 = R$drawable.bg_feature_pro_btm;
            }
            view.setBackgroundResource((int)var2_5);
        } else {
            void var2_8;
            if (bl) {
                int n12 = R$drawable.bg_feature_basic_mid;
            } else {
                int n13 = R$drawable.bg_feature_pro_mid;
            }
            view.setBackgroundResource((int)var2_8);
        }
    }

    private final void G1(BaseViewHolder object, int n8) {
        float f9 = 12.0f;
        int n9 = a0.a(f9);
        float f10 = 16.0f;
        int n10 = a0.a(f10);
        int n11 = R$id.layout_info;
        LinearLayout linearLayout = (LinearLayout)((BaseViewHolder)object).getView(n11);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        layoutParams = (LinearLayout.LayoutParams)layoutParams;
        int n12 = R$id.fl_basic_value;
        LinearLayout linearLayout2 = (LinearLayout)((BaseViewHolder)object).getView(n12);
        int n13 = R$id.fl_pro_value;
        object = (LinearLayout)((BaseViewHolder)object).getView(n13);
        n13 = this.getItemCount() + -1;
        if (n8 == n13) {
            ((LinearLayout.LayoutParams)layoutParams).bottomMargin = n9;
            linearLayout.requestLayout();
            linearLayout2.setPadding(0, n10, 0, n9);
            ((View)object).setPadding(0, n10, 0, n9);
        } else {
            ((LinearLayout.LayoutParams)layoutParams).bottomMargin = 0;
            linearLayout.requestLayout();
            linearLayout2.setPadding(0, n10, 0, 0);
            ((View)object).setPadding(0, n10, 0, 0);
        }
    }

    protected void D1(BaseViewHolder object, h h9) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(h9, "item");
        int n8 = R$id.tv_feature_name;
        Object object2 = (AppCompatTextView)((BaseViewHolder)object).getView(n8);
        Object object3 = h9.c();
        ((TextView)object2).setText((CharSequence)object3);
        n8 = R$id.iv_feature_question;
        object2 = ((BaseViewHolder)object).getView(n8);
        object3 = h9.e();
        int n9 = object3.length();
        int n10 = 0;
        Object object4 = null;
        if (n9 > 0) {
            n9 = 1;
        } else {
            n9 = 0;
            object3 = null;
        }
        if (n9 == 0) {
            n10 = 8;
        }
        ((View)object2).setVisibility(n10);
        object2 = f.a;
        object3 = this.getContext();
        object2 = ((f$a)object2).m((Context)object3);
        object3 = h9.b();
        object2 = ((f$b)object2).g((String)object3);
        n9 = R$id.iv_feature_icon;
        object3 = (ImageView)((BaseViewHolder)object).getView(n9);
        ((f$b)object2).d((ImageView)object3);
        n8 = R$id.fl_basic_value;
        object4 = object2 = ((BaseViewHolder)object).getView(n8);
        object4 = (LinearLayout)object2;
        n8 = R$id.iv_basic_value;
        Object object5 = object2 = ((BaseViewHolder)object).getView(n8);
        object5 = (ImageView)object2;
        n8 = R$id.tv_basic_value;
        Object object6 = object2 = ((BaseViewHolder)object).getView(n8);
        object6 = (AppCompatTextView)object2;
        i i8 = h9.a();
        int n11 = ((RecyclerView$b0)object).getAbsoluteAdapterPosition();
        object3 = this;
        this.C1((LinearLayout)object4, (ImageView)object5, (AppCompatTextView)object6, i8, true, n11);
        n8 = R$id.fl_pro_value;
        object4 = object2 = ((BaseViewHolder)object).getView(n8);
        object4 = (LinearLayout)object2;
        n8 = R$id.iv_pro_value;
        object5 = object2 = ((BaseViewHolder)object).getView(n8);
        object5 = (ImageView)object2;
        n8 = R$id.tv_pro_value;
        object6 = object2 = ((BaseViewHolder)object).getView(n8);
        object6 = (AppCompatTextView)object2;
        i8 = h9.d();
        n11 = ((RecyclerView$b0)object).getAbsoluteAdapterPosition();
        this.C1((LinearLayout)object4, (ImageView)object5, (AppCompatTextView)object6, i8, false, n11);
        n8 = ((RecyclerView$b0)object).getAbsoluteAdapterPosition();
        this.G1((BaseViewHolder)object, n8);
        n8 = R$id.iv_feature_question;
        object = (ImageView)((BaseViewHolder)object).getView(n8);
        object2 = new b(h9);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }
}

