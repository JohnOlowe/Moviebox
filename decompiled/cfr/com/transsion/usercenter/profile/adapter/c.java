/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.adapter;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.profile.adapter.c$a;
import com.transsion.usercenter.profile.adapter.c$b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;
import sj.b;

public final class c
extends BaseProviderMultiAdapter
implements i {
    public static final c$a H;
    private static final String I = "UserProfileVideoAdapter";
    public static final int J = 1;
    private final b G;

    static {
        c$a c$a;
        H = c$a = new c$a(null);
    }

    public c(List object, b b9) {
        Intrinsics.h(object, "data");
        super((List)object);
        this.G = b9;
        object = new c$b();
        this.F1((BaseItemProvider)object);
    }

    public void B0(BaseViewHolder baseViewHolder) {
        b b9;
        Intrinsics.h(baseViewHolder, "holder");
        super.B0(baseViewHolder);
        int n8 = baseViewHolder.getBindingAdapterPosition();
        RecyclerView$m recyclerView$m = this.getRecyclerView().getLayoutManager();
        boolean bl = recyclerView$m instanceof LinearLayoutManager;
        if (bl && (b9 = this.G) != null) {
            boolean bl2 = true;
            b9.i(recyclerView$m, n8, bl2, false);
        }
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return 1;
    }
}

