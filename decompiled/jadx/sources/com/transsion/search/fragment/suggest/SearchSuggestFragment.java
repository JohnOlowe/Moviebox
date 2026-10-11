package com.transsion.search.fragment.suggest;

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
import com.transsion.search.bean.SearchSuggestEntity;
import com.transsion.search.bean.SuggestEntity;
import com.transsion.search.fragment.BaseSearchMainFragment;
import com.transsion.search.viewmodel.SearchViewModel;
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
import kotlin.jvm.internal.SourceDebugExtension;
import rq.j;

@SourceDebugExtension
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 :2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002$(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\n\u001a\u00020\t2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u0015\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0014\u00109\u001a\u0002068\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006;"}, d2 = {"Lcom/transsion/search/fragment/suggest/SearchSuggestFragment;", "Lcom/transsion/search/fragment/BaseSearchMainFragment;", "Lrq/j;", "<init>", "()V", "", "Lcom/transsion/search/bean/SuggestEntity;", "newList", "oldList", "", "h0", "(Ljava/util/List;Ljava/util/List;)Z", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Landroid/view/LayoutInflater;", "inflater", "j0", "(Landroid/view/LayoutInflater;)Lrq/j;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initListener", "lazyLoadData", "Lcom/transsion/search/fragment/suggest/SearchSuggestFragment$b;", "listener", "o0", "(Lcom/transsion/search/fragment/suggest/SearchSuggestFragment$b;)V", "", "keyWord", "n0", "(Ljava/lang/String;)V", "a", "Lcom/transsion/search/fragment/suggest/SearchSuggestFragment$b;", "mClickListener", "Lcom/transsion/search/viewmodel/SearchViewModel;", "b", "Lkotlin/Lazy;", "i0", "()Lcom/transsion/search/viewmodel/SearchViewModel;", "mViewModel", "Lcom/transsion/search/fragment/suggest/d;", "c", "Lcom/transsion/search/fragment/suggest/d;", "mAdapter", "d", "Ljava/lang/String;", "mKeyWord", "e", "mOps", "Lkh/a;", "f", "Lkh/a;", "exposeUtil", "g", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SearchSuggestFragment extends BaseSearchMainFragment<j> {

    /* renamed from: g  reason: collision with root package name */
    public static final a f60946g = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private b f60947a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f60948b = LazyKt.b(new b());
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public d f60949c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f60950d = "";
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f60951e;

    /* renamed from: f  reason: collision with root package name */
    private final kh.a f60952f = new kh.a();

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
        void a(SuggestEntity suggestEntity, int i11, String str, String str2);
    }

    /* compiled from: source */
    public static final class c implements a.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchSuggestFragment f60953a;

        c(SearchSuggestFragment searchSuggestFragment) {
            this.f60953a = searchSuggestFragment;
        }

        public int a() {
            List<Object> data;
            d d02 = this.f60953a.f60949c;
            if (d02 == null || (data = d02.getData()) == null) {
                return 0;
            }
            return data.size();
        }

        public void onItemViewVisible(boolean z10, int i11) {
            SuggestEntity suggestEntity;
            List<Object> data;
            d d02 = this.f60953a.f60949c;
            if (d02 == null || (data = d02.getData()) == null) {
                suggestEntity = null;
            } else {
                suggestEntity = (SuggestEntity) CollectionsKt.l0(data, i11);
            }
            com.transsion.search.widget.d.f61074a.v(suggestEntity, Integer.valueOf(i11), this.f60953a.f60950d, this.f60953a.f60951e, this.f60953a.i0().s());
        }
    }

    /* compiled from: source */
    public static final class d extends DiffUtil.e {
        d() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(SuggestEntity suggestEntity, SuggestEntity suggestEntity2) {
            Intrinsics.h(suggestEntity, "oldItem");
            Intrinsics.h(suggestEntity2, "newItem");
            if (suggestEntity.hashCode() == suggestEntity2.hashCode()) {
                return true;
            }
            return false;
        }

        /* renamed from: b */
        public boolean areItemsTheSame(SuggestEntity suggestEntity, SuggestEntity suggestEntity2) {
            Intrinsics.h(suggestEntity, "oldItem");
            Intrinsics.h(suggestEntity2, "newItem");
            if (suggestEntity.hashCode() == suggestEntity2.hashCode()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: source */
    static final class e implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60954a;

        e(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60954a = function1;
        }

        public final Function a() {
            return this.f60954a;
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
            this.f60954a.invoke(obj);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: com.transsion.search.bean.SuggestEntity} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean h0(java.util.List r9, java.util.List r10) {
        /*
            r8 = this;
            r0 = 0
            if (r10 == 0) goto L_0x0008
            int r1 = r10.size()
            goto L_0x0009
        L_0x0008:
            r1 = r0
        L_0x0009:
            if (r9 == 0) goto L_0x0010
            int r2 = r9.size()
            goto L_0x0011
        L_0x0010:
            r2 = r0
        L_0x0011:
            if (r2 <= 0) goto L_0x0091
            if (r1 != r2) goto L_0x0091
            r1 = 1
            if (r9 == 0) goto L_0x0090
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
            r2 = r0
        L_0x001f:
            boolean r3 = r9.hasNext()
            if (r3 == 0) goto L_0x0090
            java.lang.Object r3 = r9.next()
            int r4 = r2 + 1
            if (r2 >= 0) goto L_0x0030
            kotlin.collections.CollectionsKt.u()
        L_0x0030:
            com.transsion.search.bean.SuggestEntity r3 = (com.transsion.search.bean.SuggestEntity) r3
            java.lang.Integer r5 = r3.getType()
            r6 = 0
            if (r5 != 0) goto L_0x003a
            goto L_0x0069
        L_0x003a:
            int r5 = r5.intValue()
            if (r5 != r1) goto L_0x0069
            com.transsion.moviedetailapi.bean.Subject r5 = r3.getSubject()
            if (r5 == 0) goto L_0x004b
            java.lang.String r5 = r5.getSubjectId()
            goto L_0x004c
        L_0x004b:
            r5 = r6
        L_0x004c:
            if (r10 == 0) goto L_0x0061
            java.lang.Object r7 = r10.get(r2)
            com.transsion.search.bean.SuggestEntity r7 = (com.transsion.search.bean.SuggestEntity) r7
            if (r7 == 0) goto L_0x0061
            com.transsion.moviedetailapi.bean.Subject r7 = r7.getSubject()
            if (r7 == 0) goto L_0x0061
            java.lang.String r7 = r7.getSubjectId()
            goto L_0x0062
        L_0x0061:
            r7 = r6
        L_0x0062:
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r7)
            if (r5 != 0) goto L_0x0069
            return r0
        L_0x0069:
            java.lang.Integer r5 = r3.getType()
            if (r5 != 0) goto L_0x0070
            goto L_0x0076
        L_0x0070:
            int r5 = r5.intValue()
            if (r5 == r1) goto L_0x008e
        L_0x0076:
            int r3 = r3.hashCode()
            if (r10 == 0) goto L_0x0083
            java.lang.Object r2 = r10.get(r2)
            r6 = r2
            com.transsion.search.bean.SuggestEntity r6 = (com.transsion.search.bean.SuggestEntity) r6
        L_0x0083:
            if (r6 == 0) goto L_0x008a
            int r2 = r6.hashCode()
            goto L_0x008b
        L_0x008a:
            r2 = r0
        L_0x008b:
            if (r3 == r2) goto L_0x008e
            return r0
        L_0x008e:
            r2 = r4
            goto L_0x001f
        L_0x0090:
            return r1
        L_0x0091:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search.fragment.suggest.SearchSuggestFragment.h0(java.util.List, java.util.List):boolean");
    }

    /* access modifiers changed from: private */
    public final SearchViewModel i0() {
        return (SearchViewModel) this.f60948b.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit k0(SearchSuggestFragment searchSuggestFragment, String str) {
        List<SuggestEntity> items;
        List<Object> list;
        SearchSuggestEntity searchSuggestEntity = (SearchSuggestEntity) searchSuggestFragment.i0().u().get(str);
        if (searchSuggestEntity != null && ((items = searchSuggestEntity.getItems()) == null || !items.isEmpty())) {
            String ops = searchSuggestEntity.getOps();
            if (ops == null) {
                ops = "";
            }
            searchSuggestFragment.f60951e = ops;
            d dVar = searchSuggestFragment.f60949c;
            if (dVar != null) {
                dVar.R1(searchSuggestFragment.f60950d);
            }
            List<SuggestEntity> items2 = searchSuggestEntity.getItems();
            d dVar2 = searchSuggestFragment.f60949c;
            if (dVar2 != null) {
                list = dVar2.getData();
            } else {
                list = null;
            }
            if (!searchSuggestFragment.h0(items2, list)) {
                searchSuggestFragment.f60952f.l();
                d dVar3 = searchSuggestFragment.f60949c;
                if (dVar3 != null) {
                    dVar3.n1(searchSuggestEntity.getItems());
                }
                searchSuggestFragment.f60952f.k();
            } else {
                d dVar4 = searchSuggestFragment.f60949c;
                if (dVar4 != null) {
                    dVar4.notifyDataSetChanged();
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void l0(SearchSuggestFragment searchSuggestFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        SuggestEntity suggestEntity;
        List<Object> data;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        d dVar = searchSuggestFragment.f60949c;
        if (dVar == null || (data = dVar.getData()) == null) {
            suggestEntity = null;
        } else {
            suggestEntity = (SuggestEntity) data.get(i11);
        }
        com.transsion.search.widget.d.f61074a.w(suggestEntity, i11, searchSuggestFragment.f60950d, searchSuggestFragment.f60951e, searchSuggestFragment.i0().s());
        b bVar = searchSuggestFragment.f60947a;
        if (bVar != null) {
            String str = searchSuggestFragment.f60950d;
            String str2 = searchSuggestFragment.f60951e;
            if (str2 == null) {
                str2 = "";
            }
            bVar.a(suggestEntity, i11, str, str2);
        }
    }

    /* access modifiers changed from: private */
    public static final SearchViewModel m0() {
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return new SearchViewModel(a11);
    }

    public void initListener() {
        RecyclerView recyclerView;
        kh.a aVar = this.f60952f;
        j jVar = (j) getMViewBinding();
        if (jVar != null) {
            recyclerView = jVar.f63154b;
        } else {
            recyclerView = null;
        }
        aVar.n(recyclerView, new c(this));
        i0().t().j(this, new e(new a(this)));
    }

    public void initView(View view, Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        j jVar = (j) getMViewBinding();
        if (jVar != null && (recyclerView = jVar.f63154b) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            d dVar = new d();
            dVar.R0(new d());
            this.f60949c = dVar;
            recyclerView.setAdapter(dVar);
            d dVar2 = this.f60949c;
            if (dVar2 != null) {
                dVar2.w1(new c(this));
            }
        }
    }

    /* renamed from: j0 */
    public j getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        j c11 = j.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void n0(String str) {
        HashMap g11;
        Intrinsics.h(str, "keyWord");
        this.f60950d = str;
        i0().p(str);
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
            String str2 = (String) g11.put("keyword", str);
        }
    }

    public hj.b newLogViewConfig() {
        hj.b bVar = new hj.b("search_suggest", false, 2, (DefaultConstructorMarker) null);
        bVar.l(true);
        bVar.g().put("search_id", BaseSearchMainFragment.Companion.a());
        bVar.g().put("sug_source", i0().s());
        return bVar;
    }

    public final void o0(b bVar) {
        Intrinsics.h(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f60947a = bVar;
    }

    public void lazyLoadData() {
    }
}
