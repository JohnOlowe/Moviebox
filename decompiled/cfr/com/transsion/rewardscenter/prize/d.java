/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.prize;

import android.content.Context;
import android.view.View;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.R$drawable;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.prize.PrizeItemType;
import com.transsion.rewardscenter.prize.c;
import com.transsion.rewardscenter.prize.e;
import com.transsion.rewardscenter.prize.e$b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class d
extends BaseItemProvider {
    private final Function0 e;

    public d(Function0 function0) {
        Intrinsics.h(function0, "onToggle");
        this.e = function0;
    }

    private static final Unit A(d d9, View view) {
        Intrinsics.h(view, "it");
        d9.e.invoke();
        return Unit.a;
    }

    public static /* synthetic */ Unit y(d d9, View view) {
        return d.A(d9, view);
    }

    public int l() {
        return PrizeItemType.FOOTER.getValue();
    }

    public int m() {
        return R$layout.prize_footer_item;
    }

    public void z(BaseViewHolder baseViewHolder, e e9) {
        Intrinsics.h(baseViewHolder, "helper");
        Object object = "item";
        Intrinsics.h(e9, (String)object);
        int n8 = e9 instanceof e$b;
        if (n8 == 0) {
            return;
        }
        object = baseViewHolder.itemView.getContext();
        boolean n9 = ((e$b)(e9 = (e$b)e9)).a();
        if (n9) {
            int n10 = R$id.tv_toggle;
            int n11 = R$string.prize_hide;
            object = ((Context)object).getString(n11);
            baseViewHolder.setText(n10, (CharSequence)object);
            int n12 = R$id.iv_arrow;
            n8 = R$drawable.ic_arrow_up;
            baseViewHolder.setImageResource(n12, n8);
        } else {
            int n13 = R$id.tv_toggle;
            int n14 = R$string.prize_view_more;
            object = ((Context)object).getString(n14);
            baseViewHolder.setText(n13, (CharSequence)object);
            int n15 = R$id.iv_arrow;
            n8 = R$drawable.ic_arrow_down;
            baseViewHolder.setImageResource(n15, n8);
        }
        View view = baseViewHolder.itemView;
        Intrinsics.g(view, "itemView");
        c c9 = new c(this);
        jg.c.c(view, 0L, c9, 1, null);
    }
}

