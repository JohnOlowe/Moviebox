/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.adapter;

import android.app.Application;
import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$n;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search_pugc.bean.Season;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oh.h;

public final class a
extends BaseQuickAdapter {
    private final int F;
    private final int G;
    private final int H;
    private final int I;
    private final int J;
    private final int K;
    private final int L;
    private boolean M;

    public a() {
        this(0, 1, null);
    }

    public a(int n8) {
        super(n8, null, 2, null);
        int n9;
        int n10;
        int n11;
        this.F = n8 = a0.a(104.0f);
        this.G = n11 = a0.a(32.0f);
        this.H = n10 = a0.a(40.0f);
        h h9 = h.a;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        this.I = n9 = h9.e(application);
        this.J = n9 = (n9 - n10) / 3;
        float f9 = n9;
        float f10 = (float)n11 * 1.0f;
        float f11 = n8;
        this.K = n8 = (int)(f9 * (f10 /= f11));
        this.L = 5;
        this.M = true;
    }

    public /* synthetic */ a(int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = R$layout.item_accurate_subject_seasons;
        }
        this(n8);
    }

    protected void B1(BaseViewHolder baseViewHolder, Season object) {
        int n8;
        Intrinsics.h(baseViewHolder, "holder");
        String string2 = "item";
        Intrinsics.h(object, string2);
        int n9 = this.g0(object);
        Object object2 = baseViewHolder.itemView.getLayoutParams();
        Object[] objectArray = "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams";
        Intrinsics.f(object2, (String)objectArray);
        object2 = (RecyclerView$n)object2;
        ((ViewGroup.MarginLayoutParams)object2).height = n8 = this.K;
        int n10 = this.L;
        n8 = 1;
        if (n9 >= n10 && (n9 = (int)(this.M ? 1 : 0)) != 0) {
            int n11 = R$id.tvName;
            baseViewHolder.setVisible(n11, false);
            n11 = R$id.tvMore;
            baseViewHolder.setVisible(n11, n8 != 0);
        } else {
            n9 = R$id.tvName;
            baseViewHolder.setVisible(n9, n8 != 0);
            n9 = R$id.tvMore;
            baseViewHolder.setVisible(n9, false);
            n9 = R$id.tvName;
            object2 = this.getContext();
            int n12 = R$string.seasons;
            object = String.valueOf(((Season)object).getSe());
            objectArray = new Object[n8];
            objectArray[0] = object;
            object = ((Context)object2).getString(n12, objectArray);
            baseViewHolder.setText(n9, (CharSequence)object);
        }
    }

    public final void C1(boolean bl) {
        this.M = bl;
    }
}

