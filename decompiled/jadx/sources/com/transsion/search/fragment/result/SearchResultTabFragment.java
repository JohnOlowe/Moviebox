package com.transsion.search.fragment.result;

import ak.k;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baseui.widget.DrawableCenterTextView;
import com.transsion.baseui.widget.ResourcesRequestView;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.publish.model.PostEntity;
import com.transsion.pushapi.NoticePermissionFrom;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search.bean.HotRankItem;
import com.transsion.search.bean.Pager;
import com.transsion.search.bean.SearchList;
import com.transsion.search.bean.SearchResultEntity;
import com.transsion.search.bean.TabItem;
import com.transsion.search.bean.VerticalRank;
import com.transsion.search.fragment.BaseSearchMainFragment;
import com.transsion.search.viewmodel.SearchViewModel;
import com.transsion.search.widget.d;
import com.transsion.search_pugc.widget.NoInterceptRecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import nh.m;
import rq.h;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 W2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\u0004J\u0017\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u000fH\u0016¢\u0006\u0004\b$\u0010\u0012J\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010\u0004R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001b\u00100\u001a\u00020+8BX\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u0001058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u00107R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010H\u001a\u0004\u0018\u0001058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u00107R\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010S\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010V\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006X"}, d2 = {"Lcom/transsion/search/fragment/result/SearchResultTabFragment;", "Lcom/transsion/search/fragment/BaseSearchMainFragment;", "Lrq/h;", "<init>", "()V", "Lcom/transsion/search/fragment/result/ResultWrapData;", "it", "", "position", "", "G0", "(Lcom/transsion/search/fragment/result/ResultWrapData;I)V", "u0", "t0", "y0", "", "showTab", "H0", "(Z)V", "Landroid/view/View;", "D0", "()Landroid/view/View;", "Landroid/view/LayoutInflater;", "inflater", "r0", "(Landroid/view/LayoutInflater;)Lrq/h;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "hidden", "onHiddenChanged", "hideLoading", "lazyLoadData", "Lcom/transsion/search/fragment/result/adapter/a;", "a", "Lcom/transsion/search/fragment/result/adapter/a;", "mainAdapter", "Lcom/transsion/search/fragment/result/SearchResultViewModel;", "b", "Lkotlin/Lazy;", "s0", "()Lcom/transsion/search/fragment/result/SearchResultViewModel;", "viewModel", "Lcom/transsion/search/viewmodel/SearchViewModel;", "c", "Lcom/transsion/search/viewmodel/SearchViewModel;", "searchViewModel", "", "d", "Ljava/lang/String;", "keyword", "Lcom/transsion/search/bean/TabItem;", "e", "Lcom/transsion/search/bean/TabItem;", "tabItem", "f", "searchFrom", "Lsj/b;", "g", "Lsj/b;", "exposureHelper", "", "h", "J", "lastScrollTime", "i", "currentTabId", "Lcom/transsion/search/bean/SearchResultEntity;", "j", "Lcom/transsion/search/bean/SearchResultEntity;", "extraResultData", "Lcom/transsion/baseui/widget/ResourcesRequestView;", "k", "Lcom/transsion/baseui/widget/ResourcesRequestView;", "requestView", "l", "Ljava/lang/Integer;", "requestMovieCount", "m", "Z", "isLoadMoreEnd", "n", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SearchResultTabFragment extends BaseSearchMainFragment<h> {

    /* renamed from: n  reason: collision with root package name */
    public static final a f60900n = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public com.transsion.search.fragment.result.adapter.a f60901a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f60902b = LazyKt.b(new i(this));
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public SearchViewModel f60903c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f60904d;

    /* renamed from: e  reason: collision with root package name */
    private TabItem f60905e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public String f60906f;

    /* renamed from: g  reason: collision with root package name */
    private sj.b f60907g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public long f60908h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public String f60909i;

    /* renamed from: j  reason: collision with root package name */
    private SearchResultEntity f60910j;

    /* renamed from: k  reason: collision with root package name */
    private ResourcesRequestView f60911k;

    /* renamed from: l  reason: collision with root package name */
    private Integer f60912l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f60913m;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SearchResultTabFragment a(String str, TabItem tabItem, SearchResultEntity searchResultEntity, String str2) {
            Bundle bundle = new Bundle();
            bundle.putString("tabKeyword", str);
            bundle.putParcelable("tabItem", tabItem);
            if (searchResultEntity != null) {
                bundle.putParcelable("tabResult", searchResultEntity);
            }
            bundle.putString("searchFrom", str2);
            SearchResultTabFragment searchResultTabFragment = new SearchResultTabFragment();
            searchResultTabFragment.setArguments(bundle);
            return searchResultTabFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f60914a;

        /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|3|4|5|6|7|8|9|10|11|13) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.transsion.search.fragment.result.ResultType[] r0 = com.transsion.search.fragment.result.ResultType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.search.fragment.result.ResultType r1 = com.transsion.search.fragment.result.ResultType.SUBJECT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.search.fragment.result.ResultType r1 = com.transsion.search.fragment.result.ResultType.STAFF     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.search.fragment.result.ResultType r1 = com.transsion.search.fragment.result.ResultType.GROUP     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.transsion.search.fragment.result.ResultType r1 = com.transsion.search.fragment.result.ResultType.VERTICAL_RANK     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.transsion.search.fragment.result.ResultType r1 = com.transsion.search.fragment.result.ResultType.MORE     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                f60914a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.search.fragment.result.SearchResultTabFragment.b.<clinit>():void");
        }
    }

    /* compiled from: source */
    public static final class c implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchResultTabFragment f60915a;

        /* compiled from: source */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f60916a;

            /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
            static {
                /*
                    com.transsion.search.fragment.result.ResultType[] r0 = com.transsion.search.fragment.result.ResultType.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.transsion.search.fragment.result.ResultType r1 = com.transsion.search.fragment.result.ResultType.SUBJECT     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.transsion.search.fragment.result.ResultType r1 = com.transsion.search.fragment.result.ResultType.STAFF     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    com.transsion.search.fragment.result.ResultType r1 = com.transsion.search.fragment.result.ResultType.GROUP     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    com.transsion.search.fragment.result.ResultType r1 = com.transsion.search.fragment.result.ResultType.VERTICAL_RANK     // Catch:{ NoSuchFieldError -> 0x002b }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                    r2 = 4
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
                L_0x002b:
                    f60916a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.transsion.search.fragment.result.SearchResultTabFragment.c.a.<clinit>():void");
            }
        }

        c(SearchResultTabFragment searchResultTabFragment) {
            this.f60915a = searchResultTabFragment;
        }

        public void a(int i11, long j11, View view) {
            int i12;
            String k02;
            ResultWrapData resultWrapData;
            int i13;
            String str;
            String s11;
            String str2;
            String s12;
            String str3;
            String s13;
            String str4;
            String s14;
            List<Object> data;
            List<Object> data2;
            com.transsion.search.fragment.result.adapter.a n02 = this.f60915a.f60901a;
            if (n02 == null || (data2 = n02.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data2.size();
            }
            if (i11 < i12) {
                com.transsion.search.fragment.result.adapter.a n03 = this.f60915a.f60901a;
                if (n03 == null || (k02 = n03.Q1()) == null) {
                    k02 = this.f60915a.f60909i;
                }
                String str5 = k02;
                com.transsion.search.fragment.result.adapter.a n04 = this.f60915a.f60901a;
                ResultType resultType = null;
                if (n04 == null || (data = n04.getData()) == null) {
                    resultWrapData = null;
                } else {
                    resultWrapData = (ResultWrapData) data.get(i11);
                }
                if (resultWrapData != null) {
                    resultType = resultWrapData.getType();
                }
                if (resultType == null) {
                    i13 = -1;
                } else {
                    i13 = a.f60916a[resultType.ordinal()];
                }
                if (i13 == 1) {
                    d.a aVar = com.transsion.search.widget.d.f61074a;
                    Subject subject = resultWrapData.getSubject();
                    String l02 = this.f60915a.f60904d;
                    String o02 = this.f60915a.f60906f;
                    SearchViewModel p02 = this.f60915a.f60903c;
                    if (p02 == null || (s11 = p02.s()) == null) {
                        str = "mb_sug";
                    } else {
                        str = s11;
                    }
                    aVar.t(subject, i11, j11, l02, o02, str5, str);
                } else if (i13 == 2) {
                    d.a aVar2 = com.transsion.search.widget.d.f61074a;
                    Staff staff = resultWrapData.getStaff();
                    String l03 = this.f60915a.f60904d;
                    String o03 = this.f60915a.f60906f;
                    SearchViewModel p03 = this.f60915a.f60903c;
                    if (p03 == null || (s12 = p03.s()) == null) {
                        str2 = "mb_sug";
                    } else {
                        str2 = s12;
                    }
                    aVar2.r(staff, i11, j11, l03, o03, str5, str2);
                } else if (i13 == 3) {
                    d.a aVar3 = com.transsion.search.widget.d.f61074a;
                    Group groups = resultWrapData.getGroups();
                    String l04 = this.f60915a.f60904d;
                    String o04 = this.f60915a.f60906f;
                    SearchViewModel p04 = this.f60915a.f60903c;
                    if (p04 == null || (s13 = p04.s()) == null) {
                        str3 = "mb_sug";
                    } else {
                        str3 = s13;
                    }
                    aVar3.a(groups, i11, j11, l04, o04, str5, str3);
                } else if (i13 == 4) {
                    d.a aVar4 = com.transsion.search.widget.d.f61074a;
                    VerticalRank verticalRank = resultWrapData.getVerticalRank();
                    String l05 = this.f60915a.f60904d;
                    String o05 = this.f60915a.f60906f;
                    SearchViewModel p05 = this.f60915a.f60903c;
                    if (p05 == null || (s14 = p05.s()) == null) {
                        str4 = "mb_sug";
                    } else {
                        str4 = s14;
                    }
                    aVar4.j(verticalRank, i11, j11, l05, o05, str5, str4);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class d extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchResultTabFragment f60917a;

        d(SearchResultTabFragment searchResultTabFragment) {
            this.f60917a = searchResultTabFragment;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            RecyclerView.m mVar;
            int i12;
            String str;
            RecyclerView recyclerView2;
            Intrinsics.h(recyclerView, "recyclerView");
            if (i11 == 0) {
                this.f60917a.f60908h = System.currentTimeMillis();
            } else if (i11 == 1) {
                h hVar = (h) this.f60917a.getMViewBinding();
                if (hVar == null || (recyclerView2 = hVar.f63140b) == null) {
                    mVar = null;
                } else {
                    mVar = recyclerView2.getLayoutManager();
                }
                if (mVar instanceof LinearLayoutManager) {
                    i12 = ((LinearLayoutManager) mVar).findLastVisibleItemPosition();
                } else {
                    i12 = -1;
                }
                int i13 = i12;
                d.a aVar = com.transsion.search.widget.d.f61074a;
                String k02 = this.f60917a.f60909i;
                String l02 = this.f60917a.f60904d;
                long currentTimeMillis = System.currentTimeMillis() - this.f60917a.f60908h;
                SearchViewModel p02 = this.f60917a.f60903c;
                if (p02 == null || (str = p02.s()) == null) {
                    str = "mb_sug";
                }
                aVar.p(k02, l02, currentTimeMillis, i13, str);
            }
        }
    }

    /* compiled from: source */
    public static final class e extends GridLayoutManager.c {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ SearchResultTabFragment f60918e;

        e(SearchResultTabFragment searchResultTabFragment) {
            this.f60918e = searchResultTabFragment;
        }

        public int f(int i11) {
            ResultType resultType;
            ResultWrapData resultWrapData;
            com.transsion.search.fragment.result.adapter.a n02 = this.f60918e.f60901a;
            if (n02 == null || (resultWrapData = (ResultWrapData) n02.getItem(i11)) == null) {
                resultType = null;
            } else {
                resultType = resultWrapData.getType();
            }
            if (resultType == ResultType.MORE || resultType == ResultType.TITLE) {
                return 2;
            }
            return 1;
        }
    }

    /* compiled from: source */
    static final class f implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60919a;

        f(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60919a = function1;
        }

        public final Function a() {
            return this.f60919a;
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
            this.f60919a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(SearchResultTabFragment searchResultTabFragment, com.transsion.search.fragment.result.adapter.b bVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        TabItem tabItem;
        String str;
        String str2;
        String str3;
        String str4;
        List<TabItem> subs;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        TabItem tabItem2 = searchResultTabFragment.f60905e;
        String str5 = null;
        if (tabItem2 == null || (subs = tabItem2.getSubs()) == null) {
            tabItem = null;
        } else {
            tabItem = subs.get(i11);
        }
        String str6 = searchResultTabFragment.f60909i;
        if (tabItem != null) {
            str = tabItem.getTabId();
        } else {
            str = null;
        }
        if (!Intrinsics.c(str6, str)) {
            if (tabItem != null) {
                str5 = tabItem.getTabId();
            }
            searchResultTabFragment.f60909i = str5;
            if (tabItem == null || (str2 = tabItem.getTabId()) == null) {
                str2 = "";
            }
            bVar.C1(str2);
            searchResultTabFragment.H0(true);
            searchResultTabFragment.s0().r(1);
            SearchResultViewModel s02 = searchResultTabFragment.s0();
            String str7 = searchResultTabFragment.f60904d;
            if (str7 == null) {
                str3 = "";
            } else {
                str3 = str7;
            }
            SearchResultViewModel.p(s02, str3, searchResultTabFragment.f60909i, false, 4, (Object) null);
            sj.b bVar2 = searchResultTabFragment.f60907g;
            if (bVar2 != null) {
                bVar2.g();
            }
            d.a aVar = com.transsion.search.widget.d.f61074a;
            String str8 = searchResultTabFragment.f60904d;
            String str9 = searchResultTabFragment.f60909i;
            SearchViewModel searchViewModel = searchResultTabFragment.f60903c;
            if (searchViewModel == null || (str4 = searchViewModel.s()) == null) {
                str4 = "mb_sug";
            }
            aVar.x(str8, str9, str4);
        }
    }

    /* access modifiers changed from: private */
    public static final void B0(SearchResultTabFragment searchResultTabFragment) {
        SearchResultViewModel s02 = searchResultTabFragment.s0();
        String str = searchResultTabFragment.f60904d;
        String str2 = "";
        if (str == null) {
            str = str2;
        }
        String str3 = searchResultTabFragment.f60909i;
        if (str3 != null) {
            str2 = str3;
        }
        s02.o(str, str2, true);
    }

    /* access modifiers changed from: private */
    public static final void C0(SearchResultTabFragment searchResultTabFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        ResultWrapData resultWrapData;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        com.transsion.search.fragment.result.adapter.a aVar = searchResultTabFragment.f60901a;
        if (aVar != null && (resultWrapData = (ResultWrapData) aVar.getItem(i11)) != null) {
            searchResultTabFragment.G0(resultWrapData, i11);
        }
    }

    private final View D0() {
        RecyclerView recyclerView;
        DrawableCenterTextView drawableCenterTextView;
        RecyclerView recyclerView2 = null;
        if (m.f34545a.e()) {
            LayoutInflater layoutInflater = getLayoutInflater();
            int i11 = R$layout.view_search_empty;
            h hVar = (h) getMViewBinding();
            if (hVar != null) {
                recyclerView = hVar.f63140b;
            } else {
                recyclerView = null;
            }
            View inflate = layoutInflater.inflate(i11, recyclerView, false);
            ResourcesRequestView resourcesRequestView = (ResourcesRequestView) inflate.findViewById(R$id.resources_request);
            this.f60911k = resourcesRequestView;
            String str = this.f60904d;
            if (str == null) {
                str = "";
            }
            if (str.length() > 10) {
                String substring = str.substring(0, 10);
                Intrinsics.g(substring, "substring(...)");
                str = substring + "...";
            }
            String string = getString(R$string.search_value_no_result, this.f60904d);
            Intrinsics.g(string, "getString(...)");
            resourcesRequestView.set(string);
            resourcesRequestView.setGray(true);
            s0().m(str, true);
            this.f60912l = null;
            bk.h mViewBinding = resourcesRequestView.getMViewBinding();
            if (!(mViewBinding == null || (drawableCenterTextView = mViewBinding.f50352e) == null)) {
                drawableCenterTextView.setOnClickListener(new n(this, str, resourcesRequestView));
            }
            Intrinsics.e(inflate);
            return inflate;
        }
        LayoutInflater layoutInflater2 = getLayoutInflater();
        int i12 = R$layout.view_search_no_network;
        h hVar2 = (h) getMViewBinding();
        if (hVar2 != null) {
            recyclerView2 = hVar2.f63140b;
        }
        View inflate2 = layoutInflater2.inflate(i12, recyclerView2, false);
        AppCompatTextView appCompatTextView = (AppCompatTextView) inflate2.findViewById(R$id.tv_retry);
        ((TextView) inflate2.findViewById(R$id.tv_empty_tips)).setText(com.transsion.baseui.R$string.base_net_err);
        ((ImageView) inflate2.findViewById(R$id.iv_tips)).setImageResource(R$mipmap.ic_no_network);
        appCompatTextView.setVisibility(0);
        appCompatTextView.setOnClickListener(new o(this));
        Intrinsics.e(inflate2);
        return inflate2;
    }

    /* access modifiers changed from: private */
    public static final void E0(SearchResultTabFragment searchResultTabFragment, String str, ResourcesRequestView resourcesRequestView, View view) {
        tp.e.f63736a.e(searchResultTabFragment, NoticePermissionFrom.DETAIL_NO_RES);
        SearchResultViewModel.n(searchResultTabFragment.s0(), str, false, 2, (Object) null);
        Integer num = searchResultTabFragment.f60912l;
        if (num != null) {
            Intrinsics.e(num);
            Integer valueOf = Integer.valueOf(num.intValue() + 1);
            searchResultTabFragment.f60912l = valueOf;
            Intrinsics.e(valueOf);
            ResourcesRequestView.setCount$default(resourcesRequestView, valueOf.intValue(), false, 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void F0(SearchResultTabFragment searchResultTabFragment, View view) {
        searchResultTabFragment.lazyLoadData();
    }

    private final void G0(ResultWrapData resultWrapData, int i11) {
        String str;
        String s11;
        String str2;
        String s12;
        String str3;
        String str4;
        String s13;
        String str5;
        String s14;
        String deeplink;
        int i12 = b.f60914a[resultWrapData.getType().ordinal()];
        if (i12 == 1) {
            com.transsion.search.f.c(resultWrapData.getSubject(), "search_result");
            d.a aVar = com.transsion.search.widget.d.f61074a;
            Subject subject = resultWrapData.getSubject();
            String str6 = this.f60904d;
            String str7 = this.f60906f;
            String str8 = this.f60909i;
            SearchViewModel searchViewModel = this.f60903c;
            if (searchViewModel == null || (s11 = searchViewModel.s()) == null) {
                str = "mb_sug";
            } else {
                str = s11;
            }
            aVar.u(subject, i11, str6, str7, str8, str);
        } else if (i12 == 2) {
            Navigator.x(TheRouter.c("/movie/staff").J("staff", resultWrapData.getStaff()), requireContext(), (bg.c) null, 2, (Object) null);
            d.a aVar2 = com.transsion.search.widget.d.f61074a;
            Staff staff = resultWrapData.getStaff();
            String str9 = this.f60904d;
            String str10 = this.f60906f;
            String str11 = this.f60909i;
            SearchViewModel searchViewModel2 = this.f60903c;
            if (searchViewModel2 == null || (s12 = searchViewModel2.s()) == null) {
                str2 = "mb_sug";
            } else {
                str2 = s12;
            }
            aVar2.s(staff, i11, str9, str10, str11, str2);
        } else if (i12 == 3) {
            Navigator c11 = TheRouter.c("/room/detail");
            Group groups = resultWrapData.getGroups();
            if (groups != null) {
                str3 = groups.getGroupId();
            } else {
                str3 = null;
            }
            Navigator.x(c11.K("id", str3), requireContext(), (bg.c) null, 2, (Object) null);
            d.a aVar3 = com.transsion.search.widget.d.f61074a;
            Group groups2 = resultWrapData.getGroups();
            String str12 = this.f60904d;
            String str13 = this.f60906f;
            String str14 = this.f60909i;
            SearchViewModel searchViewModel3 = this.f60903c;
            if (searchViewModel3 == null || (s13 = searchViewModel3.s()) == null) {
                str4 = "mb_sug";
            } else {
                str4 = s13;
            }
            aVar3.b(groups2, i11, str12, str13, str14, str4);
        } else if (i12 == 4) {
            VerticalRank verticalRank = resultWrapData.getVerticalRank();
            if (!(verticalRank == null || (deeplink = verticalRank.getDeeplink()) == null)) {
                k.h(deeplink, (String) null, 1, (Object) null);
            }
            d.a aVar4 = com.transsion.search.widget.d.f61074a;
            VerticalRank verticalRank2 = resultWrapData.getVerticalRank();
            String str15 = this.f60904d;
            String str16 = this.f60906f;
            String str17 = this.f60909i;
            SearchViewModel searchViewModel4 = this.f60903c;
            if (searchViewModel4 == null || (s14 = searchViewModel4.s()) == null) {
                str5 = "mb_sug";
            } else {
                str5 = s14;
            }
            aVar4.k(verticalRank2, i11, str15, str16, str17, str5);
        } else if (i12 == 5 && (getParentFragment() instanceof SearchResultFragment)) {
            Fragment parentFragment = getParentFragment();
            Intrinsics.f(parentFragment, "null cannot be cast to non-null type com.transsion.search.fragment.result.SearchResultFragment");
            SearchResultFragment searchResultFragment = (SearchResultFragment) parentFragment;
            String moreTabId = resultWrapData.getMoreTabId();
            if (moreTabId == null) {
                moreTabId = "";
            }
            searchResultFragment.r0(moreTabId);
        }
    }

    private final void H0(boolean z10) {
        NoInterceptRecyclerView noInterceptRecyclerView;
        RecyclerView recyclerView;
        h hVar;
        NoInterceptRecyclerView noInterceptRecyclerView2;
        ProgressBar progressBar;
        h hVar2 = (h) getMViewBinding();
        if (!(hVar2 == null || (progressBar = hVar2.f63142d) == null)) {
            progressBar.setVisibility(0);
        }
        if (!(z10 || (hVar = (h) getMViewBinding()) == null || (noInterceptRecyclerView2 = hVar.f63141c) == null)) {
            noInterceptRecyclerView2.setVisibility(8);
        }
        h hVar3 = (h) getMViewBinding();
        if (!(hVar3 == null || (recyclerView = hVar3.f63140b) == null)) {
            recyclerView.setVisibility(4);
        }
        h hVar4 = (h) getMViewBinding();
        if (hVar4 != null && (noInterceptRecyclerView = hVar4.f63141c) != null) {
            noInterceptRecyclerView.setEnabled(false);
        }
    }

    /* access modifiers changed from: private */
    public static final SearchResultViewModel I0(SearchResultTabFragment searchResultTabFragment) {
        return (SearchResultViewModel) new v0((y0) searchResultTabFragment).a(SearchResultViewModel.class);
    }

    private final SearchResultViewModel s0() {
        return (SearchResultViewModel) this.f60902b.getValue();
    }

    private final void t0() {
        String str;
        TabItem tabItem;
        SearchResultEntity searchResultEntity;
        String str2;
        List<TabItem> subs;
        List<TabItem> subs2;
        TabItem tabItem2;
        Bundle arguments = getArguments();
        String str3 = null;
        if (arguments != null) {
            str = arguments.getString("tabKeyword");
        } else {
            str = null;
        }
        this.f60904d = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            tabItem = (TabItem) arguments2.getParcelable("tabItem");
        } else {
            tabItem = null;
        }
        this.f60905e = tabItem;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            searchResultEntity = (SearchResultEntity) arguments3.getParcelable("tabResult");
        } else {
            searchResultEntity = null;
        }
        this.f60910j = searchResultEntity;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            str2 = arguments4.getString("searchFrom");
        } else {
            str2 = null;
        }
        this.f60906f = str2;
        TabItem tabItem3 = this.f60905e;
        if (tabItem3 == null || (subs = tabItem3.getSubs()) == null || !(!subs.isEmpty())) {
            TabItem tabItem4 = this.f60905e;
            if (tabItem4 != null) {
                str3 = tabItem4.getTabId();
            }
        } else {
            TabItem tabItem5 = this.f60905e;
            if (!(tabItem5 == null || (subs2 = tabItem5.getSubs()) == null || (tabItem2 = subs2.get(0)) == null)) {
                str3 = tabItem2.getTabId();
            }
        }
        this.f60909i = str3;
    }

    private final void u0() {
        s0().k().j(getViewLifecycleOwner(), new f(new k(this)));
        s0().j().j(getViewLifecycleOwner(), new f(new l(this)));
        s0().i().j(this, new f(new m(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit v0(SearchResultTabFragment searchResultTabFragment, SearchResultEntity searchResultEntity) {
        String str;
        List<SearchList> list;
        r6.f h02;
        Collection convertData;
        r6.f h03;
        Collection collection;
        r6.f h04;
        if (searchResultEntity != null) {
            str = searchResultEntity.getTabId();
        } else {
            str = null;
        }
        if (Intrinsics.c(str, searchResultTabFragment.f60909i)) {
            if (searchResultEntity != null) {
                list = searchResultEntity.getResults();
            } else {
                list = null;
            }
            if (list == null) {
                com.transsion.search.fragment.result.adapter.a aVar = searchResultTabFragment.f60901a;
                if (!(aVar == null || (h04 = aVar.h0()) == null)) {
                    h04.v();
                }
            } else {
                com.transsion.search.fragment.result.adapter.a aVar2 = searchResultTabFragment.f60901a;
                if (aVar2 != null) {
                    List<ResultWrapData> convertData2 = searchResultEntity.getConvertData();
                    if (convertData2 != null) {
                        collection = convertData2;
                    } else {
                        collection = new ArrayList();
                    }
                    aVar2.q(collection);
                }
                if (!searchResultEntity.getPager().getHasMore() || (convertData = searchResultEntity.getConvertData()) == null || convertData.isEmpty()) {
                    com.transsion.search.fragment.result.adapter.a aVar3 = searchResultTabFragment.f60901a;
                    if (!(aVar3 == null || (h02 = aVar3.h0()) == null)) {
                        r6.f.u(h02, false, 1, (Object) null);
                    }
                } else {
                    com.transsion.search.fragment.result.adapter.a aVar4 = searchResultTabFragment.f60901a;
                    if (!(aVar4 == null || (h03 = aVar4.h0()) == null)) {
                        h03.s();
                    }
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit w0(SearchResultTabFragment searchResultTabFragment, PostEntity postEntity) {
        Integer num;
        int i11;
        a.C0299a aVar = lg.a.f27369a;
        if (postEntity != null) {
            num = postEntity.getCount();
        } else {
            num = null;
        }
        a.C0299a.g(aVar, "Post request succeed " + postEntity + ", " + num, false, 2, (Object) null);
        if (postEntity != null && searchResultTabFragment.f60912l == null) {
            int count = postEntity.getCount();
            if (count == null) {
                count = 0;
            }
            searchResultTabFragment.f60912l = count;
            ResourcesRequestView resourcesRequestView = searchResultTabFragment.f60911k;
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
    public static final Unit x0(SearchResultTabFragment searchResultTabFragment, SearchResultEntity searchResultEntity) {
        List<ResultWrapData> list;
        r6.f h02;
        int i11;
        r6.f h03;
        List<ResultWrapData> convertData;
        Pager pager;
        Collection collection;
        List<ResultWrapData> convertData2;
        com.transsion.search.fragment.result.adapter.a aVar = searchResultTabFragment.f60901a;
        if (aVar != null) {
            if (searchResultEntity == null || (convertData2 = searchResultEntity.getConvertData()) == null) {
                collection = new ArrayList();
            } else {
                collection = convertData2;
            }
            aVar.n1(collection);
        }
        com.transsion.search.fragment.result.adapter.a aVar2 = searchResultTabFragment.f60901a;
        if (aVar2 != null) {
            String str = searchResultTabFragment.f60909i;
            if (str == null) {
                str = "";
            }
            aVar2.S1(str);
        }
        if (searchResultEntity != null) {
            list = searchResultEntity.getConvertData();
        } else {
            list = null;
        }
        Collection collection2 = list;
        if (collection2 == null || collection2.isEmpty()) {
            searchResultTabFragment.f60912l = null;
            com.transsion.search.fragment.result.adapter.a aVar3 = searchResultTabFragment.f60901a;
            if (aVar3 != null) {
                aVar3.Y0(searchResultTabFragment.D0());
            }
        }
        if (searchResultEntity == null || (pager = searchResultEntity.getPager()) == null || pager.getHasMore()) {
            if (searchResultEntity == null || (convertData = searchResultEntity.getConvertData()) == null) {
                i11 = 0;
            } else {
                i11 = convertData.size();
            }
            if (i11 >= 10) {
                com.transsion.search.fragment.result.adapter.a aVar4 = searchResultTabFragment.f60901a;
                if (!(aVar4 == null || (h03 = aVar4.h0()) == null)) {
                    h03.s();
                }
                searchResultTabFragment.hideLoading();
                return Unit.f74408a;
            }
        }
        com.transsion.search.fragment.result.adapter.a aVar5 = searchResultTabFragment.f60901a;
        if (!(aVar5 == null || (h02 = aVar5.h0()) == null)) {
            r6.f.u(h02, false, 1, (Object) null);
        }
        searchResultTabFragment.f60913m = true;
        searchResultTabFragment.hideLoading();
        return Unit.f74408a;
    }

    private final void y0() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        sj.b bVar = new sj.b(0.6f, new c(this), false, 4, (DefaultConstructorMarker) null);
        bVar.n(2);
        h hVar = (h) getMViewBinding();
        if (!(hVar == null || (recyclerView3 = hVar.f63140b) == null)) {
            recyclerView3.addOnScrollListener(bVar);
        }
        this.f60907g = bVar;
        h hVar2 = (h) getMViewBinding();
        if (!(hVar2 == null || (recyclerView2 = hVar2.f63140b) == null)) {
            recyclerView2.addOnScrollListener(new d(this));
        }
        h hVar3 = (h) getMViewBinding();
        if (hVar3 != null && (recyclerView = hVar3.f63140b) != null) {
            recyclerView.post(new j(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void z0(SearchResultTabFragment searchResultTabFragment) {
        if (searchResultTabFragment.f60908h == 0) {
            searchResultTabFragment.f60908h = System.currentTimeMillis();
        }
    }

    public void hideLoading() {
        NoInterceptRecyclerView noInterceptRecyclerView;
        RecyclerView recyclerView;
        NoInterceptRecyclerView noInterceptRecyclerView2;
        ProgressBar progressBar;
        h hVar = (h) getMViewBinding();
        if (!(hVar == null || (progressBar = hVar.f63142d) == null)) {
            progressBar.setVisibility(4);
        }
        h hVar2 = (h) getMViewBinding();
        if (!(hVar2 == null || (noInterceptRecyclerView2 = hVar2.f63141c) == null)) {
            noInterceptRecyclerView2.setVisibility(0);
        }
        h hVar3 = (h) getMViewBinding();
        if (!(hVar3 == null || (recyclerView = hVar3.f63140b) == null)) {
            recyclerView.setVisibility(0);
        }
        h hVar4 = (h) getMViewBinding();
        if (hVar4 != null && (noInterceptRecyclerView = hVar4.f63141c) != null) {
            noInterceptRecyclerView.setEnabled(true);
        }
    }

    public void initView(View view, Bundle bundle) {
        RecyclerView recyclerView;
        String str;
        r6.f h02;
        NoInterceptRecyclerView noInterceptRecyclerView;
        Collection collection;
        List<TabItem> subs;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        t0();
        h hVar = (h) getMViewBinding();
        if (!(hVar == null || (noInterceptRecyclerView = hVar.f63141c) == null)) {
            noInterceptRecyclerView.setLayoutManager(new LinearLayoutManager(noInterceptRecyclerView.getContext(), 0, false));
            com.transsion.search.fragment.result.adapter.b bVar = new com.transsion.search.fragment.result.adapter.b(this.f60909i);
            TabItem tabItem = this.f60905e;
            if (tabItem == null || (subs = tabItem.getSubs()) == null) {
                collection = new ArrayList();
            } else {
                collection = subs;
            }
            bVar.n1(collection);
            noInterceptRecyclerView.setAdapter(bVar);
            bVar.w1(new f(this, bVar));
        }
        h hVar2 = (h) getMViewBinding();
        if (!(hVar2 == null || (recyclerView = hVar2.f63140b) == null)) {
            Resources resources = recyclerView.getContext().getResources();
            Intrinsics.g(resources, "getResources(...)");
            if (com.transsion.search.f.e(resources)) {
                NpaGridLayoutManager npaGridLayoutManager = new NpaGridLayoutManager(recyclerView.getContext(), 2);
                npaGridLayoutManager.d0(new e(this));
                recyclerView.setLayoutManager(npaGridLayoutManager);
                recyclerView.addItemDecoration(new ig.b(0, a0.a(12.0f), 0, 0));
            } else {
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
                if (!Intrinsics.c(this.f60909i, "All") && !Intrinsics.c(this.f60909i, HotRankItem.CATE_MOVIE) && recyclerView.getItemDecorationCount() == 0) {
                    recyclerView.addItemDecoration(new ig.f(0.0f, 8.0f, 0.0f, 5, (DefaultConstructorMarker) null));
                }
            }
            sj.b bVar2 = this.f60907g;
            String str2 = this.f60904d;
            String str3 = this.f60906f;
            String str4 = this.f60909i;
            SearchViewModel searchViewModel = this.f60903c;
            if (searchViewModel == null || (str = searchViewModel.s()) == null) {
                str = "mb_sug";
            }
            com.transsion.search.fragment.result.adapter.a aVar = new com.transsion.search.fragment.result.adapter.a(bVar2, str2, str3, str4, str);
            this.f60901a = aVar;
            recyclerView.setAdapter(aVar);
            com.transsion.search.fragment.result.adapter.a aVar2 = this.f60901a;
            if (!(aVar2 == null || (h02 = aVar2.h0()) == null)) {
                h02.D(new g(this));
            }
            com.transsion.search.fragment.result.adapter.a aVar3 = this.f60901a;
            if (aVar3 != null) {
                aVar3.w1(new h(this));
            }
        }
        y0();
        u0();
    }

    public void lazyLoadData() {
        Pager pager;
        r6.f h02;
        Collection collection;
        List<ResultWrapData> convertData;
        SearchResultEntity searchResultEntity = this.f60910j;
        if (searchResultEntity != null) {
            com.transsion.search.fragment.result.adapter.a aVar = this.f60901a;
            if (aVar != null) {
                if (searchResultEntity == null || (convertData = searchResultEntity.getConvertData()) == null) {
                    collection = new ArrayList();
                } else {
                    collection = convertData;
                }
                aVar.n1(collection);
            }
            SearchResultEntity searchResultEntity2 = this.f60910j;
            if (searchResultEntity2 == null || (pager = searchResultEntity2.getPager()) == null || pager.getHasMore()) {
                s0().r(2);
                return;
            }
            com.transsion.search.fragment.result.adapter.a aVar2 = this.f60901a;
            if (aVar2 != null && (h02 = aVar2.h0()) != null) {
                h02.t(true);
                return;
            }
            return;
        }
        H0(false);
        SearchResultViewModel s02 = s0();
        String str = this.f60904d;
        if (str == null) {
            str = "";
        }
        String str2 = this.f60909i;
        if (str2 == null) {
            str2 = "";
        }
        SearchResultViewModel.p(s02, str, str2, false, 4, (Object) null);
    }

    public void onCreate(Bundle bundle) {
        Object obj;
        super.onCreate(bundle);
        try {
            Result.Companion companion = Result.Companion;
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.g(requireActivity, "requireActivity(...)");
            obj = Result.m1constructorimpl((SearchViewModel) new v0((y0) requireActivity).a(SearchViewModel.class));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m7isFailureimpl(obj)) {
            obj = null;
        }
        this.f60903c = (SearchViewModel) obj;
    }

    public void onHiddenChanged(boolean z10) {
        sj.b bVar;
        super.onHiddenChanged(z10);
        if (z10 && (bVar = this.f60907g) != null) {
            bVar.f();
        }
    }

    public void onPause() {
        super.onPause();
        sj.b bVar = this.f60907g;
        if (bVar != null) {
            bVar.f();
        }
    }

    public void onResume() {
        com.transsion.search.fragment.result.adapter.a aVar;
        r6.f h02;
        super.onResume();
        if (this.f60913m && (aVar = this.f60901a) != null && (h02 = aVar.h0()) != null) {
            r6.f.u(h02, false, 1, (Object) null);
        }
    }

    /* renamed from: r0 */
    public h getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        h c11 = h.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }
}
