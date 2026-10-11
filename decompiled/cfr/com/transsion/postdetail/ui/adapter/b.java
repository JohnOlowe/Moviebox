/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.adapter;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$m;
import bp.a;
import bp.c;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.ui.adapter.b$a;
import dx.e;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class b
extends BaseProviderMultiAdapter
implements i {
    public static final b$a H;
    public static final int I = 1;
    public static final int J = 2;
    private final sj.b G;

    static {
        b$a b$a;
        H = b$a = new b$a(null);
    }

    public b(List object, String string2, e e9, sj.b b9) {
        Intrinsics.h(object, "datas");
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(e9, "dotHelper");
        super((List)object);
        this.G = b9;
        object = new c(string2, e9);
        this.F1((BaseItemProvider)object);
        object = new a();
        this.F1((BaseItemProvider)object);
    }

    public void B0(BaseViewHolder baseViewHolder) {
        Object object = "holder";
        Intrinsics.h(baseViewHolder, (String)object);
        super.B0(baseViewHolder);
        sj.b b9 = this.G;
        if (b9 != null) {
            object = this.getRecyclerView().getLayoutManager();
            Intrinsics.f(object, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            Object object2 = object;
            object2 = (LinearLayoutManager)object;
            int n8 = baseViewHolder.getAdapterPosition();
            int n9 = 8;
            boolean bl = true;
            sj.b.j(b9, (RecyclerView$m)object2, n8, bl, false, n9, null);
        }
    }

    protected int N1(List object, int n8) {
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = ((Subject)object.get(n8)).getNonAdDelegate();
        int n9 = object == null ? 1 : 2;
        return n9;
    }
}

