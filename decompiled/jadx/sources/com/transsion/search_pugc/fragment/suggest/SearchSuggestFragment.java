package com.transsion.search_pugc.fragment.suggest;

import android.app.Application;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.search_pugc.bean.SearchSuggestItem;
import com.transsion.search_pugc.bean.UGCSearchSuggestData;
import com.transsion.search_pugc.fragment.BaseSearchMainFragment;
import com.transsion.search_pugc.g;
import java.util.HashMap;
import java.util.List;
import kh.a;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import rq.j;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002$(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\n\u001a\u00020\t2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u0015\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0014\u00109\u001a\u0002068\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8BX\u0002¢\u0006\f\n\u0004\b;\u0010)\u001a\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lcom/transsion/search_pugc/fragment/suggest/SearchSuggestFragment;", "Lcom/transsion/search_pugc/fragment/BaseSearchMainFragment;", "Lrq/j;", "<init>", "()V", "", "Lcom/transsion/search_pugc/bean/SearchSuggestItem;", "newList", "oldList", "", "i0", "(Ljava/util/List;Ljava/util/List;)Z", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Landroid/view/LayoutInflater;", "inflater", "k0", "(Landroid/view/LayoutInflater;)Lrq/j;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initListener", "lazyLoadData", "Lcom/transsion/search_pugc/fragment/suggest/SearchSuggestFragment$b;", "listener", "q0", "(Lcom/transsion/search_pugc/fragment/suggest/SearchSuggestFragment$b;)V", "", "keyWord", "o0", "(Ljava/lang/String;)V", "a", "Lcom/transsion/search_pugc/fragment/suggest/SearchSuggestFragment$b;", "mClickListener", "Lgr/c;", "b", "Lkotlin/Lazy;", "j0", "()Lgr/c;", "mViewModel", "Lcom/transsion/search_pugc/fragment/suggest/e;", "c", "Lcom/transsion/search_pugc/fragment/suggest/e;", "mAdapter", "d", "Ljava/lang/String;", "mKeyWord", "e", "mOps", "Lkh/a;", "f", "Lkh/a;", "exposeUtil", "Lcom/transsion/search_pugc/g;", "g", "getSearchReporter", "()Lcom/transsion/search_pugc/g;", "searchReporter", "h", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SearchSuggestFragment extends BaseSearchMainFragment<j> {

    /* renamed from: h  reason: collision with root package name */
    public static final a f64689h = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private b f64690a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f64691b = LazyKt.b(new b());
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public e f64692c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f64693d = "";
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f64694e;

    /* renamed from: f  reason: collision with root package name */
    private final kh.a f64695f = new kh.a();

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f64696g = LazyKt.b(new c(this));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SearchSuggestFragment a() {
            return new SearchSuggestFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public interface b {
        void a(SearchSuggestItem searchSuggestItem, int i11, String str, String str2);
    }

    /* compiled from: source */
    public static final class c implements a.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchSuggestFragment f64697a;

        c(SearchSuggestFragment searchSuggestFragment) {
            this.f64697a = searchSuggestFragment;
        }

        public int a() {
            List<Object> data;
            e e02 = this.f64697a.f64692c;
            if (e02 == null || (data = e02.getData()) == null) {
                return 0;
            }
            return data.size();
        }

        public void onItemViewVisible(boolean z10, int i11) {
            SearchSuggestItem searchSuggestItem;
            List<Object> data;
            e e02 = this.f64697a.f64692c;
            if (e02 == null || (data = e02.getData()) == null) {
                searchSuggestItem = null;
            } else {
                searchSuggestItem = (SearchSuggestItem) CollectionsKt.l0(data, i11);
            }
            this.f64697a.getSearchReporter().A(searchSuggestItem, Integer.valueOf(i11), this.f64697a.f64693d, this.f64697a.f64694e);
        }
    }

    /* compiled from: source */
    public static final class d extends DiffUtil.e {
        d() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(SearchSuggestItem searchSuggestItem, SearchSuggestItem searchSuggestItem2) {
            Intrinsics.h(searchSuggestItem, "oldItem");
            Intrinsics.h(searchSuggestItem2, "newItem");
            if (searchSuggestItem.hashCode() == searchSuggestItem2.hashCode()) {
                return true;
            }
            return false;
        }

        /* renamed from: b */
        public boolean areItemsTheSame(SearchSuggestItem searchSuggestItem, SearchSuggestItem searchSuggestItem2) {
            Intrinsics.h(searchSuggestItem, "oldItem");
            Intrinsics.h(searchSuggestItem2, "newItem");
            if (searchSuggestItem.hashCode() == searchSuggestItem2.hashCode()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: source */
    static final class e implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f64698a;

        e(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f64698a = function1;
        }

        public final Function a() {
            return this.f64698a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f64698a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public final g getSearchReporter() {
        return (g) this.f64696g.getValue();
    }

    private final boolean i0(List list, List list2) {
        return false;
    }

    private final gr.c j0() {
        return (gr.c) this.f64691b.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit l0(SearchSuggestFragment searchSuggestFragment, UGCSearchSuggestData uGCSearchSuggestData) {
        List<SearchSuggestItem> items;
        List<Object> list;
        searchSuggestFragment.getSearchReporter().i(searchSuggestFragment.getLogViewConfig());
        if (uGCSearchSuggestData == null || (items = uGCSearchSuggestData.getItems()) == null || items.isEmpty()) {
            return Unit.f74408a;
        }
        hj.b logViewConfig = searchSuggestFragment.getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        searchSuggestFragment.f64694e = uGCSearchSuggestData.getOps();
        e eVar = searchSuggestFragment.f64692c;
        if (eVar != null) {
            eVar.R1(searchSuggestFragment.f64693d);
        }
        List<SearchSuggestItem> items2 = uGCSearchSuggestData.getItems();
        e eVar2 = searchSuggestFragment.f64692c;
        if (eVar2 != null) {
            list = eVar2.getData();
        } else {
            list = null;
        }
        if (!searchSuggestFragment.i0(items2, list)) {
            searchSuggestFragment.f64695f.l();
            e eVar3 = searchSuggestFragment.f64692c;
            if (eVar3 != null) {
                eVar3.n1(uGCSearchSuggestData.getItems());
            }
            searchSuggestFragment.f64695f.k();
        } else {
            e eVar4 = searchSuggestFragment.f64692c;
            if (eVar4 != null) {
                eVar4.notifyDataSetChanged();
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void m0(SearchSuggestFragment searchSuggestFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        SearchSuggestItem searchSuggestItem;
        String str;
        List<Object> data;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        e eVar = searchSuggestFragment.f64692c;
        if (eVar == null || (data = eVar.getData()) == null) {
            searchSuggestItem = null;
        } else {
            searchSuggestItem = (SearchSuggestItem) CollectionsKt.l0(data, i11);
        }
        if (searchSuggestItem == null || (str = searchSuggestItem.getWord()) == null) {
            str = searchSuggestFragment.f64693d;
        }
        searchSuggestFragment.f64693d = str;
        searchSuggestFragment.getSearchReporter().B(searchSuggestItem, i11, searchSuggestFragment.f64693d, searchSuggestFragment.f64694e);
        b bVar = searchSuggestFragment.f64690a;
        if (bVar != null) {
            String str2 = searchSuggestFragment.f64693d;
            String str3 = searchSuggestFragment.f64694e;
            if (str3 == null) {
                str3 = "";
            }
            bVar.a(searchSuggestItem, i11, str2, str3);
        }
    }

    /* access modifiers changed from: private */
    public static final gr.c n0() {
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return new gr.c(a11);
    }

    /* access modifiers changed from: private */
    public static final g p0(SearchSuggestFragment searchSuggestFragment) {
        return g.f61110h.a(searchSuggestFragment.getContext());
    }

    public void initListener() {
        RecyclerView recyclerView;
        kh.a aVar = this.f64695f;
        j jVar = (j) getMViewBinding();
        if (jVar != null) {
            recyclerView = jVar.f63154b;
        } else {
            recyclerView = null;
        }
        aVar.n(recyclerView, new c(this));
        j0().m().j(this, new e(new d(this)));
    }

    public void initView(View view, Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        j jVar = (j) getMViewBinding();
        if (!(jVar == null || (recyclerView = jVar.f63154b) == null)) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            e eVar = new e();
            eVar.R0(new d());
            this.f64692c = eVar;
            recyclerView.setAdapter(eVar);
            e eVar2 = this.f64692c;
            if (eVar2 != null) {
                eVar2.w1(new a(this));
            }
        }
        getSearchReporter().j(getLogViewConfig());
    }

    /* renamed from: k0 */
    public j getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        j c11 = j.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public hj.b newLogViewConfig() {
        return getSearchReporter().g("/ugc_search/search_suggest");
    }

    public final void o0(String str) {
        HashMap g11;
        Intrinsics.h(str, "keyWord");
        this.f64693d = str;
        j0().j(str, 10, getSearchReporter().f());
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
            String str2 = (String) g11.put("keyword", str);
        }
    }

    public final void q0(b bVar) {
        Intrinsics.h(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f64690a = bVar;
    }

    public void lazyLoadData() {
    }
}
