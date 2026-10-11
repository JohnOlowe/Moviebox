package com.transsion.home.fragment.ranking;

import android.content.Context;
import android.graphics.Color;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.StateView;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.view.r;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.gslb.Utils;
import com.transsion.home.R$id;
import com.transsion.home.adapter.f;
import com.transsion.home.bean.CategoryType;
import com.transsion.home.bean.UGCRankAllData;
import com.transsion.home.fragment.film.UGCFilmListFragment;
import com.transsion.home.viewmodel.UGCRankingViewModel;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import ej.f;
import gl.d0;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg.a;
import ll.d;
import ll.e;
import ll.g;
import nh.m;
import nh.n;
import oh.h;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u0000 M2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0018\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010!\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010D\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u00109R\u0016\u0010F\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u00109R\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010L\u001a\u0002018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u00103¨\u0006N"}, d2 = {"Lcom/transsion/home/fragment/ranking/UGCRankAllFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lgl/d0;", "<init>", "()V", "Lcom/transsion/moviedetailapi/bean/Cover;", "cover", "", "s0", "(Lcom/transsion/moviedetailapi/bean/Cover;)V", "o0", "t0", "v0", "Landroid/view/View;", "getNoNetworkView", "()Landroid/view/View;", "j0", "", "getPageName", "()Ljava/lang/String;", "Lcom/transsion/home/bean/CategoryType;", "category", "", "position", "u0", "(Lcom/transsion/home/bean/CategoryType;I)V", "Landroid/view/LayoutInflater;", "inflater", "n0", "(Landroid/view/LayoutInflater;)Lgl/d0;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "startLoading", "hideLoading", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lcom/transsion/home/viewmodel/UGCRankingViewModel;", "a", "Lcom/transsion/home/viewmodel/UGCRankingViewModel;", "viewModel", "Lcom/transsion/home/fragment/film/UGCFilmListFragment;", "b", "Lcom/transsion/home/fragment/film/UGCFilmListFragment;", "listFragment", "", "c", "Z", "hasRenderFirst", "d", "Landroid/view/View;", "errorView", "e", "Ljava/lang/String;", "tabId", "Lcom/transsion/home/adapter/f;", "f", "Lcom/transsion/home/adapter/f;", "categoryAdapter", "Lnl/a;", "g", "Lnl/a;", "headerMaskManager", "h", "videoType", "i", "fromOptId", "", "j", "J", "firstLoadStartTimeMillis", "k", "hasRecordedFirstLoadDuration", "l", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCRankAllFragment extends BaseFragment<d0> {

    /* renamed from: l  reason: collision with root package name */
    public static final a f54368l = new a((DefaultConstructorMarker) null);

    /* renamed from: m  reason: collision with root package name */
    public static final int f54369m = 8;

    /* renamed from: a  reason: collision with root package name */
    private UGCRankingViewModel f54370a;

    /* renamed from: b  reason: collision with root package name */
    private UGCFilmListFragment f54371b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public boolean f54372c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public View f54373d;

    /* renamed from: e  reason: collision with root package name */
    private String f54374e = "0";

    /* renamed from: f  reason: collision with root package name */
    private f f54375f;

    /* renamed from: g  reason: collision with root package name */
    private nl.a f54376g;

    /* renamed from: h  reason: collision with root package name */
    private String f54377h = "";

    /* renamed from: i  reason: collision with root package name */
    private String f54378i = "";

    /* renamed from: j  reason: collision with root package name */
    private long f54379j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f54380k;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCRankAllFragment a(String str, String str2, String str3, String str4) {
            Bundle bundle = new Bundle();
            bundle.putString("category", str);
            if (str2 == null) {
                str2 = "";
            }
            bundle.putString("tabId", str2);
            if (str3 == null) {
                str3 = "";
            }
            bundle.putString("videoType", str3);
            if (str4 == null) {
                str4 = "";
            }
            bundle.putString("fromOptId", str4);
            UGCRankAllFragment uGCRankAllFragment = new UGCRankAllFragment();
            uGCRankAllFragment.setArguments(bundle);
            return uGCRankAllFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCRankAllFragment f54381a;

        b(UGCRankAllFragment uGCRankAllFragment) {
            this.f54381a = uGCRankAllFragment;
        }

        public void onConnected() {
            n.a.a(this);
        }

        public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
            View h02;
            d0 d0Var;
            RecyclerView recyclerView;
            FrameLayout frameLayout;
            Intrinsics.h(network, "network");
            Intrinsics.h(networkCapabilities, "networkCapabilities");
            if (this.f54381a.isResumed() && (h02 = this.f54381a.f54373d) != null && jg.c.i(h02)) {
                a.C0299a.f(lg.a.f27369a, "UGCRankAllFragment", "noNetWorkListener: network connected, hide error and reload", false, 4, (Object) null);
                d0 d0Var2 = (d0) this.f54381a.getMViewBinding();
                if (!(d0Var2 == null || (frameLayout = d0Var2.f61375e) == null)) {
                    jg.c.g(frameLayout);
                }
                if (!(!this.f54381a.f54372c || (d0Var = (d0) this.f54381a.getMViewBinding()) == null || (recyclerView = d0Var.f61374d) == null)) {
                    jg.c.k(recyclerView);
                }
                this.f54381a.lazyLoadData();
            }
        }

        public void onDisconnected() {
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f54382a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f54382a = function1;
        }

        public final Function a() {
            return this.f54382a;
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
            this.f54382a.invoke(obj);
        }
    }

    private final View getNoNetworkView() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView(requireContext);
        noNetworkBigView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        NoNetworkBigView.showTitle$default(noNetworkBigView, false, (String) null, 2, (Object) null);
        noNetworkBigView.retry(new ll.f(noNetworkBigView, this));
        noNetworkBigView.goToSetting(new g(this));
        r.a(getPageName());
        return noNetworkBigView;
    }

    private final String getPageName() {
        return "/home/ugc_ranking";
    }

    private final View j0() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        StateView stateView = new StateView(requireContext);
        stateView.showData(3, 1, false, "", "");
        stateView.retry(new e(this));
        return stateView;
    }

    /* access modifiers changed from: private */
    public static final Unit k0(UGCRankAllFragment uGCRankAllFragment) {
        uGCRankAllFragment.lazyLoadData();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit l0(NoNetworkBigView noNetworkBigView, UGCRankAllFragment uGCRankAllFragment) {
        jg.c.g(noNetworkBigView);
        uGCRankAllFragment.lazyLoadData();
        r.b(uGCRankAllFragment.getPageName());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit m0(UGCRankAllFragment uGCRankAllFragment) {
        r.c(uGCRankAllFragment.getPageName());
        return Unit.f74408a;
    }

    private final void o0() {
        RecyclerView recyclerView;
        a.C0299a.f(lg.a.f27369a, "UGCRankAllFragment", "initCategoryRecyclerView: start", false, 4, (Object) null);
        d0 d0Var = (d0) getMViewBinding();
        if (d0Var != null && (recyclerView = d0Var.f61374d) != null) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
            recyclerView.setItemAnimator((RecyclerView.j) null);
            f fVar = new f();
            fVar.w1(new ll.c(this, fVar));
            this.f54375f = fVar;
            recyclerView.setAdapter(fVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void p0(UGCRankAllFragment uGCRankAllFragment, f fVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        f fVar2;
        int i12;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "UGCRankAllFragment", "category clicked: position=" + i11, false, 4, (Object) null);
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof CategoryType) {
            if (baseQuickAdapter instanceof f) {
                fVar2 = (f) baseQuickAdapter;
            } else {
                fVar2 = null;
            }
            if (fVar2 != null) {
                i12 = fVar2.D1();
            } else {
                i12 = -1;
            }
            if (i11 == i12) {
                a.C0299a.f(aVar, "UGCRankAllFragment", "category clicked same as selected: position=" + i11, false, 4, (Object) null);
                uGCRankAllFragment.u0((CategoryType) item, i11);
                return;
            }
            fVar.E1(i11);
            UGCFilmListFragment uGCFilmListFragment = uGCRankAllFragment.f54371b;
            if (uGCFilmListFragment != null) {
                uGCFilmListFragment.startLoading();
            }
            UGCRankingViewModel uGCRankingViewModel = uGCRankAllFragment.f54370a;
            if (uGCRankingViewModel != null) {
                uGCRankingViewModel.l(((CategoryType) item).getType(), uGCRankAllFragment.f54374e);
            }
            uGCRankAllFragment.u0((CategoryType) item, i11);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit q0(UGCRankAllFragment uGCRankAllFragment, UGCRankAllData uGCRankAllData) {
        Integer num;
        int i11;
        String str;
        HashMap g11;
        CategoryType C1;
        String name;
        List<UGCContent> items;
        UGCContent uGCContent;
        UGCCollection collection;
        List<UGCContent> items2;
        UGCContent uGCContent2;
        UGCVideo video;
        Cover cover;
        View view;
        ImageView imageView;
        List<UGCContent> items3;
        UGCContent uGCContent3;
        UGCCollection collection2;
        Cover cover2;
        List<UGCContent> items4;
        UGCContent uGCContent4;
        UGCVideo video2;
        Cover cover3;
        String str2;
        CategoryType C12;
        List<CategoryType> categoryList;
        List<CategoryType> list;
        RecyclerView recyclerView;
        FrameLayout frameLayout;
        List<CategoryType> categoryList2;
        List<UGCContent> items5;
        HashMap g12;
        String str3;
        HashMap g13;
        UGCRankAllFragment uGCRankAllFragment2 = uGCRankAllFragment;
        UGCRankAllData uGCRankAllData2 = uGCRankAllData;
        if (!uGCRankAllFragment2.f54380k && uGCRankAllFragment2.f54379j > 0 && !uGCRankAllFragment2.f54372c) {
            long currentTimeMillis = System.currentTimeMillis() - uGCRankAllFragment2.f54379j;
            hj.b logViewConfig = uGCRankAllFragment.getLogViewConfig();
            if (!(logViewConfig == null || (g13 = logViewConfig.g()) == null)) {
                g13.put("load_duration", String.valueOf(currentTimeMillis));
            }
            uGCRankAllFragment2.f54380k = true;
        }
        hj.b logViewConfig2 = uGCRankAllFragment.getLogViewConfig();
        String str4 = "";
        if (!(logViewConfig2 == null || (g12 = logViewConfig2.g()) == null)) {
            if (uGCRankAllData2 == null || (str3 = uGCRankAllData.getOps()) == null) {
                str3 = str4;
            }
            g12.put("ops", str3);
        }
        a.C0299a aVar = lg.a.f27369a;
        Cover cover4 = null;
        if (uGCRankAllData2 == null || (items5 = uGCRankAllData.getItems()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(items5.size());
        }
        a.C0299a.f(aVar, "UGCRankAllFragment", "rankAllLiveData: data received, items size=" + num + ", hasRenderFirst=" + uGCRankAllFragment2.f54372c, false, 4, (Object) null);
        if (uGCRankAllFragment2.f54372c) {
            UGCFilmListFragment uGCFilmListFragment = uGCRankAllFragment2.f54371b;
            if (uGCFilmListFragment != null) {
                uGCFilmListFragment.hideLoading();
            }
        } else {
            uGCRankAllFragment.hideLoading();
        }
        boolean z10 = false;
        if (uGCRankAllData2 == null || (categoryList2 = uGCRankAllData.getCategoryList()) == null) {
            i11 = 0;
        } else {
            i11 = categoryList2.size();
        }
        if (i11 <= 0) {
            a.C0299a.z(aVar, "UGCRankAllFragment", "rankAllLiveData: no items, show error", false, 4, (Object) null);
            uGCRankAllFragment.v0();
            return Unit.f74408a;
        }
        d0 d0Var = (d0) uGCRankAllFragment.getMViewBinding();
        if (!(d0Var == null || (frameLayout = d0Var.f61375e) == null)) {
            jg.c.g(frameLayout);
        }
        d0 d0Var2 = (d0) uGCRankAllFragment.getMViewBinding();
        if (!(d0Var2 == null || (recyclerView = d0Var2.f61374d) == null)) {
            jg.c.k(recyclerView);
        }
        if (!uGCRankAllFragment2.f54372c) {
            a.C0299a.f(aVar, "UGCRankAllFragment", "rankAllLiveData: first render, setup category list", false, 4, (Object) null);
            f fVar = uGCRankAllFragment2.f54375f;
            if (fVar != null) {
                if (uGCRankAllData2 != null) {
                    list = uGCRankAllData.getCategoryList();
                } else {
                    list = null;
                }
                fVar.n1(list);
            }
            if (!(uGCRankAllData2 == null || (categoryList = uGCRankAllData.getCategoryList()) == null)) {
                int i12 = 0;
                for (Object next : categoryList) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.u();
                    }
                    CategoryType categoryType = (CategoryType) next;
                    if (Intrinsics.c(categoryType.getType(), uGCRankAllData.getCurrentCategoryType())) {
                        f fVar2 = uGCRankAllFragment2.f54375f;
                        if (fVar2 != null) {
                            fVar2.E1(i12);
                        }
                        a.C0299a.f(lg.a.f27369a, "UGCRankAllFragment", "rankAllLiveData: set initial selected position=" + i12 + ", category=" + categoryType.getType(), false, 4, (Object) null);
                    }
                    i12 = i13;
                }
            }
            uGCRankAllFragment2.f54372c = true;
        }
        UGCFilmListFragment uGCFilmListFragment2 = uGCRankAllFragment2.f54371b;
        if (uGCFilmListFragment2 != null) {
            f fVar3 = uGCRankAllFragment2.f54375f;
            if (fVar3 == null || (C12 = fVar3.C1()) == null || (str2 = C12.getName()) == null) {
                str2 = str4;
            }
            uGCFilmListFragment2.L0(uGCRankAllData2, str2);
        }
        if (uGCRankAllData2 == null || (items4 = uGCRankAllData.getItems()) == null || (uGCContent4 = (UGCContent) CollectionsKt.k0(items4)) == null || (video2 = uGCContent4.getVideo()) == null || (cover3 = video2.getCover()) == null || (str = cover3.getUrl()) == null) {
            if (uGCRankAllData2 == null || (items3 = uGCRankAllData.getItems()) == null || (uGCContent3 = (UGCContent) CollectionsKt.k0(items3)) == null || (collection2 = uGCContent3.getCollection()) == null || (cover2 = collection2.getCover()) == null) {
                str = null;
            } else {
                str = cover2.getUrl();
            }
            if (str == null) {
                str = str4;
            }
        }
        if (str.length() == 0) {
            z10 = true;
        }
        if (z10) {
            d0 d0Var3 = (d0) uGCRankAllFragment.getMViewBinding();
            if (!(d0Var3 == null || (imageView = d0Var3.f61377g) == null)) {
                imageView.setBackgroundColor(uGCRankAllFragment.getResources().getColor(R$color.gray_dark_10));
            }
            d0 d0Var4 = (d0) uGCRankAllFragment.getMViewBinding();
            if (!(d0Var4 == null || (view = d0Var4.f61372b) == null)) {
                view.setBackgroundColor(uGCRankAllFragment.getResources().getColor(R$color.gray_dark_10));
            }
        } else {
            if (uGCRankAllData2 != null && (items2 = uGCRankAllData.getItems()) != null && (uGCContent2 = (UGCContent) CollectionsKt.k0(items2)) != null && (video = uGCContent2.getVideo()) != null && (cover = video.getCover()) != null) {
                cover4 = cover;
            } else if (!(uGCRankAllData2 == null || (items = uGCRankAllData.getItems()) == null || (uGCContent = (UGCContent) CollectionsKt.k0(items)) == null || (collection = uGCContent.getCollection()) == null)) {
                cover4 = collection.getCover();
            }
            uGCRankAllFragment2.s0(cover4);
        }
        UGCFilmListFragment uGCFilmListFragment3 = uGCRankAllFragment2.f54371b;
        if (uGCFilmListFragment3 != null) {
            uGCRankAllFragment.getChildFragmentManager().p().y(uGCFilmListFragment3).l();
        }
        hj.b logViewConfig3 = uGCRankAllFragment.getLogViewConfig();
        if (logViewConfig3 != null) {
            logViewConfig3.k(true);
        }
        hj.b logViewConfig4 = uGCRankAllFragment.getLogViewConfig();
        if (!(logViewConfig4 == null || (g11 = logViewConfig4.g()) == null)) {
            f fVar4 = uGCRankAllFragment2.f54375f;
            if (!(fVar4 == null || (C1 = fVar4.C1()) == null || (name = C1.getName()) == null)) {
                str4 = name;
            }
            g11.put("rank_category", str4);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void r0(UGCRankAllFragment uGCRankAllFragment, View view) {
        FragmentActivity activity = uGCRankAllFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void s0(Cover cover) {
        String averageHueDark;
        Object obj;
        ImageView imageView;
        String str;
        String str2;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            d0 d0Var = (d0) getMViewBinding();
            String str3 = "";
            if (!(d0Var == null || (imageView = d0Var.f61377g) == null)) {
                f.b m11 = ej.f.f61182a.m(activity);
                if (cover == null || (str = cover.getUrl()) == null) {
                    str = str3;
                }
                f.b g11 = m11.g(str);
                if (cover == null || (str2 = cover.getThumbnail()) == null) {
                    str2 = str3;
                }
                g11.l(str2).d(imageView);
            }
            if (cover != null && (averageHueDark = cover.getAverageHueDark()) != null) {
                Unit unit = null;
                if (StringsKt.c0(averageHueDark, Utils.SEPARATOR, false, 2, (Object) null)) {
                    try {
                        Result.Companion companion = Result.Companion;
                        String averageHueDark2 = cover.getAverageHueDark();
                        if (averageHueDark2 != null) {
                            str3 = averageHueDark2;
                        }
                        int parseColor = Color.parseColor(str3);
                        nl.a aVar = this.f54376g;
                        if (aVar != null) {
                            aVar.a(Integer.valueOf(parseColor));
                            unit = Unit.f74408a;
                        }
                        obj = Result.m1constructorimpl(unit);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m1constructorimpl(ResultKt.a(th2));
                    }
                    if (Result.m4exceptionOrNullimpl(obj) != null) {
                        a.C0299a.l(lg.a.f27369a, "UGCRankAllFragment", "initRecyclerView: parseColor failed, use default color", false, 4, (Object) null);
                    }
                }
            }
        }
    }

    private final void t0() {
        setNetListener(new b(this));
    }

    private final void u0(CategoryType categoryType, int i11) {
        String str;
        b0 k11;
        UGCRankAllData uGCRankAllData;
        List<UGCContent> items;
        UGCContent uGCContent;
        UGCVideo video;
        String ops;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("module_name", "rec_list");
        String str2 = "";
        if (categoryType == null || (str = categoryType.getName()) == null) {
            str = str2;
        }
        linkedHashMap.put("rank_category", str);
        linkedHashMap.put("belong_to_collection_id", str2);
        linkedHashMap.put("refer_subject_id", str2);
        UGCRankingViewModel uGCRankingViewModel = this.f54370a;
        if (!(uGCRankingViewModel == null || (k11 = uGCRankingViewModel.k()) == null || (uGCRankAllData = (UGCRankAllData) k11.f()) == null || (items = uGCRankAllData.getItems()) == null || (uGCContent = (UGCContent) CollectionsKt.k0(items)) == null || (video = uGCContent.getVideo()) == null || (ops = video.getOps()) == null)) {
            str2 = ops;
        }
        linkedHashMap.put("ops", str2);
        com.transsion.baselib.helper.a.f52514a.f(getPageName(), linkedHashMap);
    }

    private final void v0() {
        new Handler(Looper.getMainLooper()).postDelayed(new d(this), 200);
    }

    /* access modifiers changed from: private */
    public static final void w0(UGCRankAllFragment uGCRankAllFragment) {
        View view;
        d0 d0Var;
        RecyclerView recyclerView;
        FrameLayout frameLayout;
        if (!uGCRankAllFragment.isDetached() && uGCRankAllFragment.isAdded() && uGCRankAllFragment.getContext() != null) {
            if (m.f34545a.e()) {
                view = uGCRankAllFragment.j0();
            } else {
                view = uGCRankAllFragment.getNoNetworkView();
            }
            a.C0299a aVar = lg.a.f27369a;
            boolean z10 = uGCRankAllFragment.f54372c;
            a.C0299a.f(aVar, "UGCRankAllFragment", "showError: show error in outer container, hasRenderFirst=" + z10, false, 4, (Object) null);
            d0 d0Var2 = (d0) uGCRankAllFragment.getMViewBinding();
            if (!(d0Var2 == null || (frameLayout = d0Var2.f61375e) == null)) {
                frameLayout.removeAllViews();
                frameLayout.addView(view);
                frameLayout.setVisibility(0);
            }
            if (!(!uGCRankAllFragment.f54372c || (d0Var = (d0) uGCRankAllFragment.getMViewBinding()) == null || (recyclerView = d0Var.f61374d) == null)) {
                jg.c.g(recyclerView);
            }
            UGCFilmListFragment uGCFilmListFragment = uGCRankAllFragment.f54371b;
            if (uGCFilmListFragment != null) {
                uGCRankAllFragment.getChildFragmentManager().p().p(uGCFilmListFragment).l();
            }
            uGCRankAllFragment.f54373d = view;
        }
    }

    public void hideLoading() {
        ConstraintLayout constraintLayout;
        d0 d0Var = (d0) getMViewBinding();
        if (d0Var != null && (constraintLayout = d0Var.f61378h) != null) {
            jg.c.h(constraintLayout);
        }
    }

    public void initView(View view, Bundle bundle) {
        ImageView imageView;
        String str;
        String str2;
        b0 k11;
        b0 k12;
        String string;
        TitleLayout titleLayout;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        d0 d0Var = (d0) getMViewBinding();
        if (!(d0Var == null || (titleLayout = d0Var.f61379i) == null)) {
            titleLayout.setLeftOnclick(new ll.a(this));
            h hVar = h.f34729a;
            Context context = titleLayout.getContext();
            Intrinsics.g(context, "getContext(...)");
            titleLayout.setPadding(0, hVar.d(context), 0, 0);
        }
        d0 d0Var2 = (d0) getMViewBinding();
        View view2 = null;
        if (d0Var2 != null) {
            imageView = d0Var2.f61377g;
        } else {
            imageView = null;
        }
        d0 d0Var3 = (d0) getMViewBinding();
        if (d0Var3 != null) {
            view2 = d0Var3.f61372b;
        }
        this.f54376g = new nl.a(imageView, view2);
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("videoType", "")) == null) {
            str = "";
        }
        this.f54377h = str;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("fromOptId", "")) == null) {
            str2 = "";
        } else {
            str2 = string;
        }
        this.f54378i = str2;
        UGCFilmListFragment a11 = UGCFilmListFragment.f54064p.a(this.f54374e, "", "", true, this.f54377h, str2);
        this.f54371b = a11;
        if (a11 != null) {
            getChildFragmentManager().p().c(R$id.ranking_list_container, a11, "ranking_list_fragment").l();
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "UGCRankAllFragment", "initView: listFragment dynamically added to container", false, 4, (Object) null);
        UGCRankingViewModel uGCRankingViewModel = this.f54370a;
        if (uGCRankingViewModel != null) {
            UGCFilmListFragment uGCFilmListFragment = this.f54371b;
            if (uGCFilmListFragment != null) {
                uGCFilmListFragment.H0(uGCRankingViewModel);
            }
            a.C0299a.f(aVar, "UGCRankAllFragment", "initView: setupRankingViewModel completed", false, 4, (Object) null);
        }
        UGCRankingViewModel uGCRankingViewModel2 = this.f54370a;
        if (!(uGCRankingViewModel2 == null || (k12 = uGCRankingViewModel2.k()) == null)) {
            k12.p(this);
        }
        UGCRankingViewModel uGCRankingViewModel3 = this.f54370a;
        if (!(uGCRankingViewModel3 == null || (k11 = uGCRankingViewModel3.k()) == null)) {
            k11.j(this, new c(new ll.b(this)));
        }
        t0();
        o0();
    }

    public void lazyLoadData() {
        String str;
        String string;
        if (this.f54372c) {
            UGCFilmListFragment uGCFilmListFragment = this.f54371b;
            if (uGCFilmListFragment != null) {
                uGCFilmListFragment.startLoading();
            }
        } else {
            startLoading();
        }
        Bundle arguments = getArguments();
        String str2 = "0";
        if (!(arguments == null || (string = arguments.getString("tabId", str2)) == null)) {
            str2 = string;
        }
        this.f54374e = str2;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str = arguments2.getString("category");
        } else {
            str = null;
        }
        a.C0299a aVar = lg.a.f27369a;
        String str3 = this.f54374e;
        a.C0299a.f(aVar, "UGCRankAllFragment", "lazyLoadData: start loading, category=" + str + ", tabId=" + str3, false, 4, (Object) null);
        if (!this.f54380k && this.f54379j == 0) {
            this.f54379j = System.currentTimeMillis();
        }
        UGCRankingViewModel uGCRankingViewModel = this.f54370a;
        if (uGCRankingViewModel != null) {
            uGCRankingViewModel.l(str, this.f54374e);
        }
    }

    /* renamed from: n0 */
    public d0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.f54370a = (UGCRankingViewModel) new v0((y0) activity).a(UGCRankingViewModel.class);
        }
        d0 c11 = d0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void startLoading() {
        FrameLayout frameLayout;
        ConstraintLayout constraintLayout;
        d0 d0Var = (d0) getMViewBinding();
        if (!(d0Var == null || (constraintLayout = d0Var.f61378h) == null)) {
            jg.c.k(constraintLayout);
        }
        d0 d0Var2 = (d0) getMViewBinding();
        if (d0Var2 != null && (frameLayout = d0Var2.f61375e) != null) {
            jg.c.g(frameLayout);
        }
    }
}
