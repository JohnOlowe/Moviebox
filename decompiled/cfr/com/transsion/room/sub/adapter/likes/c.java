/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.adapter.likes;

import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.room.sub.adapter.likes.a;
import com.transsion.room.sub.adapter.likes.c$a;
import com.transsion.room.sub.adapter.likes.c$b;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;
import sj.b;

public final class c
extends BaseProviderMultiAdapter
implements i {
    public static final c$a J;
    private static final String K = "UgcLikesFeedAdapter";
    public static final int L = 1;
    private final b G;
    private final boolean H;
    private a I;

    static {
        c$a c$a;
        J = c$a = new c$a(null);
    }

    public c(List object, b b9, boolean bl) {
        Intrinsics.h(object, "data");
        super((List)object);
        this.G = b9;
        this.H = bl;
        object = new c$b(b9, bl);
        this.F1((BaseItemProvider)object);
    }

    public /* synthetic */ c(List list2, b b9, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 4) != 0) {
            bl = false;
        }
        this(list2, b9, bl);
    }

    public void B0(BaseViewHolder object) {
        Intrinsics.h(object, "holder");
        super.B0((BaseViewHolder)object);
        int n8 = ((RecyclerView$b0)object).getBindingAdapterPosition();
        object = new StringBuilder();
        String string2 = "\u66dd\u5149\u7684\u4f4d\u7f6eposition11: ";
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(n8);
        b b9 = this.G;
        if (b9 != null) {
            object = this.getRecyclerView().getLayoutManager();
            string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager";
            Intrinsics.f(object, string2);
            Object object2 = object;
            object2 = (StaggeredGridLayoutManager)object;
            int n9 = 8;
            boolean bl = true;
            b.j(b9, (RecyclerView$m)object2, n8, bl, false, n9, null);
        }
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return 1;
    }

    public final void Q1(a object) {
        this.I = object;
        Object object2 = this.G;
        boolean bl = this.H;
        object = new c$b((b)object2, bl);
        object2 = this.I;
        ((c$b)object).C((a)object2);
        this.F1((BaseItemProvider)object);
    }
}

