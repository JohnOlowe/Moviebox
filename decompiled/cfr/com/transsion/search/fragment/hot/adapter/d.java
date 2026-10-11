/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.hot.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.transsion.search.fragment.hot.adapter.a;
import com.transsion.search.fragment.hot.adapter.d$a;
import com.transsion.search.fragment.hot.adapter.d$b;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class d
extends BaseProviderMultiAdapter
implements i {
    public static final d$a L;
    public static final int M = 1;
    public static final int N = 2;
    private String G;
    private Function0 H;
    private boolean I;
    private boolean J;
    private int K;

    static {
        d$a d$a;
        L = d$a = new d$a(null);
    }

    public d() {
        super(null, 1, null);
        d$b d$b = new d$b(this);
        this.F1(d$b);
        this.G = "mb_sug";
        this.K = -1;
    }

    public static final /* synthetic */ boolean Q1(d d9) {
        return d9.J;
    }

    public static final /* synthetic */ Function0 R1(d d9) {
        return d9.H;
    }

    public static final /* synthetic */ boolean S1(d d9) {
        return d9.I;
    }

    public static final /* synthetic */ int T1(d d9) {
        return d9.K;
    }

    public static /* synthetic */ void X1(d d9, boolean bl, boolean bl2, int n8, int n9, Object object) {
        if ((n9 &= 4) != 0) {
            n8 = -1;
        }
        d9.W1(bl, bl2, n8);
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return ((a)list2.get(n8)).b();
    }

    public final String U1() {
        return this.G;
    }

    public final void V1(Function0 function0) {
        Intrinsics.h(function0, "listener");
        this.H = function0;
    }

    public final void W1(boolean n8, boolean n9, int n10) {
        this.I = n8;
        this.J = n9;
        this.K = n10;
        n9 = this.getItemCount();
        if (n9 <= 0) {
            return;
        }
        if (n10 < 0) {
            return;
        }
        n10 = n8 != 0 ? ++n10 : this.getItemCount();
        for (n8 = 0; n8 < n10; ++n8) {
            n9 = this.getItemCount();
            if (n8 >= n9) continue;
            com.transsion.search.widget.d$a d$a = com.transsion.search.widget.d.a;
            String string2 = ((a)this.getItem(n8)).a();
            String string3 = this.G;
            d$a.e(string2, n8, string3);
        }
    }

    public final void Y1(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.G = string2;
    }
}

