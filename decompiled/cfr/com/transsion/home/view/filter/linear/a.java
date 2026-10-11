/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view.filter.linear;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class a
extends BaseQuickAdapter {
    public static final int F = 8;

    public a(int n8, List list2) {
        Intrinsics.h(list2, "datas");
        super(n8, list2);
    }

    protected void B1(BaseViewHolder object, tl.a object2) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        int n8 = R$id.filter_item_name;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        String string2 = ((tl.a)object2).a();
        ((TextView)object).setText(string2);
        boolean n9 = ((tl.a)object2).d();
        if (n9) {
            int n10 = R$drawable.bg_selected_filter_item;
            ((View)object).setBackgroundResource(n10);
            object2 = ((View)object).getContext();
            n8 = R$color.text_01;
            int n11 = b.getColor((Context)object2, n8);
            ((TextView)object).setTextColor(n11);
            int n12 = 1;
            object2 = Typeface.defaultFromStyle(n12);
        } else {
            int n13 = R$color.transparent;
            ((View)object).setBackgroundResource(n13);
            object2 = ((View)object).getContext();
            n8 = R$color.text_02;
            int n14 = b.getColor((Context)object2, n8);
            ((TextView)object).setTextColor(n14);
            boolean bl = false;
            object2 = Typeface.defaultFromStyle(0);
        }
        ((TextView)object).setTypeface((Typeface)object2);
    }

    public void w0(BaseViewHolder object, int n8) {
        String string2 = "holder";
        Intrinsics.h(object, string2);
        super.w0((BaseViewHolder)object, n8);
        int n9 = R$id.root;
        object = (ConstraintLayout)((BaseViewHolder)object).getView(n9);
        float f9 = 6.0f;
        n9 = a0.a(f9);
        int n10 = 0;
        float f10 = 12.0f;
        if (n8 == 0) {
            n8 = a0.a(f10);
            ((View)object).setPaddingRelative(n8, n9, 0, n9);
        } else {
            int n11 = this.getItemCount() + -1;
            float f11 = 10.0f;
            if (n8 == n11) {
                n8 = a0.a(f11);
                n10 = a0.a(f10);
                ((View)object).setPaddingRelative(n8, n9, n10, n9);
            } else {
                n8 = a0.a(f11);
                ((View)object).setPaddingRelative(n8, n9, 0, n9);
            }
        }
    }
}

