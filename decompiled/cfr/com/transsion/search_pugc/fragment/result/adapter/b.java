/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result.adapter;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$m;
import ar.a;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.bean.SearchTab;
import com.transsion.search_pugc.bean.SecondTab;
import com.transsion.search_pugc.fragment.result.provider.ResultVerticalRankType2Provider;
import com.transsion.search_pugc.fragment.result.provider.c;
import com.transsion.search_pugc.fragment.result.provider.d;
import com.transsion.search_pugc.fragment.result.provider.k;
import com.transsion.search_pugc.fragment.result.provider.l;
import com.transsion.search_pugc.fragment.result.provider.s;
import com.transsion.search_pugc.fragment.result.provider.t;
import com.transsion.search_pugc.g;
import com.transsion.search_pugc.g$b;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;

public final class b
extends BaseProviderMultiAdapter
implements i,
t {
    private final sj.b G;
    private final String H;
    private final SearchTab I;
    private a J;

    public b(sj.b object, String string2, SearchTab searchTab, a a9) {
        Intrinsics.h(a9, "secondTab");
        super(null, 1, null);
        this.G = object;
        this.H = string2;
        this.I = searchTab;
        this.J = a9;
        object = new s(this);
        this.F1((BaseItemProvider)object);
        object = new k(this);
        this.F1((BaseItemProvider)object);
        object = new d(this);
        this.F1((BaseItemProvider)object);
        object = new c(this);
        this.F1((BaseItemProvider)object);
        object = new ResultVerticalRankType2Provider(this);
        this.F1((BaseItemProvider)object);
        object = new l();
        this.F1((BaseItemProvider)object);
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
        return ((SearchResultItem)list2.get(n8)).getSearchType().ordinal();
    }

    public void Q1(UGCVideo uGCVideo, int n8) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        Object object = this.I;
        if (object == null) {
            return;
        }
        object = g.h;
        Context context = this.getContext();
        g g9 = ((g$b)object).a(context);
        String string2 = this.H;
        SearchTab searchTab = this.I;
        SecondTab secondTab = this.J.a();
        g9.y(uGCVideo, n8, string2, searchTab, secondTab);
    }

    public void a(UGCVideo uGCVideo, int n8) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        Object object = this.I;
        if (object == null) {
            return;
        }
        object = g.h;
        Context context = this.getContext();
        g g9 = ((g$b)object).a(context);
        String string2 = this.H;
        SearchTab searchTab = this.I;
        SecondTab secondTab = this.J.a();
        g9.l(uGCVideo, n8, string2, searchTab, secondTab);
    }

    public void c(UGCVideo uGCVideo, int n8) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        Object object = this.I;
        if (object == null) {
            return;
        }
        object = g.h;
        Context context = this.getContext();
        g g9 = ((g$b)object).a(context);
        String string2 = this.H;
        SearchTab searchTab = this.I;
        SecondTab secondTab = this.J.a();
        g9.u(uGCVideo, n8, string2, searchTab, secondTab);
    }

    public void d(SearchResultItem searchResultItem, int n8) {
        Intrinsics.h(searchResultItem, "item");
        Object object = this.I;
        if (object == null) {
            return;
        }
        object = g.h;
        Context context = this.getContext();
        g g9 = ((g$b)object).a(context);
        String string2 = this.H;
        SearchTab searchTab = this.I;
        SecondTab secondTab = this.J.a();
        g9.w(searchResultItem, n8, string2, searchTab, secondTab);
    }

    public void e(UGCVideo uGCVideo, int n8) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        Object object = this.I;
        if (object == null) {
            return;
        }
        object = g.h;
        Context context = this.getContext();
        g g9 = ((g$b)object).a(context);
        String string2 = this.H;
        SearchTab searchTab = this.I;
        SecondTab secondTab = this.J.a();
        g9.k(uGCVideo, n8, string2, searchTab, secondTab);
    }
}

