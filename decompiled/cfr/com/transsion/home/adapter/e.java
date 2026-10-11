/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter;

import ak.o;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.e$a;
import com.transsion.home.adapter.e$b;
import com.transsion.home.adapter.e$c;
import hl.b;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class e
extends BaseProviderMultiAdapter
implements i {
    public static final e$a L;
    public static final int M = 0;
    private static final String N = "FilmListAdapter";
    public static final int O = 1;
    public static final int P = 2;
    private final b G;
    private final boolean H;
    private e$c I;
    private e$b J;
    private boolean K;

    static {
        e$a e$a;
        L = e$a = new e$a(null);
        M = 8;
    }

    public e(List object, b b9, boolean bl, boolean bl2) {
        e$b e$b;
        Intrinsics.h(object, "data");
        super((List)object);
        this.G = b9;
        this.H = bl;
        this.K = bl2;
        this.I = object = new e$c(b9, bl, bl2);
        this.J = e$b = new e$b(b9, bl, bl2);
        this.F1((BaseItemProvider)object);
        this.F1(e$b);
    }

    public /* synthetic */ e(List list2, b b9, boolean bl, boolean bl2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 4;
        if (n9 != 0) {
            bl = false;
        }
        if ((n8 &= 8) != 0) {
            bl2 = false;
        }
        this(list2, b9, bl, bl2);
    }

    public void B0(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.B0(baseViewHolder);
        int n8 = baseViewHolder.getBindingAdapterPosition();
        b b9 = this.G;
        if (b9 != null) {
            RecyclerView$m recyclerView$m = this.getRecyclerView().getLayoutManager();
            String string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager";
            Intrinsics.f(recyclerView$m, string2);
            recyclerView$m = (LinearLayoutManager)recyclerView$m;
            boolean bl = true;
            b9.h((LinearLayoutManager)recyclerView$m, n8, bl);
        }
    }

    /*
     * WARNING - void declaration
     */
    protected int N1(List object, int n8) {
        void var4_7;
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = o.a;
        boolean n9 = ((o)object).i();
        if (n9) {
            int n10 = 2;
        } else {
            boolean bl = true;
        }
        return (int)var4_7;
    }

    public final boolean Q1() {
        return this.K;
    }

    public final void R1(boolean bl) {
        this.K = bl;
        BaseItemProvider baseItemProvider = this.I;
        if (baseItemProvider != null) {
            ((e$c)baseItemProvider).B(bl);
        }
        if ((baseItemProvider = this.J) != null) {
            ((e$b)baseItemProvider).C(bl);
        }
        int n8 = this.getData().size();
        this.notifyItemRangeChanged(0, n8);
    }
}

