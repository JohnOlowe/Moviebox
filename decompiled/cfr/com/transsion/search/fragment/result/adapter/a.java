/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result.adapter;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.search.fragment.result.ResultWrapData;
import com.transsion.search.widget.d$a;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.i;
import vq.b;
import vq.c;
import vq.d;
import vq.f;
import vq.g;

public final class a
extends BaseProviderMultiAdapter
implements i {
    private final sj.b G;
    private final String H;
    private final String I;
    private String J;
    private final String K;

    public a(sj.b object, String string2, String string3, String string4, String string5) {
        Intrinsics.h(string5, "sugSource");
        super(null, 1, null);
        this.G = object;
        this.H = string2;
        this.I = string3;
        this.J = string4;
        this.K = string5;
        object = new vq.a();
        this.F1((BaseItemProvider)object);
        object = new b();
        this.F1((BaseItemProvider)object);
        object = new c();
        this.F1((BaseItemProvider)object);
        object = new d();
        this.F1((BaseItemProvider)object);
        object = new f();
        this.F1((BaseItemProvider)object);
        object = new g();
        this.F1((BaseItemProvider)object);
    }

    public /* synthetic */ a(sj.b b9, String string2, String string3, String string4, String string5, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 0x10) != 0) {
            string5 = "mb_sug";
        }
        this(b9, string2, string3, string4, string5);
    }

    public void B0(BaseViewHolder object) {
        String string2 = "holder";
        Intrinsics.h(object, string2);
        super.B0((BaseViewHolder)object);
        int n8 = ((RecyclerView$b0)object).getBindingAdapterPosition();
        sj.b b9 = this.G;
        if (b9 != null) {
            object = this.getRecyclerView().getLayoutManager();
            string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager";
            Intrinsics.f(object, string2);
            Object object2 = object;
            object2 = (LinearLayoutManager)object;
            int n9 = 8;
            boolean bl = true;
            sj.b.j(b9, (RecyclerView$m)object2, n8, bl, false, n9, null);
        }
    }

    protected int N1(List list2, int n8) {
        Intrinsics.h(list2, "data");
        return ((ResultWrapData)list2.get(n8)).getType().ordinal();
    }

    public final String Q1() {
        return this.J;
    }

    public final void R1(Subject subject, int n8) {
        d$a d$a = com.transsion.search.widget.d.a;
        String string2 = this.H;
        String string3 = this.I;
        String string4 = this.J;
        String string5 = this.K;
        d$a.u(subject, n8, string2, string3, string4, string5);
    }

    public final void S1(String string2) {
        Intrinsics.h(string2, "tabId");
        this.J = string2;
    }
}

