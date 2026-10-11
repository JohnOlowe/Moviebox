package com.transsion.postdetail.shorttv;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.baseui.widget.BaseLoadMoreView;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.ShortTVRespData;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.shorttv.adapter.ShortTVTrendingAdapter;
import com.transsion.postdetail.shorttv.viewmodel.ShortTVContentViewModel;
import com.transsion.postdetail.shorttv.widget.ShortTVDiscoverHeaderView;
import com.transsnet.downloader.DownloadManagerApi;
import java.util.List;
import kotlin.Deprecated;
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
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u001f\u0010\n\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u001d\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u0013J\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\r\u0010 \u001a\u00020\u0011¢\u0006\u0004\b \u0010\u0013J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004R\u001b\u0010'\u001a\u00020\"8BX\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R$\u00102\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001b\u00107\u001a\u0002038BX\u0002¢\u0006\f\n\u0004\b4\u0010$\u001a\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006>"}, d2 = {"Lcom/transsion/postdetail/shorttv/ShortTVFavoriteFragment;", "Lcom/transsion/baseui/fragment/BaseListFragment;", "Lcom/transsion/moviedetailapi/bean/Subject;", "<init>", "()V", "", "V0", "subject", "", "isDownloadView", "g1", "(Lcom/transsion/moviedetailapi/bean/Subject;Z)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "W0", "(Landroidx/recyclerview/widget/RecyclerView;)V", "e1", "", "getPageName", "()Ljava/lang/String;", "onResume", "initViewData", "s0", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "m0", "()Lcom/chad/library/adapter/base/BaseQuickAdapter;", "G0", "loadMore", "lazyLoadData", "getPageStateLayoutTitle", "initViewModel", "a1", "retryLoadData", "Lcom/transsion/postdetail/shorttv/viewmodel/ShortTVContentViewModel;", "b", "Lkotlin/Lazy;", "c1", "()Lcom/transsion/postdetail/shorttv/viewmodel/ShortTVContentViewModel;", "mViewModel", "c", "Ljava/lang/String;", "mPageNum", "Lcom/transsion/postdetail/shorttv/adapter/ShortTVTrendingAdapter;", "d", "Lcom/transsion/postdetail/shorttv/adapter/ShortTVTrendingAdapter;", "b1", "()Lcom/transsion/postdetail/shorttv/adapter/ShortTVTrendingAdapter;", "setListAdapter", "(Lcom/transsion/postdetail/shorttv/adapter/ShortTVTrendingAdapter;)V", "listAdapter", "Lcom/transsion/postdetail/shorttv/j;", "e", "d1", "()Lcom/transsion/postdetail/shorttv/j;", "recReport", "Lsj/b;", "f", "Lsj/b;", "exposureHelper", "g", "a", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
/* compiled from: source */
public final class ShortTVFavoriteFragment extends BaseListFragment<Subject> {

    /* renamed from: g  reason: collision with root package name */
    public static final a f58041g = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f58042b = FragmentViewModelLazyKt.a(this, Reflection.b(ShortTVContentViewModel.class), new ShortTVFavoriteFragment$special$$inlined$activityViewModels$default$1(this), new ShortTVFavoriteFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: c  reason: collision with root package name */
    private String f58043c;

    /* renamed from: d  reason: collision with root package name */
    private ShortTVTrendingAdapter f58044d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f58045e = LazyKt.b(new d());

    /* renamed from: f  reason: collision with root package name */
    private final sj.b f58046f = new sj.b(0.6f, new d(this), false, 4, (DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVFavoriteFragment f58047a;

        b(ShortTVFavoriteFragment shortTVFavoriteFragment) {
            this.f58047a = shortTVFavoriteFragment;
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.h(recyclerView, "recyclerView");
            if (i12 > 0) {
                this.f58047a.W0(recyclerView);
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
    public static final class d implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ShortTVFavoriteFragment f58048a;

        d(ShortTVFavoriteFragment shortTVFavoriteFragment) {
            this.f58048a = shortTVFavoriteFragment;
        }

        public void a(int i11, long j11, View view) {
            int i12;
            Subject subject;
            List<Object> data;
            List<Object> data2;
            ShortTVTrendingAdapter b12 = this.f58048a.b1();
            if (b12 == null || (data2 = b12.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data2.size();
            }
            if (i12 > i11) {
                ShortTVTrendingAdapter b13 = this.f58048a.b1();
                if (b13 == null || (data = b13.getData()) == null) {
                    subject = null;
                } else {
                    subject = (Subject) data.get(i11);
                }
                Subject subject2 = subject;
                if (subject2 != null) {
                    this.f58048a.d1().a(this.f58048a.getPageName(), subject2, i11, j11, this.f58048a.a1());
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
        private final /* synthetic */ Function1 f58049a;

        f(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58049a = function1;
        }

        public final Function a() {
            return this.f58049a;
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
            this.f58049a.invoke(obj);
        }
    }

    private final void V0() {
        RecyclerView recyclerView;
        bk.b bVar = (bk.b) getMViewBinding();
        if (bVar != null && (recyclerView = bVar.f50317d) != null) {
            recyclerView.addOnScrollListener(new b(this));
        }
    }

    /* access modifiers changed from: private */
    public final void W0(RecyclerView recyclerView) {
        RecyclerView.m mVar;
        ShortTVTrendingAdapter shortTVTrendingAdapter;
        LinearLayout Z;
        if (recyclerView != null) {
            mVar = recyclerView.getLayoutManager();
        } else {
            mVar = null;
        }
        if ((mVar instanceof LinearLayoutManager) && ((LinearLayoutManager) mVar).findFirstVisibleItemPosition() == 0 && (shortTVTrendingAdapter = this.f58044d) != null && (Z = shortTVTrendingAdapter.Z()) != null) {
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
    public static final void X0(ShortTVFavoriteFragment shortTVFavoriteFragment) {
        shortTVFavoriteFragment.loadMore();
    }

    /* access modifiers changed from: private */
    public static final void Y0(ShortTVFavoriteFragment shortTVFavoriteFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof Subject) {
            Subject subject = (Subject) item;
            shortTVFavoriteFragment.d1().b(shortTVFavoriteFragment.getPageName(), subject, i11, shortTVFavoriteFragment.a1());
            shortTVFavoriteFragment.g1(subject, false);
        }
    }

    /* access modifiers changed from: private */
    public static final void Z0(ShortTVFavoriteFragment shortTVFavoriteFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof Subject) {
            Subject subject = (Subject) item;
            shortTVFavoriteFragment.d1().b(shortTVFavoriteFragment.getPageName(), subject, i11, shortTVFavoriteFragment.a1());
            shortTVFavoriteFragment.g1(subject, true);
        }
    }

    private final ShortTVContentViewModel c1() {
        return (ShortTVContentViewModel) this.f58042b.getValue();
    }

    /* access modifiers changed from: private */
    public final j d1() {
        return (j) this.f58045e.getValue();
    }

    private final void e1() {
        RecyclerView recyclerView;
        bk.b bVar = (bk.b) getMViewBinding();
        if (bVar != null && (recyclerView = bVar.f50317d) != null) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(this.f58044d);
            recyclerView.addOnScrollListener(this.f58046f);
            V0();
            recyclerView.addItemDecoration(new e());
        }
    }

    /* access modifiers changed from: private */
    public static final Unit f1(ShortTVFavoriteFragment shortTVFavoriteFragment, ShortTVRespData shortTVRespData) {
        Pager pager;
        List<Subject> items;
        if (shortTVRespData == null || (items = shortTVRespData.getItems()) == null) {
            shortTVFavoriteFragment.N0();
        } else if (shortTVFavoriteFragment.A0() || Intrinsics.c(shortTVFavoriteFragment.f58043c, "1")) {
            shortTVFavoriteFragment.I0(false);
            if (items.isEmpty()) {
                BaseListFragment.K0(shortTVFavoriteFragment, (View) null, 1, (Object) null);
            } else {
                BaseQuickAdapter p02 = shortTVFavoriteFragment.p0();
                if (p02 != null) {
                    p02.n1(items);
                }
            }
        } else {
            BaseQuickAdapter p03 = shortTVFavoriteFragment.p0();
            if (p03 != null) {
                p03.q(items);
            }
        }
        if (!(shortTVRespData == null || (pager = shortTVRespData.getPager()) == null)) {
            if (Intrinsics.c(pager.getHasMore(), Boolean.TRUE)) {
                shortTVFavoriteFragment.f58043c = pager.getNextPage();
                shortTVFavoriteFragment.B0();
            } else {
                BaseListFragment.D0(shortTVFavoriteFragment, false, 1, (Object) null);
            }
        }
        return Unit.f74408a;
    }

    private final void g1(Subject subject, boolean z10) {
        Context context = getContext();
        if (context != null) {
            DownloadManagerApi.e0(DownloadManagerApi.f2153j.a(), (FragmentActivity) context, getPageName(), "", subject.getOps(), "download_subject", z10, subject, (String) null, (Boolean) null, 384, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final j h1() {
        return new j();
    }

    public void G0() {
        I0(true);
        this.f58043c = "1";
        lazyLoadData();
    }

    public final String a1() {
        return "favorite";
    }

    public final ShortTVTrendingAdapter b1() {
        return this.f58044d;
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

    public void initViewData() {
        super.initViewData();
        e1();
        I0(true);
    }

    public void initViewModel() {
        c1().h().j(this, new f(new e(this)));
    }

    public void lazyLoadData() {
        String str = "1";
        boolean c11 = Intrinsics.c(this.f58043c, str);
        ShortTVContentViewModel c12 = c1();
        String str2 = this.f58043c;
        if (str2 != null) {
            str = str2;
        }
        c12.l(str, 8, c11);
    }

    public void loadMore() {
        lazyLoadData();
    }

    public BaseQuickAdapter m0() {
        ShortTVTrendingAdapter shortTVTrendingAdapter = new ShortTVTrendingAdapter(getPageName(), true);
        shortTVTrendingAdapter.h0().C(new BaseLoadMoreView());
        shortTVTrendingAdapter.h0().z(true);
        shortTVTrendingAdapter.h0().y(true);
        shortTVTrendingAdapter.h0().E(3);
        shortTVTrendingAdapter.h0().D(new f(this));
        shortTVTrendingAdapter.R0(new c());
        shortTVTrendingAdapter.w1(new g(this));
        shortTVTrendingAdapter.l(R$id.btn_download);
        shortTVTrendingAdapter.s1(new h(this));
        this.f58044d = shortTVTrendingAdapter;
        return shortTVTrendingAdapter;
    }

    public void onResume() {
        super.onResume();
        G0();
    }

    public void retryLoadData() {
        lazyLoadData();
    }

    public String s0() {
        String string;
        Context context = getContext();
        if (context == null || (string = context.getString(R$string.short_tv_my_list)) == null) {
            return "";
        }
        return string;
    }
}
