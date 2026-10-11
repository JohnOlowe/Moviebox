/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.hot.adapter;

import android.content.Context;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.search_pugc.fragment.hot.adapter.a;
import com.transsion.search_pugc.fragment.hot.adapter.b;
import com.transsion.search_pugc.fragment.hot.adapter.c$a;
import com.transsion.search_pugc.fragment.hot.adapter.c$b;
import com.transsion.search_pugc.g;
import com.transsion.search_pugc.g$b;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class c
extends BaseProviderMultiAdapter
implements i {
    public static final c$a L;
    public static final int M = 1;
    public static final int N = 2;
    private Function0 G;
    private boolean H;
    private boolean I;
    private int J;
    private final Lazy K;

    static {
        c$a c$a;
        L = c$a = new c$a(null);
    }

    public c() {
        super(null, 1, null);
        Object object = new c$b(this);
        this.F1((BaseItemProvider)object);
        this.J = -1;
        object = new b(this);
        this.K = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ g Q1(c c9) {
        return c.X1(c9);
    }

    public static final /* synthetic */ boolean R1(c c9) {
        return c9.I;
    }

    public static final /* synthetic */ Function0 S1(c c9) {
        return c9.G;
    }

    public static final /* synthetic */ g T1(c c9) {
        return c9.W1();
    }

    public static final /* synthetic */ boolean U1(c c9) {
        return c9.H;
    }

    public static final /* synthetic */ int V1(c c9) {
        return c9.J;
    }

    private final g W1() {
        return (g)this.K.getValue();
    }

    private static final g X1(c object) {
        g$b g$b = g.h;
        object = ((BaseQuickAdapter)object).getContext();
        return g$b.a((Context)object);
    }

    public static /* synthetic */ void a2(c c9, boolean bl, boolean bl2, int n8, int n9, Object object) {
        if ((n9 &= 4) != 0) {
            n8 = -1;
        }
        c9.Z1(bl, bl2, n8);
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return ((a)list2.get(n8)).b();
    }

    public final void Y1(Function0 function0) {
        Intrinsics.h(function0, "listener");
        this.G = function0;
    }

    public final void Z1(boolean n8, boolean n9, int n10) {
        CharSequence charSequence = new StringBuilder();
        charSequence.append("setShowMoreMode, moreShow:");
        charSequence.append(n8 != 0);
        charSequence.append(", isExpand:");
        charSequence.append(n9 != 0);
        String string2 = ",  moreIndex:";
        charSequence.append(string2);
        charSequence.append(n10);
        this.H = n8;
        this.I = n9;
        this.J = n10;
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
            g g9 = this.W1();
            charSequence = ((a)this.getItem(n8)).a();
            g9.o((String)charSequence, n8);
        }
    }
}

