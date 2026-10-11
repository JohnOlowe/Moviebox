package com.transsion.home.category.fragment;

import ak.k;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.RecyclerView;
import bg.c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.appbar.AppBarLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.home.R$id;
import com.transsion.home.bean.CategoryBean;
import com.transsion.home.category.CategoryActivity;
import com.transsion.home.category.adapter.e;
import com.transsion.home.category.fragment.a;
import com.transsion.home.viewmodel.CategoryViewModel;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.CategoryItemBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.LayoutStyle;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.ShortTVFavInfo;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubjectDl;
import com.transsion.moviedetailapi.bean.SubjectGameInfo;
import com.transsion.moviedetailapi.bean.Trailer;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import ej.f;
import fl.g;
import fl.h;
import fl.i;
import fl.j;
import gl.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import r6.f;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 Q2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0019\u0010\u0011\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010\u0004J\u0017\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001dH\u0016¢\u0006\u0004\b%\u0010\u001fJ!\u0010*\u001a\u00020\t2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010*\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010,\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\tH\u0016¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\b/\u0010\u0004J\u000f\u00100\u001a\u00020\tH\u0016¢\u0006\u0004\b0\u0010\u0004J\u000f\u00101\u001a\u00020\tH\u0016¢\u0006\u0004\b1\u0010\u0004J\u000f\u00103\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u0010\u0004R\u0016\u00109\u001a\u0002068\u0002@\u0002X.¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010?R\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u001b\u0010L\u001a\u00020G8BX\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006R"}, d2 = {"Lcom/transsion/home/category/fragment/CategoryFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lgl/l;", "<init>", "()V", "Lcom/transsion/moviedetailapi/bean/CategoryItemBean;", "categoryItemBean", "", "position", "", "z0", "(Lcom/transsion/moviedetailapi/bean/CategoryItemBean;I)V", "item", "D0", "reload", "Lcom/transsion/home/bean/CategoryBean;", "categoryBean", "O0", "(Lcom/transsion/home/bean/CategoryBean;)V", "loadMore", "loadData", "", "isExpand", "y0", "(Z)V", "Lcom/transsion/moviedetailapi/bean/Subject;", "C0", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "M0", "", "getPageName", "()Ljava/lang/String;", "initAd", "Landroid/view/LayoutInflater;", "inflater", "B0", "(Landroid/view/LayoutInflater;)Lgl/l;", "getPageStateLayoutTitle", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initViewData", "(Landroid/view/View;Landroid/os/Bundle;)V", "initViewModel", "loadDefaultData", "initListener", "retryLoadData", "onPause", "onDestroyView", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onDestroy", "Lcom/transsion/home/viewmodel/CategoryViewModel;", "a", "Lcom/transsion/home/viewmodel/CategoryViewModel;", "viewModel", "Lcom/transsion/home/category/adapter/e;", "b", "Lcom/transsion/home/category/adapter/e;", "mAdapter", "c", "Ljava/lang/String;", "categoryType", "d", "showType", "Lhl/b;", "e", "Lhl/b;", "mExposureHelper", "Lrl/b;", "f", "Lkotlin/Lazy;", "A0", "()Lrl/b;", "categoryDotHelper", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "g", "Lcom/transsion/ad/bidding/nativead/BiddingListManager;", "v3ListManager", "h", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class CategoryFragment extends PageStatusFragment<l> {

    /* renamed from: h  reason: collision with root package name */
    public static final a f53971h = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    public static final int f53972i = 8;

    /* renamed from: a  reason: collision with root package name */
    private CategoryViewModel f53973a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public e f53974b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public String f53975c;

    /* renamed from: d  reason: collision with root package name */
    private String f53976d;

    /* renamed from: e  reason: collision with root package name */
    private hl.b f53977e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f53978f = LazyKt.b(new g());

    /* renamed from: g  reason: collision with root package name */
    private BiddingListManager f53979g;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Fragment a(String str, String str2) {
            Bundle a11 = d.a();
            a11.putString("category_type", str);
            if (str2 == null) {
                str2 = "1";
            }
            a11.putString("showType", str2);
            CategoryFragment categoryFragment = new CategoryFragment();
            categoryFragment.setArguments(a11);
            return categoryFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements hl.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CategoryFragment f53980a;

        b(CategoryFragment categoryFragment) {
            this.f53980a = categoryFragment;
        }

        public void a(int i11, long j11, View view) {
            int i12;
            CategoryItemBean categoryItemBean;
            String str;
            String str2;
            Subject subject;
            Boolean hasResource;
            Subject subject2;
            Subject subject3;
            List<Object> data;
            e v02 = this.f53980a.f53974b;
            boolean z10 = false;
            if (v02 == null || (data = v02.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data.size();
            }
            if (i11 < i12) {
                e v03 = this.f53980a.f53974b;
                String str3 = null;
                if (v03 != null) {
                    categoryItemBean = (CategoryItemBean) v03.f0(i11);
                } else {
                    categoryItemBean = null;
                }
                rl.b t02 = this.f53980a.A0();
                String w02 = this.f53980a.getPageName();
                if (categoryItemBean == null || (subject3 = categoryItemBean.getSubject()) == null) {
                    str = null;
                } else {
                    str = subject3.getSubjectId();
                }
                if (categoryItemBean == null || (subject2 = categoryItemBean.getSubject()) == null) {
                    str2 = null;
                } else {
                    str2 = subject2.getOps();
                }
                Integer valueOf = Integer.valueOf(i11);
                if (categoryItemBean != null) {
                    str3 = categoryItemBean.getItemType();
                }
                String str4 = str3;
                if (!(categoryItemBean == null || (subject = categoryItemBean.getSubject()) == null || (hasResource = subject.getHasResource()) == null)) {
                    z10 = hasResource.booleanValue();
                }
                t02.a(w02, str, str2, valueOf, str4, z10, this.f53980a.f53975c);
            }
        }
    }

    /* access modifiers changed from: private */
    public final rl.b A0() {
        return (rl.b) this.f53978f.getValue();
    }

    private final void C0(Subject subject) {
        if (subject != null) {
            Navigator.x(TheRouter.c("/playvideo/detail").K("id", subject.getSubjectId()).F("season", subject.getSeason()).K("ops", a.a(subject, this.f53975c)), getContext(), (c) null, 2, (Object) null);
        }
    }

    private final void D0(CategoryItemBean categoryItemBean, int i11) {
        String str;
        Boolean hasResource;
        int i12;
        String str2;
        int i13;
        Integer subjectType;
        PlayUrl playUrl;
        String playUrl2;
        PlayUrl playUrl3;
        String playUrl4;
        Subject subject = categoryItemBean.getSubject();
        boolean z10 = false;
        String str3 = null;
        if (subject == null || !subject.isShortTV()) {
            Subject subject2 = categoryItemBean.getSubject();
            if (subject2 == null || !subject2.isJumpBrowser()) {
                Subject subject3 = categoryItemBean.getSubject();
                if (subject3 == null || !subject3.isJumpWebview()) {
                    Navigator c11 = TheRouter.c("/movie/detail");
                    Subject subject4 = categoryItemBean.getSubject();
                    if (subject4 == null || (subjectType = subject4.getSubjectType()) == null) {
                        i12 = SubjectType.MOVIE.getValue();
                    } else {
                        i12 = subjectType.intValue();
                    }
                    Navigator F = c11.F("subject_type", i12);
                    Subject subject5 = categoryItemBean.getSubject();
                    if (subject5 != null) {
                        str2 = subject5.getSubjectId();
                    } else {
                        str2 = null;
                    }
                    Navigator K = F.K("id", str2);
                    Subject subject6 = categoryItemBean.getSubject();
                    if (subject6 != null) {
                        i13 = subject6.getSeason();
                    } else {
                        i13 = 0;
                    }
                    Navigator.x(K.F("season", i13).K("ops", a.a(categoryItemBean.getSubject(), this.f53975c)), getContext(), (c) null, 2, (Object) null);
                } else {
                    Subject subject7 = categoryItemBean.getSubject();
                    if (!(subject7 == null || (playUrl = subject7.getPlayUrl()) == null || (playUrl2 = playUrl.getPlayUrl()) == null)) {
                        k.h(playUrl2, (String) null, 1, (Object) null);
                    }
                }
            } else {
                Subject subject8 = categoryItemBean.getSubject();
                if (!(subject8 == null || (playUrl3 = subject8.getPlayUrl()) == null || (playUrl4 = playUrl3.getPlayUrl()) == null)) {
                    k.i(playUrl4);
                }
            }
        } else {
            DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
            Context context = getContext();
            Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            DownloadManagerApi.e0(a11, (FragmentActivity) context, getPageName(), "", a.a(categoryItemBean.getSubject(), this.f53975c), "download_subject", false, categoryItemBean.getSubject(), (String) null, (Boolean) null, 384, (Object) null);
        }
        rl.b A0 = A0();
        String pageName = getPageName();
        Subject subject9 = categoryItemBean.getSubject();
        if (subject9 != null) {
            str = subject9.getSubjectId();
        } else {
            str = null;
        }
        Subject subject10 = categoryItemBean.getSubject();
        if (subject10 != null) {
            str3 = subject10.getOps();
        }
        String str4 = str3;
        Integer valueOf = Integer.valueOf(i11);
        String itemType = categoryItemBean.getItemType();
        Subject subject11 = categoryItemBean.getSubject();
        if (!(subject11 == null || (hasResource = subject11.getHasResource()) == null)) {
            z10 = hasResource.booleanValue();
        }
        A0.b(pageName, str, str4, valueOf, itemType, z10, this.f53975c);
    }

    /* access modifiers changed from: private */
    public static final Unit E0(CategoryFragment categoryFragment, int i11, BiddingNativeManager biddingNativeManager) {
        int i12;
        List<Object> data;
        CategoryFragment categoryFragment2 = categoryFragment;
        int i13 = i11;
        BiddingNativeManager biddingNativeManager2 = biddingNativeManager;
        Intrinsics.h(biddingNativeManager2, "current");
        if (biddingNativeManager2 != null) {
            CategoryItemBean categoryItemBean = new CategoryItemBean((Integer) null, (String) null, new Subject((String) null, (Integer) null, (String) null, (String) null, (Cover) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (List) null, (Long) null, (Boolean) null, (String) null, (SubjectDl) null, (List) null, (Cover) null, (Trailer) null, false, false, (BiddingNativeManager) null, (String) null, (Long) null, (String) null, (String) null, false, false, (ShortTVItem) null, (ShortTVFavInfo) null, 0, false, false, 0, (String) null, (List) null, 0, (List) null, 0, false, (Integer) null, 0, (SubjectGameInfo) null, (String) null, (List) null, (String) null, (String) null, 0, (Long) null, (Integer) null, (LayoutStyle) null, (PlayUrl) null, (Boolean) null, (VipInfo) null, -1, 134217727, (DefaultConstructorMarker) null), 3, (DefaultConstructorMarker) null);
            Subject subject = categoryItemBean.getSubject();
            if (subject != null) {
                subject.setNonAdDelegate(biddingNativeManager2);
            }
            e eVar = categoryFragment2.f53974b;
            if (eVar == null || (data = eVar.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data.size();
            }
            if (i13 < i12) {
                e eVar2 = categoryFragment2.f53974b;
                if (eVar2 != null) {
                    eVar2.n(i13, categoryItemBean);
                }
            } else {
                e eVar3 = categoryFragment2.f53974b;
                if (eVar3 != null) {
                    eVar3.p(categoryItemBean);
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void F0(CategoryFragment categoryFragment, View view) {
        FragmentActivity activity = categoryFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void G0(CategoryFragment categoryFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            categoryFragment.loadMore();
            return;
        }
        uh.b.f35468a.d(R$string.no_network_toast);
        l lVar = (l) categoryFragment.getMViewBinding();
        if (lVar != null && (recyclerView = lVar.f61468e) != null) {
            recyclerView.postDelayed(new i(categoryFragment), 300);
        }
    }

    /* access modifiers changed from: private */
    public static final void H0(CategoryFragment categoryFragment) {
        f h02;
        e eVar = categoryFragment.f53974b;
        if (eVar != null && (h02 = eVar.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final void I0(CategoryFragment categoryFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof CategoryItemBean) {
            categoryFragment.D0((CategoryItemBean) item, i11);
        }
    }

    /* access modifiers changed from: private */
    public static final void J0(CategoryFragment categoryFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        CategoryItemBean categoryItemBean;
        List<Object> data;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 2000)) {
            e eVar = categoryFragment.f53974b;
            if (eVar == null || (data = eVar.getData()) == null) {
                categoryItemBean = null;
            } else {
                categoryItemBean = (CategoryItemBean) CollectionsKt.l0(data, i11);
            }
            if (categoryItemBean != null && view.getId() == R$id.ll_download) {
                categoryFragment.z0(categoryItemBean, i11);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void K0(CategoryFragment categoryFragment, l lVar, AppBarLayout appBarLayout, int i11) {
        if (categoryFragment.getContext() != null) {
            if (Math.abs(i11) >= appBarLayout.getTotalScrollRange()) {
                lVar.f61469f.setBackgroundColor(androidx.core.content.b.getColor(categoryFragment.requireContext(), R$color.bg_01));
                lVar.f61466c.setImageTintList(ColorStateList.valueOf(androidx.core.content.b.getColor(categoryFragment.requireContext(), R$color.btn_back)));
                AppCompatTextView appCompatTextView = lVar.f61470g;
                Intrinsics.g(appCompatTextView, "tvTitle");
                jg.c.k(appCompatTextView);
                AppCompatTextView appCompatTextView2 = lVar.f61471h;
                Intrinsics.g(appCompatTextView2, "tvTitleExpand");
                jg.c.g(appCompatTextView2);
                categoryFragment.y0(true);
                return;
            }
            lVar.f61469f.setBackgroundColor(androidx.core.content.b.getColor(categoryFragment.requireContext(), R$color.transparent));
            lVar.f61466c.setImageTintList(ColorStateList.valueOf(androidx.core.content.b.getColor(categoryFragment.requireContext(), R$color.common_white)));
            AppCompatTextView appCompatTextView3 = lVar.f61470g;
            Intrinsics.g(appCompatTextView3, "tvTitle");
            jg.c.g(appCompatTextView3);
            AppCompatTextView appCompatTextView4 = lVar.f61471h;
            Intrinsics.g(appCompatTextView4, "tvTitleExpand");
            jg.c.k(appCompatTextView4);
            categoryFragment.y0(false);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit L0(CategoryFragment categoryFragment, BaseDto baseDto) {
        String str;
        Integer num;
        HashMap g11;
        boolean z10;
        List<Object> data;
        boolean z11;
        e eVar;
        f h02;
        Pager pager;
        f h03;
        e eVar2;
        f h04;
        CategoryBean categoryBean;
        List<CategoryItemBean> list;
        a.C0299a aVar = lg.a.f27369a;
        String str2 = null;
        if (baseDto != null) {
            str = baseDto.getCode();
        } else {
            str = null;
        }
        if (baseDto == null || (categoryBean = (CategoryBean) baseDto.getData()) == null || (list = categoryBean.getList()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(list.size());
        }
        a.C0299a.f(aVar, "CategoryFragment", "return code=" + str + " size=" + num, false, 4, (Object) null);
        if (baseDto == null) {
            return Unit.f74408a;
        }
        categoryFragment.showContentView();
        e eVar3 = categoryFragment.f53974b;
        if (!(eVar3 == null || (h03 = eVar3.h0()) == null || !h03.r() || (eVar2 = categoryFragment.f53974b) == null || (h04 = eVar2.h0()) == null)) {
            h04.s();
        }
        if (Intrinsics.c(baseDto.getCode(), "0")) {
            CategoryBean categoryBean2 = (CategoryBean) baseDto.getData();
            if (categoryBean2 == null || (pager = categoryBean2.getPager()) == null) {
                z11 = false;
            } else {
                z11 = Intrinsics.c(pager.getHasMore(), Boolean.FALSE);
            }
            if (!(!z11 || (eVar = categoryFragment.f53974b) == null || (h02 = eVar.h0()) == null)) {
                f.u(h02, false, 1, (Object) null);
            }
            categoryFragment.O0((CategoryBean) baseDto.getData());
            hj.b logViewConfig = categoryFragment.getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.k(true);
            }
            hj.b logViewConfig2 = categoryFragment.getLogViewConfig();
            if (logViewConfig2 != null) {
                CategoryBean categoryBean3 = (CategoryBean) baseDto.getData();
                if (categoryBean3 != null) {
                    str2 = categoryBean3.getOps();
                }
                logViewConfig2.n(str2);
            }
        } else {
            e eVar4 = categoryFragment.f53974b;
            if (eVar4 == null || (data = eVar4.getData()) == null || data.size() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                PageStatusFragment.showEmptyView$default(categoryFragment, false, 1, (Object) null);
            }
        }
        hj.b logViewConfig3 = categoryFragment.getLogViewConfig();
        if (!(logViewConfig3 == null || (g11 = logViewConfig3.g()) == null)) {
            g11.put("category_type", categoryFragment.f53975c);
        }
        return Unit.f74408a;
    }

    private final void M0() {
        h hVar = new h(this);
        String name = AddToDownloadEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, hVar);
    }

    /* access modifiers changed from: private */
    public static final Unit N0(CategoryFragment categoryFragment, AddToDownloadEvent addToDownloadEvent) {
        e eVar;
        List<Object> data;
        String str;
        Intrinsics.h(addToDownloadEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        try {
            e eVar2 = categoryFragment.f53974b;
            int i11 = -1;
            if (eVar2 != null && (data = eVar2.getData()) != null) {
                Iterator<Object> it = data.iterator();
                int i12 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Subject subject = ((CategoryItemBean) it.next()).getSubject();
                    if (subject != null) {
                        str = subject.getSubjectId();
                    } else {
                        str = null;
                    }
                    if (Intrinsics.c(str, addToDownloadEvent.getSubjectId())) {
                        i11 = i12;
                        break;
                    }
                    i12++;
                }
            }
            if (i11 >= 0 && (eVar = categoryFragment.f53974b) != null) {
                eVar.notifyItemChanged(i11);
            }
        } catch (Exception unused) {
            a.C0299a.g(lg.a.f27369a, " callback change data fail", false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void O0(CategoryBean categoryBean) {
        l lVar;
        List<Object> data;
        CategoryItemBean categoryItemBean;
        String str;
        Subject subject;
        Cover cover;
        String thumbnail;
        Subject subject2;
        Cover cover2;
        List<Object> data2;
        e eVar;
        if (categoryBean != null && (lVar = (l) getMViewBinding()) != null) {
            lVar.f61470g.setText(categoryBean.getDesc());
            lVar.f61471h.setText(categoryBean.getDesc());
            List<CategoryItemBean> list = categoryBean.getList();
            if (!(list == null || (eVar = this.f53974b) == null)) {
                eVar.q(list);
            }
            e eVar2 = this.f53974b;
            if (eVar2 != null && (data = eVar2.getData()) != null && (!data.isEmpty())) {
                e eVar3 = this.f53974b;
                if (eVar3 == null || (data2 = eVar3.getData()) == null) {
                    categoryItemBean = null;
                } else {
                    categoryItemBean = (CategoryItemBean) data2.get(0);
                }
                f.a aVar = ej.f.f61182a;
                Context requireContext = requireContext();
                Intrinsics.g(requireContext, "requireContext(...)");
                f.b m11 = aVar.m(requireContext);
                String str2 = "";
                if (categoryItemBean == null || (subject2 = categoryItemBean.getSubject()) == null || (cover2 = subject2.getCover()) == null || (str = cover2.getUrl()) == null) {
                    str = str2;
                }
                f.b g11 = m11.g(str);
                if (!(categoryItemBean == null || (subject = categoryItemBean.getSubject()) == null || (cover = subject.getCover()) == null || (thumbnail = cover.getThumbnail()) == null)) {
                    str2 = thumbnail;
                }
                f.b l11 = g11.l(str2);
                AppCompatImageView appCompatImageView = lVar.f61467d;
                Intrinsics.g(appCompatImageView, "ivCover");
                l11.d(appCompatImageView);
            }
        }
    }

    /* access modifiers changed from: private */
    public final String getPageName() {
        return "category";
    }

    private final void initAd() {
        RecyclerView recyclerView;
        BiddingListManager biddingListManager = new BiddingListManager();
        l lVar = (l) getMViewBinding();
        if (lVar != null) {
            recyclerView = lVar.f61468e;
        } else {
            recyclerView = null;
        }
        biddingListManager.F(recyclerView);
        biddingListManager.A(v.a(this));
        biddingListManager.G("PlayListScene");
        biddingListManager.z(new j(this));
        this.f53979g = biddingListManager;
    }

    private final void loadData() {
        CategoryViewModel categoryViewModel = this.f53973a;
        if (categoryViewModel == null) {
            Intrinsics.z("viewModel");
            categoryViewModel = null;
        }
        String str = this.f53975c;
        if (str == null) {
            str = "Nollywood";
        }
        categoryViewModel.i(str);
    }

    private final void loadMore() {
        loadData();
    }

    private final void reload() {
        if (m.f34545a.e()) {
            loadDefaultData();
            return;
        }
        showLoadingView();
        showNoNetworkViewDelayed();
    }

    /* access modifiers changed from: private */
    public static final rl.b x0() {
        return new rl.b();
    }

    private final void y0(boolean z10) {
        if (isAdded()) {
            FragmentActivity activity = getActivity();
            if (activity instanceof CategoryActivity) {
                ((CategoryActivity) activity).e0(z10);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0107  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void z0(com.transsion.moviedetailapi.bean.CategoryItemBean r29, int r30) {
        /*
            r28 = this;
            r0 = r28
            android.content.Context r3 = r28.getContext()
            if (r3 == 0) goto L_0x012c
            com.transsion.moviedetailapi.bean.Subject r2 = r29.getSubject()
            java.lang.String r1 = "download_subject"
            r17 = 0
            r18 = 0
            if (r2 == 0) goto L_0x0054
            java.lang.Integer r4 = r2.getSubjectType()
            com.transsion.moviedetailapi.SubjectType r5 = com.transsion.moviedetailapi.SubjectType.SHORT_TV
            int r5 = r5.getValue()
            if (r4 != 0) goto L_0x0021
            goto L_0x0054
        L_0x0021:
            int r4 = r4.intValue()
            if (r4 != r5) goto L_0x0054
            com.transsnet.downloader.DownloadManagerApi$a r3 = com.transsnet.downloader.DownloadManagerApi.f2153j
            com.transsnet.downloader.DownloadManagerApi r4 = r3.a()
            android.content.Context r3 = r28.getContext()
            java.lang.String r5 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            kotlin.jvm.internal.Intrinsics.f(r3, r5)
            r5 = r3
            androidx.fragment.app.FragmentActivity r5 = (androidx.fragment.app.FragmentActivity) r5
            java.lang.String r3 = r0.f53975c
            java.lang.String r8 = com.transsion.home.category.fragment.a.a(r2, r3)
            r14 = 384(0x180, float:5.38E-43)
            r15 = 0
            java.lang.String r6 = "playlist"
            java.lang.String r7 = ""
            java.lang.String r9 = "download_subject"
            r10 = 1
            r12 = 0
            r13 = 0
            r11 = r2
            com.transsnet.downloader.DownloadManagerApi.e0(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r21 = r1
            r3 = r2
            goto L_0x00f6
        L_0x0054:
            ak.t r4 = ak.t.f50110a
            boolean r4 = r4.b()
            java.lang.String r8 = "play_subject"
            if (r4 == 0) goto L_0x0066
            r0.C0(r2)
            r3 = r2
            r21 = r8
            goto L_0x00f6
        L_0x0066:
            com.transsnet.downloader.DownloadManagerApi$a r4 = com.transsnet.downloader.DownloadManagerApi.f2153j
            com.transsnet.downloader.DownloadManagerApi r9 = r4.a()
            if (r2 == 0) goto L_0x0074
            java.lang.String r5 = r2.getSubjectId()
            r10 = r5
            goto L_0x0076
        L_0x0074:
            r10 = r18
        L_0x0076:
            if (r2 == 0) goto L_0x0084
            com.transsion.moviedetailapi.bean.ResourceDetectors r5 = r2.getResourceDetector()
            if (r5 == 0) goto L_0x0084
            java.lang.String r5 = r5.getResourceId()
            r11 = r5
            goto L_0x0086
        L_0x0084:
            r11 = r18
        L_0x0086:
            if (r2 == 0) goto L_0x0091
            boolean r5 = r2.isSeries()
            r6 = 1
            if (r5 != r6) goto L_0x0091
            r12 = r6
            goto L_0x0093
        L_0x0091:
            r12 = r17
        L_0x0093:
            r14 = 8
            r15 = 0
            r13 = 0
            boolean r5 = com.transsnet.downloader.DownloadManagerApi.x0(r9, r10, r11, r12, r13, r14, r15)
            if (r5 == 0) goto L_0x00bb
            if (r2 == 0) goto L_0x00b6
            java.lang.String r5 = r2.getSubjectId()
            if (r5 == 0) goto L_0x00b6
            com.transsnet.downloader.DownloadManagerApi r1 = r4.a()
            r6 = 8
            r7 = 0
            java.lang.String r4 = "playlist"
            r9 = 0
            r15 = r2
            r2 = r5
            r5 = r9
            com.transsnet.downloader.DownloadManagerApi.z0(r1, r2, r3, r4, r5, r6, r7)
            goto L_0x00b7
        L_0x00b6:
            r15 = r2
        L_0x00b7:
            r21 = r8
            r3 = r15
            goto L_0x00f6
        L_0x00bb:
            r15 = r2
            com.transsnet.downloader.DownloadManagerApi r4 = r4.a()
            androidx.fragment.app.FragmentActivity r5 = r28.requireActivity()
            java.lang.String r2 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.g(r5, r2)
            java.lang.String r2 = r0.f53975c
            java.lang.String r9 = com.transsion.home.category.fragment.a.a(r15, r2)
            if (r15 == 0) goto L_0x00e0
            com.transsion.moviedetailapi.bean.ResourceDetectors r2 = r15.getResourceDetector()
            if (r2 == 0) goto L_0x00e0
            java.lang.String r2 = r2.getResourceLink()
            if (r2 != 0) goto L_0x00de
            goto L_0x00e0
        L_0x00de:
            r10 = r2
            goto L_0x00e3
        L_0x00e0:
            java.lang.String r2 = ""
            goto L_0x00de
        L_0x00e3:
            r2 = 960(0x3c0, float:1.345E-42)
            r16 = 0
            java.lang.String r7 = "playlist"
            r8 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r6 = r15
            r3 = r15
            r15 = r2
            com.transsnet.downloader.DownloadManagerApi.M(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r21 = r1
        L_0x00f6:
            rl.b r19 = r28.A0()
            if (r3 == 0) goto L_0x0103
            java.lang.String r1 = r3.getSubjectId()
            r22 = r1
            goto L_0x0105
        L_0x0103:
            r22 = r18
        L_0x0105:
            if (r3 == 0) goto L_0x010b
            java.lang.String r18 = r3.getOps()
        L_0x010b:
            r23 = r18
            java.lang.Integer r24 = java.lang.Integer.valueOf(r30)
            java.lang.String r25 = r29.getItemType()
            if (r3 == 0) goto L_0x0121
            java.lang.Boolean r1 = r3.getHasResource()
            if (r1 == 0) goto L_0x0121
            boolean r17 = r1.booleanValue()
        L_0x0121:
            r26 = r17
            java.lang.String r1 = r0.f53975c
            java.lang.String r20 = "playlist"
            r27 = r1
            r19.c(r20, r21, r22, r23, r24, r25, r26, r27)
        L_0x012c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.category.fragment.CategoryFragment.z0(com.transsion.moviedetailapi.bean.CategoryItemBean, int):void");
    }

    /* renamed from: B0 */
    public l getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        l c11 = l.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initViewData(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Bundle arguments = getArguments();
        String str = null;
        this.f53975c = arguments != null ? arguments.getString("category_type") : null;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str = arguments2.getString("showType");
        }
        this.f53976d = str;
        ArrayList arrayList = new ArrayList();
        l lVar = (l) getMViewBinding();
        if (lVar != null) {
            lVar.f61466c.setOnClickListener(new fl.b(this));
            RecyclerView recyclerView = lVar.f61468e;
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
            hl.b bVar = new hl.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
            bVar.l(2);
            recyclerView.addOnScrollListener(bVar);
            this.f53977e = bVar;
            e eVar = new e(arrayList, getPageName(), this.f53977e, this.f53976d);
            eVar.h0().z(true);
            eVar.h0().y(true);
            eVar.h0().D(new fl.c(this));
            eVar.w1(new fl.d(this));
            eVar.l(R$id.ll_download);
            eVar.s1(new fl.e(this));
            this.f53974b = eVar;
            recyclerView.setAdapter(eVar);
            lVar.f61465b.addOnOffsetChangedListener((AppBarLayout.g) new fl.f(this, lVar));
        }
        initAd();
    }

    public void initViewModel() {
        CategoryViewModel categoryViewModel = (CategoryViewModel) new v0((androidx.lifecycle.y0) this).a(CategoryViewModel.class);
        this.f53973a = categoryViewModel;
        if (categoryViewModel == null) {
            Intrinsics.z("viewModel");
            categoryViewModel = null;
        }
        categoryViewModel.j().j(this, new a.C0679a(new fl.a(this)));
        M0();
    }

    public void loadDefaultData() {
        if (m.f34545a.e()) {
            showLoadingView();
            loadData();
        }
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroy() {
        super.onDestroy();
        BiddingListManager biddingListManager = this.f53979g;
        if (biddingListManager != null) {
            biddingListManager.o();
        }
    }

    public void onDestroyView() {
        CategoryViewModel categoryViewModel = this.f53973a;
        if (categoryViewModel == null) {
            Intrinsics.z("viewModel");
            categoryViewModel = null;
        }
        categoryViewModel.o(1);
        CategoryViewModel categoryViewModel2 = this.f53973a;
        if (categoryViewModel2 == null) {
            Intrinsics.z("viewModel");
            categoryViewModel2 = null;
        }
        categoryViewModel2.j().q((Object) null);
        super.onDestroyView();
    }

    public void onPause() {
        super.onPause();
        hl.b bVar = this.f53977e;
        if (bVar != null) {
            bVar.e();
        }
    }

    public void retryLoadData() {
        List<Object> data;
        e eVar = this.f53974b;
        if (eVar == null || (data = eVar.getData()) == null || data.size() != 0) {
            e eVar2 = this.f53974b;
            if (eVar2 != null && eVar2.h0().i() == LoadMoreStatus.Fail) {
                eVar2.h0().w();
                return;
            }
            return;
        }
        reload();
    }

    public void initListener() {
    }

    public void initViewData() {
        Toolbar toolbar;
        l lVar = (l) getMViewBinding();
        if (!(lVar == null || (toolbar = lVar.f61469f) == null)) {
            jg.c.e(toolbar);
        }
        pageStateFitStatusBar();
    }
}
