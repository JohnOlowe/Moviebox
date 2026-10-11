package com.transsion.search_pugc.fragment.hot;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$drawable;
import com.tn.lib.widget.dialog.TRDialog;
import com.tn.lib.widget.dialog.TRDialogListener;
import com.transsion.baseui.widget.CustomPagerTitleView;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.postdetail.shorttv.widget.ShortTVHistoryView;
import com.transsion.search.R$id;
import com.transsion.search.R$string;
import com.transsion.search_pugc.SearchManager;
import com.transsion.search_pugc.ad.SearchHotAdContainerView;
import com.transsion.search_pugc.ad.SearchHotAdHelper;
import com.transsion.search_pugc.bean.HotRank;
import com.transsion.search_pugc.bean.HotWord;
import com.transsion.search_pugc.bean.UGCEveryoneSearchData;
import com.transsion.search_pugc.bean.UGCRankSearchData;
import com.transsion.search_pugc.bean.UGCSearchResultData;
import com.transsion.search_pugc.fragment.BaseSearchMainFragment;
import com.transsion.search_pugc.fragment.SearchSubjectFragment;
import com.transsion.search_pugc.fragment.result.SearchResultViewModel;
import com.transsion.search_pugc.widget.LinesFlexBoxLayoutManager;
import dr.i;
import dr.j;
import dr.k;
import dr.l;
import dr.m;
import dr.o;
import dr.p;
import dr.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg.a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import rq.n;

@SourceDebugExtension
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 ]2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002^_B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u001d\u0010\u0012\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u001d\u0010\u0017\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J'\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0005J\u0017\u0010(\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J!\u0010.\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u0010\u0005J\u000f\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010\u0005J\u000f\u00103\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0006¢\u0006\u0004\b5\u0010\u0005J\u0015\u00107\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u001d¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u00020\nH\u0016¢\u0006\u0004\b:\u0010\rJ\u0017\u0010=\u001a\u00020\u00062\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u00062\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b?\u0010>R\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001c\u0010K\u001a\b\u0012\u0004\u0012\u00020\u001d0J8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010N\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u001c\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010LR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u001b\u0010\\\u001a\u00020W8BX\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[¨\u0006`"}, d2 = {"Lcom/transsion/search_pugc/fragment/hot/SearchHotFragment;", "Lcom/transsion/search_pugc/fragment/BaseSearchMainFragment;", "Lrq/n;", "Lcom/tn/lib/widget/dialog/TRDialogListener;", "<init>", "()V", "", "initViewModel", "initHistory", "loadHistoryData", "", "isExpand", "expandHistoryLine", "(Z)V", "showHistoryList", "", "Lcom/transsion/search_pugc/bean/HotWord;", "hotWords", "initHotWordWithData", "(Ljava/util/List;)V", "initEveryoneSearch", "Lcom/transsion/search_pugc/bean/HotRank;", "rankRanks", "initRankWithData", "initViewPager", "Landroid/content/Context;", "context", "", "index", "", "textStr", "Lj00/d;", "getIndicatorText", "(Landroid/content/Context;ILjava/lang/String;)Lj00/d;", "Lj00/c;", "getIndicatorView", "(Landroid/content/Context;)Lj00/c;", "clearTipsDialog", "Landroid/view/LayoutInflater;", "inflater", "getViewBinding", "(Landroid/view/LayoutInflater;)Lrq/n;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "lazyLoadData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onConnected", "keyword", "addHistoryWord", "(Ljava/lang/String;)V", "hidden", "onHiddenChanged", "Lcom/tn/lib/widget/dialog/TRDialog;", "dialog", "onLeftButtonClick", "(Lcom/tn/lib/widget/dialog/TRDialog;)V", "onRightButtonClick", "Lcom/transsion/search_pugc/fragment/hot/adapter/c;", "mSearchHistoryAdapter", "Lcom/transsion/search_pugc/fragment/hot/adapter/c;", "expand", "Z", "historyExpandLine", "I", "historyCollapseLine", "hotSearchWord", "Ljava/lang/String;", "", "mHistoryList", "Ljava/util/List;", "Lcom/transsion/search_pugc/fragment/hot/adapter/e;", "everyOneSearchAdapter", "Lcom/transsion/search_pugc/fragment/hot/adapter/e;", "rankList", "Lgr/c;", "mSearchViewModel", "Lgr/c;", "Lcom/transsion/search_pugc/ad/SearchHotAdHelper;", "adHelper", "Lcom/transsion/search_pugc/ad/SearchHotAdHelper;", "Lcom/transsion/search_pugc/g;", "searchReporter$delegate", "Lkotlin/Lazy;", "getSearchReporter", "()Lcom/transsion/search_pugc/g;", "searchReporter", "Companion", "a", "b", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SearchHotFragment extends BaseSearchMainFragment<n> implements TRDialogListener {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String PAGE_NAME = "/ugc_search/search_manager";
    private SearchHotAdHelper adHelper = new SearchHotAdHelper(v.a(this));
    private com.transsion.search_pugc.fragment.hot.adapter.e everyOneSearchAdapter;
    private boolean expand;
    private int historyCollapseLine = 1;
    private int historyExpandLine = 2;
    private String hotSearchWord;
    /* access modifiers changed from: private */
    public List<String> mHistoryList = new ArrayList();
    private com.transsion.search_pugc.fragment.hot.adapter.c mSearchHistoryAdapter;
    private gr.c mSearchViewModel;
    /* access modifiers changed from: private */
    public List<HotRank> rankList = CollectionsKt.l();
    private final Lazy searchReporter$delegate = LazyKt.b(new dr.g(this));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SearchHotFragment a(String str) {
            SearchHotFragment searchHotFragment = new SearchHotFragment();
            searchHotFragment.setArguments(androidx.core.os.d.b(TuplesKt.a("hot_search_word", str)));
            return searchHotFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements ViewPager2.PageTransformer {

        /* renamed from: a  reason: collision with root package name */
        private final int f64570a;

        public b() {
            this(0, 1, (DefaultConstructorMarker) null);
        }

        public void transformPage(View view, float f11) {
            Intrinsics.h(view, "page");
            if (f11 < -1.0f) {
                view.setTranslationX(0.0f);
            } else if (f11 <= 0.0f) {
                view.setTranslationX(0.0f);
            } else if (f11 <= 1.0f) {
                view.setTranslationX(-(((float) this.f64570a) * f11));
            } else {
                view.setTranslationX(-(((float) this.f64570a) * (f11 - ((float) 1))));
            }
        }

        public b(int i11) {
            this.f64570a = i11;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ b(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? dk.a.b(38) : i11);
        }
    }

    /* compiled from: source */
    public static final class d extends j00.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SearchHotFragment f64573b;

        d(SearchHotFragment searchHotFragment) {
            this.f64573b = searchHotFragment;
        }

        public int a() {
            return this.f64573b.rankList.size();
        }

        public j00.c b(Context context) {
            Intrinsics.h(context, "context");
            return this.f64573b.getIndicatorView(context);
        }

        public j00.d c(Context context, int i11) {
            String str;
            Intrinsics.h(context, "context");
            HotRank hotRank = (HotRank) CollectionsKt.l0(this.f64573b.rankList, i11);
            if (hotRank == null || (str = hotRank.getName()) == null) {
                str = "";
            }
            return this.f64573b.getIndicatorText(context, i11, str);
        }
    }

    /* compiled from: source */
    public static final class e extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchHotFragment f64574a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(SearchHotFragment searchHotFragment) {
            super((Fragment) searchHotFragment);
            this.f64574a = searchHotFragment;
        }

        public Fragment createFragment(int i11) {
            return SearchRankPagerFragment.f64578c.a((HotRank) this.f64574a.rankList.get(i11), i11);
        }

        public int getItemCount() {
            return this.f64574a.rankList.size();
        }
    }

    /* compiled from: source */
    public static final class f extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchHotFragment f64575a;

        f(SearchHotFragment searchHotFragment) {
            this.f64575a = searchHotFragment;
        }

        public void onPageScrollStateChanged(int i11) {
            MagicIndicator magicIndicator;
            super.onPageScrollStateChanged(i11);
            n nVar = (n) this.f64575a.getMViewBinding();
            if (nVar != null && (magicIndicator = nVar.f63187o) != null) {
                magicIndicator.onPageScrollStateChanged(i11);
            }
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            MagicIndicator magicIndicator;
            super.onPageScrolled(i11, f11, i12);
            n nVar = (n) this.f64575a.getMViewBinding();
            if (nVar != null && (magicIndicator = nVar.f63187o) != null) {
                magicIndicator.onPageScrolled(i11, f11, i12);
            }
        }

        public void onPageSelected(int i11) {
            MagicIndicator magicIndicator;
            super.onPageSelected(i11);
            FragmentManager childFragmentManager = this.f64575a.getChildFragmentManager();
            Fragment k02 = childFragmentManager.k0("f" + i11);
            if (k02 instanceof SearchRankPagerFragment) {
                ((SearchRankPagerFragment) k02).b0();
            }
            n nVar = (n) this.f64575a.getMViewBinding();
            if (nVar != null && (magicIndicator = nVar.f63187o) != null) {
                magicIndicator.onPageSelected(i11);
            }
        }
    }

    /* compiled from: source */
    public static final class g implements com.transsion.search_pugc.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchHotFragment f64576a;

        g(SearchHotFragment searchHotFragment) {
            this.f64576a = searchHotFragment;
        }

        /* access modifiers changed from: private */
        public static final void c(SearchHotFragment searchHotFragment, List list) {
            ConstraintLayout constraintLayout;
            int i11;
            searchHotFragment.mHistoryList = CollectionsKt.U0(CollectionsKt.D0(list));
            searchHotFragment.showHistoryList();
            n nVar = (n) searchHotFragment.getMViewBinding();
            if (nVar != null && (constraintLayout = nVar.f63181i) != null) {
                if (!list.isEmpty()) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                constraintLayout.setVisibility(i11);
            }
        }

        public void a(List list) {
            Intrinsics.h(list, "list");
            FragmentActivity activity = this.f64576a.getActivity();
            if (activity != null) {
                activity.runOnUiThread(new q(this.f64576a, list));
            }
        }
    }

    /* compiled from: source */
    static final class h implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f64577a;

        h(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f64577a = function1;
        }

        public final Function a() {
            return this.f64577a;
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
            this.f64577a.invoke(obj);
        }
    }

    private final void clearTipsDialog() {
        try {
            TRDialog.a aVar = new TRDialog.a();
            String string = getString(R$string.search_clear_title);
            Intrinsics.g(string, "getString(...)");
            TRDialog.a k11 = aVar.k(string);
            String string2 = getString(R$string.search_clear_des);
            Intrinsics.g(string2, "getString(...)");
            TRDialog.a g11 = k11.g(string2);
            String string3 = getString(R$string.search_clear_cancel);
            Intrinsics.g(string3, "getString(...)");
            TRDialog.a e11 = g11.e(string3);
            String string4 = getString(R$string.search_clear_clear);
            Intrinsics.g(string4, "getString(...)");
            e11.j(string4).h(R$drawable.libui_sub_btn2_normal).f(this).a().d0(this, "clear_tips");
        } catch (Exception e12) {
            a.C0299a aVar2 = lg.a.f27369a;
            String localizedMessage = e12.getLocalizedMessage();
            a.C0299a.g(aVar2, "e " + localizedMessage, false, 2, (Object) null);
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void expandHistoryLine(boolean z10) {
        RecyclerView recyclerView;
        n nVar = (n) getMViewBinding();
        if (nVar != null && (recyclerView = nVar.f63182j) != null) {
            recyclerView.post(new dr.n(this, z10));
        }
    }

    /* access modifiers changed from: private */
    public static final void expandHistoryLine$lambda$12(SearchHotFragment searchHotFragment, boolean z10) {
        RecyclerView.m mVar;
        int n02;
        int i11;
        boolean z11;
        n nVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        n nVar2 = (n) searchHotFragment.getMViewBinding();
        LinesFlexBoxLayoutManager linesFlexBoxLayoutManager = null;
        if (nVar2 == null || (recyclerView2 = nVar2.f63182j) == null) {
            mVar = null;
        } else {
            mVar = recyclerView2.getLayoutManager();
        }
        if (mVar instanceof LinesFlexBoxLayoutManager) {
            linesFlexBoxLayoutManager = (LinesFlexBoxLayoutManager) mVar;
        }
        if (linesFlexBoxLayoutManager != null && (n02 = linesFlexBoxLayoutManager.n0()) > 0) {
            if (z10) {
                i11 = searchHotFragment.historyExpandLine;
            } else {
                i11 = searchHotFragment.historyCollapseLine;
            }
            linesFlexBoxLayoutManager.q0(i11);
            if (z10 || n02 > searchHotFragment.historyCollapseLine) {
                z11 = true;
            } else {
                z11 = false;
            }
            int o02 = linesFlexBoxLayoutManager.o0() - 1;
            com.transsion.search_pugc.fragment.hot.adapter.c cVar = searchHotFragment.mSearchHistoryAdapter;
            if (cVar != null) {
                cVar.Z1(z11, z10, o02);
            }
            com.transsion.search_pugc.fragment.hot.adapter.c cVar2 = searchHotFragment.mSearchHistoryAdapter;
            if (cVar2 != null) {
                cVar2.notifyDataSetChanged();
            }
            if (z11 && (nVar = (n) searchHotFragment.getMViewBinding()) != null && (recyclerView = nVar.f63182j) != null) {
                recyclerView.post(new l(linesFlexBoxLayoutManager, o02, searchHotFragment, z10));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void expandHistoryLine$lambda$12$lambda$11(LinesFlexBoxLayoutManager linesFlexBoxLayoutManager, int i11, SearchHotFragment searchHotFragment, boolean z10) {
        com.transsion.search_pugc.fragment.hot.adapter.c cVar;
        if (linesFlexBoxLayoutManager.getChildCount() <= i11 && (cVar = searchHotFragment.mSearchHistoryAdapter) != null) {
            cVar.Z1(true, z10, i11 - 1);
        }
        com.transsion.search_pugc.fragment.hot.adapter.c cVar2 = searchHotFragment.mSearchHistoryAdapter;
        if (cVar2 != null) {
            cVar2.notifyDataSetChanged();
        }
    }

    /* access modifiers changed from: private */
    public final j00.d getIndicatorText(Context context, int i11, String str) {
        CustomPagerTitleView customPagerTitleView = new CustomPagerTitleView(context, 17, a0.a(10.0f));
        customPagerTitleView.setSelectTextSize(16.0f);
        customPagerTitleView.setText(str);
        customPagerTitleView.setOnClickListener(new c(this, i11));
        return customPagerTitleView;
    }

    /* access modifiers changed from: private */
    public final j00.c getIndicatorView(Context context) {
        GradientLinePagerIndicator gradientLinePagerIndicator = new GradientLinePagerIndicator(context);
        gradientLinePagerIndicator.setMode(1);
        gradientLinePagerIndicator.setLineHeight((float) a0.a(2.0f));
        gradientLinePagerIndicator.setLineWidth((float) a0.a(30.0f));
        gradientLinePagerIndicator.setStartInterpolator(new AccelerateInterpolator());
        gradientLinePagerIndicator.setEndInterpolator(new DecelerateInterpolator(2.0f));
        int color = androidx.core.content.b.getColor(context, R$color.white);
        gradientLinePagerIndicator.setColors(color, color, color);
        return gradientLinePagerIndicator;
    }

    private final com.transsion.search_pugc.g getSearchReporter() {
        return (com.transsion.search_pugc.g) this.searchReporter$delegate.getValue();
    }

    private final void initEveryoneSearch() {
        String str;
        RecyclerView recyclerView;
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("hot_search_word");
        } else {
            str = null;
        }
        this.hotSearchWord = str;
        com.transsion.search_pugc.fragment.hot.adapter.e eVar = new com.transsion.search_pugc.fragment.hot.adapter.e(0, 1, (DefaultConstructorMarker) null);
        eVar.l(R$id.tv_keyword);
        eVar.s1(new dr.h(this));
        this.everyOneSearchAdapter = eVar;
        n nVar = (n) getMViewBinding();
        if (nVar != null && (recyclerView = nVar.f63176d) != null) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            LinesFlexBoxLayoutManager linesFlexBoxLayoutManager = new LinesFlexBoxLayoutManager(requireContext);
            linesFlexBoxLayoutManager.c0(0);
            linesFlexBoxLayoutManager.d0(1);
            linesFlexBoxLayoutManager.e0(0);
            linesFlexBoxLayoutManager.q0(this.historyExpandLine);
            recyclerView.setLayoutManager(linesFlexBoxLayoutManager);
            recyclerView.setAdapter(this.everyOneSearchAdapter);
        }
    }

    /* access modifiers changed from: private */
    public static final void initEveryoneSearch$lambda$23$lambda$22(SearchHotFragment searchHotFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        com.transsion.search_pugc.fragment.hot.adapter.e eVar;
        HotWord hotWord;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        Fragment parentFragment = searchHotFragment.getParentFragment();
        if ((parentFragment instanceof SearchSubjectFragment) && (eVar = searchHotFragment.everyOneSearchAdapter) != null && (hotWord = (HotWord) eVar.getItem(i11)) != null) {
            ((SearchSubjectFragment) parentFragment).A0(hotWord.getWord(), "hot", new m(searchHotFragment));
            searchHotFragment.getSearchReporter().E("hot", hotWord.getWord());
            searchHotFragment.getSearchReporter().r(hotWord.getWord(), i11);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit initEveryoneSearch$lambda$23$lambda$22$lambda$21$lambda$20(SearchHotFragment searchHotFragment, String str) {
        Intrinsics.h(str, "it");
        com.transsion.search_pugc.fragment.hot.adapter.c cVar = searchHotFragment.mSearchHistoryAdapter;
        if (cVar != null) {
            cVar.p(new com.transsion.search_pugc.fragment.hot.adapter.a(1, str));
        }
        return Unit.f74408a;
    }

    private final void initHistory() {
        TextView textView;
        n nVar = (n) getMViewBinding();
        if (!(nVar == null || (textView = nVar.f63192t) == null)) {
            textView.setOnClickListener(new j(this));
        }
        com.transsion.search_pugc.fragment.hot.adapter.c cVar = new com.transsion.search_pugc.fragment.hot.adapter.c();
        this.mSearchHistoryAdapter = cVar;
        cVar.l(R$id.search_history_text);
        com.transsion.search_pugc.fragment.hot.adapter.c cVar2 = this.mSearchHistoryAdapter;
        if (cVar2 != null) {
            cVar2.s1(new k(this));
        }
        loadHistoryData();
    }

    /* access modifiers changed from: private */
    public static final void initHistory$lambda$10(SearchHotFragment searchHotFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        com.transsion.search_pugc.fragment.hot.adapter.c cVar;
        com.transsion.search_pugc.fragment.hot.adapter.a aVar;
        String a11;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        Fragment parentFragment = searchHotFragment.getParentFragment();
        if ((parentFragment instanceof SearchSubjectFragment) && (cVar = searchHotFragment.mSearchHistoryAdapter) != null && (aVar = (com.transsion.search_pugc.fragment.hot.adapter.a) cVar.getItem(i11)) != null && (a11 = aVar.a()) != null) {
            ((SearchSubjectFragment) parentFragment).A0(a11, ShortTVHistoryView.TYPE_HISTORY, new i(searchHotFragment));
            searchHotFragment.getSearchReporter().p(a11, i11);
            searchHotFragment.getSearchReporter().E(ShortTVHistoryView.TYPE_HISTORY, a11);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit initHistory$lambda$10$lambda$9(SearchHotFragment searchHotFragment, String str) {
        Intrinsics.h(str, "it");
        com.transsion.search_pugc.fragment.hot.adapter.c cVar = searchHotFragment.mSearchHistoryAdapter;
        if (cVar != null) {
            cVar.p(new com.transsion.search_pugc.fragment.hot.adapter.a(1, str));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void initHistory$lambda$8(SearchHotFragment searchHotFragment, View view) {
        searchHotFragment.clearTipsDialog();
        Context context = view.getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type android.app.Activity");
        if (KeyboardUtils.g((Activity) context)) {
            Context context2 = view.getContext();
            Intrinsics.f(context2, "null cannot be cast to non-null type android.app.Activity");
            KeyboardUtils.d((Activity) context2);
        }
    }

    private final void initHotWordWithData(List<HotWord> list) {
        ConstraintLayout constraintLayout;
        RecyclerView recyclerView;
        ConstraintLayout constraintLayout2;
        TextView textView;
        n nVar = (n) getMViewBinding();
        if (!(nVar == null || (textView = nVar.f63193u) == null)) {
            textView.setOnClickListener(new o());
        }
        if (!list.isEmpty()) {
            n nVar2 = (n) getMViewBinding();
            if (!(nVar2 == null || (constraintLayout2 = nVar2.f63183k) == null)) {
                jg.c.k(constraintLayout2);
            }
            ArrayList arrayList = new ArrayList();
            for (Object next : list) {
                if (!Intrinsics.c(((HotWord) next).getWord(), this.hotSearchWord)) {
                    arrayList.add(next);
                }
            }
            com.transsion.search_pugc.fragment.hot.adapter.e eVar = this.everyOneSearchAdapter;
            if (eVar != null) {
                eVar.n1(arrayList);
            }
            n nVar3 = (n) getMViewBinding();
            if (nVar3 != null && (recyclerView = nVar3.f63176d) != null) {
                recyclerView.post(new p(this, arrayList));
                return;
            }
            return;
        }
        n nVar4 = (n) getMViewBinding();
        if (nVar4 != null && (constraintLayout = nVar4.f63183k) != null) {
            jg.c.g(constraintLayout);
        }
    }

    /* access modifiers changed from: private */
    public static final void initHotWordWithData$lambda$19(SearchHotFragment searchHotFragment, List list) {
        RecyclerView.m mVar;
        RecyclerView recyclerView;
        n nVar = (n) searchHotFragment.getMViewBinding();
        if (nVar == null || (recyclerView = nVar.f63176d) == null) {
            mVar = null;
        } else {
            mVar = recyclerView.getLayoutManager();
        }
        if (mVar instanceof LinesFlexBoxLayoutManager) {
            int o02 = ((LinesFlexBoxLayoutManager) mVar).o0();
            for (int i11 = 0; i11 < o02; i11++) {
                if (i11 < list.size()) {
                    searchHotFragment.getSearchReporter().q(((HotWord) list.get(i11)).getWord(), i11);
                }
            }
        }
    }

    private final void initRankWithData(List<HotRank> list) {
        ViewPager2 viewPager2;
        RecyclerView.Adapter adapter;
        MagicIndicator magicIndicator;
        h00.a navigator;
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2;
        if (list.isEmpty()) {
            n nVar = (n) getMViewBinding();
            if (nVar != null && (relativeLayout2 = nVar.f63189q) != null) {
                jg.c.h(relativeLayout2);
                return;
            }
            return;
        }
        n nVar2 = (n) getMViewBinding();
        if (!(nVar2 == null || (relativeLayout = nVar2.f63189q) == null)) {
            jg.c.k(relativeLayout);
        }
        n nVar3 = (n) getMViewBinding();
        if (!(nVar3 == null || (magicIndicator = nVar3.f63187o) == null || (navigator = magicIndicator.getNavigator()) == null)) {
            navigator.notifyDataSetChanged();
        }
        n nVar4 = (n) getMViewBinding();
        if (nVar4 != null && (viewPager2 = nVar4.f63190r) != null && (adapter = viewPager2.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
    }

    /* access modifiers changed from: private */
    public static final void initView$lambda$2(SearchHotFragment searchHotFragment, NestedScrollView nestedScrollView, int i11, int i12, int i13, int i14) {
        NestedScrollView nestedScrollView2;
        Intrinsics.h(nestedScrollView, "<unused var>");
        FragmentActivity activity = searchHotFragment.getActivity();
        if (activity != null && KeyboardUtils.g(activity)) {
            n nVar = (n) searchHotFragment.getMViewBinding();
            if (nVar != null) {
                nestedScrollView2 = nVar.f63191s;
            } else {
                nestedScrollView2 = null;
            }
            np.o.a(nestedScrollView2);
        }
    }

    private final void initViewModel() {
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        gr.c cVar = (gr.c) new v0((y0) requireActivity).a(gr.c.class);
        getSearchReporter().F(cVar.g());
        cVar.k().j(this, new h(new dr.b(this)));
        cVar.l().j(this, new h(new dr.c(this)));
        this.mSearchViewModel = cVar;
        FragmentActivity requireActivity2 = requireActivity();
        Intrinsics.g(requireActivity2, "requireActivity(...)");
        ((SearchResultViewModel) new v0((y0) requireActivity2).a(SearchResultViewModel.class)).l().j(getViewLifecycleOwner(), new h(new dr.d(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$5$lambda$3(SearchHotFragment searchHotFragment, UGCEveryoneSearchData uGCEveryoneSearchData) {
        List<HotWord> list;
        View view;
        ProgressBar progressBar;
        n nVar = (n) searchHotFragment.getMViewBinding();
        if (!(nVar == null || (progressBar = nVar.f63180h) == null)) {
            progressBar.setVisibility(8);
        }
        n nVar2 = (n) searchHotFragment.getMViewBinding();
        boolean z10 = false;
        if (!(nVar2 == null || (view = nVar2.f63186n) == null)) {
            view.setVisibility(0);
        }
        if (uGCEveryoneSearchData == null || (list = uGCEveryoneSearchData.getHotWords()) == null) {
            list = CollectionsKt.l();
        }
        searchHotFragment.initHotWordWithData(list);
        hj.b logViewConfig = searchHotFragment.getLogViewConfig();
        if (logViewConfig != null) {
            if (uGCEveryoneSearchData != null) {
                z10 = true;
            }
            logViewConfig.k(z10);
        }
        searchHotFragment.getSearchReporter().i(searchHotFragment.getLogViewConfig());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$5$lambda$4(SearchHotFragment searchHotFragment, UGCRankSearchData uGCRankSearchData) {
        List<HotRank> list;
        if (uGCRankSearchData == null || (list = uGCRankSearchData.getHotRanks()) == null) {
            list = CollectionsKt.l();
        }
        searchHotFragment.rankList = list;
        searchHotFragment.initRankWithData(list);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$7$lambda$6(SearchHotFragment searchHotFragment, UGCSearchResultData uGCSearchResultData) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        ConstraintLayout constraintLayout3;
        ConstraintLayout constraintLayout4;
        if (uGCSearchResultData == null || (!uGCSearchResultData.getTabs().isEmpty() && !uGCSearchResultData.getItems().isEmpty())) {
            n nVar = (n) searchHotFragment.getMViewBinding();
            if (!(nVar == null || (constraintLayout2 = nVar.f63175c) == null)) {
                jg.c.g(constraintLayout2);
            }
            n nVar2 = (n) searchHotFragment.getMViewBinding();
            if (!(nVar2 == null || (constraintLayout = nVar2.f63178f) == null)) {
                jg.c.k(constraintLayout);
            }
        } else {
            n nVar3 = (n) searchHotFragment.getMViewBinding();
            if (!(nVar3 == null || (constraintLayout4 = nVar3.f63175c) == null)) {
                jg.c.k(constraintLayout4);
            }
            n nVar4 = (n) searchHotFragment.getMViewBinding();
            if (!(nVar4 == null || (constraintLayout3 = nVar4.f63178f) == null)) {
                jg.c.g(constraintLayout3);
            }
        }
        return Unit.f74408a;
    }

    private final void initViewPager() {
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        ViewPager2 viewPager23;
        ViewPager2 viewPager24;
        ViewPager2 viewPager25;
        MagicIndicator magicIndicator;
        n nVar = (n) getMViewBinding();
        if (!(nVar == null || (magicIndicator = nVar.f63187o) == null)) {
            CommonNavigator commonNavigator = new CommonNavigator(requireContext());
            commonNavigator.setAdapter(new d(this));
            magicIndicator.setNavigator(commonNavigator);
        }
        n nVar2 = (n) getMViewBinding();
        if (!(nVar2 == null || (viewPager25 = nVar2.f63190r) == null)) {
            viewPager25.setAdapter(new e(this));
        }
        n nVar3 = (n) getMViewBinding();
        if (!(nVar3 == null || (viewPager24 = nVar3.f63190r) == null)) {
            viewPager24.setLayerType(2, (Paint) null);
        }
        n nVar4 = (n) getMViewBinding();
        if (!(nVar4 == null || (viewPager23 = nVar4.f63190r) == null)) {
            viewPager23.setPageTransformer(new b(0, 1, (DefaultConstructorMarker) null));
        }
        n nVar5 = (n) getMViewBinding();
        if (!(nVar5 == null || (viewPager22 = nVar5.f63190r) == null)) {
            viewPager22.setOffscreenPageLimit(1);
        }
        n nVar6 = (n) getMViewBinding();
        if (nVar6 != null && (viewPager2 = nVar6.f63190r) != null) {
            viewPager2.registerOnPageChangeCallback(new f(this));
        }
    }

    private final void loadHistoryData() {
        SearchManager.f61075f.a().p(3, new g(this));
        if (getParentFragment() instanceof SearchSubjectFragment) {
            Fragment parentFragment = getParentFragment();
            Intrinsics.f(parentFragment, "null cannot be cast to non-null type com.transsion.search_pugc.fragment.SearchSubjectFragment");
            ((SearchSubjectFragment) parentFragment).V0();
        }
    }

    /* access modifiers changed from: private */
    public static final com.transsion.search_pugc.g searchReporter_delegate$lambda$0(SearchHotFragment searchHotFragment) {
        return com.transsion.search_pugc.g.f61110h.a(searchHotFragment.getContext());
    }

    /* access modifiers changed from: private */
    public final void showHistoryList() {
        Boolean bool;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        int i11;
        String value;
        if (isAdded() && !isDetached() && !isRemoving()) {
            ConfigBean c11 = sm.f.f2508c.a().c("sa_history_lines_double", false);
            if (c11 == null || (value = c11.getValue()) == null) {
                bool = null;
            } else {
                bool = StringsKt.m1(value);
            }
            if (Intrinsics.c(bool, Boolean.TRUE)) {
                this.historyExpandLine = 4;
                this.historyCollapseLine = 2;
            }
            com.transsion.search_pugc.fragment.hot.adapter.c cVar = this.mSearchHistoryAdapter;
            if (cVar != null) {
                cVar.Y1(new dr.e(this));
            }
            n nVar = (n) getMViewBinding();
            if (!(nVar == null || (recyclerView4 = nVar.f63182j) == null)) {
                Context requireContext = requireContext();
                Intrinsics.g(requireContext, "requireContext(...)");
                LinesFlexBoxLayoutManager linesFlexBoxLayoutManager = new LinesFlexBoxLayoutManager(requireContext);
                linesFlexBoxLayoutManager.c0(0);
                linesFlexBoxLayoutManager.d0(1);
                linesFlexBoxLayoutManager.e0(0);
                if (this.expand) {
                    i11 = this.historyExpandLine;
                } else {
                    i11 = this.historyCollapseLine;
                }
                linesFlexBoxLayoutManager.q0(i11);
                recyclerView4.setLayoutManager(linesFlexBoxLayoutManager);
            }
            n nVar2 = (n) getMViewBinding();
            if (!(nVar2 == null || (recyclerView3 = nVar2.f63182j) == null)) {
                recyclerView3.setAdapter(this.mSearchHistoryAdapter);
            }
            n nVar3 = (n) getMViewBinding();
            if (!(nVar3 == null || (recyclerView2 = nVar3.f63182j) == null)) {
                recyclerView2.setItemAnimator((RecyclerView.j) null);
            }
            Iterable<String> iterable = this.mHistoryList;
            ArrayList arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
            for (String aVar : iterable) {
                arrayList.add(new com.transsion.search_pugc.fragment.hot.adapter.a(1, aVar));
            }
            List U0 = CollectionsKt.U0(arrayList);
            com.transsion.search_pugc.fragment.hot.adapter.c cVar2 = this.mSearchHistoryAdapter;
            if (cVar2 != null) {
                cVar2.q1(U0);
            }
            n nVar4 = (n) getMViewBinding();
            if (nVar4 != null && (recyclerView = nVar4.f63182j) != null) {
                recyclerView.post(new dr.f(this));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit showHistoryList$lambda$13(SearchHotFragment searchHotFragment) {
        RecyclerView recyclerView;
        boolean z10 = !searchHotFragment.expand;
        searchHotFragment.expand = z10;
        searchHotFragment.expandHistoryLine(z10);
        n nVar = (n) searchHotFragment.getMViewBinding();
        if (nVar != null) {
            recyclerView = nVar.f63182j;
        } else {
            recyclerView = null;
        }
        np.o.a(recyclerView);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void showHistoryList$lambda$16(SearchHotFragment searchHotFragment) {
        searchHotFragment.expandHistoryLine(searchHotFragment.expand);
    }

    public final void addHistoryWord(String str) {
        Intrinsics.h(str, "keyword");
        if (!this.mHistoryList.contains(str)) {
            SearchManager.f61075f.a().g(str);
            this.mHistoryList.add(0, str);
            if (this.mHistoryList.size() > 30) {
                List<String> list = this.mHistoryList;
                list.remove(list.size() - 1);
            }
        }
    }

    public void initView(View view, Bundle bundle) {
        SearchHotAdContainerView searchHotAdContainerView;
        NestedScrollView nestedScrollView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        initViewModel();
        initHistory();
        initEveryoneSearch();
        initViewPager();
        SearchHotAdHelper searchHotAdHelper = this.adHelper;
        n nVar = (n) getMViewBinding();
        if (nVar != null) {
            searchHotAdContainerView = nVar.f63174b;
        } else {
            searchHotAdContainerView = null;
        }
        searchHotAdHelper.m(searchHotAdContainerView);
        n nVar2 = (n) getMViewBinding();
        if (!(nVar2 == null || (nestedScrollView = nVar2.f63191s) == null)) {
            nestedScrollView.setOnScrollChangeListener(new dr.a(this));
        }
        getSearchReporter().j(getLogViewConfig());
    }

    public void lazyLoadData() {
        View view;
        ProgressBar progressBar;
        gr.c cVar = this.mSearchViewModel;
        if (cVar != null) {
            cVar.h(getSearchReporter().f());
        }
        gr.c cVar2 = this.mSearchViewModel;
        if (cVar2 != null) {
            cVar2.i(getSearchReporter().f());
        }
        n nVar = (n) getMViewBinding();
        if (!(nVar == null || (progressBar = nVar.f63180h) == null)) {
            progressBar.setVisibility(0);
        }
        n nVar2 = (n) getMViewBinding();
        if (nVar2 != null && (view = nVar2.f63186n) != null) {
            view.setVisibility(4);
        }
    }

    public hj.b newLogViewConfig() {
        return com.transsion.search_pugc.g.f61110h.a(getContext()).g(PAGE_NAME);
    }

    public final void onConnected() {
        List<Object> list;
        com.transsion.search_pugc.fragment.hot.adapter.e eVar = this.everyOneSearchAdapter;
        if (eVar != null) {
            list = eVar.getData();
        } else {
            list = null;
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty() || this.rankList.isEmpty()) {
            lazyLoadData();
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.adHelper.p();
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (!z10) {
            loadHistoryData();
        }
    }

    public void onLeftButtonClick(TRDialog tRDialog) {
        Intrinsics.h(tRDialog, "dialog");
    }

    public void onRightButtonClick(TRDialog tRDialog) {
        RecyclerView.m mVar;
        RecyclerView recyclerView;
        ConstraintLayout constraintLayout;
        Intrinsics.h(tRDialog, "dialog");
        if (TextUtils.equals(tRDialog.getTag(), "clear_tips")) {
            SearchManager.f61075f.a().j();
            this.mHistoryList.clear();
            n nVar = (n) getMViewBinding();
            if (!(nVar == null || (constraintLayout = nVar.f63181i) == null)) {
                constraintLayout.setVisibility(8);
            }
            com.transsion.search_pugc.fragment.hot.adapter.c cVar = this.mSearchHistoryAdapter;
            if (cVar != null) {
                cVar.q1(new ArrayList());
            }
            n nVar2 = (n) getMViewBinding();
            if (nVar2 == null || (recyclerView = nVar2.f63182j) == null) {
                mVar = null;
            } else {
                mVar = recyclerView.getLayoutManager();
            }
            Intrinsics.f(mVar, "null cannot be cast to non-null type com.transsion.search_pugc.widget.LinesFlexBoxLayoutManager");
            ((LinesFlexBoxLayoutManager) mVar).p0();
            this.expand = false;
            expandHistoryLine(false);
            getSearchReporter().m();
        }
    }

    public n getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        n c11 = n.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    /* compiled from: source */
    public static final class c extends com.transsion.baseui.util.f {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ SearchHotFragment f64571e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f64572f;

        c(SearchHotFragment searchHotFragment, int i11) {
            this.f64571e = searchHotFragment;
            this.f64572f = i11;
        }

        public void d(View view) {
            MagicIndicator magicIndicator;
            ViewPager2 viewPager2;
            n nVar = (n) this.f64571e.getMViewBinding();
            if (!(nVar == null || (viewPager2 = nVar.f63190r) == null)) {
                viewPager2.setCurrentItem(this.f64572f, false);
            }
            n nVar2 = (n) this.f64571e.getMViewBinding();
            if (nVar2 != null && (magicIndicator = nVar2.f63187o) != null) {
                magicIndicator.onPageScrolled(this.f64572f, 0.0f, 0);
            }
        }

        public void c(View view) {
        }
    }

    /* access modifiers changed from: private */
    public static final void initHotWordWithData$lambda$17(View view) {
    }
}
