package com.transsion.home.fragment.tab;

import ak.g;
import ak.o;
import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.blankj.utilcode.util.a0;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.StateView;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.view.r;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$string;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.home.activity.OperateActivity;
import com.transsion.home.adapter.suboperate.SubTabAdapter;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.CustomData;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingData;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.SingleImagePage;
import com.transsion.home.bean.SubOperateData;
import com.transsion.home.bean.TrendingRespData;
import com.transsion.home.bean.TrendingRespItem;
import com.transsion.home.fragment.bottom.BottomOpFragment;
import com.transsion.home.fragment.home.HomeFragment;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import com.transsion.home.viewmodel.SubTabViewModel;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberRemindData;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.web.api.WebConstants;
import gl.m0;
import gl.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import lg.a;
import nh.m;
import nh.n;
import rl.h;

@SourceDebugExtension
@Metadata(d1 = {"\u0000©\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\f\n\u0002\b\u0007*\u0001m\b\u0007\u0018\u0000 q2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u0019\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u0004J!\u0010*\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b*\u0010(J\u000f\u0010+\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0005H\u0016¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u0005H\u0016¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0005H\u0016¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\u0005H\u0016¢\u0006\u0004\b/\u0010\u0004J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\r\u00104\u001a\u000203¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u000203H\u0016¢\u0006\u0004\b6\u00105J\u000f\u00107\u001a\u00020\u0005H\u0016¢\u0006\u0004\b7\u0010\u0004J\u0011\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b9\u0010:J\u001f\u0010>\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u00072\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001b\u0010M\u001a\u00020H8BX\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010T\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010SR$\u0010X\u001a\u0010\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020\u0005\u0018\u00010U8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010WR$\u0010]\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002030Z\u0018\u00010Y8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010_\u001a\u00020N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010PR\u0016\u0010c\u001a\u00020`8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010f\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010h\u001a\u00020N8\u0002X\u0004¢\u0006\u0006\n\u0004\bg\u0010PR\u0016\u0010j\u001a\u00020N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bi\u0010PR,\u0010l\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020\u00050U\u0012\u0004\u0012\u00020\u00050U8\u0002X\u0004¢\u0006\u0006\n\u0004\bk\u0010WR\u0014\u0010p\u001a\u00020m8\u0002X\u0004¢\u0006\u0006\n\u0004\bn\u0010o¨\u0006s"}, d2 = {"Lcom/transsion/home/fragment/tab/SubTabFragment;", "Lcom/transsion/home/fragment/tab/BaseHomeSubFragment;", "Lgl/y;", "<init>", "()V", "", "m0", "", "Y0", "()I", "v1", "j1", "U0", "", "alpha", "A1", "(F)V", "X0", "()F", "t1", "B1", "Landroid/view/View;", "getNoNetworkView", "()Landroid/view/View;", "V0", "p1", "Lcom/transsion/memberapi/MemberRemindData;", "remindData", "s1", "(Lcom/transsion/memberapi/MemberRemindData;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "c1", "(Landroid/view/LayoutInflater;)Lgl/y;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "p0", "initData", "onResume", "onDestroyView", "startLoading", "hideLoading", "lazyLoadData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "", "getPageName", "()Ljava/lang/String;", "g0", "c0", "Landroidx/recyclerview/widget/RecyclerView;", "f0", "()Landroidx/recyclerview/widget/RecyclerView;", "lastAdPosition", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "wrapperNativeManager", "l0", "(ILcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V", "Lcom/transsion/home/viewmodel/SubTabViewModel;", "g", "Lcom/transsion/home/viewmodel/SubTabViewModel;", "mViewModel", "Lcom/transsion/home/adapter/suboperate/SubTabAdapter;", "h", "Lcom/transsion/home/adapter/suboperate/SubTabAdapter;", "mMainAdapter", "Lcom/transsion/home/viewmodel/HomePreferencesViewModel;", "i", "Lkotlin/Lazy;", "Z0", "()Lcom/transsion/home/viewmodel/HomePreferencesViewModel;", "homePreferencesViewModel", "", "j", "Z", "mHasTranslateWindow", "k", "I", "mHeaderBgHeight", "Lkotlin/Function1;", "l", "Lkotlin/jvm/functions/Function1;", "mPermissionCallback", "Landroidx/activity/result/b;", "", "m", "Landroidx/activity/result/b;", "mLauncher", "n", "mIsFirstRender", "", "o", "J", "loadStartTime", "p", "Landroid/view/View;", "mNoNetworkView", "q", "isUGCMode", "r", "isViewInitialized", "s", "mOnAppointmentClick", "com/transsion/home/fragment/tab/SubTabFragment$d", "t", "Lcom/transsion/home/fragment/tab/SubTabFragment$d;", "mRecycleScrollListener", "u", "a", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubTabFragment extends BaseHomeSubFragment<y> {

    /* renamed from: u  reason: collision with root package name */
    public static final a f54435u = new a((DefaultConstructorMarker) null);

    /* renamed from: v  reason: collision with root package name */
    public static final int f54436v = 8;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public static final Map f54437w;

    /* renamed from: g  reason: collision with root package name */
    private SubTabViewModel f54438g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public SubTabAdapter f54439h;

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f54440i = LazyKt.b(new p0(this));
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f54441j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f54442k;

    /* renamed from: l  reason: collision with root package name */
    private Function1 f54443l;

    /* renamed from: m  reason: collision with root package name */
    private androidx.activity.result.b f54444m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f54445n = true;

    /* renamed from: o  reason: collision with root package name */
    private long f54446o = -1;

    /* renamed from: p  reason: collision with root package name */
    private View f54447p;

    /* renamed from: q  reason: collision with root package name */
    private final boolean f54448q = g.f50097a.b();

    /* renamed from: r  reason: collision with root package name */
    private boolean f54449r;

    /* renamed from: s  reason: collision with root package name */
    private final Function1 f54450s = new q0(this);

    /* renamed from: t  reason: collision with root package name */
    private final d f54451t = new d(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(int i11) {
            String str = (String) SubTabFragment.f54437w.get(Integer.valueOf(i11));
            if (str == null) {
                return "home_sub_operate";
            }
            return str;
        }

        public final SubTabFragment b(int i11, String str) {
            if (!SubTabFragment.f54437w.containsKey(Integer.valueOf(i11)) && str != null) {
                SubTabFragment.f54437w.put(Integer.valueOf(i11), str);
            }
            Bundle bundle = new Bundle();
            bundle.putInt("tab_id", i11);
            bundle.putString(WebConstants.TAB_CODE, str);
            SubTabFragment subTabFragment = new SubTabFragment();
            subTabFragment.setArguments(bundle);
            return subTabFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends DiffUtil.e {
        b() {
        }

        /* renamed from: a */
        public boolean areContentsTheSame(OperateItem operateItem, OperateItem operateItem2) {
            String str;
            Intrinsics.h(operateItem, "oldItem");
            Intrinsics.h(operateItem2, "newItem");
            Subject feedsSubject = operateItem.getFeedsSubject();
            String str2 = null;
            if (feedsSubject != null) {
                str = feedsSubject.getSubjectId();
            } else {
                str = null;
            }
            Subject feedsSubject2 = operateItem2.getFeedsSubject();
            if (feedsSubject2 != null) {
                str2 = feedsSubject2.getSubjectId();
            }
            return Intrinsics.c(str, str2);
        }

        /* renamed from: b */
        public boolean areItemsTheSame(OperateItem operateItem, OperateItem operateItem2) {
            Integer num;
            Intrinsics.h(operateItem, "oldItem");
            Intrinsics.h(operateItem2, "newItem");
            Subject feedsSubject = operateItem.getFeedsSubject();
            Integer num2 = null;
            if (feedsSubject != null) {
                num = feedsSubject.getSubjectType();
            } else {
                num = null;
            }
            Subject feedsSubject2 = operateItem2.getFeedsSubject();
            if (feedsSubject2 != null) {
                num2 = feedsSubject2.getSubjectType();
            }
            return Intrinsics.c(num, num2);
        }
    }

    /* compiled from: source */
    public static final class c extends GridLayoutManager.c {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ SubTabFragment f54452e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f54453f;

        c(SubTabFragment subTabFragment, int i11) {
            this.f54452e = subTabFragment;
            this.f54453f = i11;
        }

        public int f(int i11) {
            Integer num;
            SubTabAdapter R0 = this.f54452e.f54439h;
            if (R0 != null) {
                num = Integer.valueOf(R0.getItemViewType(i11));
            } else {
                num = null;
            }
            int ordinal = PostItemType.PREFERENCES.ordinal();
            if (num != null && num.intValue() == ordinal) {
                return this.f54453f;
            }
            int ordinal2 = PostItemType.SUBJECT.ordinal();
            if (num == null || num.intValue() != ordinal2) {
                int ordinal3 = PostItemType.SINGLE_SUBJECT.ordinal();
                if (num == null || num.intValue() != ordinal3) {
                    int ordinal4 = PostItemType.TRENDING_FEES_GRID.ordinal();
                    if (num == null || num.intValue() != ordinal4) {
                        return this.f54453f;
                    }
                }
            }
            return 1;
        }
    }

    /* compiled from: source */
    public static final class d extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SubTabFragment f54454a;

        d(SubTabFragment subTabFragment) {
            this.f54454a = subTabFragment;
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.h(recyclerView, "recyclerView");
            if (this.f54454a.f54441j) {
                int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                SubTabFragment subTabFragment = this.f54454a;
                subTabFragment.A1(RangesKt.h((((float) computeVerticalScrollOffset) * 1.0f) / ((float) subTabFragment.f54442k), 1.0f));
                if (!this.f54454a.k0() && this.f54454a.X0() < 0.7f) {
                    this.f54454a.b0(true);
                } else if (this.f54454a.k0() && this.f54454a.X0() >= 0.7f) {
                    this.f54454a.b0(false);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class e implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SubTabFragment f54455a;

        e(SubTabFragment subTabFragment) {
            this.f54455a = subTabFragment;
        }

        public void onConnected() {
            n.a.a(this);
        }

        public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
            SubTabAdapter R0;
            List<Object> data;
            Intrinsics.h(network, "network");
            Intrinsics.h(networkCapabilities, "networkCapabilities");
            if (this.f54455a.isResumed() && (R0 = this.f54455a.f54439h) != null && (data = R0.getData()) != null && data.isEmpty()) {
                this.f54455a.t1();
            }
        }

        public void onDisconnected() {
        }
    }

    /* compiled from: source */
    static final class f implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f54456a;

        f(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f54456a = function1;
        }

        public final Function a() {
            return this.f54456a;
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
            this.f54456a.invoke(obj);
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Integer.valueOf(HomeTabId.Trending.getValue()), "Trending");
        linkedHashMap.put(Integer.valueOf(HomeTabId.UGC_Trending.getValue()), "UgcTrending");
        f54437w = linkedHashMap;
    }

    /* access modifiers changed from: private */
    public final void A1(float f11) {
        View view;
        y yVar = (y) getMViewBinding();
        if (yVar != null && (view = yVar.f61564b) != null) {
            view.setAlpha(f11);
        }
    }

    private final void B1() {
        new Handler(Looper.getMainLooper()).postDelayed(new e0(this), 200);
    }

    /* access modifiers changed from: private */
    public static final void C1(SubTabFragment subTabFragment) {
        View view;
        SwipeRefreshLayout swipeRefreshLayout;
        if (!subTabFragment.isDetached() && subTabFragment.isAdded() && subTabFragment.getContext() != null) {
            if (m.f34545a.e()) {
                view = subTabFragment.V0();
            } else {
                view = subTabFragment.getNoNetworkView();
            }
            SubTabAdapter subTabAdapter = subTabFragment.f54439h;
            if (subTabAdapter != null) {
                subTabAdapter.Y0(view);
            }
            subTabFragment.U0();
            y yVar = (y) subTabFragment.getMViewBinding();
            if (yVar != null && (swipeRefreshLayout = yVar.f61568f) != null) {
                swipeRefreshLayout.setEnabled(false);
            }
        }
    }

    private final void U0() {
        ViewGroup.LayoutParams layoutParams;
        int i11;
        SwipeRefreshLayout swipeRefreshLayout;
        RecyclerView recyclerView;
        SwipeRefreshLayout swipeRefreshLayout2;
        Guideline guideline;
        View view;
        SwipeRefreshLayout swipeRefreshLayout3;
        RecyclerView recyclerView2;
        SwipeRefreshLayout swipeRefreshLayout4;
        Guideline guideline2;
        Guideline guideline3;
        y yVar = (y) getMViewBinding();
        if (yVar == null || (guideline3 = yVar.f61566d) == null) {
            layoutParams = null;
        } else {
            layoutParams = guideline3.getLayoutParams();
        }
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        if (this.f54441j) {
            bVar.f9190a = 0;
            y yVar2 = (y) getMViewBinding();
            if (!(yVar2 == null || (guideline2 = yVar2.f61566d) == null)) {
                guideline2.setLayoutParams(bVar);
            }
            y yVar3 = (y) getMViewBinding();
            if (!(yVar3 == null || (swipeRefreshLayout4 = yVar3.f61568f) == null)) {
                swipeRefreshLayout4.invalidate();
            }
            A1(0.0f);
            b0(true);
            y yVar4 = (y) getMViewBinding();
            if (!(yVar4 == null || (recyclerView2 = yVar4.f61567e) == null)) {
                recyclerView2.addOnScrollListener(this.f54451t);
            }
            y yVar5 = (y) getMViewBinding();
            if (yVar5 != null && (swipeRefreshLayout3 = yVar5.f61568f) != null) {
                int i12 = this.f54442k;
                swipeRefreshLayout3.setProgressViewOffset(false, i12, a0.a(50.0f) + i12);
                return;
            }
            return;
        }
        y yVar6 = (y) getMViewBinding();
        if (yVar6 == null || (view = yVar6.f61564b) == null) {
            i11 = 0;
        } else {
            i11 = view.getHeight();
        }
        if (i11 <= 0) {
            i11 = this.f54442k;
        }
        bVar.f9190a = i11;
        y yVar7 = (y) getMViewBinding();
        if (!(yVar7 == null || (guideline = yVar7.f61566d) == null)) {
            guideline.setLayoutParams(bVar);
        }
        y yVar8 = (y) getMViewBinding();
        if (!(yVar8 == null || (swipeRefreshLayout2 = yVar8.f61568f) == null)) {
            swipeRefreshLayout2.invalidate();
        }
        A1(1.0f);
        b0(false);
        y yVar9 = (y) getMViewBinding();
        if (!(yVar9 == null || (recyclerView = yVar9.f61567e) == null)) {
            recyclerView.removeOnScrollListener(this.f54451t);
        }
        y yVar10 = (y) getMViewBinding();
        if (yVar10 != null && (swipeRefreshLayout = yVar10.f61568f) != null) {
            swipeRefreshLayout.setProgressViewOffset(false, 0, a0.a(50.0f));
        }
    }

    private final View V0() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        StateView stateView = new StateView(requireContext);
        stateView.showData(3, 1, false, "", "");
        stateView.retry(new h0(this));
        return stateView;
    }

    /* access modifiers changed from: private */
    public static final Unit W0(SubTabFragment subTabFragment) {
        subTabFragment.t1();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final float X0() {
        View view;
        y yVar = (y) getMViewBinding();
        if (yVar == null || (view = yVar.f61564b) == null) {
            return 0.0f;
        }
        return view.getAlpha();
    }

    private final int Y0() {
        View view;
        View view2;
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof HomeFragment) {
            return h0();
        }
        if (parentFragment instanceof BottomOpFragment) {
            Fragment parentFragment2 = getParentFragment();
            Intrinsics.f(parentFragment2, "null cannot be cast to non-null type com.transsion.home.fragment.bottom.BottomOpFragment");
            return ((BottomOpFragment) parentFragment2).c0();
        } else if (getActivity() instanceof OperateActivity) {
            int color = androidx.core.content.b.getColor(requireContext(), R$color.bg_02);
            y yVar = (y) getMViewBinding();
            if (!(yVar == null || (view2 = yVar.f61564b) == null)) {
                view2.setBackgroundColor(color);
            }
            FragmentActivity activity = getActivity();
            Intrinsics.f(activity, "null cannot be cast to non-null type com.transsion.home.activity.OperateActivity");
            return ((OperateActivity) activity).e0();
        } else {
            y yVar2 = (y) getMViewBinding();
            if (!(yVar2 == null || (view = yVar2.f61564b) == null)) {
                jg.c.h(view);
            }
            return 1;
        }
    }

    private final HomePreferencesViewModel Z0() {
        return (HomePreferencesViewModel) this.f54440i.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit a1(NoNetworkBigView noNetworkBigView, SubTabFragment subTabFragment) {
        jg.c.g(noNetworkBigView);
        subTabFragment.t1();
        r.b(subTabFragment.getPageName());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit b1(SubTabFragment subTabFragment) {
        r.c(subTabFragment.getPageName());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final HomePreferencesViewModel d1(SubTabFragment subTabFragment) {
        Fragment requireParentFragment = subTabFragment.requireParentFragment();
        Intrinsics.g(requireParentFragment, "requireParentFragment(...)");
        return (HomePreferencesViewModel) new v0((y0) requireParentFragment).a(HomePreferencesViewModel.class);
    }

    /* access modifiers changed from: private */
    public static final Unit e1(SubTabFragment subTabFragment, SubOperateData subOperateData) {
        List list;
        String str;
        List<OperateItem> items;
        r6.f h02;
        SwipeRefreshLayout swipeRefreshLayout;
        y yVar = (y) subTabFragment.getMViewBinding();
        if (!(yVar == null || (swipeRefreshLayout = yVar.f61568f) == null)) {
            swipeRefreshLayout.setEnabled(true);
        }
        SubTabAdapter subTabAdapter = subTabFragment.f54439h;
        if (!(subTabAdapter == null || (h02 = subTabAdapter.h0()) == null)) {
            h02.z(true);
        }
        if (subOperateData == null || (items = subOperateData.getItems()) == null || (list = CollectionsKt.U0(items)) == null) {
            list = new ArrayList();
        }
        String str2 = null;
        if (subOperateData != null) {
            str = subOperateData.getOps();
        } else {
            str = null;
        }
        h.c(list, str);
        HomePreferencesUiHelperKt.f(subTabFragment.d0(), subTabFragment.Z0(), list);
        SubTabAdapter subTabAdapter2 = subTabFragment.f54439h;
        if (subTabAdapter2 != null) {
            subTabAdapter2.n1(list);
        }
        subTabFragment.p1();
        String value = PostItemType.BANNER.getValue();
        OperateItem operateItem = (OperateItem) CollectionsKt.l0(list, 0);
        if (operateItem != null) {
            str2 = operateItem.getType();
        }
        subTabFragment.f54441j = Intrinsics.c(value, str2);
        if (subTabFragment.f54445n) {
            subTabFragment.U0();
            subTabFragment.f54445n = false;
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit f1(SubTabFragment subTabFragment, Function1 function1, SubOperateData subOperateData) {
        int i11;
        HashMap g11;
        List<OperateItem> items;
        subTabFragment.hideLoading();
        boolean z10 = false;
        if (subOperateData == null || (items = subOperateData.getItems()) == null) {
            i11 = 0;
        } else {
            i11 = items.size();
        }
        if (i11 <= 0) {
            subTabFragment.B1();
            return Unit.f74408a;
        }
        hj.b logViewConfig = subTabFragment.getLogViewConfig();
        if (logViewConfig != null && !logViewConfig.i()) {
            z10 = true;
        }
        if (z10) {
            hj.b logViewConfig2 = subTabFragment.getLogViewConfig();
            if (logViewConfig2 != null) {
                logViewConfig2.k(true);
            }
            hj.b logViewConfig3 = subTabFragment.getLogViewConfig();
            if (!(logViewConfig3 == null || (g11 = logViewConfig3.g()) == null)) {
                String str = (String) g11.put("load_duration", String.valueOf(System.currentTimeMillis() - subTabFragment.f54446o));
            }
        }
        function1.invoke(subOperateData);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit g1(SubTabFragment subTabFragment, Function1 function1, SubOperateData subOperateData) {
        int i11;
        List<OperateItem> items;
        subTabFragment.hideLoading();
        if (subOperateData == null || (items = subOperateData.getItems()) == null) {
            i11 = 0;
        } else {
            i11 = items.size();
        }
        if (i11 > 0) {
            subTabFragment.n0();
            function1.invoke(subOperateData);
        }
        return Unit.f74408a;
    }

    private final View getNoNetworkView() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView(requireContext);
        noNetworkBigView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        NoNetworkBigView.showTitle$default(noNetworkBigView, false, (String) null, 2, (Object) null);
        noNetworkBigView.retry(new i0(noNetworkBigView, this));
        noNetworkBigView.goToSetting(new k0(this));
        r.a(getPageName());
        this.f54447p = noNetworkBigView;
        Intrinsics.e(noNetworkBigView);
        return noNetworkBigView;
    }

    /* access modifiers changed from: private */
    public static final Unit h1(SubTabFragment subTabFragment, TrendingRespData trendingRespData) {
        int i11;
        boolean z10;
        r6.f h02;
        r6.f h03;
        Pager pager;
        ConstraintLayout b11;
        Collection collection;
        List<OperateItem> transferData;
        List<TrendingRespItem> items;
        if (trendingRespData == null || (items = trendingRespData.getItems()) == null) {
            i11 = 0;
        } else {
            i11 = items.size();
        }
        if (i11 > 0) {
            SubTabAdapter subTabAdapter = subTabFragment.f54439h;
            if (subTabAdapter != null) {
                if (trendingRespData == null || (transferData = trendingRespData.getTransferData()) == null) {
                    collection = new ArrayList();
                } else {
                    collection = transferData;
                }
                subTabAdapter.q(collection);
            }
            y yVar = (y) subTabFragment.getMViewBinding();
            if (!(yVar == null || (b11 = yVar.getRoot()) == null)) {
                b11.postDelayed(new f0(subTabFragment), 300);
            }
        } else {
            if (trendingRespData == null || (pager = trendingRespData.getPager()) == null) {
                z10 = false;
            } else {
                z10 = Intrinsics.c(pager.getHasMore(), Boolean.FALSE);
            }
            if (z10) {
                SubTabAdapter subTabAdapter2 = subTabFragment.f54439h;
                if (!(subTabAdapter2 == null || (h03 = subTabAdapter2.h0()) == null)) {
                    r6.f.u(h03, false, 1, (Object) null);
                }
            } else {
                SubTabAdapter subTabAdapter3 = subTabFragment.f54439h;
                if (!(subTabAdapter3 == null || (h02 = subTabAdapter3.h0()) == null)) {
                    h02.v();
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void i1(SubTabFragment subTabFragment) {
        r6.f h02;
        SubTabAdapter subTabAdapter = subTabFragment.f54439h;
        if (subTabAdapter != null && (h02 = subTabAdapter.h0()) != null) {
            h02.s();
        }
    }

    private final void j1() {
        int i11;
        boolean z10;
        NpaLinearLayoutManager npaLinearLayoutManager;
        RecyclerView recyclerView;
        com.transsion.home.adapter.trending.provider.e T1;
        RecyclerView recyclerView2;
        FragmentActivity activity;
        r0 r0Var = new r0(this);
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || !com.transsion.baseui.util.b.a(activity2)) {
            i11 = 2;
        } else if (com.blankj.utilcode.util.y.e() > com.blankj.utilcode.util.y.c()) {
            i11 = 4;
        } else {
            i11 = 3;
        }
        int i12 = i11;
        ArrayList arrayList = new ArrayList();
        Function1 function1 = this.f54450s;
        int e02 = e0();
        FragmentActivity activity3 = getActivity();
        Intrinsics.f(activity3, "null cannot be cast to non-null type com.transsion.home.preload.MainXMLPreload");
        com.transsion.home.preload.b d11 = ((com.transsion.home.preload.a) activity3).d();
        FragmentActivity activity4 = getActivity();
        if (activity4 == null || !com.transsion.baseui.util.b.a(activity4)) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.f54439h = new SubTabAdapter(arrayList, function1, this, e02, d11, r0Var, z10, i12, this.f54448q);
        if (this.f54448q || ((activity = getActivity()) != null && com.transsion.baseui.util.b.a(activity))) {
            NpaGridLayoutManager npaGridLayoutManager = new NpaGridLayoutManager(requireContext(), i12);
            c cVar = new c(this, i12);
            cVar.i(true);
            npaGridLayoutManager.d0(cVar);
            npaLinearLayoutManager = npaGridLayoutManager;
        } else {
            npaLinearLayoutManager = new NpaLinearLayoutManager(requireContext(), 1, false);
        }
        y yVar = (y) getMViewBinding();
        if (!(yVar == null || (recyclerView2 = yVar.f61567e) == null)) {
            recyclerView2.setAdapter(this.f54439h);
            recyclerView2.setLayoutManager(npaLinearLayoutManager);
            npaLinearLayoutManager.setInitialPrefetchItemCount(6);
            recyclerView2.setItemAnimator((RecyclerView.j) null);
            if (this.f54448q) {
                ig.h hVar = new ig.h(a0.a(16.0f), i12);
                hVar.d(a0.a(8.0f));
                recyclerView2.addItemDecoration(hVar);
            } else {
                ig.h hVar2 = new ig.h(a0.a(12.0f), 1);
                hVar2.d(a0.a(6.0f));
                recyclerView2.addItemDecoration(hVar2);
            }
        }
        SubTabAdapter subTabAdapter = this.f54439h;
        if (!(subTabAdapter == null || (T1 = subTabAdapter.T1()) == null)) {
            HomePreferencesViewModel Z0 = Z0();
            SubTabAdapter subTabAdapter2 = this.f54439h;
            Intrinsics.e(subTabAdapter2);
            int e03 = e0();
            String d02 = d0();
            if (d02 == null) {
                d02 = "";
            }
            HomePreferencesUiHelperKt.j(T1, Z0, subTabAdapter2, e03, d02);
        }
        y yVar2 = (y) getMViewBinding();
        if (!(yVar2 == null || (recyclerView = yVar2.f61567e) == null)) {
            HomePreferencesUiHelperKt.h(this, recyclerView, npaLinearLayoutManager, Z0(), new s0(this));
        }
        SubTabAdapter subTabAdapter3 = this.f54439h;
        if (subTabAdapter3 != null) {
            subTabAdapter3.h0().z(true);
            subTabAdapter3.h0().z(true);
            subTabAdapter3.h0().y(true);
            subTabAdapter3.h0().D(new t0(this));
            subTabAdapter3.R0(new b());
        }
    }

    /* access modifiers changed from: private */
    public static final int k1(SubTabFragment subTabFragment) {
        List<Object> data;
        SubTabAdapter subTabAdapter = subTabFragment.f54439h;
        if (subTabAdapter == null || (data = subTabAdapter.getData()) == null) {
            return 0;
        }
        return data.size();
    }

    /* access modifiers changed from: private */
    public static final void l1(SubTabFragment subTabFragment) {
        RecyclerView recyclerView;
        if (m.f34545a.e()) {
            SubTabViewModel subTabViewModel = subTabFragment.f54438g;
            if (subTabViewModel != null) {
                subTabViewModel.t(subTabFragment.e0(), subTabFragment.d0(), false);
                return;
            }
            return;
        }
        uh.b.f35468a.d(R$string.no_network_toast);
        y yVar = (y) subTabFragment.getMViewBinding();
        if (yVar != null && (recyclerView = yVar.f61567e) != null) {
            recyclerView.postDelayed(new d0(subTabFragment), 500);
        }
    }

    private final void m0() {
        HomeFragment homeFragment;
        String str;
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof HomeFragment) {
            homeFragment = (HomeFragment) parentFragment;
        } else {
            homeFragment = null;
        }
        if ((homeFragment == null || (str = homeFragment.J0()) == null) && (str = d0()) == null) {
            str = "";
        }
        if (homeFragment != null) {
            homeFragment.b1(str, true);
        }
    }

    /* access modifiers changed from: private */
    public static final void m1(SubTabFragment subTabFragment) {
        r6.f h02;
        SubTabAdapter subTabAdapter = subTabFragment.f54439h;
        if (subTabAdapter != null && (h02 = subTabAdapter.h0()) != null) {
            h02.v();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit n1(SubTabFragment subTabFragment, int i11) {
        int i12;
        HashMap g11;
        HashMap g12;
        String str;
        Integer v11;
        hj.b logViewConfig = subTabFragment.getLogViewConfig();
        if (logViewConfig == null || (g12 = logViewConfig.g()) == null || (str = (String) g12.get("scrollPosition")) == null || (v11 = StringsKt.v(str)) == null) {
            i12 = 0;
        } else {
            i12 = v11.intValue();
        }
        hj.b logViewConfig2 = subTabFragment.getLogViewConfig();
        if (!(logViewConfig2 == null || (g11 = logViewConfig2.g()) == null)) {
            g11.put("scrollPosition", String.valueOf(RangesKt.f(i12, i11)));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void o1(SubTabFragment subTabFragment) {
        subTabFragment.c0();
    }

    private final void p1() {
        Boolean bool;
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            bool = Boolean.valueOf(iMemberApi.c());
        } else {
            bool = null;
        }
        if (Intrinsics.c(bool, Boolean.FALSE)) {
            s1((MemberRemindData) null);
        } else if (iMemberApi != null) {
            iMemberApi.m(new c0(iMemberApi, this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit q1(IMemberApi iMemberApi, SubTabFragment subTabFragment, MemberRemindData memberRemindData) {
        y yVar;
        RecyclerView recyclerView;
        if (!(!iMemberApi.F(memberRemindData) || (yVar = (y) subTabFragment.getMViewBinding()) == null || (recyclerView = yVar.f61567e) == null)) {
            recyclerView.post(new l0(subTabFragment, memberRemindData));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void r1(SubTabFragment subTabFragment, MemberRemindData memberRemindData) {
        FragmentActivity activity = subTabFragment.getActivity();
        if (activity != null) {
            if (activity.isDestroyed() || activity.isFinishing()) {
                activity = null;
            }
            if (activity != null) {
                subTabFragment.s1(memberRemindData);
            }
        }
    }

    private final void s1(MemberRemindData memberRemindData) {
        List<Object> list;
        SubTabAdapter subTabAdapter;
        OperateItem operateItem = r1;
        OperateItem operateItem2 = new OperateItem((String) null, PostItemType.MEMBER_BANNER.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, memberRemindData, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2130706429, (DefaultConstructorMarker) null);
        SubTabAdapter subTabAdapter2 = this.f54439h;
        if (subTabAdapter2 != null) {
            list = subTabAdapter2.getData();
        } else {
            list = null;
        }
        if (list == null || list.size() < 6) {
            OperateItem operateItem3 = operateItem;
            if (list != null && !list.isEmpty() && (subTabAdapter = this.f54439h) != null) {
                subTabAdapter.n(list.size(), operateItem3);
                return;
            }
            return;
        }
        SubTabAdapter subTabAdapter3 = this.f54439h;
        if (subTabAdapter3 != null) {
            subTabAdapter3.n(5, operateItem);
        }
    }

    /* access modifiers changed from: private */
    public final void t1() {
        startLoading();
        String e11 = o.f50104a.e();
        SubTabViewModel subTabViewModel = this.f54438g;
        if (subTabViewModel != null) {
            subTabViewModel.n(e0(), false, e11);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit u1(SubTabFragment subTabFragment, Function1 function1) {
        Intrinsics.h(function1, "callback");
        subTabFragment.f54443l = function1;
        androidx.activity.result.b bVar = subTabFragment.f54444m;
        if (bVar != null) {
            bVar.a(new String[]{"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"});
        }
        return Unit.f74408a;
    }

    private final void v1() {
        setNetListener(new e(this));
    }

    /* access modifiers changed from: private */
    public static final void w1(SubTabFragment subTabFragment, Map map) {
        RecyclerView recyclerView;
        Intrinsics.h(map, "permissions");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        for (Map.Entry value : map.entrySet()) {
            if (!((Boolean) value.getValue()).booleanValue()) {
                booleanRef.element = false;
            }
        }
        y yVar = (y) subTabFragment.getMViewBinding();
        if (yVar != null && (recyclerView = yVar.f61567e) != null) {
            recyclerView.post(new g0(subTabFragment, booleanRef));
        }
    }

    /* access modifiers changed from: private */
    public static final void x1(SubTabFragment subTabFragment, Ref.BooleanRef booleanRef) {
        Function1 function1 = subTabFragment.f54443l;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(booleanRef.element));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit y1() {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit z1() {
        return Unit.f74408a;
    }

    public void c0() {
        String e11 = o.f50104a.e();
        SubTabViewModel subTabViewModel = this.f54438g;
        if (subTabViewModel != null) {
            subTabViewModel.n(e0(), true, e11);
        }
        m0();
    }

    /* renamed from: c1 */
    public y getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        y c11 = y.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public RecyclerView f0() {
        y yVar = (y) getMViewBinding();
        if (yVar != null) {
            return yVar.f61567e;
        }
        return null;
    }

    public String g0() {
        if (this.f54448q) {
            return "HomeFragmentListGrid2TemplateAd";
        }
        return "HomeFragmentListLinearTemplateAd";
    }

    public final String getPageName() {
        return f54435u.a(e0());
    }

    public void hideLoading() {
        m0 m0Var;
        ConstraintLayout constraintLayout;
        SwipeRefreshLayout swipeRefreshLayout;
        SwipeRefreshLayout swipeRefreshLayout2;
        y yVar = (y) getMViewBinding();
        if (yVar == null || (swipeRefreshLayout = yVar.f61568f) == null || !swipeRefreshLayout.isRefreshing()) {
            y yVar2 = (y) getMViewBinding();
            if (yVar2 != null && (m0Var = yVar2.f61565c) != null && (constraintLayout = m0Var.f61483h) != null) {
                jg.c.g(constraintLayout);
                return;
            }
            return;
        }
        y yVar3 = (y) getMViewBinding();
        if (yVar3 != null && (swipeRefreshLayout2 = yVar3.f61568f) != null) {
            swipeRefreshLayout2.setRefreshing(false);
        }
    }

    public void initData(View view, Bundle bundle) {
        b0 s11;
        b0 q11;
        b0 p11;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        SubTabAdapter subTabAdapter = this.f54439h;
        if (subTabAdapter != null) {
            HomePreferencesUiHelperKt.o(this, Z0(), subTabAdapter);
        }
        y yVar = new y(this);
        SubTabViewModel subTabViewModel = this.f54438g;
        if (!(subTabViewModel == null || (p11 = subTabViewModel.p()) == null)) {
            p11.j(this, new f(new j0(this, yVar)));
        }
        SubTabViewModel subTabViewModel2 = this.f54438g;
        if (!(subTabViewModel2 == null || (q11 = subTabViewModel2.q()) == null)) {
            q11.j(this, new f(new m0(this, yVar)));
        }
        SubTabViewModel subTabViewModel3 = this.f54438g;
        if (subTabViewModel3 != null && (s11 = subTabViewModel3.s()) != null) {
            s11.j(this, new f(new n0(this)));
        }
    }

    public void initView(View view, Bundle bundle) {
        SwipeRefreshLayout swipeRefreshLayout;
        View view2;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initView(view, bundle);
        SubTabViewModel subTabViewModel = (SubTabViewModel) new v0((y0) this).a(SubTabViewModel.class);
        this.f54438g = subTabViewModel;
        if (subTabViewModel != null) {
            subTabViewModel.w(this.f54448q);
        }
        this.f54442k = Y0();
        y yVar = (y) getMViewBinding();
        if (!(yVar == null || (view2 = yVar.f61564b) == null || (layoutParams = view2.getLayoutParams()) == null)) {
            layoutParams.height = this.f54442k;
        }
        y yVar2 = (y) getMViewBinding();
        if (yVar2 != null && (swipeRefreshLayout = yVar2.f61568f) != null) {
            swipeRefreshLayout.setOnRefreshListener(new o0(this));
        }
    }

    public void l0(int i11, BiddingNativeManager biddingNativeManager) {
        int i12;
        List<Object> data;
        int i13 = i11;
        BiddingNativeManager biddingNativeManager2 = biddingNativeManager;
        Intrinsics.h(biddingNativeManager2, "wrapperNativeManager");
        if (biddingNativeManager2 != null && i13 >= 0) {
            OperateItem operateItem = new OperateItem((String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, Integer.MAX_VALUE, (DefaultConstructorMarker) null);
            operateItem.setNonAdDelegate(biddingNativeManager2);
            operateItem.setType(PostItemType.TRENDING_NATIVE_AD.getValue());
            SubTabAdapter subTabAdapter = this.f54439h;
            if (subTabAdapter == null || (data = subTabAdapter.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data.size();
            }
            if (i13 < 0 || i13 > i12) {
                SubTabAdapter subTabAdapter2 = this.f54439h;
                if (subTabAdapter2 != null) {
                    subTabAdapter2.p(operateItem);
                    return;
                }
                return;
            }
            SubTabAdapter subTabAdapter3 = this.f54439h;
            if (subTabAdapter3 != null) {
                subTabAdapter3.n(i13, operateItem);
            }
        }
    }

    public void lazyLoadData() {
        int i11;
        List<Object> data;
        if (!this.f54449r) {
            this.f54449r = true;
            j1();
            v1();
            a.C0299a.f(lg.a.f27369a, "SubTabFragment", "lazyLoadData() --> View延迟初始化完成", false, 4, (Object) null);
        }
        this.f54446o = System.currentTimeMillis();
        SubTabAdapter subTabAdapter = this.f54439h;
        if (subTabAdapter == null || (data = subTabAdapter.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data.size();
        }
        if (i11 <= 0) {
            t1();
        }
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onCreate(Bundle bundle) {
        this.f54444m = registerForActivityResult(new f.h(), new b0(this));
        super.onCreate(bundle);
    }

    public void onDestroyView() {
        NoNetworkBigView noNetworkBigView;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        SwipeRefreshLayout swipeRefreshLayout;
        y yVar = (y) getMViewBinding();
        if (!(yVar == null || (swipeRefreshLayout = yVar.f61568f) == null)) {
            swipeRefreshLayout.setOnRefreshListener((SwipeRefreshLayout.j) null);
        }
        y yVar2 = (y) getMViewBinding();
        if (!(yVar2 == null || (recyclerView2 = yVar2.f61567e) == null)) {
            recyclerView2.removeOnScrollListener(this.f54451t);
        }
        SubTabAdapter subTabAdapter = this.f54439h;
        if (subTabAdapter != null) {
            subTabAdapter.V1((Function1<? super Integer, Unit>) null);
        }
        y yVar3 = (y) getMViewBinding();
        if (!(yVar3 == null || (recyclerView = yVar3.f61567e) == null)) {
            recyclerView.setAdapter((RecyclerView.Adapter) null);
        }
        View view = this.f54447p;
        if (view instanceof NoNetworkBigView) {
            noNetworkBigView = (NoNetworkBigView) view;
        } else {
            noNetworkBigView = null;
        }
        if (noNetworkBigView != null) {
            noNetworkBigView.retry(new z());
            noNetworkBigView.goToSetting(new a0());
        }
        this.f54447p = null;
        super.onDestroyView();
    }

    public void onResume() {
        int i11;
        HashMap g11;
        Integer num;
        List<Object> data;
        super.onResume();
        SubTabAdapter subTabAdapter = this.f54439h;
        boolean z10 = false;
        if (subTabAdapter == null || (data = subTabAdapter.getData()) == null) {
            i11 = 0;
        } else {
            i11 = data.size();
        }
        if (i11 <= 0) {
            View view = this.f54447p;
            if (view != null && view.getVisibility() == 0) {
                z10 = true;
            }
            if (z10 && m.f34545a.e()) {
                a.C0299a aVar = lg.a.f27369a;
                View view2 = this.f54447p;
                if (view2 != null) {
                    num = Integer.valueOf(view2.getVisibility());
                } else {
                    num = null;
                }
                a.C0299a.f(aVar, "SubTabFragment", "loaddata on resume = " + num + "  " + this, false, 4, (Object) null);
                t1();
            }
        }
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
            g11.put("scrollPosition", "0");
        }
    }

    public void p0() {
        RecyclerView recyclerView;
        y yVar = (y) getMViewBinding();
        if (yVar != null && (recyclerView = yVar.f61567e) != null) {
            recyclerView.smoothScrollToPosition(0);
        }
    }

    public void startLoading() {
        m0 m0Var;
        ConstraintLayout constraintLayout;
        y yVar = (y) getMViewBinding();
        if (yVar != null && (m0Var = yVar.f61565c) != null && (constraintLayout = m0Var.f61483h) != null) {
            jg.c.k(constraintLayout);
        }
    }
}
