package com.transsion.search_pugc.fragment.result;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baseui.R$string;
import com.transsion.baseui.widget.ResourcesRequestView;
import com.transsion.publish.model.PostEntity;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.bean.SearchTab;
import com.transsion.search_pugc.bean.SecondTab;
import com.transsion.search_pugc.bean.UGCPager;
import com.transsion.search_pugc.bean.UGCSearchResultData;
import com.transsion.search_pugc.fragment.BaseSearchMainFragment;
import com.transsion.search_pugc.g;
import com.transsion.search_pugc.widget.NoInterceptRecyclerView;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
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
import lg.a;
import r6.f;
import rq.h;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 W2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u0004R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001b\u0010+\u001a\u00020&8BX\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020\u0005048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010M\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001b\u0010V\u001a\u00020R8BX\u0002¢\u0006\f\n\u0004\bS\u0010(\u001a\u0004\bT\u0010U¨\u0006X"}, d2 = {"Lcom/transsion/search_pugc/fragment/result/SearchResultTabFragment;", "Lcom/transsion/search_pugc/fragment/BaseSearchMainFragment;", "Lrq/h;", "<init>", "()V", "Lcom/transsion/search_pugc/bean/SearchResultItem;", "it", "", "position", "", "z0", "(Lcom/transsion/search_pugc/bean/SearchResultItem;I)V", "q0", "Landroid/view/View;", "x0", "()Landroid/view/View;", "Landroid/view/LayoutInflater;", "inflater", "o0", "(Landroid/view/LayoutInflater;)Lrq/h;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "", "hidden", "onHiddenChanged", "(Z)V", "startLoading", "hideLoading", "lazyLoadData", "Lcom/transsion/search_pugc/fragment/result/adapter/b;", "a", "Lcom/transsion/search_pugc/fragment/result/adapter/b;", "mainAdapter", "Lcom/transsion/search_pugc/fragment/result/SearchResultViewModel;", "b", "Lkotlin/Lazy;", "p0", "()Lcom/transsion/search_pugc/fragment/result/SearchResultViewModel;", "viewModel", "", "c", "Ljava/lang/String;", "keyword", "Lcom/transsion/search_pugc/bean/SearchTab;", "d", "Lcom/transsion/search_pugc/bean/SearchTab;", "tabItem", "", "e", "Ljava/util/List;", "items", "Lsj/b;", "f", "Lsj/b;", "exposureHelper", "Lcom/transsion/search_pugc/bean/SecondTab;", "g", "Lcom/transsion/search_pugc/bean/SecondTab;", "curSecondTab", "Lcom/transsion/search_pugc/bean/UGCSearchResultData;", "h", "Lcom/transsion/search_pugc/bean/UGCSearchResultData;", "searchResultData", "Lcom/transsion/baseui/widget/ResourcesRequestView;", "i", "Lcom/transsion/baseui/widget/ResourcesRequestView;", "requestView", "j", "Ljava/lang/Integer;", "requestMovieCount", "k", "Z", "isLoadMoreEnd", "Lar/a;", "l", "Lar/a;", "secondTabRef", "Lcom/transsion/search_pugc/g;", "m", "getSearchReporter", "()Lcom/transsion/search_pugc/g;", "searchReporter", "n", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SearchResultTabFragment extends BaseSearchMainFragment<h> {

    /* renamed from: n  reason: collision with root package name */
    public static final a f64610n = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public com.transsion.search_pugc.fragment.result.adapter.b f64611a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f64612b = LazyKt.b(new l(this));
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public String f64613c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public SearchTab f64614d;

    /* renamed from: e  reason: collision with root package name */
    private List f64615e = CollectionsKt.l();

    /* renamed from: f  reason: collision with root package name */
    private sj.b f64616f;

    /* renamed from: g  reason: collision with root package name */
    private SecondTab f64617g;

    /* renamed from: h  reason: collision with root package name */
    private UGCSearchResultData f64618h;

    /* renamed from: i  reason: collision with root package name */
    private ResourcesRequestView f64619i;

    /* renamed from: j  reason: collision with root package name */
    private Integer f64620j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f64621k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public final ar.a f64622l = new ar.a((SecondTab) null, 1, (DefaultConstructorMarker) null);

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f64623m = LazyKt.b(new m(this));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SearchResultTabFragment a(String str, UGCSearchResultData uGCSearchResultData, SearchTab searchTab, String str2, String str3) {
            SearchResultTabFragment searchResultTabFragment = new SearchResultTabFragment();
            Bundle bundle = new Bundle();
            bundle.putString("keyword", str);
            bundle.putParcelable("tabItem", searchTab);
            bundle.putParcelable("searchData", uGCSearchResultData);
            bundle.putString("searchFrom", str2);
            bundle.putString("form_ugc_video_id", str3);
            searchResultTabFragment.setArguments(bundle);
            return searchResultTabFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchResultTabFragment f64624a;

        b(SearchResultTabFragment searchResultTabFragment) {
            this.f64624a = searchResultTabFragment;
        }

        public void a(int i11, long j11, View view) {
            int i12;
            com.transsion.search_pugc.fragment.result.adapter.b k02;
            List<Object> data;
            SearchResultItem searchResultItem;
            List<Object> data2;
            com.transsion.search_pugc.fragment.result.adapter.b k03 = this.f64624a.f64611a;
            if (k03 == null || (data2 = k03.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data2.size();
            }
            if (i11 < i12 && (k02 = this.f64624a.f64611a) != null && (data = k02.getData()) != null && (searchResultItem = (SearchResultItem) data.get(i11)) != null) {
                this.f64624a.getSearchReporter().v(searchResultItem, i11, j11, this.f64624a.f64613c, this.f64624a.f64614d, this.f64624a.f64622l.a());
            }
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f64625a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f64625a = function1;
        }

        public final Function a() {
            return this.f64625a;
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
            this.f64625a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final g A0(SearchResultTabFragment searchResultTabFragment) {
        return g.f61110h.a(searchResultTabFragment.getContext());
    }

    /* access modifiers changed from: private */
    public static final SearchResultViewModel B0(SearchResultTabFragment searchResultTabFragment) {
        return (SearchResultViewModel) new v0((y0) searchResultTabFragment).a(SearchResultViewModel.class);
    }

    /* access modifiers changed from: private */
    public final g getSearchReporter() {
        return (g) this.f64623m.getValue();
    }

    private final SearchResultViewModel p0() {
        return (SearchResultViewModel) this.f64612b.getValue();
    }

    private final void q0() {
        RecyclerView recyclerView;
        sj.b bVar = new sj.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
        bVar.n(2);
        h hVar = (h) getMViewBinding();
        if (!(hVar == null || (recyclerView = hVar.f63140b) == null)) {
            recyclerView.addOnScrollListener(bVar);
        }
        this.f64616f = bVar;
    }

    /* access modifiers changed from: private */
    public static final Unit r0(SearchResultTabFragment searchResultTabFragment, PostEntity postEntity) {
        Integer num;
        int i11;
        a.C0299a aVar = lg.a.f27369a;
        if (postEntity != null) {
            num = postEntity.getCount();
        } else {
            num = null;
        }
        a.C0299a.g(aVar, "Post request succeed " + postEntity + ", " + num, false, 2, (Object) null);
        if (postEntity != null && searchResultTabFragment.f64620j == null) {
            int count = postEntity.getCount();
            if (count == null) {
                count = 0;
            }
            searchResultTabFragment.f64620j = count;
            ResourcesRequestView resourcesRequestView = searchResultTabFragment.f64619i;
            if (resourcesRequestView != null) {
                Integer count2 = postEntity.getCount();
                if (count2 != null) {
                    i11 = count2.intValue();
                } else {
                    i11 = 0;
                }
                resourcesRequestView.setCount(i11, false);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void s0(SearchResultTabFragment searchResultTabFragment, com.transsion.search_pugc.fragment.result.adapter.c cVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        SecondTab secondTab;
        String str;
        String str2;
        String str3;
        String str4;
        List<SecondTab> secondTabs;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        UGCSearchResultData uGCSearchResultData = searchResultTabFragment.f64618h;
        String str5 = null;
        if (uGCSearchResultData == null || (secondTabs = uGCSearchResultData.getSecondTabs()) == null) {
            secondTab = null;
        } else {
            secondTab = secondTabs.get(i11);
        }
        if (!Intrinsics.c(searchResultTabFragment.f64617g, secondTab)) {
            searchResultTabFragment.f64617g = secondTab;
            searchResultTabFragment.f64622l.b(secondTab);
            cVar.E1(secondTab);
            searchResultTabFragment.startLoading();
            searchResultTabFragment.p0().q(1);
            SearchResultViewModel p02 = searchResultTabFragment.p0();
            String str6 = searchResultTabFragment.f64613c;
            if (str6 == null) {
                str3 = "";
            } else {
                str3 = str6;
            }
            SearchTab searchTab = searchResultTabFragment.f64614d;
            if (searchTab != null) {
                str4 = searchTab.getTabId();
            } else {
                str4 = null;
            }
            p02.m(str3, str4, searchResultTabFragment.getSearchReporter().f(), false, secondTab);
        } else {
            searchResultTabFragment.f64617g = null;
            searchResultTabFragment.f64622l.b((SecondTab) null);
            cVar.E1((SecondTab) null);
            searchResultTabFragment.startLoading();
            searchResultTabFragment.p0().q(1);
            SearchResultViewModel p03 = searchResultTabFragment.p0();
            String str7 = searchResultTabFragment.f64613c;
            if (str7 == null) {
                str = "";
            } else {
                str = str7;
            }
            SearchTab searchTab2 = searchResultTabFragment.f64614d;
            if (searchTab2 != null) {
                str2 = searchTab2.getTabId();
            } else {
                str2 = null;
            }
            p03.m(str, str2, searchResultTabFragment.getSearchReporter().f(), false, (SecondTab) null);
        }
        sj.b bVar = searchResultTabFragment.f64616f;
        if (bVar != null) {
            bVar.g();
        }
        g searchReporter = searchResultTabFragment.getSearchReporter();
        String str8 = searchResultTabFragment.f64613c;
        SearchTab searchTab3 = searchResultTabFragment.f64614d;
        UGCSearchResultData uGCSearchResultData2 = searchResultTabFragment.f64618h;
        if (uGCSearchResultData2 != null) {
            str5 = uGCSearchResultData2.getOps();
        }
        searchReporter.z(str8, searchTab3, secondTab, str5);
    }

    /* access modifiers changed from: private */
    public static final void t0(SearchResultTabFragment searchResultTabFragment) {
        String str;
        SearchResultViewModel p02 = searchResultTabFragment.p0();
        String str2 = searchResultTabFragment.f64613c;
        if (str2 == null) {
            str2 = "";
        }
        SearchTab searchTab = searchResultTabFragment.f64614d;
        if (searchTab != null) {
            str = searchTab.getTabId();
        } else {
            str = null;
        }
        p02.m(str2, str, searchResultTabFragment.getSearchReporter().f(), true, searchResultTabFragment.f64617g);
    }

    /* access modifiers changed from: private */
    public static final void u0(SearchResultTabFragment searchResultTabFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        SearchResultItem searchResultItem;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        com.transsion.search_pugc.fragment.result.adapter.b bVar = searchResultTabFragment.f64611a;
        if (bVar != null && (searchResultItem = (SearchResultItem) bVar.getItem(i11)) != null) {
            searchResultTabFragment.z0(searchResultItem, i11);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit v0(SearchResultTabFragment searchResultTabFragment, UGCSearchResultData uGCSearchResultData) {
        String str;
        String str2;
        f h02;
        f h03;
        List<Object> data;
        if (uGCSearchResultData != null) {
            str = uGCSearchResultData.getTabId();
        } else {
            str = null;
        }
        SearchTab searchTab = searchResultTabFragment.f64614d;
        if (searchTab != null) {
            str2 = searchTab.getTabId();
        } else {
            str2 = null;
        }
        if (Intrinsics.c(str, str2)) {
            Intrinsics.e(uGCSearchResultData);
            if (uGCSearchResultData.getItems().isEmpty()) {
                com.transsion.search_pugc.fragment.result.adapter.b bVar = searchResultTabFragment.f64611a;
                if (!(bVar == null || (data = bVar.getData()) == null)) {
                    data.clear();
                }
                com.transsion.search_pugc.fragment.result.adapter.b bVar2 = searchResultTabFragment.f64611a;
                if (bVar2 != null) {
                    bVar2.notifyDataSetChanged();
                }
                com.transsion.search_pugc.fragment.result.adapter.b bVar3 = searchResultTabFragment.f64611a;
                if (bVar3 != null) {
                    bVar3.Y0(searchResultTabFragment.x0());
                }
            } else {
                com.transsion.search_pugc.fragment.result.adapter.b bVar4 = searchResultTabFragment.f64611a;
                if (bVar4 != null) {
                    bVar4.n1(uGCSearchResultData.getItems());
                }
                UGCPager pager = uGCSearchResultData.getPager();
                if (pager == null || pager.getHasMore()) {
                    com.transsion.search_pugc.fragment.result.adapter.b bVar5 = searchResultTabFragment.f64611a;
                    if (!(bVar5 == null || (h02 = bVar5.h0()) == null)) {
                        h02.s();
                    }
                } else {
                    com.transsion.search_pugc.fragment.result.adapter.b bVar6 = searchResultTabFragment.f64611a;
                    if (!(bVar6 == null || (h03 = bVar6.h0()) == null)) {
                        f.u(h03, false, 1, (Object) null);
                    }
                    searchResultTabFragment.f64621k = true;
                }
            }
            searchResultTabFragment.hideLoading();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit w0(SearchResultTabFragment searchResultTabFragment, UGCSearchResultData uGCSearchResultData) {
        String str;
        String str2;
        f h02;
        f h03;
        f h04;
        if (uGCSearchResultData != null) {
            str = uGCSearchResultData.getTabId();
        } else {
            str = null;
        }
        SearchTab searchTab = searchResultTabFragment.f64614d;
        if (searchTab != null) {
            str2 = searchTab.getTabId();
        } else {
            str2 = null;
        }
        if (Intrinsics.c(str, str2)) {
            Intrinsics.e(uGCSearchResultData);
            if (uGCSearchResultData.getItems().isEmpty()) {
                com.transsion.search_pugc.fragment.result.adapter.b bVar = searchResultTabFragment.f64611a;
                if (!(bVar == null || (h04 = bVar.h0()) == null)) {
                    f.u(h04, false, 1, (Object) null);
                }
            } else {
                com.transsion.search_pugc.fragment.result.adapter.b bVar2 = searchResultTabFragment.f64611a;
                if (bVar2 != null) {
                    bVar2.q(uGCSearchResultData.getItems());
                }
                UGCPager pager = uGCSearchResultData.getPager();
                if (pager == null || pager.getHasMore()) {
                    com.transsion.search_pugc.fragment.result.adapter.b bVar3 = searchResultTabFragment.f64611a;
                    if (!(bVar3 == null || (h02 = bVar3.h0()) == null)) {
                        h02.s();
                    }
                } else {
                    com.transsion.search_pugc.fragment.result.adapter.b bVar4 = searchResultTabFragment.f64611a;
                    if (!(bVar4 == null || (h03 = bVar4.h0()) == null)) {
                        f.u(h03, false, 1, (Object) null);
                    }
                }
            }
        }
        searchResultTabFragment.hideLoading();
        return Unit.f74408a;
    }

    private final View x0() {
        RecyclerView recyclerView;
        LayoutInflater layoutInflater = getLayoutInflater();
        int i11 = R$layout.view_search_no_network;
        h hVar = (h) getMViewBinding();
        if (hVar != null) {
            recyclerView = hVar.f63140b;
        } else {
            recyclerView = null;
        }
        View inflate = layoutInflater.inflate(i11, recyclerView, false);
        AppCompatTextView appCompatTextView = (AppCompatTextView) inflate.findViewById(R$id.tv_retry);
        ((TextView) inflate.findViewById(R$id.tv_empty_tips)).setText(R$string.base_net_err);
        ((ImageView) inflate.findViewById(R$id.iv_tips)).setImageResource(R$mipmap.ic_no_network);
        appCompatTextView.setVisibility(0);
        appCompatTextView.setOnClickListener(new n(this));
        Intrinsics.e(inflate);
        return inflate;
    }

    /* access modifiers changed from: private */
    public static final void y0(SearchResultTabFragment searchResultTabFragment, View view) {
        searchResultTabFragment.lazyLoadData();
    }

    private final void z0(SearchResultItem searchResultItem, int i11) {
        List<UGCVideo> videos;
        UGCVideo uGCVideo;
        String topicType = searchResultItem.getTopicType();
        if (topicType != null) {
            String str = null;
            switch (topicType.hashCode()) {
                case -1989652851:
                    if (topicType.equals("UGC_VIDEO")) {
                        UGCVideo video = searchResultItem.getVideo();
                        if (video != null) {
                            com.transsion.search_pugc.constant.a.h(video, false, 1, (Object) null);
                        }
                        com.transsion.search_pugc.fragment.result.adapter.b bVar = this.f64611a;
                        if (bVar != null) {
                            bVar.d(searchResultItem, i11);
                            return;
                        }
                        return;
                    }
                    return;
                case 511113132:
                    if (topicType.equals("UGC_COLLECTION")) {
                        UGCCollection collection = searchResultItem.getCollection();
                        if (!(collection == null || (videos = collection.getVideos()) == null || (uGCVideo = (UGCVideo) CollectionsKt.k0(videos)) == null)) {
                            com.transsion.search_pugc.constant.a.h(uGCVideo, false, 1, (Object) null);
                        }
                        com.transsion.search_pugc.fragment.result.adapter.b bVar2 = this.f64611a;
                        if (bVar2 != null) {
                            bVar2.d(searchResultItem, i11);
                            return;
                        }
                        return;
                    }
                    return;
                case 932115657:
                    topicType.equals("HASH_TAG");
                    return;
                case 2033770325:
                    if (topicType.equals("VERTICAL_RANK")) {
                        UGCVerticalRank verticalRank = searchResultItem.getVerticalRank();
                        if (verticalRank != null) {
                            UGCSearchResultData uGCSearchResultData = this.f64618h;
                            if (uGCSearchResultData != null) {
                                str = uGCSearchResultData.getOps();
                            }
                            com.transsion.search_pugc.constant.a.f(verticalRank, str);
                        }
                        com.transsion.search_pugc.fragment.result.adapter.b bVar3 = this.f64611a;
                        if (bVar3 != null) {
                            bVar3.d(searchResultItem, i11);
                            return;
                        }
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    public void hideLoading() {
        RecyclerView recyclerView;
        ProgressBar progressBar;
        h hVar = (h) getMViewBinding();
        if (!(hVar == null || (progressBar = hVar.f63142d) == null)) {
            progressBar.setVisibility(4);
        }
        h hVar2 = (h) getMViewBinding();
        if (hVar2 != null && (recyclerView = hVar2.f63140b) != null) {
            recyclerView.setVisibility(0);
        }
    }

    public void initView(View view, Bundle bundle) {
        String str;
        String str2;
        SearchTab searchTab;
        UGCSearchResultData uGCSearchResultData;
        List<SearchResultItem> list;
        List<SecondTab> list2;
        RecyclerView recyclerView;
        List<SecondTab> list3;
        f h02;
        com.transsion.search_pugc.fragment.result.adapter.b bVar;
        h hVar;
        NoInterceptRecyclerView noInterceptRecyclerView;
        Collection collection;
        List<SecondTab> secondTabs;
        SearchResultFragment searchResultFragment;
        UGCSearchResultData uGCSearchResultData2;
        String str3;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("keyword");
        } else {
            str = null;
        }
        this.f64613c = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str2 = arguments2.getString("form_ugc_video_id");
        } else {
            str2 = null;
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            searchTab = (SearchTab) arguments3.getParcelable("tabItem");
        } else {
            searchTab = null;
        }
        this.f64614d = searchTab;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            uGCSearchResultData = (UGCSearchResultData) arguments4.getParcelable("searchData");
        } else {
            uGCSearchResultData = null;
        }
        this.f64618h = uGCSearchResultData;
        if (uGCSearchResultData == null) {
            Fragment parentFragment = getParentFragment();
            if (parentFragment instanceof SearchResultFragment) {
                searchResultFragment = (SearchResultFragment) parentFragment;
            } else {
                searchResultFragment = null;
            }
            if (searchResultFragment != null) {
                SearchTab searchTab2 = this.f64614d;
                if (searchTab2 != null) {
                    str3 = searchTab2.getTabId();
                } else {
                    str3 = null;
                }
                uGCSearchResultData2 = searchResultFragment.m0(str3);
            } else {
                uGCSearchResultData2 = null;
            }
            this.f64618h = uGCSearchResultData2;
        }
        UGCSearchResultData uGCSearchResultData3 = this.f64618h;
        if (uGCSearchResultData3 == null || (list = uGCSearchResultData3.getItems()) == null) {
            list = CollectionsKt.l();
        }
        this.f64615e = list;
        p0().p(str2);
        UGCSearchResultData uGCSearchResultData4 = this.f64618h;
        if (uGCSearchResultData4 != null) {
            list2 = uGCSearchResultData4.getSecondTabs();
        } else {
            list2 = null;
        }
        Collection collection2 = list2;
        if (!(collection2 == null || collection2.isEmpty() || (hVar = (h) getMViewBinding()) == null || (noInterceptRecyclerView = hVar.f63141c) == null)) {
            noInterceptRecyclerView.setLayoutManager(new LinearLayoutManager(noInterceptRecyclerView.getContext(), 0, false));
            com.transsion.search_pugc.fragment.result.adapter.c cVar = new com.transsion.search_pugc.fragment.result.adapter.c(this.f64617g);
            UGCSearchResultData uGCSearchResultData5 = this.f64618h;
            if (uGCSearchResultData5 == null || (secondTabs = uGCSearchResultData5.getSecondTabs()) == null) {
                collection = new ArrayList();
            } else {
                collection = secondTabs;
            }
            cVar.n1(collection);
            noInterceptRecyclerView.setAdapter(cVar);
            cVar.w1(new f(this, cVar));
        }
        h hVar2 = (h) getMViewBinding();
        if (!(hVar2 == null || (recyclerView = hVar2.f63140b) == null)) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            UGCSearchResultData uGCSearchResultData6 = this.f64618h;
            if (uGCSearchResultData6 != null) {
                list3 = uGCSearchResultData6.getSecondTabs();
            } else {
                list3 = null;
            }
            Collection collection3 = list3;
            if (collection3 == null || collection3.isEmpty()) {
                recyclerView.addItemDecoration(new ig.f(0.0f, 1.0f, 6.0f, 1, (DefaultConstructorMarker) null));
            }
            com.transsion.search_pugc.fragment.result.adapter.b bVar2 = new com.transsion.search_pugc.fragment.result.adapter.b((sj.b) null, this.f64613c, this.f64614d, this.f64622l);
            this.f64611a = bVar2;
            recyclerView.setAdapter(bVar2);
            if (!this.f64615e.isEmpty() && (bVar = this.f64611a) != null) {
                bVar.n1(this.f64615e);
            }
            com.transsion.search_pugc.fragment.result.adapter.b bVar3 = this.f64611a;
            if (!(bVar3 == null || (h02 = bVar3.h0()) == null)) {
                h02.D(new g(this));
            }
        }
        com.transsion.search_pugc.fragment.result.adapter.b bVar4 = this.f64611a;
        if (bVar4 != null) {
            bVar4.w1(new h(this));
        }
        p0().l().j(getViewLifecycleOwner(), new c(new i(this)));
        p0().k().j(getViewLifecycleOwner(), new c(new j(this)));
        p0().h().j(this, new c(new k(this)));
        q0();
    }

    public void lazyLoadData() {
        f h02;
        UGCPager pager;
        f h03;
        NoInterceptRecyclerView noInterceptRecyclerView;
        List<SecondTab> list;
        int i11;
        int size = this.f64615e.size();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("lazyLoadData size: ");
        sb2.append(size);
        UGCSearchResultData uGCSearchResultData = this.f64618h;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("lazyLoadData searchResultData: ");
        sb3.append(uGCSearchResultData);
        h hVar = (h) getMViewBinding();
        String str = null;
        if (!(hVar == null || (noInterceptRecyclerView = hVar.f63141c) == null)) {
            UGCSearchResultData uGCSearchResultData2 = this.f64618h;
            if (uGCSearchResultData2 != null) {
                list = uGCSearchResultData2.getSecondTabs();
            } else {
                list = null;
            }
            Collection collection = list;
            if (collection == null || collection.isEmpty()) {
                i11 = 8;
            } else {
                i11 = 0;
            }
            noInterceptRecyclerView.setVisibility(i11);
        }
        if (!this.f64615e.isEmpty()) {
            com.transsion.search_pugc.fragment.result.adapter.b bVar = this.f64611a;
            if (bVar != null) {
                bVar.n1(this.f64615e);
            }
            UGCSearchResultData uGCSearchResultData3 = this.f64618h;
            if (uGCSearchResultData3 == null || (pager = uGCSearchResultData3.getPager()) == null || pager.getHasMore()) {
                com.transsion.search_pugc.fragment.result.adapter.b bVar2 = this.f64611a;
                if (!(bVar2 == null || (h02 = bVar2.h0()) == null)) {
                    h02.s();
                }
                p0().q(2);
                return;
            }
            com.transsion.search_pugc.fragment.result.adapter.b bVar3 = this.f64611a;
            if (bVar3 != null && (h03 = bVar3.h0()) != null) {
                h03.t(true);
                return;
            }
            return;
        }
        startLoading();
        SearchResultViewModel p02 = p0();
        String str2 = this.f64613c;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        SearchTab searchTab = this.f64614d;
        if (searchTab != null) {
            str = searchTab.getTabId();
        }
        SearchResultViewModel.n(p02, str3, str, getSearchReporter().f(), false, this.f64617g, 8, (Object) null);
    }

    /* renamed from: o0 */
    public h getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        h c11 = h.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void onHiddenChanged(boolean z10) {
        sj.b bVar;
        super.onHiddenChanged(z10);
        if (z10 && (bVar = this.f64616f) != null) {
            bVar.f();
        }
    }

    public void onPause() {
        super.onPause();
        sj.b bVar = this.f64616f;
        if (bVar != null) {
            bVar.f();
        }
    }

    public void onResume() {
        com.transsion.search_pugc.fragment.result.adapter.b bVar;
        f h02;
        super.onResume();
        if (this.f64621k && (bVar = this.f64611a) != null && (h02 = bVar.h0()) != null) {
            f.u(h02, false, 1, (Object) null);
        }
    }

    public void startLoading() {
        NoInterceptRecyclerView noInterceptRecyclerView;
        RecyclerView recyclerView;
        ProgressBar progressBar;
        h hVar = (h) getMViewBinding();
        if (!(hVar == null || (progressBar = hVar.f63142d) == null)) {
            progressBar.setVisibility(0);
        }
        h hVar2 = (h) getMViewBinding();
        if (!(hVar2 == null || (recyclerView = hVar2.f63140b) == null)) {
            recyclerView.setVisibility(4);
        }
        h hVar3 = (h) getMViewBinding();
        if (hVar3 != null && (noInterceptRecyclerView = hVar3.f63141c) != null) {
            noInterceptRecyclerView.setEnabled(false);
        }
    }
}
