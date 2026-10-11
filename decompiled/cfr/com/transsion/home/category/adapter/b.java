/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.category.adapter;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.category.adapter.a;
import com.transsion.home.category.adapter.b$a;
import com.transsion.home.category.adapter.c;
import com.transsion.moviedetailapi.bean.Staff;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class b
extends BaseProviderMultiAdapter
implements i {
    public static final b$a H;
    public static final int I = 0;
    public static final int J = 1;
    public static final int K = 2;
    private final hl.b G;

    static {
        b$a b$a;
        H = b$a = new b$a(null);
        I = 8;
    }

    public b(List object, hl.b b9) {
        Intrinsics.h(object, "datas");
        super((List)object);
        this.G = b9;
        object = new c();
        this.F1((BaseItemProvider)object);
        object = new a();
        this.F1((BaseItemProvider)object);
    }

    public void B0(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.B0(baseViewHolder);
        int n8 = baseViewHolder.getBindingAdapterPosition();
        hl.b b9 = this.G;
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
        object = ((Staff)object.get(n8)).getNonAdDelegate();
        if (object != null) {
            return 2;
        }
        return 1;
    }
}

