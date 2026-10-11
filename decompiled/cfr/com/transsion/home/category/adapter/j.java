/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.category.adapter;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.category.adapter.h;
import com.transsion.home.category.adapter.i;
import com.transsion.home.category.adapter.j$a;
import com.transsion.home.category.adapter.k;
import com.transsion.moviedetailapi.bean.Subject;
import hl.b;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class j
extends BaseProviderMultiAdapter
implements r6.i {
    public static final j$a I;
    public static final int J = 0;
    public static final int K = 1;
    public static final int L = 2;
    private final b G;
    private final Lazy H;

    static {
        j$a j$a;
        I = j$a = new j$a(null);
        J = 8;
    }

    public j(List object, b b9) {
        Intrinsics.h(object, "datas");
        super((List)object);
        this.G = b9;
        object = new i();
        this.H = object = LazyKt.b((Function0)object);
        object = this.R1();
        this.F1((BaseItemProvider)object);
        object = new h();
        this.F1((BaseItemProvider)object);
    }

    public static /* synthetic */ k Q1() {
        return j.S1();
    }

    private final k R1() {
        return (k)this.H.getValue();
    }

    private static final k S1() {
        k k8 = new k();
        return k8;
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

    protected int N1(List object, int n8) {
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = ((Subject)object.get(n8)).getNonAdDelegate();
        if (object != null) {
            return 2;
        }
        return 1;
    }

    public final void T1(boolean bl) {
        this.R1().z(bl);
    }
}

