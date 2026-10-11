package com.transsion.search.fragment.hot;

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
import androidx.cardview.widget.CardView;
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
import com.transsion.search.SearchManager;
import com.transsion.search.ad.SearchHotAdContainerView;
import com.transsion.search.ad.SearchHotAdHelper;
import com.transsion.search.bean.HotRankItem;
import com.transsion.search.bean.HotSearchKeyWord;
import com.transsion.search.bean.HotSubjectEntity;
import com.transsion.search.fragment.BaseSearchMainFragment;
import com.transsion.search.fragment.SearchSubjectFragment;
import com.transsion.search.viewmodel.SearchViewModel;
import com.transsion.search.widget.LinesFlexBoxLayoutManager;
import com.transsion.search.widget.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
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
import np.o;
import uq.i;
import uq.j;
import uq.k;
import uq.l;
import uq.m;
import uq.n;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 V2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002WXB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0005J'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0005J\u0017\u0010&\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J!\u0010,\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0006H\u0016¢\u0006\u0004\b.\u0010\u0005J\u000f\u0010/\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u0010\u0005J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0006¢\u0006\u0004\b3\u0010\u0005J\u0015\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u001b¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00062\u0006\u00107\u001a\u00020\nH\u0016¢\u0006\u0004\b8\u0010\rJ\u0017\u0010;\u001a\u00020\u00062\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00062\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b=\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010DR\u0018\u0010F\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00020\u001b0H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010N\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010Q\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006Y"}, d2 = {"Lcom/transsion/search/fragment/hot/SearchHotFragment;", "Lcom/transsion/search/fragment/BaseSearchMainFragment;", "Lrq/c;", "Lcom/tn/lib/widget/dialog/TRDialogListener;", "<init>", "()V", "", "initViewModel", "initHistory", "loadHistoryData", "", "isExpand", "expandHistoryLine", "(Z)V", "showHistoryList", "Lcom/transsion/search/bean/HotSubjectEntity;", "subjectEntity", "initHotWordWithData", "(Lcom/transsion/search/bean/HotSubjectEntity;)V", "initEveryoneSearch", "it", "initRankWithData", "initViewPager", "Landroid/content/Context;", "context", "", "index", "", "textStr", "Lj00/d;", "getIndicatorText", "(Landroid/content/Context;ILjava/lang/String;)Lj00/d;", "Lj00/c;", "getIndicatorView", "(Landroid/content/Context;)Lj00/c;", "clearTipsDialog", "Landroid/view/LayoutInflater;", "inflater", "getViewBinding", "(Landroid/view/LayoutInflater;)Lrq/c;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "lazyLoadData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onConnected", "keyword", "addHistoryWord", "(Ljava/lang/String;)V", "hidden", "onHiddenChanged", "Lcom/tn/lib/widget/dialog/TRDialog;", "dialog", "onLeftButtonClick", "(Lcom/tn/lib/widget/dialog/TRDialog;)V", "onRightButtonClick", "Lcom/transsion/search/fragment/hot/adapter/d;", "mSearchHistoryAdapter", "Lcom/transsion/search/fragment/hot/adapter/d;", "expand", "Z", "historyExpandLine", "I", "historyCollapseLine", "hotSearchWord", "Ljava/lang/String;", "", "mHistoryList", "Ljava/util/List;", "Lcom/transsion/search/fragment/hot/adapter/f;", "everyOneSearchAdapter", "Lcom/transsion/search/fragment/hot/adapter/f;", "mHotSubjectEntity", "Lcom/transsion/search/bean/HotSubjectEntity;", "Lcom/transsion/search/viewmodel/SearchViewModel;", "mSearchViewModel", "Lcom/transsion/search/viewmodel/SearchViewModel;", "Lcom/transsion/search/ad/SearchHotAdHelper;", "adHelper", "Lcom/transsion/search/ad/SearchHotAdHelper;", "Companion", "a", "b", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SearchHotFragment extends BaseSearchMainFragment<rq.c> implements TRDialogListener {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final String PAGE_NAME = "search_hot_subject";
    private SearchHotAdHelper adHelper;
    private com.transsion.search.fragment.hot.adapter.f everyOneSearchAdapter;
    private boolean expand;
    private int historyCollapseLine = 1;
    private int historyExpandLine = 2;
    private String hotSearchWord;
    /* access modifiers changed from: private */
    public List<String> mHistoryList = new ArrayList();
    /* access modifiers changed from: private */
    public HotSubjectEntity mHotSubjectEntity;
    private com.transsion.search.fragment.hot.adapter.d mSearchHistoryAdapter;
    private SearchViewModel mSearchViewModel;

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
        private final int f60864a;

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
                view.setTranslationX(-(((float) this.f60864a) * f11));
            } else {
                view.setTranslationX(-(((float) this.f60864a) * (f11 - ((float) 1))));
            }
        }

        public b(int i11) {
            this.f60864a = i11;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ b(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? dk.a.b(38) : i11);
        }
    }

    /* compiled from: source */
    public static final class d extends j00.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SearchHotFragment f60867b;

        d(SearchHotFragment searchHotFragment) {
            this.f60867b = searchHotFragment;
        }

        public int a() {
            List<HotRankItem> hot;
            HotSubjectEntity access$getMHotSubjectEntity$p = this.f60867b.mHotSubjectEntity;
            if (access$getMHotSubjectEntity$p == null || (hot = access$getMHotSubjectEntity$p.getHot()) == null) {
                return 0;
            }
            return hot.size();
        }

        public j00.c b(Context context) {
            Intrinsics.h(context, "context");
            return this.f60867b.getIndicatorView(context);
        }

        public j00.d c(Context context, int i11) {
            String str;
            List<HotRankItem> hot;
            HotRankItem hotRankItem;
            Intrinsics.h(context, "context");
            HotSubjectEntity access$getMHotSubjectEntity$p = this.f60867b.mHotSubjectEntity;
            if (access$getMHotSubjectEntity$p == null || (hot = access$getMHotSubjectEntity$p.getHot()) == null || (hotRankItem = hot.get(i11)) == null || (str = hotRankItem.getName()) == null) {
                str = "";
            }
            return this.f60867b.getIndicatorText(context, i11, str);
        }
    }

    /* compiled from: source */
    public static final class e extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchHotFragment f60868a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(SearchHotFragment searchHotFragment) {
            super((Fragment) searchHotFragment);
            this.f60868a = searchHotFragment;
        }

        public Fragment createFragment(int i11) {
            HotRankItem hotRankItem;
            List<HotRankItem> hot;
            HotSubjectEntity access$getMHotSubjectEntity$p = this.f60868a.mHotSubjectEntity;
            if (access$getMHotSubjectEntity$p == null || (hot = access$getMHotSubjectEntity$p.getHot()) == null) {
                hotRankItem = null;
            } else {
                hotRankItem = hot.get(i11);
            }
            if (hotRankItem != null) {
                hotRankItem.setIndex(i11);
            }
            return SearchRankPagerFragment.f60872c.a(hotRankItem);
        }

        public int getItemCount() {
            List<HotRankItem> hot;
            HotSubjectEntity access$getMHotSubjectEntity$p = this.f60868a.mHotSubjectEntity;
            if (access$getMHotSubjectEntity$p == null || (hot = access$getMHotSubjectEntity$p.getHot()) == null) {
                return 0;
            }
            return hot.size();
        }
    }

    /* compiled from: source */
    public static final class f extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchHotFragment f60869a;

        f(SearchHotFragment searchHotFragment) {
            this.f60869a = searchHotFragment;
        }

        public void onPageScrollStateChanged(int i11) {
            MagicIndicator magicIndicator;
            super.onPageScrollStateChanged(i11);
            rq.c cVar = (rq.c) this.f60869a.getMViewBinding();
            if (cVar != null && (magicIndicator = cVar.f63105l) != null) {
                magicIndicator.onPageScrollStateChanged(i11);
            }
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            MagicIndicator magicIndicator;
            super.onPageScrolled(i11, f11, i12);
            rq.c cVar = (rq.c) this.f60869a.getMViewBinding();
            if (cVar != null && (magicIndicator = cVar.f63105l) != null) {
                magicIndicator.onPageScrolled(i11, f11, i12);
            }
        }

        public void onPageSelected(int i11) {
            MagicIndicator magicIndicator;
            super.onPageSelected(i11);
            FragmentManager childFragmentManager = this.f60869a.getChildFragmentManager();
            Fragment k02 = childFragmentManager.k0("f" + i11);
            if (k02 instanceof SearchRankPagerFragment) {
                ((SearchRankPagerFragment) k02).b0();
            }
            rq.c cVar = (rq.c) this.f60869a.getMViewBinding();
            if (cVar != null && (magicIndicator = cVar.f63105l) != null) {
                magicIndicator.onPageSelected(i11);
            }
        }
    }

    /* compiled from: source */
    public static final class g implements com.transsion.search.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SearchHotFragment f60870a;

        g(SearchHotFragment searchHotFragment) {
            this.f60870a = searchHotFragment;
        }

        /* access modifiers changed from: private */
        public static final void c(List list, SearchHotFragment searchHotFragment) {
            ConstraintLayout constraintLayout;
            int i11;
            ArrayList arrayList = new ArrayList();
            Collection collection = list;
            arrayList.addAll(collection);
            CollectionsKt.Y(arrayList);
            searchHotFragment.mHistoryList = arrayList;
            searchHotFragment.showHistoryList();
            rq.c cVar = (rq.c) searchHotFragment.getMViewBinding();
            if (cVar != null && (constraintLayout = cVar.f63099f) != null) {
                if (!collection.isEmpty()) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                constraintLayout.setVisibility(i11);
            }
        }

        public void a(List list) {
            Intrinsics.h(list, "list");
            FragmentActivity activity = this.f60870a.getActivity();
            if (activity != null) {
                activity.runOnUiThread(new n(list, this.f60870a));
            }
        }
    }

    /* compiled from: source */
    static final class h implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60871a;

        h(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60871a = function1;
        }

        public final Function a() {
            return this.f60871a;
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
            this.f60871a.invoke(obj);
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
        rq.c cVar = (rq.c) getMViewBinding();
        if (cVar != null && (recyclerView = cVar.f63100g) != null) {
            recyclerView.post(new uq.g(this, z10));
        }
    }

    /* access modifiers changed from: private */
    public static final void expandHistoryLine$lambda$12(SearchHotFragment searchHotFragment, boolean z10) {
        RecyclerView.m mVar;
        int i11;
        boolean z11;
        rq.c cVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        rq.c cVar2 = (rq.c) searchHotFragment.getMViewBinding();
        RecyclerView.m mVar2 = null;
        if (cVar2 == null || (recyclerView3 = cVar2.f63100g) == null) {
            mVar = null;
        } else {
            mVar = recyclerView3.getLayoutManager();
        }
        if (mVar instanceof LinesFlexBoxLayoutManager) {
            rq.c cVar3 = (rq.c) searchHotFragment.getMViewBinding();
            if (!(cVar3 == null || (recyclerView2 = cVar3.f63100g) == null)) {
                mVar2 = recyclerView2.getLayoutManager();
            }
            Intrinsics.f(mVar2, "null cannot be cast to non-null type com.transsion.search.widget.LinesFlexBoxLayoutManager");
            LinesFlexBoxLayoutManager linesFlexBoxLayoutManager = (LinesFlexBoxLayoutManager) mVar2;
            int n02 = linesFlexBoxLayoutManager.n0();
            if (n02 > 0) {
                if (z10) {
                    i11 = searchHotFragment.historyExpandLine;
                } else {
                    i11 = searchHotFragment.historyCollapseLine;
                }
                linesFlexBoxLayoutManager.q0(i11);
                if (!z10 && n02 <= searchHotFragment.historyCollapseLine) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                int o02 = linesFlexBoxLayoutManager.o0() - 1;
                com.transsion.search.fragment.hot.adapter.d dVar = searchHotFragment.mSearchHistoryAdapter;
                if (dVar != null) {
                    dVar.W1(z11, z10, o02);
                }
                com.transsion.search.fragment.hot.adapter.d dVar2 = searchHotFragment.mSearchHistoryAdapter;
                if (dVar2 != null) {
                    dVar2.notifyDataSetChanged();
                }
                if (z11 && (cVar = (rq.c) searchHotFragment.getMViewBinding()) != null && (recyclerView = cVar.f63100g) != null) {
                    recyclerView.post(new k(linesFlexBoxLayoutManager, o02, searchHotFragment, z10));
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void expandHistoryLine$lambda$12$lambda$11(LinesFlexBoxLayoutManager linesFlexBoxLayoutManager, int i11, SearchHotFragment searchHotFragment, boolean z10) {
        com.transsion.search.fragment.hot.adapter.d dVar;
        if (linesFlexBoxLayoutManager.getChildCount() <= i11 && (dVar = searchHotFragment.mSearchHistoryAdapter) != null) {
            dVar.W1(true, z10, i11 - 1);
        }
        com.transsion.search.fragment.hot.adapter.d dVar2 = searchHotFragment.mSearchHistoryAdapter;
        if (dVar2 != null) {
            dVar2.notifyDataSetChanged();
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
        com.transsion.search.fragment.hot.adapter.f fVar = new com.transsion.search.fragment.hot.adapter.f(0, 1, (DefaultConstructorMarker) null);
        fVar.l(R$id.tv_keyword);
        fVar.s1(new i(this));
        this.everyOneSearchAdapter = fVar;
        rq.c cVar = (rq.c) getMViewBinding();
        if (cVar != null && (recyclerView = cVar.f63096c) != null) {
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
        Object obj;
        String str;
        String str2;
        HotSearchKeyWord hotSearchKeyWord;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        Fragment parentFragment = searchHotFragment.getParentFragment();
        if (parentFragment instanceof SearchSubjectFragment) {
            String str3 = null;
            try {
                Result.Companion companion = Result.Companion;
                com.transsion.search.fragment.hot.adapter.f fVar = searchHotFragment.everyOneSearchAdapter;
                if (fVar == null || (hotSearchKeyWord = (HotSearchKeyWord) fVar.getItem(i11)) == null) {
                    str2 = null;
                } else {
                    str2 = hotSearchKeyWord.getTitle();
                }
                obj = Result.m1constructorimpl(str2);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            if (!Result.m7isFailureimpl(obj)) {
                str3 = obj;
            }
            String str4 = str3;
            if (str4 != null) {
                ((SearchSubjectFragment) parentFragment).v0(str4, "hot", new j(searchHotFragment));
                d.a aVar = com.transsion.search.widget.d.f61074a;
                SearchViewModel searchViewModel = searchHotFragment.mSearchViewModel;
                if (searchViewModel == null || (str = searchViewModel.s()) == null) {
                    str = "mb_sug";
                }
                aVar.h(str4, i11, str);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit initEveryoneSearch$lambda$23$lambda$22$lambda$21(SearchHotFragment searchHotFragment, String str) {
        Intrinsics.h(str, "it");
        com.transsion.search.fragment.hot.adapter.d dVar = searchHotFragment.mSearchHistoryAdapter;
        if (dVar != null) {
            dVar.p(new com.transsion.search.fragment.hot.adapter.a(1, str));
        }
        return Unit.f74408a;
    }

    private final void initHistory() {
        String str;
        TextView textView;
        rq.c cVar = (rq.c) getMViewBinding();
        if (!(cVar == null || (textView = cVar.f63110q) == null)) {
            textView.setOnClickListener(new uq.e(this));
        }
        com.transsion.search.fragment.hot.adapter.d dVar = new com.transsion.search.fragment.hot.adapter.d();
        this.mSearchHistoryAdapter = dVar;
        SearchViewModel searchViewModel = this.mSearchViewModel;
        if (searchViewModel == null || (str = searchViewModel.s()) == null) {
            str = "mb_sug";
        }
        dVar.Y1(str);
        com.transsion.search.fragment.hot.adapter.d dVar2 = this.mSearchHistoryAdapter;
        if (dVar2 != null) {
            dVar2.l(R$id.search_history_text);
        }
        com.transsion.search.fragment.hot.adapter.d dVar3 = this.mSearchHistoryAdapter;
        if (dVar3 != null) {
            dVar3.s1(new uq.f(this));
        }
        loadHistoryData();
    }

    /* access modifiers changed from: private */
    public static final void initHistory$lambda$10(SearchHotFragment searchHotFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Object obj;
        String str;
        String str2;
        com.transsion.search.fragment.hot.adapter.a aVar;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        Fragment parentFragment = searchHotFragment.getParentFragment();
        if (parentFragment instanceof SearchSubjectFragment) {
            String str3 = null;
            try {
                Result.Companion companion = Result.Companion;
                com.transsion.search.fragment.hot.adapter.d dVar = searchHotFragment.mSearchHistoryAdapter;
                if (dVar == null || (aVar = (com.transsion.search.fragment.hot.adapter.a) dVar.getItem(i11)) == null) {
                    str2 = null;
                } else {
                    str2 = aVar.a();
                }
                obj = Result.m1constructorimpl(str2);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            if (!Result.m7isFailureimpl(obj)) {
                str3 = obj;
            }
            String str4 = str3;
            if (str4 != null) {
                ((SearchSubjectFragment) parentFragment).v0(str4, ShortTVHistoryView.TYPE_HISTORY, new uq.h(searchHotFragment));
                d.a aVar2 = com.transsion.search.widget.d.f61074a;
                SearchViewModel searchViewModel = searchHotFragment.mSearchViewModel;
                if (searchViewModel == null || (str = searchViewModel.s()) == null) {
                    str = "mb_sug";
                }
                aVar2.f(str4, i11, str);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit initHistory$lambda$10$lambda$9(SearchHotFragment searchHotFragment, String str) {
        Intrinsics.h(str, "it");
        com.transsion.search.fragment.hot.adapter.d dVar = searchHotFragment.mSearchHistoryAdapter;
        if (dVar != null) {
            dVar.p(new com.transsion.search.fragment.hot.adapter.a(1, str));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void initHistory$lambda$7(SearchHotFragment searchHotFragment, View view) {
        searchHotFragment.clearTipsDialog();
        Context context = view.getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type android.app.Activity");
        if (KeyboardUtils.g((Activity) context)) {
            Context context2 = view.getContext();
            Intrinsics.f(context2, "null cannot be cast to non-null type android.app.Activity");
            KeyboardUtils.d((Activity) context2);
        }
    }

    private final void initHotWordWithData(HotSubjectEntity hotSubjectEntity) {
        ConstraintLayout constraintLayout;
        int i11;
        RecyclerView recyclerView;
        List<HotSearchKeyWord> everyoneSearch;
        List<HotSearchKeyWord> everyoneSearch2;
        rq.c cVar = (rq.c) getMViewBinding();
        if (cVar != null && (constraintLayout = cVar.f63101h) != null) {
            if (hotSubjectEntity == null || (everyoneSearch2 = hotSubjectEntity.getEveryoneSearch()) == null) {
                i11 = 0;
            } else {
                i11 = everyoneSearch2.size();
            }
            if (i11 > 0) {
                jg.c.k(constraintLayout);
                ArrayList arrayList = new ArrayList();
                if (!(hotSubjectEntity == null || (everyoneSearch = hotSubjectEntity.getEveryoneSearch()) == null)) {
                    for (HotSearchKeyWord hotSearchKeyWord : everyoneSearch) {
                        if (!Intrinsics.c(hotSearchKeyWord.getTitle(), this.hotSearchWord)) {
                            arrayList.add(hotSearchKeyWord);
                        }
                    }
                }
                com.transsion.search.fragment.hot.adapter.f fVar = this.everyOneSearchAdapter;
                if (fVar != null) {
                    fVar.n1(arrayList);
                }
                rq.c cVar2 = (rq.c) getMViewBinding();
                if (cVar2 != null && (recyclerView = cVar2.f63096c) != null) {
                    recyclerView.post(new uq.d(this, arrayList));
                    return;
                }
                return;
            }
            jg.c.g(constraintLayout);
        }
    }

    /* access modifiers changed from: private */
    public static final void initHotWordWithData$lambda$19$lambda$18(SearchHotFragment searchHotFragment, List list) {
        RecyclerView.m mVar;
        String str;
        RecyclerView recyclerView;
        rq.c cVar = (rq.c) searchHotFragment.getMViewBinding();
        if (cVar == null || (recyclerView = cVar.f63096c) == null) {
            mVar = null;
        } else {
            mVar = recyclerView.getLayoutManager();
        }
        if (mVar instanceof LinesFlexBoxLayoutManager) {
            int o02 = ((LinesFlexBoxLayoutManager) mVar).o0();
            for (int i11 = 0; i11 < o02; i11++) {
                if (i11 < list.size()) {
                    d.a aVar = com.transsion.search.widget.d.f61074a;
                    String title = ((HotSearchKeyWord) list.get(i11)).getTitle();
                    SearchViewModel searchViewModel = searchHotFragment.mSearchViewModel;
                    if (searchViewModel == null || (str = searchViewModel.s()) == null) {
                        str = "mb_sug";
                    }
                    aVar.g(title, i11, str);
                }
            }
        }
    }

    private final void initRankWithData(HotSubjectEntity hotSubjectEntity) {
        List<HotRankItem> list;
        RelativeLayout relativeLayout;
        ViewPager2 viewPager2;
        RecyclerView.Adapter adapter;
        MagicIndicator magicIndicator;
        h00.a navigator;
        RelativeLayout relativeLayout2;
        if (hotSubjectEntity != null) {
            list = hotSubjectEntity.getHot();
        } else {
            list = null;
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            rq.c cVar = (rq.c) getMViewBinding();
            if (cVar != null && (relativeLayout = cVar.f63107n) != null) {
                jg.c.h(relativeLayout);
                return;
            }
            return;
        }
        rq.c cVar2 = (rq.c) getMViewBinding();
        if (!(cVar2 == null || (relativeLayout2 = cVar2.f63107n) == null)) {
            jg.c.k(relativeLayout2);
        }
        this.mHotSubjectEntity = hotSubjectEntity;
        rq.c cVar3 = (rq.c) getMViewBinding();
        if (!(cVar3 == null || (magicIndicator = cVar3.f63105l) == null || (navigator = magicIndicator.getNavigator()) == null)) {
            navigator.notifyDataSetChanged();
        }
        rq.c cVar4 = (rq.c) getMViewBinding();
        if (cVar4 != null && (viewPager2 = cVar4.f63108o) != null && (adapter = viewPager2.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
    }

    /* access modifiers changed from: private */
    public static final void initView$lambda$2(SearchHotFragment searchHotFragment, NestedScrollView nestedScrollView, int i11, int i12, int i13, int i14) {
        NestedScrollView nestedScrollView2;
        Intrinsics.h(nestedScrollView, "<unused var>");
        FragmentActivity activity = searchHotFragment.getActivity();
        if (activity != null && KeyboardUtils.g(activity)) {
            rq.c cVar = (rq.c) searchHotFragment.getMViewBinding();
            if (cVar != null) {
                nestedScrollView2 = cVar.f63109p;
            } else {
                nestedScrollView2 = null;
            }
            o.a(nestedScrollView2);
        }
    }

    private final void initViewModel() {
        HashMap g11;
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        SearchViewModel searchViewModel = (SearchViewModel) new v0((y0) requireActivity).a(SearchViewModel.class);
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            String str = (String) g11.put("sug_source", searchViewModel.s());
        }
        searchViewModel.l().j(this, new h(new uq.c(this)));
        this.mSearchViewModel = searchViewModel;
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$6$lambda$5(SearchHotFragment searchHotFragment, HotSubjectEntity hotSubjectEntity) {
        View view;
        ProgressBar progressBar;
        rq.c cVar = (rq.c) searchHotFragment.getMViewBinding();
        if (!(cVar == null || (progressBar = cVar.f63098e) == null)) {
            progressBar.setVisibility(8);
        }
        rq.c cVar2 = (rq.c) searchHotFragment.getMViewBinding();
        if (!(cVar2 == null || (view = cVar2.f63104k) == null)) {
            view.setVisibility(0);
        }
        SearchHotAdHelper searchHotAdHelper = searchHotFragment.adHelper;
        if (searchHotAdHelper != null) {
            searchHotAdHelper.y(new uq.a(searchHotFragment));
        }
        hj.b logViewConfig = searchHotFragment.getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        searchHotFragment.initHotWordWithData(hotSubjectEntity);
        searchHotFragment.initRankWithData(hotSubjectEntity);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$6$lambda$5$lambda$4(SearchHotFragment searchHotFragment, boolean z10) {
        rq.c cVar;
        CardView cardView;
        if (!(!z10 || (cVar = (rq.c) searchHotFragment.getMViewBinding()) == null || (cardView = cVar.f63097d) == null)) {
            jg.c.k(cardView);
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
        rq.c cVar = (rq.c) getMViewBinding();
        if (!(cVar == null || (magicIndicator = cVar.f63105l) == null)) {
            CommonNavigator commonNavigator = new CommonNavigator(requireContext());
            commonNavigator.setAdapter(new d(this));
            magicIndicator.setNavigator(commonNavigator);
        }
        rq.c cVar2 = (rq.c) getMViewBinding();
        if (!(cVar2 == null || (viewPager25 = cVar2.f63108o) == null)) {
            viewPager25.setAdapter(new e(this));
        }
        rq.c cVar3 = (rq.c) getMViewBinding();
        if (!(cVar3 == null || (viewPager24 = cVar3.f63108o) == null)) {
            viewPager24.setLayerType(2, (Paint) null);
        }
        rq.c cVar4 = (rq.c) getMViewBinding();
        if (!(cVar4 == null || (viewPager23 = cVar4.f63108o) == null)) {
            viewPager23.setPageTransformer(new b(0, 1, (DefaultConstructorMarker) null));
        }
        rq.c cVar5 = (rq.c) getMViewBinding();
        if (!(cVar5 == null || (viewPager22 = cVar5.f63108o) == null)) {
            viewPager22.setOffscreenPageLimit(1);
        }
        rq.c cVar6 = (rq.c) getMViewBinding();
        if (cVar6 != null && (viewPager2 = cVar6.f63108o) != null) {
            viewPager2.registerOnPageChangeCallback(new f(this));
        }
    }

    private final void loadHistoryData() {
        SearchManager.f33514f.a().m(3, new g(this));
        if (getParentFragment() instanceof SearchSubjectFragment) {
            Fragment parentFragment = getParentFragment();
            Intrinsics.f(parentFragment, "null cannot be cast to non-null type com.transsion.search.fragment.SearchSubjectFragment");
            ((SearchSubjectFragment) parentFragment).N0();
        }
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
            com.transsion.search.fragment.hot.adapter.d dVar = this.mSearchHistoryAdapter;
            if (dVar != null) {
                dVar.V1(new m(this));
            }
            rq.c cVar = (rq.c) getMViewBinding();
            if (!(cVar == null || (recyclerView4 = cVar.f63100g) == null)) {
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
            rq.c cVar2 = (rq.c) getMViewBinding();
            if (!(cVar2 == null || (recyclerView3 = cVar2.f63100g) == null)) {
                recyclerView3.setAdapter(this.mSearchHistoryAdapter);
            }
            rq.c cVar3 = (rq.c) getMViewBinding();
            if (!(cVar3 == null || (recyclerView2 = cVar3.f63100g) == null)) {
                recyclerView2.setItemAnimator((RecyclerView.j) null);
            }
            Iterable<String> iterable = this.mHistoryList;
            ArrayList arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
            for (String aVar : iterable) {
                arrayList.add(new com.transsion.search.fragment.hot.adapter.a(1, aVar));
            }
            List U0 = CollectionsKt.U0(arrayList);
            com.transsion.search.fragment.hot.adapter.d dVar2 = this.mSearchHistoryAdapter;
            if (dVar2 != null) {
                dVar2.q1(U0);
            }
            rq.c cVar4 = (rq.c) getMViewBinding();
            if (cVar4 != null && (recyclerView = cVar4.f63100g) != null) {
                recyclerView.post(new uq.b(this));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit showHistoryList$lambda$13(SearchHotFragment searchHotFragment) {
        RecyclerView recyclerView;
        boolean z10 = !searchHotFragment.expand;
        searchHotFragment.expand = z10;
        searchHotFragment.expandHistoryLine(z10);
        rq.c cVar = (rq.c) searchHotFragment.getMViewBinding();
        if (cVar != null) {
            recyclerView = cVar.f63100g;
        } else {
            recyclerView = null;
        }
        o.a(recyclerView);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void showHistoryList$lambda$16(SearchHotFragment searchHotFragment) {
        searchHotFragment.expandHistoryLine(searchHotFragment.expand);
    }

    public final void addHistoryWord(String str) {
        Intrinsics.h(str, "keyword");
        if (!this.mHistoryList.contains(str)) {
            SearchManager.f33514f.a().g(str);
            this.mHistoryList.add(0, str);
            if (this.mHistoryList.size() > 30) {
                List<String> list = this.mHistoryList;
                list.remove(list.size() - 1);
            }
        }
    }

    public void initView(View view, Bundle bundle) {
        NestedScrollView nestedScrollView;
        SearchHotAdContainerView searchHotAdContainerView;
        SearchHotAdHelper searchHotAdHelper;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        initViewModel();
        initHistory();
        initEveryoneSearch();
        initViewPager();
        this.adHelper = new SearchHotAdHelper(v.a(this));
        rq.c cVar = (rq.c) getMViewBinding();
        if (!(cVar == null || (searchHotAdContainerView = cVar.f63095b) == null || (searchHotAdHelper = this.adHelper) == null)) {
            searchHotAdHelper.m(searchHotAdContainerView);
        }
        rq.c cVar2 = (rq.c) getMViewBinding();
        if (cVar2 != null && (nestedScrollView = cVar2.f63109p) != null) {
            nestedScrollView.setOnScrollChangeListener(new l(this));
        }
    }

    public void lazyLoadData() {
        View view;
        ProgressBar progressBar;
        SearchViewModel searchViewModel = this.mSearchViewModel;
        if (searchViewModel != null) {
            searchViewModel.k();
        }
        rq.c cVar = (rq.c) getMViewBinding();
        if (!(cVar == null || (progressBar = cVar.f63098e) == null)) {
            progressBar.setVisibility(0);
        }
        rq.c cVar2 = (rq.c) getMViewBinding();
        if (cVar2 != null && (view = cVar2.f63104k) != null) {
            view.setVisibility(4);
        }
    }

    public hj.b newLogViewConfig() {
        hj.b bVar = new hj.b(PAGE_NAME, false, 2, (DefaultConstructorMarker) null);
        bVar.l(true);
        bVar.g().put("search_id", BaseSearchMainFragment.Companion.a());
        return bVar;
    }

    public final void onConnected() {
        if (this.mHotSubjectEntity == null) {
            lazyLoadData();
        }
    }

    public void onDestroyView() {
        RecyclerView recyclerView;
        super.onDestroyView();
        rq.c cVar = (rq.c) getMViewBinding();
        if (!(cVar == null || (recyclerView = cVar.f63100g) == null)) {
            recyclerView.setAdapter((RecyclerView.Adapter) null);
        }
        this.mSearchHistoryAdapter = null;
        SearchHotAdHelper searchHotAdHelper = this.adHelper;
        if (searchHotAdHelper != null) {
            searchHotAdHelper.p();
        }
        this.adHelper = null;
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
        String str;
        RecyclerView recyclerView;
        ConstraintLayout constraintLayout;
        Intrinsics.h(tRDialog, "dialog");
        if (TextUtils.equals(tRDialog.getTag(), "clear_tips")) {
            SearchManager.f33514f.a().j();
            this.mHistoryList.clear();
            rq.c cVar = (rq.c) getMViewBinding();
            if (!(cVar == null || (constraintLayout = cVar.f63099f) == null)) {
                constraintLayout.setVisibility(8);
            }
            com.transsion.search.fragment.hot.adapter.d dVar = this.mSearchHistoryAdapter;
            if (dVar != null) {
                dVar.q1(new ArrayList());
            }
            rq.c cVar2 = (rq.c) getMViewBinding();
            if (cVar2 == null || (recyclerView = cVar2.f63100g) == null) {
                mVar = null;
            } else {
                mVar = recyclerView.getLayoutManager();
            }
            Intrinsics.f(mVar, "null cannot be cast to non-null type com.transsion.search.widget.LinesFlexBoxLayoutManager");
            ((LinesFlexBoxLayoutManager) mVar).p0();
            this.expand = false;
            expandHistoryLine(false);
            d.a aVar = com.transsion.search.widget.d.f61074a;
            SearchViewModel searchViewModel = this.mSearchViewModel;
            if (searchViewModel == null || (str = searchViewModel.s()) == null) {
                str = "mb_sug";
            }
            aVar.c(str);
        }
    }

    public rq.c getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        rq.c c11 = rq.c.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    /* compiled from: source */
    public static final class c extends com.transsion.baseui.util.f {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ SearchHotFragment f60865e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f60866f;

        c(SearchHotFragment searchHotFragment, int i11) {
            this.f60865e = searchHotFragment;
            this.f60866f = i11;
        }

        public void d(View view) {
            MagicIndicator magicIndicator;
            ViewPager2 viewPager2;
            rq.c cVar = (rq.c) this.f60865e.getMViewBinding();
            if (!(cVar == null || (viewPager2 = cVar.f63108o) == null)) {
                viewPager2.setCurrentItem(this.f60866f, false);
            }
            rq.c cVar2 = (rq.c) this.f60865e.getMViewBinding();
            if (cVar2 != null && (magicIndicator = cVar2.f63105l) != null) {
                magicIndicator.onPageScrolled(this.f60866f, 0.0f, 0);
            }
        }

        public void c(View view) {
        }
    }
}
