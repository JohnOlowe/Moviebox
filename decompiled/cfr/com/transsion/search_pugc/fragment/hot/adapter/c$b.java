/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.hot.adapter;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search.R$drawable;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search_pugc.fragment.hot.adapter.a;
import com.transsion.search_pugc.fragment.hot.adapter.c;
import com.transsion.search_pugc.fragment.hot.adapter.d;
import com.transsion.search_pugc.g;
import kotlin.jvm.internal.Intrinsics;

public final class c$b
extends BaseItemProvider {
    final /* synthetic */ c e;

    public c$b(c c9) {
        this.e = c9;
    }

    private static final void A(c c9, int n8, View view) {
        int n9 = c.U1(c9);
        if (n9 != 0 && n8 == (n9 = c.V1(c9))) {
            Object object = c.S1(c9);
            if (object != null) {
                object.invoke();
            }
            object = c.T1(c9);
            boolean bl = c.R1(c9) ^ true;
            ((g)object).n(bl);
        }
    }

    public static /* synthetic */ void y(c c9, int n8, View view) {
        c$b.A(c9, n8, view);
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
        c c9 = this.e;
        int n8 = c9.g0(object2);
        int n9 = R$id.search_history_text;
        object2 = ((a)object2).a();
        ((BaseViewHolder)object).setText(n9, (CharSequence)object2);
        object2 = this.e;
        int n10 = c.U1((c)object2);
        n9 = 0;
        if (n10 != 0 && n8 == (n10 = c.V1((c)(object2 = this.e)))) {
            n10 = 1;
        } else {
            n10 = 0;
            object2 = null;
        }
        int n11 = R$id.search_hot_history_more_image;
        object = ((BaseViewHolder)object).getView(n11);
        c c10 = this.e;
        object = (ImageView)object;
        if (n10 == 0) {
            n9 = 8;
        }
        ((ImageView)object).setVisibility(n9);
        n10 = c.R1(c10) ? 1 : 0;
        n10 = n10 != 0 ? R$drawable.ic_hide : R$drawable.ic_more;
        ((ImageView)object).setImageResource(n10);
        object2 = new d(c10, n8);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }
}

