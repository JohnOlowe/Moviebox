/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.hot.adapter;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search.R$drawable;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.fragment.hot.adapter.a;
import com.transsion.search.fragment.hot.adapter.d;
import com.transsion.search.fragment.hot.adapter.e;
import com.transsion.search.widget.d$a;
import kotlin.jvm.internal.Intrinsics;

public final class d$b
extends BaseItemProvider {
    final /* synthetic */ d e;

    public d$b(d d9) {
        this.e = d9;
    }

    private static final void A(d object, int n8, View view) {
        int n9 = d.S1((d)object);
        if (n9 && n8 == (n9 = d.T1((d)object))) {
            Object object2 = d.R1((d)object);
            if (object2 != null) {
                object2.invoke();
            }
            object2 = com.transsion.search.widget.d.a;
            n9 = d.Q1((d)object) ^ true;
            object = ((d)object).U1();
            ((d$a)object2).d(n9 != 0, (String)object);
        }
    }

    public static /* synthetic */ void y(d d9, int n8, View view) {
        d$b.A(d9, n8, view);
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.item_search_history_word;
    }

    public void z(BaseViewHolder object, a object2) {
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        d d9 = this.e;
        int n8 = d9.g0(object2);
        int n9 = R$id.search_history_text;
        object2 = ((a)object2).a();
        ((BaseViewHolder)object).setText(n9, (CharSequence)object2);
        object2 = this.e;
        int n10 = d.S1((d)object2);
        n9 = 0;
        if (n10 != 0 && n8 == (n10 = d.T1((d)(object2 = this.e)))) {
            n10 = 1;
        } else {
            n10 = 0;
            object2 = null;
        }
        int n11 = R$id.search_hot_history_more_image;
        object = ((BaseViewHolder)object).getView(n11);
        d d10 = this.e;
        object = (ImageView)object;
        if (n10 == 0) {
            n9 = 8;
        }
        ((ImageView)object).setVisibility(n9);
        n10 = d.Q1(d10) ? 1 : 0;
        n10 = n10 != 0 ? R$drawable.ic_hide : R$drawable.ic_more;
        ((ImageView)object).setImageResource(n10);
        object2 = new e(d10, n8);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }
}

