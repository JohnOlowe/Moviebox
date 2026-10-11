/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.RankingListItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class r
extends BaseQuickAdapter {
    public static final int G = 8;
    private int F;

    public r() {
        this(0, 1, null);
    }

    public r(int n8) {
        super(n8, null, 2, null);
    }

    public /* synthetic */ r(int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = R$layout.item_provider_ranklist_tab;
        }
        this(n8);
    }

    protected void B1(BaseViewHolder object, RankingListItem object2) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        int n8 = R$id.sub_operation_rankinglist_tab_text;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        Object object3 = ((RankingListItem)object2).getTitle();
        ((TextView)object).setText((CharSequence)object3);
        object3 = this.getData();
        int n9 = object3.indexOf(object2);
        n8 = this.F;
        if (n9 == n8) {
            object2 = this.getContext();
            n8 = R$color.brand;
            n9 = b.getColor((Context)object2, n8);
            ((TextView)object).setTextColor(n9);
            object2 = this.getContext();
            n8 = com.transsion.usercenter.R$color.pair_FFFFFF;
            n9 = b.getColor((Context)object2, n8);
            object2 = ColorStateList.valueOf(n9);
            ((View)object).setBackgroundTintList((ColorStateList)object2);
        } else {
            object2 = this.getContext();
            n8 = R$color.text_02;
            n9 = b.getColor((Context)object2, n8);
            ((TextView)object).setTextColor(n9);
            object2 = this.getContext();
            n8 = R$color.transparent;
            n9 = b.getColor((Context)object2, n8);
            object2 = ColorStateList.valueOf(n9);
            ((View)object).setBackgroundTintList((ColorStateList)object2);
        }
    }

    public final void C1(int n8) {
        this.F = n8;
        this.notifyDataSetChanged();
    }
}

