package com.transsion.home.tv.fragment;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.blankj.utilcode.util.y;
import com.cloud.tmc.integration.params.TmcStartParams;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.noober.background.view.BLConstraintLayout;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.base.report.athena.BrowseType;
import com.transsion.base.report.athena.ClickType;
import com.transsion.baseui.fragment.LazyFragment;
import com.transsion.home.R$drawable;
import com.transsion.home.R$layout;
import com.transsion.home.R$string;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.home.tv.TVChannelHomeViewModel;
import com.transsion.home.tv.TvCountrySelectDialog;
import com.transsion.home.tv.adapter.f;
import com.transsion.home.tv.bean.CountryItem;
import com.transsion.home.tv.bean.ImageInfo;
import com.transsion.home.tv.bean.StreamItem;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.home.tv.bean.TvChannelLoadMoreResult;
import com.transsion.home.tv.bean.TvChannelRefreshResult;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import ej.f;
import gl.a0;
import hj.i;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000£\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0006*\u0001[\b\u0007\u0018\u0000 _2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u0019\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u0017\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0011H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\rH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\tH\u0016¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\b/\u0010\u0004J\u000f\u00100\u001a\u00020\tH\u0016¢\u0006\u0004\b0\u0010\u0004J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103J\u0011\u00104\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b4\u0010*R\u001b\u0010:\u001a\u0002058BX\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR$\u0010G\u001a\u0012\u0012\u0004\u0012\u00020\u00110Cj\b\u0012\u0004\u0012\u00020\u0011`D8\u0002X\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001c\u0010L\u001a\b\u0012\u0004\u0012\u00020I0H8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010O\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010V\u001a\u00020S8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010Z\u001a\u00020W8\u0002X\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8\u0002X\u0004¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006`"}, d2 = {"Lcom/transsion/home/tv/fragment/TVChannelHomeFragment;", "Lcom/transsion/baseui/fragment/LazyFragment;", "Lgl/a0;", "<init>", "()V", "Lcom/transsion/home/tv/bean/TvChannelItem;", "item", "", "position", "", "R0", "(Lcom/transsion/home/tv/bean/TvChannelItem;I)V", "T0", "", "showEmpty", "Y0", "(Z)V", "", "timezone", "W0", "(Ljava/lang/String;)V", "X0", "initExposureHelper", "Landroidx/fragment/app/FragmentActivity;", "S0", "()Landroidx/fragment/app/FragmentActivity;", "Z0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "lazyLoadData", "Landroid/view/LayoutInflater;", "inflater", "E0", "(Landroid/view/LayoutInflater;)Lgl/a0;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "isShowPageStateLayoutTitle", "()Z", "Landroid/view/View;", "getNoNetworkView", "()Landroid/view/View;", "initViewData", "initViewModel", "initListener", "retryLoadData", "onPause", "onDestroyView", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "getLoadingView", "Lcom/transsion/home/tv/TVChannelHomeViewModel;", "a", "Lkotlin/Lazy;", "F0", "()Lcom/transsion/home/tv/TVChannelHomeViewModel;", "viewModel", "Lcom/transsion/home/tv/adapter/f;", "b", "Lcom/transsion/home/tv/adapter/f;", "channelAdapter", "Lhl/b;", "c", "Lhl/b;", "exposureHelper", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "d", "Ljava/util/HashSet;", "exposedChannelIds", "", "Lcom/transsion/home/tv/bean/CountryItem;", "e", "Ljava/util/List;", "countryList", "f", "Z", "pendingScrollToTopAfterCountryChange", "g", "Ljava/lang/String;", "currentTimezone", "", "h", "J", "loadStartTime", "Landroid/os/Handler;", "i", "Landroid/os/Handler;", "timeHandler", "com/transsion/home/tv/fragment/TVChannelHomeFragment$timeUpdateRunnable$1", "j", "Lcom/transsion/home/tv/fragment/TVChannelHomeFragment$timeUpdateRunnable$1;", "timeUpdateRunnable", "k", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TVChannelHomeFragment extends LazyFragment<a0> {

    /* renamed from: k  reason: collision with root package name */
    public static final a f54692k = new a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    public static final int f54693l = 8;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public static String f54694m = "TVChannel";
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public static final Map f54695n;

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f54696a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public f f54697b;

    /* renamed from: c  reason: collision with root package name */
    private hl.b f54698c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final HashSet f54699d = new HashSet();

    /* renamed from: e  reason: collision with root package name */
    private List f54700e = CollectionsKt.l();

    /* renamed from: f  reason: collision with root package name */
    private boolean f54701f;

    /* renamed from: g  reason: collision with root package name */
    private String f54702g;

    /* renamed from: h  reason: collision with root package name */
    private long f54703h = -1;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final Handler f54704i = new Handler(Looper.getMainLooper());

    /* renamed from: j  reason: collision with root package name */
    private final TVChannelHomeFragment$timeUpdateRunnable$1 f54705j = new TVChannelHomeFragment$timeUpdateRunnable$1(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return TVChannelHomeFragment.f54694m;
        }

        public final String b(int i11) {
            String str = (String) TVChannelHomeFragment.f54695n.get(Integer.valueOf(i11));
            if (str == null) {
                return a();
            }
            return str;
        }

        public final TVChannelHomeFragment c(int i11, String str) {
            Intrinsics.h(str, "tabCode");
            TVChannelHomeFragment tVChannelHomeFragment = new TVChannelHomeFragment();
            if (!TextUtils.isEmpty(str)) {
                TVChannelHomeFragment.f54692k.d(str);
            }
            if (!TVChannelHomeFragment.f54695n.containsKey(Integer.valueOf(i11))) {
                TVChannelHomeFragment.f54695n.put(Integer.valueOf(i11), str);
            }
            tVChannelHomeFragment.setArguments(d.b(TuplesKt.a("tab_id", Integer.valueOf(i11)), TuplesKt.a(WebConstants.TAB_CODE, str)));
            return tVChannelHomeFragment;
        }

        public final void d(String str) {
            Intrinsics.h(str, "<set-?>");
            TVChannelHomeFragment.f54694m = str;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements hl.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TVChannelHomeFragment f54706a;

        b(TVChannelHomeFragment tVChannelHomeFragment) {
            this.f54706a = tVChannelHomeFragment;
        }

        public void a(int i11, long j11, View view) {
            List<Object> data;
            OperateItem operateItem;
            TvChannelItem tvChannelItem;
            List<StreamItem> streams;
            StreamItem streamItem;
            String url;
            String str;
            List<StreamItem> streams2;
            StreamItem streamItem2;
            f y02 = this.f54706a.f54697b;
            if (y02 != null && (data = y02.getData()) != null && (operateItem = (OperateItem) CollectionsKt.l0(data, i11)) != null && Intrinsics.c(operateItem.getType(), PostItemType.TV_CHANNEL_ITEM.getValue()) && (tvChannelItem = operateItem.getTvChannelItem()) != null && (streams = tvChannelItem.getStreams()) != null && (streamItem = streams.get(0)) != null && (url = streamItem.getUrl()) != null && !this.f54706a.f54699d.contains(url)) {
                this.f54706a.f54699d.add(url);
                HashMap hashMap = new HashMap();
                TvChannelItem tvChannelItem2 = operateItem.getTvChannelItem();
                String str2 = "";
                if (tvChannelItem2 == null || (streams2 = tvChannelItem2.getStreams()) == null || (streamItem2 = streams2.get(0)) == null || (str = streamItem2.getUrl()) == null) {
                    str = str2;
                }
                hashMap.put("content_id", str);
                String title = operateItem.getTitle();
                if (title != null) {
                    str2 = title;
                }
                hashMap.put("opt_title", str2);
                hashMap.put(RequestParameters.POSITION, String.valueOf(i11));
                i.f61672a.E(TVChannelHomeFragment.f54692k.a(), hashMap, BrowseType.CONTENT);
            }
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f54707a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f54707a = function1;
        }

        public final Function a() {
            return this.f54707a;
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
            this.f54707a.invoke(obj);
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Integer.valueOf(HomeTabId.TVChannel.getValue()), f54694m);
        linkedHashMap.put(Integer.valueOf(HomeTabId.UGC_TVChannel.getValue()), "ugc_tv_channel");
        f54695n = linkedHashMap;
    }

    public TVChannelHomeFragment() {
        TVChannelHomeFragment$special$$inlined$viewModels$default$1 tVChannelHomeFragment$special$$inlined$viewModels$default$1 = new TVChannelHomeFragment$special$$inlined$viewModels$default$1(this);
        this.f54696a = FragmentViewModelLazyKt.a(this, Reflection.b(TVChannelHomeViewModel.class), new TVChannelHomeFragment$special$$inlined$viewModels$default$2(tVChannelHomeFragment$special$$inlined$viewModels$default$1), new TVChannelHomeFragment$special$$inlined$viewModels$default$3(tVChannelHomeFragment$special$$inlined$viewModels$default$1, this));
    }

    private final TVChannelHomeViewModel F0() {
        return (TVChannelHomeViewModel) this.f54696a.getValue();
    }

    /* access modifiers changed from: private */
    public static final void G0(TVChannelHomeFragment tVChannelHomeFragment, View view) {
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", "country_select");
        hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, RewardPlus.ICON);
        i.f61672a.q(f54694m, hashMap, ClickType.FEATURE);
        tVChannelHomeFragment.T0();
    }

    /* access modifiers changed from: private */
    public static final void H0(TVChannelHomeFragment tVChannelHomeFragment) {
        tVChannelHomeFragment.F0().x();
    }

    /* access modifiers changed from: private */
    public static final Unit I0(TVChannelHomeFragment tVChannelHomeFragment, TvChannelItem tvChannelItem, int i11) {
        Intrinsics.h(tvChannelItem, WebConstants.FIELD_ITEM);
        tVChannelHomeFragment.R0(tvChannelItem, i11);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit J0(TVChannelHomeFragment tVChannelHomeFragment, int i11) {
        RecyclerView.m mVar;
        hl.b bVar;
        RecyclerView recyclerView;
        a0 a0Var = (a0) tVChannelHomeFragment.getMViewBinding();
        LinearLayoutManager linearLayoutManager = null;
        if (a0Var == null || (recyclerView = a0Var.f61334g) == null) {
            mVar = null;
        } else {
            mVar = recyclerView.getLayoutManager();
        }
        if (mVar instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) mVar;
        }
        if (!(linearLayoutManager == null || (bVar = tVChannelHomeFragment.f54698c) == null)) {
            bVar.h(linearLayoutManager, i11, true);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final String K0(TVChannelHomeFragment tVChannelHomeFragment) {
        return tVChannelHomeFragment.F0().n();
    }

    /* access modifiers changed from: private */
    public static final void L0(TVChannelHomeFragment tVChannelHomeFragment) {
        tVChannelHomeFragment.F0().u();
    }

    /* access modifiers changed from: private */
    public static final Unit M0(TVChannelHomeFragment tVChannelHomeFragment, TvChannelRefreshResult tvChannelRefreshResult) {
        boolean z10;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        if (tVChannelHomeFragment.S0() == null) {
            return Unit.f74408a;
        }
        a0 a0Var = (a0) tVChannelHomeFragment.getMViewBinding();
        if (a0Var == null) {
            return Unit.f74408a;
        }
        f fVar = tVChannelHomeFragment.f54697b;
        if (fVar == null) {
            return Unit.f74408a;
        }
        tVChannelHomeFragment.showContentView();
        boolean z11 = false;
        a0Var.f61335h.setRefreshing(false);
        if (tvChannelRefreshResult == null) {
            if (fVar.h0().r()) {
                fVar.h0().v();
            }
            if (fVar.getItemCount() == 0) {
                z11 = true;
            }
            tVChannelHomeFragment.Y0(z11);
            return Unit.f74408a;
        }
        hl.b bVar = tVChannelHomeFragment.f54698c;
        if (bVar != null) {
            bVar.e();
        }
        fVar.n1(tvChannelRefreshResult.getList());
        if (tVChannelHomeFragment.f54701f) {
            a0 a0Var2 = (a0) tVChannelHomeFragment.getMViewBinding();
            if (!(a0Var2 == null || (recyclerView2 = a0Var2.f61334g) == null)) {
                recyclerView2.scrollToPosition(0);
            }
            tVChannelHomeFragment.f54701f = false;
        }
        if (fVar.getItemCount() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        tVChannelHomeFragment.Y0(z10);
        if (!tvChannelRefreshResult.getHasMore()) {
            r6.f.u(fVar.h0(), false, 1, (Object) null);
        } else {
            fVar.h0().s();
        }
        a0 a0Var3 = (a0) tVChannelHomeFragment.getMViewBinding();
        if (!(a0Var3 == null || (recyclerView = a0Var3.f61334g) == null)) {
            recyclerView.post(new b(tVChannelHomeFragment));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void N0(TVChannelHomeFragment tVChannelHomeFragment) {
        RecyclerView.m mVar;
        hl.b bVar;
        RecyclerView recyclerView;
        a0 a0Var = (a0) tVChannelHomeFragment.getMViewBinding();
        LinearLayoutManager linearLayoutManager = null;
        if (a0Var == null || (recyclerView = a0Var.f61334g) == null) {
            mVar = null;
        } else {
            mVar = recyclerView.getLayoutManager();
        }
        if (mVar instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) mVar;
        }
        if (linearLayoutManager != null && (bVar = tVChannelHomeFragment.f54698c) != null) {
            bVar.i(linearLayoutManager, true);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit O0(TVChannelHomeFragment tVChannelHomeFragment, TvChannelLoadMoreResult tvChannelLoadMoreResult) {
        if (tVChannelHomeFragment.S0() == null) {
            return Unit.f74408a;
        }
        f fVar = tVChannelHomeFragment.f54697b;
        if (fVar == null) {
            return Unit.f74408a;
        }
        if (tvChannelLoadMoreResult == null) {
            if (fVar.h0().r()) {
                fVar.h0().v();
            }
            return Unit.f74408a;
        }
        fVar.q(tvChannelLoadMoreResult.getAppendList());
        if (fVar.h0().r()) {
            fVar.h0().s();
        }
        boolean z10 = true;
        if (!tvChannelLoadMoreResult.getHasMore()) {
            r6.f.u(fVar.h0(), false, 1, (Object) null);
        }
        if (fVar.getItemCount() != 0) {
            z10 = false;
        }
        tVChannelHomeFragment.Y0(z10);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit P0(TVChannelHomeFragment tVChannelHomeFragment, List list) {
        HashMap g11;
        Intrinsics.e(list);
        tVChannelHomeFragment.f54700e = list;
        if (list.isEmpty()) {
            return Unit.f74408a;
        }
        hj.b logViewConfig = tVChannelHomeFragment.getLogViewConfig();
        if (logViewConfig != null && !logViewConfig.i()) {
            hj.b logViewConfig2 = tVChannelHomeFragment.getLogViewConfig();
            if (logViewConfig2 != null) {
                logViewConfig2.k(true);
            }
            hj.b logViewConfig3 = tVChannelHomeFragment.getLogViewConfig();
            if (!(logViewConfig3 == null || (g11 = logViewConfig3.g()) == null)) {
                String str = (String) g11.put("load_duration", String.valueOf(System.currentTimeMillis() - tVChannelHomeFragment.f54703h));
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Q0(TVChannelHomeFragment tVChannelHomeFragment, CountryItem countryItem) {
        String str;
        String str2;
        ImageInfo countryFlagImage;
        if (tVChannelHomeFragment.S0() == null) {
            return Unit.f74408a;
        }
        a0 a0Var = (a0) tVChannelHomeFragment.getMViewBinding();
        if (a0Var == null) {
            return Unit.f74408a;
        }
        TextView textView = a0Var.f61337j;
        String str3 = null;
        if (countryItem != null) {
            str = countryItem.getCountryName();
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        if (countryItem == null || (countryFlagImage = countryItem.getCountryFlagImage()) == null) {
            str2 = null;
        } else {
            str2 = countryFlagImage.getUrl();
        }
        if (str2 == null) {
            str2 = "";
        }
        if (TextUtils.isEmpty(str2)) {
            a0Var.f61332e.setImageResource(R$drawable.ic_tv_country_flag_default);
        } else {
            f.a aVar = ej.f.f61182a;
            Context context = a0Var.getRoot().getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b i11 = aVar.m(context).g(str2).l(str2).i(R$drawable.ic_tv_country_flag_default);
            ShapeableImageView shapeableImageView = a0Var.f61332e;
            Intrinsics.g(shapeableImageView, "ivCountryFlag");
            i11.d(shapeableImageView);
        }
        if (countryItem != null) {
            str3 = countryItem.getTimezone();
        }
        if (str3 == null || str3.length() == 0) {
            tVChannelHomeFragment.X0();
            a0Var.f61339l.setText("");
        } else {
            tVChannelHomeFragment.W0(str3);
        }
        return Unit.f74408a;
    }

    private final void R0(TvChannelItem tvChannelItem, int i11) {
        String str;
        StreamItem streamItem;
        FragmentActivity S0 = S0();
        if (S0 != null) {
            HashMap hashMap = new HashMap();
            List<StreamItem> streams = tvChannelItem.getStreams();
            String str2 = "";
            if (streams == null || (streamItem = streams.get(0)) == null || (str = streamItem.getUrl()) == null) {
                str = str2;
            }
            hashMap.put("content_id", str);
            String title = tvChannelItem.getTitle();
            if (title != null) {
                str2 = title;
            }
            hashMap.put("opt_title", str2);
            hashMap.put(RequestParameters.POSITION, String.valueOf(i11));
            i.f61672a.q(f54694m, hashMap, ClickType.CONTENT);
            if (TextUtils.isEmpty(tvChannelItem.getChannelId())) {
                uh.b.f35468a.e("This page is unavailable");
            } else {
                Navigator.x(TheRouter.c("/home/tv_live_detail").K(TmcStartParams.KEY_CHANNEL_ID, tvChannelItem.getChannelId()).K("countryCode", tvChannelItem.getCountryCode()), S0, (bg.c) null, 2, (Object) null);
            }
        }
    }

    private final FragmentActivity S0() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return null;
        }
        return activity;
    }

    private final void T0() {
        BaseHomeSubFragment baseHomeSubFragment;
        int i11;
        if (!this.f54700e.isEmpty()) {
            Fragment parentFragment = getParentFragment();
            String str = null;
            if (parentFragment instanceof BaseHomeSubFragment) {
                baseHomeSubFragment = (BaseHomeSubFragment) parentFragment;
            } else {
                baseHomeSubFragment = null;
            }
            if (baseHomeSubFragment != null) {
                i11 = baseHomeSubFragment.h0();
            } else {
                i11 = 0;
            }
            int c11 = y.c() - i11;
            CountryItem countryItem = (CountryItem) F0().q().f();
            if (countryItem != null) {
                str = countryItem.getCountryCode();
            }
            TvCountrySelectDialog a11 = TvCountrySelectDialog.f54659j.a(this.f54700e, c11, str);
            a11.x0(new c(this));
            a11.y0(new d());
            a11.l0(this, "tv_country_select");
            HashMap hashMap = new HashMap();
            hashMap.put("dialog_name", "country_select");
            i.f61672a.s(f54694m, "dialog_show", hashMap);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit U0(TVChannelHomeFragment tVChannelHomeFragment, CountryItem countryItem) {
        Intrinsics.h(countryItem, PlaceTypes.COUNTRY);
        tVChannelHomeFragment.f54701f = true;
        tVChannelHomeFragment.F0().B(countryItem);
        HashMap hashMap = new HashMap();
        String countryName = countryItem.getCountryName();
        if (countryName == null) {
            countryName = "";
        }
        hashMap.put("module_name", countryName);
        hashMap.put("dialog_name", "country_select");
        i.f61672a.q(f54694m, hashMap, ClickType.FEATURE);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit V0() {
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", "close");
        hashMap.put("dialog_name", "country_select");
        i.f61672a.q(f54694m, hashMap, ClickType.FEATURE);
        return Unit.f74408a;
    }

    private final void W0(String str) {
        this.f54704i.removeCallbacks(this.f54705j);
        this.f54702g = str;
        this.f54705j.run();
    }

    private final void X0() {
        this.f54704i.removeCallbacks(this.f54705j);
        this.f54702g = null;
    }

    private final void Y0(boolean z10) {
        int i11;
        a0 a0Var = (a0) getMViewBinding();
        if (a0Var != null) {
            ConstraintLayout constraintLayout = a0Var.f61329b;
            int i12 = 8;
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            constraintLayout.setVisibility(i11);
            RecyclerView recyclerView = a0Var.f61334g;
            if (!z10) {
                i12 = 0;
            }
            recyclerView.setVisibility(i12);
        }
    }

    /* access modifiers changed from: private */
    public final void Z0() {
        FragmentActivity S0;
        a0 a0Var;
        String str = this.f54702g;
        if (str != null && (S0 = S0()) != null && (a0Var = (a0) getMViewBinding()) != null) {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("h:mm a", Locale.ENGLISH);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone(str));
                a0Var.f61339l.setText(S0.getString(R$string.home_tv_local_time, new Object[]{simpleDateFormat.format(new Date())}));
            } catch (Exception e11) {
                a.C0299a aVar = lg.a.f27369a;
                String message = e11.getMessage();
                aVar.i("TVChannelHomeFragment", "updateLocalTime error: " + message, false);
            }
        }
    }

    private final void initExposureHelper() {
        if (this.f54698c == null) {
            hl.b bVar = new hl.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
            this.f54698c = bVar;
            bVar.l(2);
        }
    }

    /* renamed from: E0 */
    public a0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        a0 c11 = a0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public View getLoadingView() {
        return LayoutInflater.from(requireContext()).inflate(R$layout.default_tv_live_home_skeleton_drawing_layout, getFlStateView(), false);
    }

    public View getNoNetworkView() {
        NoNetworkBigView noNetworkBigView;
        View noNetworkView = super.getNoNetworkView();
        if (noNetworkView instanceof NoNetworkBigView) {
            noNetworkBigView = (NoNetworkBigView) noNetworkView;
        } else {
            noNetworkBigView = null;
        }
        if (noNetworkBigView != null) {
            NoNetworkBigView.showTitle$default(noNetworkBigView, false, (String) null, 2, (Object) null);
        }
        return noNetworkView;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        SwipeRefreshLayout swipeRefreshLayout;
        BLConstraintLayout bLConstraintLayout;
        a0 a0Var = (a0) getMViewBinding();
        if (!(a0Var == null || (bLConstraintLayout = a0Var.f61330c) == null)) {
            bLConstraintLayout.setOnClickListener(new a(this));
        }
        a0 a0Var2 = (a0) getMViewBinding();
        if (a0Var2 != null && (swipeRefreshLayout = a0Var2.f61335h) != null) {
            swipeRefreshLayout.setOnRefreshListener(new e(this));
        }
    }

    public void initViewData() {
        BaseHomeSubFragment baseHomeSubFragment;
        int e02;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof BaseHomeSubFragment) {
            baseHomeSubFragment = (BaseHomeSubFragment) parentFragment;
        } else {
            baseHomeSubFragment = null;
        }
        if (baseHomeSubFragment == null) {
            lg.a.f27369a.i("TVChannelHomeFragment", "initViewData hostFragment is null", true);
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            e02 = arguments.getInt("tab_id");
        } else {
            e02 = baseHomeSubFragment.e0();
        }
        com.transsion.home.tv.adapter.f fVar = new com.transsion.home.tv.adapter.f(baseHomeSubFragment, new f(this), e02, false, 0, new g(this), (Function1) null, new h(this), 88, (DefaultConstructorMarker) null);
        this.f54697b = fVar;
        a0 a0Var = (a0) getMViewBinding();
        if (!(a0Var == null || (recyclerView3 = a0Var.f61334g) == null)) {
            recyclerView3.setLayoutManager(new NpaLinearLayoutManager(recyclerView3.getContext()));
            recyclerView3.setItemAnimator((RecyclerView.j) null);
            recyclerView3.setAdapter(fVar);
        }
        initExposureHelper();
        hl.b bVar = this.f54698c;
        if (bVar != null) {
            a0 a0Var2 = (a0) getMViewBinding();
            if (!(a0Var2 == null || (recyclerView2 = a0Var2.f61334g) == null)) {
                recyclerView2.removeOnScrollListener(bVar);
            }
            a0 a0Var3 = (a0) getMViewBinding();
            if (!(a0Var3 == null || (recyclerView = a0Var3.f61334g) == null)) {
                recyclerView.addOnScrollListener(bVar);
            }
        }
        fVar.h0().D(new i(this));
    }

    public void initViewModel() {
        F0().m().j(getViewLifecycleOwner(), new c(new j(this)));
        F0().q().j(getViewLifecycleOwner(), new c(new k(this)));
        F0().p().j(getViewLifecycleOwner(), new c(new l(this)));
        F0().o().j(getViewLifecycleOwner(), new c(new m(this)));
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public void lazyLoadData() {
        showLoadingView();
        F0().t();
        this.f54703h = System.currentTimeMillis();
    }

    public hj.b newLogViewConfig() {
        return new hj.b(f54694m, false, 2, (DefaultConstructorMarker) null);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public void onDestroyView() {
        super.onDestroyView();
        X0();
        hl.b bVar = this.f54698c;
        if (bVar != null) {
            bVar.e();
        }
        this.f54697b = null;
        this.f54698c = null;
    }

    public void onPause() {
        super.onPause();
        hl.b bVar = this.f54698c;
        if (bVar != null) {
            bVar.e();
        }
    }

    public void retryLoadData() {
        F0().t();
    }
}
