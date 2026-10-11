package com.transsion.shorttv_pugc.ui.fragment;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv_pugc.base.fragment.BaseListFragment;
import com.transsion.shorttv_pugc.base.widget.BaseLoadMoreView;
import com.transsion.shorttv_pugc.base.widget.NpaLinearLayoutManager;
import com.transsion.shorttv_pugc.bean.Pager;
import com.transsion.shorttv_pugc.bean.ShortTVRespData;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.ui.adapter.ShortTVTrendingAdapter;
import com.transsion.shorttv_pugc.ui.widget.ShortTVDiscoverHeaderView;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u001f\u0010\n\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u001d\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001f\u0010\u0013J\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\r\u0010!\u001a\u00020\u0011¢\u0006\u0004\b!\u0010\u0013J\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0004R\u001b\u0010(\u001a\u00020#8BX\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R$\u00103\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001b\u00108\u001a\u0002048BX\u0002¢\u0006\f\n\u0004\b5\u0010%\u001a\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/fragment/ShortTVFavoriteFragment;", "Lcom/transsion/shorttv_pugc/base/fragment/BaseListFragment;", "Lcom/transsion/shorttv_pugc/bean/Subject;", "<init>", "()V", "", "L0", "subject", "", "isDownloadView", "X0", "(Lcom/transsion/shorttv_pugc/bean/Subject;Z)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "M0", "(Landroidx/recyclerview/widget/RecyclerView;)V", "U0", "", "getPageName", "()Ljava/lang/String;", "onResume", "initViewData", "initListener", "m0", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "i0", "()Lcom/chad/library/adapter/base/BaseQuickAdapter;", "y0", "loadMore", "lazyLoadData", "getPageStateLayoutTitle", "initViewModel", "Q0", "retryLoadData", "Lcom/transsion/shorttv_pugc/viewmodel/ShortTvViewModel;", "n", "Lkotlin/Lazy;", "S0", "()Lcom/transsion/shorttv_pugc/viewmodel/ShortTvViewModel;", "mViewModel", "o", "Ljava/lang/String;", "mPageNum", "Lcom/transsion/shorttv_pugc/ui/adapter/ShortTVTrendingAdapter;", "p", "Lcom/transsion/shorttv_pugc/ui/adapter/ShortTVTrendingAdapter;", "R0", "()Lcom/transsion/shorttv_pugc/ui/adapter/ShortTVTrendingAdapter;", "setListAdapter", "(Lcom/transsion/shorttv_pugc/ui/adapter/ShortTVTrendingAdapter;)V", "listAdapter", "Lut/b;", "q", "T0", "()Lut/b;", "recReport", "Lbt/b;", "r", "Lbt/b;", "exposureHelper", "s", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTVFavoriteFragment extends BaseListFragment<Subject> {

    /* renamed from: s  reason: collision with root package name */
    public static final a f66357s = new a((DefaultConstructorMarker) null);

    /* renamed from: n  reason: collision with root package name */
    private final Lazy f66358n = FragmentViewModelLazyKt.a(this, Reflection.b(ShortTvViewModel.class), new ShortTVFavoriteFragment$special$$inlined$activityViewModels$default$1(this), new ShortTVFavoriteFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: o  reason: collision with root package name */
    private String f66359o;

    /* renamed from: p  reason: collision with root package name */
    private ShortTVTrendingAdapter f66360p;

    /* renamed from: q  reason: collision with root package name */
    private final Lazy f66361q = LazyKt.b(new n());

    /* renamed from: r  reason: collision with root package name */
    private final bt.b f66362r = new bt.b(0.6f, new d(this), false, 4, (DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ShortTVFavoriteFragment a() {
            return new ShortTVFavoriteFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVFavoriteFragment f66363a;

        b(ShortTVFavoriteFragment shortTVFavoriteFragment) {
            this.f66363a = shortTVFavoriteFragment;
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.h(recyclerView, "recyclerView");
            if (i12 > 0) {
                this.f66363a.M0(recyclerView);
            }
        }
    }

    /* compiled from: source */
    public static final class c extends DiffUtil.e {
        c() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(Subject subject, Subject subject2) {
            Intrinsics.h(subject, "oldItem");
            Intrinsics.h(subject2, "newItem");
            return Intrinsics.c(subject.getSubjectId(), subject2.getSubjectId());
        }

        /* renamed from: b */
        public boolean areItemsTheSame(Subject subject, Subject subject2) {
            Intrinsics.h(subject, "oldItem");
            Intrinsics.h(subject2, "newItem");
            if (subject.hashCode() == subject2.hashCode()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: source */
    public static final class d implements bt.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVFavoriteFragment f66364a;

        d(ShortTVFavoriteFragment shortTVFavoriteFragment) {
            this.f66364a = shortTVFavoriteFragment;
        }

        public void a(int i11, long j11, View view) {
            int i12;
            Subject subject;
            List<Object> data;
            List<Object> data2;
            ShortTVTrendingAdapter R0 = this.f66364a.R0();
            if (R0 == null || (data2 = R0.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data2.size();
            }
            if (i12 > i11) {
                ShortTVTrendingAdapter R02 = this.f66364a.R0();
                if (R02 == null || (data = R02.getData()) == null) {
                    subject = null;
                } else {
                    subject = (Subject) data.get(i11);
                }
                Subject subject2 = subject;
                if (subject2 != null) {
                    this.f66364a.T0().a(this.f66364a.getPageName(), subject2, i11, j11, this.f66364a.Q0());
                }
            }
        }
    }

    /* compiled from: source */
    public static final class e extends RecyclerView.l {
        e() {
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            super.getItemOffsets(rect, view, recyclerView, yVar);
            if (recyclerView.getAdapter() != null) {
                rect.top = a0.a(16.0f);
            }
        }
    }

    /* compiled from: source */
    static final class f implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f66365a;

        f(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f66365a = function1;
        }

        public final Function a() {
            return this.f66365a;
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
            this.f66365a.invoke(obj);
        }
    }

    private final void L0() {
        RecyclerView recyclerView;
        ms.b bVar = (ms.b) getMViewBinding();
        if (bVar != null && (recyclerView = bVar.f75711e) != null) {
            recyclerView.addOnScrollListener(new b(this));
        }
    }

    /* access modifiers changed from: private */
    public final void M0(RecyclerView recyclerView) {
        RecyclerView.m mVar;
        ShortTVTrendingAdapter shortTVTrendingAdapter;
        LinearLayout Z;
        if (recyclerView != null) {
            mVar = recyclerView.getLayoutManager();
        } else {
            mVar = null;
        }
        if ((mVar instanceof LinearLayoutManager) && ((LinearLayoutManager) mVar).findFirstVisibleItemPosition() == 0 && (shortTVTrendingAdapter = this.f66360p) != null && (Z = shortTVTrendingAdapter.Z()) != null) {
            int childCount = Z.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = Z.getChildAt(i11);
                if ((childAt instanceof ShortTVDiscoverHeaderView) && childAt.getVisibility() == 0) {
                    ((ShortTVDiscoverHeaderView) childAt).clearExposureCache();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void N0(ShortTVFavoriteFragment shortTVFavoriteFragment) {
        shortTVFavoriteFragment.loadMore();
    }

    /* access modifiers changed from: private */
    public static final void O0(ShortTVFavoriteFragment shortTVFavoriteFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof Subject) {
            Subject subject = (Subject) item;
            shortTVFavoriteFragment.T0().b(shortTVFavoriteFragment.getPageName(), subject, i11, shortTVFavoriteFragment.Q0());
            shortTVFavoriteFragment.X0(subject, false);
        }
    }

    /* access modifiers changed from: private */
    public static final void P0(ShortTVFavoriteFragment shortTVFavoriteFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof Subject) {
            Subject subject = (Subject) item;
            shortTVFavoriteFragment.T0().b(shortTVFavoriteFragment.getPageName(), subject, i11, shortTVFavoriteFragment.Q0());
            shortTVFavoriteFragment.X0(subject, true);
        }
    }

    private final ShortTvViewModel S0() {
        return (ShortTvViewModel) this.f66358n.getValue();
    }

    /* access modifiers changed from: private */
    public final ut.b T0() {
        return (ut.b) this.f66361q.getValue();
    }

    private final void U0() {
        RecyclerView recyclerView;
        ms.b bVar = (ms.b) getMViewBinding();
        if (bVar != null && (recyclerView = bVar.f75711e) != null) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(this.f66360p);
            recyclerView.addOnScrollListener(this.f66362r);
            L0();
            recyclerView.addItemDecoration(new e());
        }
    }

    /* access modifiers changed from: private */
    public static final void V0(ShortTVFavoriteFragment shortTVFavoriteFragment, View view) {
        FragmentActivity activity = shortTVFavoriteFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit W0(ShortTVFavoriteFragment shortTVFavoriteFragment, ShortTVRespData shortTVRespData) {
        Pager pager;
        List<Subject> items;
        if (shortTVRespData == null || (items = shortTVRespData.getItems()) == null) {
            shortTVFavoriteFragment.C0();
        } else if (shortTVFavoriteFragment.t0() || Intrinsics.c(shortTVFavoriteFragment.f66359o, "1")) {
            shortTVFavoriteFragment.z0(false);
            if (items.isEmpty()) {
                BaseListFragment.B0(shortTVFavoriteFragment, (View) null, 1, (Object) null);
            } else {
                BaseQuickAdapter k02 = shortTVFavoriteFragment.k0();
                if (k02 != null) {
                    k02.n1(items);
                }
            }
        } else {
            BaseQuickAdapter k03 = shortTVFavoriteFragment.k0();
            if (k03 != null) {
                k03.q(items);
            }
        }
        if (!(shortTVRespData == null || (pager = shortTVRespData.getPager()) == null)) {
            if (Intrinsics.c(pager.getHasMore(), Boolean.TRUE)) {
                shortTVFavoriteFragment.f66359o = pager.getNextPage();
                shortTVFavoriteFragment.u0();
            } else {
                BaseListFragment.w0(shortTVFavoriteFragment, false, 1, (Object) null);
            }
        }
        return Unit.f74408a;
    }

    private final void X0(Subject subject, boolean z10) {
        Context context = getContext();
        if (context != null) {
            qt.a.b(qt.a.f76776a, (FragmentActivity) context, getPageName(), subject.getOps(), "download_subject", z10, subject, (String) null, (Boolean) null, PsExtractor.AUDIO_STREAM, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final ut.b Y0() {
        return new ut.b();
    }

    public final String Q0() {
        return "favorite";
    }

    public final ShortTVTrendingAdapter R0() {
        return this.f66360p;
    }

    public final String getPageName() {
        return "minitv_favorite";
    }

    public String getPageStateLayoutTitle() {
        String string;
        Context context = getContext();
        if (context == null || (string = context.getString(R$string.short_tv_my_list)) == null) {
            return "";
        }
        return string;
    }

    public BaseQuickAdapter i0() {
        ShortTVTrendingAdapter shortTVTrendingAdapter = new ShortTVTrendingAdapter(getPageName(), true);
        shortTVTrendingAdapter.h0().C(new BaseLoadMoreView());
        shortTVTrendingAdapter.h0().z(true);
        shortTVTrendingAdapter.h0().y(true);
        shortTVTrendingAdapter.h0().E(3);
        shortTVTrendingAdapter.h0().D(new q(this));
        shortTVTrendingAdapter.R0(new c());
        shortTVTrendingAdapter.w1(new r(this));
        shortTVTrendingAdapter.l(R$id.btn_download);
        shortTVTrendingAdapter.s1(new s(this));
        this.f66360p = shortTVTrendingAdapter;
        return shortTVTrendingAdapter;
    }

    public void initListener() {
        AppCompatImageView appCompatImageView;
        super.initListener();
        ms.b bVar = (ms.b) getMViewBinding();
        if (bVar != null && (appCompatImageView = bVar.f75709c) != null) {
            appCompatImageView.setOnClickListener(new o(this));
        }
    }

    public void initViewData() {
        super.initViewData();
        U0();
        z0(true);
    }

    public void initViewModel() {
        S0().x().j(this, new f(new p(this)));
    }

    public void lazyLoadData() {
        Intrinsics.c(this.f66359o, "1");
    }

    public void loadMore() {
        lazyLoadData();
    }

    public String m0() {
        String string;
        Context context = getContext();
        if (context == null || (string = context.getString(R$string.short_tv_my_list)) == null) {
            return "";
        }
        return string;
    }

    public void onResume() {
        super.onResume();
        y0();
    }

    public void retryLoadData() {
        lazyLoadData();
    }

    public void y0() {
        z0(true);
        this.f66359o = "1";
        lazyLoadData();
    }
}
