package com.transsion.home.fragment.tab;

import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.DefaultView;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.view.r;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.R$string;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baseui.activity.k;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.CustomData;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.MainOperateData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingData;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.SingleImagePage;
import com.transsion.home.bean.TrendingRespData;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import com.transsion.home.viewmodel.TrendingUGCViewModel;
import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import com.transsion.memberapi.MemberRemindData;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.startup.pref.consume.AppStartDotState;
import com.transsion.startup.pref.consume.AppStartReport;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.web.api.WebConstants;
import com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout;
import gl.m0;
import gl.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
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
import kotlin.ranges.RangesKt;
import lg.a;
import nh.m;
import nh.n;

@SourceDebugExtension
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0019\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\u0004J\u0017\u0010&\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b&\u0010$J\u000f\u0010'\u001a\u00020\u0005H\u0002¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u000fH\u0002¢\u0006\u0004\b(\u0010\u0011J\u000f\u0010)\u001a\u00020\u0005H\u0002¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u00020\u00052\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00022\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J!\u00106\u001a\u00020\u00052\u0006\u00105\u001a\u00020\"2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0005H\u0016¢\u0006\u0004\b8\u0010\u0004J\u0017\u0010:\u001a\u00020\u00052\u0006\u00109\u001a\u00020-H\u0016¢\u0006\u0004\b:\u00100J!\u0010;\u001a\u00020\u00052\u0006\u00105\u001a\u00020\"2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b;\u00107J\u000f\u0010<\u001a\u00020\u0005H\u0016¢\u0006\u0004\b<\u0010\u0004J\u000f\u0010=\u001a\u00020\u0005H\u0016¢\u0006\u0004\b=\u0010\u0004J\u000f\u0010>\u001a\u00020\u0005H\u0016¢\u0006\u0004\b>\u0010\u0004J\u0017\u0010@\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u000fH\u0016¢\u0006\u0004\b@\u0010\u001aJ\u000f\u0010A\u001a\u00020\u0005H\u0016¢\u0006\u0004\bA\u0010\u0004J\u000f\u0010B\u001a\u00020\u0005H\u0016¢\u0006\u0004\bB\u0010\u0004J\u000f\u0010C\u001a\u00020\u0005H\u0016¢\u0006\u0004\bC\u0010\u0004J\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\u0005¢\u0006\u0004\bG\u0010\u0004J\u0011\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bI\u0010JJ\u001f\u0010N\u001a\u00020\u00052\u0006\u0010K\u001a\u00020*2\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010R\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020PH\u0017¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0005H\u0016¢\u0006\u0004\bT\u0010\u0004J\u000f\u0010U\u001a\u00020\u0005H\u0016¢\u0006\u0004\bU\u0010\u0004R\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010]\u001a\u00020Z8\u0002X\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010a\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010e\u001a\u00020b8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010i\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010l\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010p\u001a\u00020m8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010t\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u001b\u0010z\u001a\u00020u8BX\u0002¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR\u001e\u0010\u001a\n\u0012\u0004\u0012\u00020|\u0018\u00010{8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/transsion/home/fragment/tab/TrendingUGCFragment;", "Lcom/transsion/home/fragment/tab/BaseHomeSubFragment;", "Lgl/z;", "<init>", "()V", "", "f1", "T0", "initViewModel", "r1", "Lcom/transsion/home/bean/TrendingRespData;", "baseBean", "z1", "(Lcom/transsion/home/bean/TrendingRespData;)V", "S0", "", "d1", "()Z", "", "Y0", "()F", "alpha", "w1", "(F)V", "showProgress", "p1", "(Z)V", "initExposureHelper", "", "getPageName", "()Ljava/lang/String;", "x1", "Landroid/content/Context;", "context", "Landroid/view/View;", "V0", "(Landroid/content/Context;)Landroid/view/View;", "showEmpty", "getEmptyView", "o1", "c1", "v1", "", "a1", "()I", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "b1", "(Landroid/view/LayoutInflater;)Lgl/z;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "c0", "outState", "onSaveInstanceState", "onViewCreated", "lazyLoadData", "onResume", "onPause", "hidden", "onHiddenChanged", "logResume", "p0", "onDestroy", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "t1", "Landroidx/recyclerview/widget/RecyclerView;", "f0", "()Landroidx/recyclerview/widget/RecyclerView;", "lastAdPosition", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "wrapperNativeManager", "l0", "(ILcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "startLoading", "hideLoading", "Lhl/b;", "g", "Lhl/b;", "exposureHelper", "Landroid/os/Handler;", "h", "Landroid/os/Handler;", "mHandler", "Lhl/d;", "i", "Lhl/d;", "postListReport", "Lcom/transsion/home/adapter/operateUGC/b;", "j", "Lcom/transsion/home/adapter/operateUGC/b;", "mainAdapter", "Lcom/transsion/home/viewmodel/TrendingUGCViewModel;", "k", "Lcom/transsion/home/viewmodel/TrendingUGCViewModel;", "viewModel", "l", "I", "headerBgHeight", "", "m", "J", "loadStartTime", "Lcom/transsion/home/bean/MainOperateData;", "n", "Lcom/transsion/home/bean/MainOperateData;", "operatingResp", "Lcom/transsion/home/viewmodel/HomePreferencesViewModel;", "o", "Lkotlin/Lazy;", "Z0", "()Lcom/transsion/home/viewmodel/HomePreferencesViewModel;", "homePreferencesViewModel", "", "Lcom/transsion/home/bean/OperateItem;", "p", "Ljava/util/List;", "preferencesBlockList", "q", "Landroid/view/View;", "mNoNetworkView", "r", "a", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TrendingUGCFragment extends BaseHomeSubFragment<z> {

    /* renamed from: r  reason: collision with root package name */
    public static final a f54467r = new a((DefaultConstructorMarker) null);

    /* renamed from: s  reason: collision with root package name */
    public static final int f54468s = 8;

    /* renamed from: g  reason: collision with root package name */
    private hl.b f54469g;

    /* renamed from: h  reason: collision with root package name */
    private final Handler f54470h = new Handler(Looper.getMainLooper());
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public hl.d f54471i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public com.transsion.home.adapter.operateUGC.b f54472j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public TrendingUGCViewModel f54473k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public int f54474l;

    /* renamed from: m  reason: collision with root package name */
    private long f54475m = -1;

    /* renamed from: n  reason: collision with root package name */
    private MainOperateData f54476n;

    /* renamed from: o  reason: collision with root package name */
    private final Lazy f54477o = LazyKt.b(new k2(this));

    /* renamed from: p  reason: collision with root package name */
    private List f54478p;

    /* renamed from: q  reason: collision with root package name */
    private View f54479q;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TrendingUGCFragment a(int i11, String str) {
            Bundle bundle = new Bundle();
            bundle.putInt("tab_id", i11);
            bundle.putString(WebConstants.TAB_CODE, str);
            lg.a.f27369a.c("TrendingUGCFragment", "create trending fragment", true);
            TrendingUGCFragment trendingUGCFragment = new TrendingUGCFragment();
            trendingUGCFragment.setArguments(bundle);
            return trendingUGCFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TrendingUGCFragment f54480a;

        b(TrendingUGCFragment trendingUGCFragment) {
            this.f54480a = trendingUGCFragment;
        }

        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            Intrinsics.h(recyclerView, "recyclerView");
            if (this.f54480a.d1()) {
                int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                TrendingUGCFragment trendingUGCFragment = this.f54480a;
                trendingUGCFragment.w1(RangesKt.h((((float) computeVerticalScrollOffset) * 1.0f) / ((float) trendingUGCFragment.f54474l), 1.0f));
                if (!this.f54480a.k0() && this.f54480a.Y0() < 0.7f) {
                    this.f54480a.b0(true);
                } else if (this.f54480a.k0() && this.f54480a.Y0() >= 0.7f) {
                    this.f54480a.b0(false);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class c implements hl.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TrendingUGCFragment f54481a;

        c(TrendingUGCFragment trendingUGCFragment) {
            this.f54481a = trendingUGCFragment;
        }

        public void a(int i11, long j11, View view) {
            try {
                com.transsion.home.adapter.operateUGC.b K0 = this.f54481a.f54472j;
                com.transsion.home.adapter.operateUGC.b bVar = null;
                if (K0 == null) {
                    Intrinsics.z("mainAdapter");
                    K0 = null;
                }
                OperateItem operateItem = (OperateItem) K0.getData().get(i11);
                if (Intrinsics.c(operateItem.getType(), PostItemType.UGC_SINGLE_IMAGE.getValue())) {
                    rl.c.f63044a.e(i11, j11, operateItem);
                    return;
                }
                hl.d L0 = this.f54481a.f54471i;
                if (L0 != null) {
                    com.transsion.home.adapter.operateUGC.b K02 = this.f54481a.f54472j;
                    if (K02 == null) {
                        Intrinsics.z("mainAdapter");
                    } else {
                        bVar = K02;
                    }
                    L0.a((OperateItem) CollectionsKt.l0(bVar.getData(), i11), i11, j11);
                }
            } catch (Exception e11) {
                String message = e11.getMessage();
                if (message != null) {
                    a.C0299a.f(lg.a.f27369a, "reportExposure", message, false, 4, (Object) null);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class d extends DiffUtil.e {
        d() {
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
            String valueOf = String.valueOf(str);
            Subject feedsSubject2 = operateItem2.getFeedsSubject();
            if (feedsSubject2 != null) {
                str2 = feedsSubject2.getSubjectId();
            }
            return Intrinsics.c(valueOf, String.valueOf(str2));
        }

        /* renamed from: b */
        public boolean areItemsTheSame(OperateItem operateItem, OperateItem operateItem2) {
            Intrinsics.h(operateItem, "oldItem");
            Intrinsics.h(operateItem2, "newItem");
            return Intrinsics.c(operateItem.getType(), operateItem2.getType());
        }
    }

    /* compiled from: source */
    public static final class e extends GridLayoutManager.c {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ TrendingUGCFragment f54482e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f54483f;

        e(TrendingUGCFragment trendingUGCFragment, int i11) {
            this.f54482e = trendingUGCFragment;
            this.f54483f = i11;
        }

        public int f(int i11) {
            com.transsion.home.adapter.operateUGC.b K0 = this.f54482e.f54472j;
            if (K0 == null) {
                Intrinsics.z("mainAdapter");
                K0 = null;
            }
            String type = ((OperateItem) K0.getItem(i11)).getType();
            if (Intrinsics.c(type, PostItemType.PREFERENCES.getValue())) {
                return this.f54483f;
            }
            if (Intrinsics.c(type, PostItemType.TRENDING_FEES_GRID.getValue())) {
                return 1;
            }
            return this.f54483f;
        }
    }

    /* compiled from: source */
    public static final class f implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TrendingUGCFragment f54484a;

        f(TrendingUGCFragment trendingUGCFragment) {
            this.f54484a = trendingUGCFragment;
        }

        public void onConnected() {
            n.a.a(this);
        }

        public void onDisconnected() {
            this.f54484a.o1();
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v14, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: com.transsion.home.bean.TrendingRespData} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onConnected(android.net.Network r7, android.net.NetworkCapabilities r8) {
            /*
                r6 = this;
                java.lang.String r0 = "network"
                kotlin.jvm.internal.Intrinsics.h(r7, r0)
                java.lang.String r7 = "networkCapabilities"
                kotlin.jvm.internal.Intrinsics.h(r8, r7)
                com.transsion.home.fragment.tab.TrendingUGCFragment r7 = r6.f54484a
                r7.v1()
                com.transsion.home.fragment.tab.TrendingUGCFragment r7 = r6.f54484a
                boolean r7 = r7.isResumed()
                if (r7 != 0) goto L_0x0018
                return
            L_0x0018:
                com.transsion.home.fragment.tab.TrendingUGCFragment r7 = r6.f54484a
                com.transsion.home.adapter.operateUGC.b r7 = r7.f54472j
                r8 = 0
                if (r7 != 0) goto L_0x0027
                java.lang.String r7 = "mainAdapter"
                kotlin.jvm.internal.Intrinsics.z(r7)
                r7 = r8
            L_0x0027:
                java.util.List r7 = r7.getData()
                boolean r7 = r7.isEmpty()
                if (r7 != 0) goto L_0x0048
                com.transsion.home.fragment.tab.TrendingUGCFragment r7 = r6.f54484a
                com.transsion.home.viewmodel.TrendingUGCViewModel r7 = r7.f54473k
                if (r7 == 0) goto L_0x0046
                androidx.lifecycle.b0 r7 = r7.E()
                if (r7 == 0) goto L_0x0046
                java.lang.Object r7 = r7.f()
                r8 = r7
                com.transsion.home.bean.TrendingRespData r8 = (com.transsion.home.bean.TrendingRespData) r8
            L_0x0046:
                if (r8 != 0) goto L_0x005a
            L_0x0048:
                lg.a$a r0 = lg.a.f27369a
                r4 = 4
                r5 = 0
                java.lang.String r1 = "TrendingFragment"
                java.lang.String r2 = "onConnected"
                r3 = 0
                lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)
                com.transsion.home.fragment.tab.TrendingUGCFragment r7 = r6.f54484a
                r8 = 0
                r7.p1(r8)
            L_0x005a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.tab.TrendingUGCFragment.f.onConnected(android.net.Network, android.net.NetworkCapabilities):void");
        }
    }

    /* compiled from: source */
    public static final class g implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TrendingUGCFragment f54485a;

        g(TrendingUGCFragment trendingUGCFragment) {
            this.f54485a = trendingUGCFragment;
        }

        public boolean onPreDraw() {
            RecyclerView recyclerView;
            ViewTreeObserver viewTreeObserver;
            Unit unit;
            TrendingUGCFragment trendingUGCFragment = this.f54485a;
            try {
                Result.Companion companion = Result.Companion;
                FragmentActivity activity = trendingUGCFragment.getActivity();
                if (activity != null) {
                    activity.reportFullyDrawn();
                    unit = Unit.f74408a;
                } else {
                    unit = null;
                }
                Result.m1constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
            z zVar = (z) this.f54485a.getMViewBinding();
            if (zVar == null || (recyclerView = zVar.f61572d) == null || (viewTreeObserver = recyclerView.getViewTreeObserver()) == null) {
                return true;
            }
            viewTreeObserver.removeOnPreDrawListener(this);
            return true;
        }
    }

    /* compiled from: source */
    static final class h implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f54486a;

        h(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f54486a = function1;
        }

        public final Function a() {
            return this.f54486a;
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
            this.f54486a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void A1(TrendingUGCFragment trendingUGCFragment) {
        com.transsion.home.adapter.operateUGC.b bVar = trendingUGCFragment.f54472j;
        if (bVar == null) {
            Intrinsics.z("mainAdapter");
            bVar = null;
        }
        bVar.h0().v();
    }

    /* access modifiers changed from: private */
    public static final void B1(TrendingUGCFragment trendingUGCFragment, List list) {
        if (trendingUGCFragment.getContext() != null) {
            com.transsion.home.adapter.operateUGC.b bVar = null;
            if (list.isEmpty()) {
                com.transsion.home.adapter.operateUGC.b bVar2 = trendingUGCFragment.f54472j;
                if (bVar2 == null) {
                    Intrinsics.z("mainAdapter");
                    bVar2 = null;
                }
                r6.f.u(bVar2.h0(), false, 1, (Object) null);
                return;
            }
            com.transsion.home.adapter.operateUGC.b bVar3 = trendingUGCFragment.f54472j;
            if (bVar3 == null) {
                Intrinsics.z("mainAdapter");
                bVar3 = null;
            }
            if (bVar3.h0().r()) {
                com.transsion.home.adapter.operateUGC.b bVar4 = trendingUGCFragment.f54472j;
                if (bVar4 == null) {
                    Intrinsics.z("mainAdapter");
                } else {
                    bVar = bVar4;
                }
                bVar.h0().s();
            }
        }
    }

    private final void S0() {
        RecyclerView recyclerView;
        z zVar = (z) getMViewBinding();
        if (zVar != null && (recyclerView = zVar.f61572d) != null) {
            recyclerView.addOnScrollListener(new b(this));
        }
    }

    private final void T0() {
        ViewGroup.LayoutParams layoutParams;
        CustomSwipeRefreshLayout customSwipeRefreshLayout;
        RecyclerView recyclerView;
        CustomSwipeRefreshLayout customSwipeRefreshLayout2;
        CustomSwipeRefreshLayout customSwipeRefreshLayout3;
        z zVar = (z) getMViewBinding();
        if (zVar == null || (customSwipeRefreshLayout3 = zVar.f61573e) == null) {
            layoutParams = null;
        } else {
            layoutParams = customSwipeRefreshLayout3.getLayoutParams();
        }
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (d1()) {
            layoutParams2.topMargin = 0;
            z zVar2 = (z) getMViewBinding();
            if (!(zVar2 == null || (customSwipeRefreshLayout2 = zVar2.f61573e) == null)) {
                int i11 = this.f54474l;
                customSwipeRefreshLayout2.setProgressViewOffset(false, i11, a0.a(50.0f) + i11);
            }
            w1(0.0f);
            b0(true);
            return;
        }
        layoutParams2.topMargin = this.f54474l;
        z zVar3 = (z) getMViewBinding();
        if (!(zVar3 == null || (recyclerView = zVar3.f61572d) == null)) {
            recyclerView.setPadding(0, a0.a(12.0f), 0, a0.a(56.0f));
        }
        z zVar4 = (z) getMViewBinding();
        if (!(zVar4 == null || (customSwipeRefreshLayout = zVar4.f61573e) == null)) {
            customSwipeRefreshLayout.setProgressViewOffset(false, 0, a0.a(50.0f));
        }
        w1(1.0f);
        b0(false);
    }

    /* access modifiers changed from: private */
    public static final void U0(TrendingUGCFragment trendingUGCFragment, DefaultView defaultView, View view) {
        q1(trendingUGCFragment, false, 1, (Object) null);
        defaultView.setVisibility(8);
    }

    private final View V0(Context context) {
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView(context);
        this.f54479q = noNetworkBigView;
        noNetworkBigView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        NoNetworkBigView.showTitle$default(noNetworkBigView, false, (String) null, 2, (Object) null);
        noNetworkBigView.retry(new e2(this));
        noNetworkBigView.goToSetting(new f2(this));
        r.a(getPageName());
        return noNetworkBigView;
    }

    /* access modifiers changed from: private */
    public static final Unit W0(TrendingUGCFragment trendingUGCFragment) {
        q1(trendingUGCFragment, false, 1, (Object) null);
        r.b(trendingUGCFragment.getPageName());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit X0(TrendingUGCFragment trendingUGCFragment) {
        r.c(trendingUGCFragment.getPageName());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final float Y0() {
        View view;
        z zVar = (z) getMViewBinding();
        if (zVar == null || (view = zVar.f61574f) == null) {
            return 0.0f;
        }
        return view.getAlpha();
    }

    private final HomePreferencesViewModel Z0() {
        return (HomePreferencesViewModel) this.f54477o.getValue();
    }

    private final int a1() {
        com.transsion.home.adapter.operateUGC.b bVar = this.f54472j;
        if (bVar == null) {
            Intrinsics.z("mainAdapter");
            bVar = null;
        }
        int i11 = 0;
        for (Object next : bVar.getData()) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            if (Intrinsics.c(((OperateItem) next).getType(), PostItemType.NO_NETWORK.getValue())) {
                return i11;
            }
            i11 = i12;
        }
        return -1;
    }

    private final boolean c1() {
        com.transsion.home.adapter.operateUGC.b bVar = this.f54472j;
        if (bVar == null) {
            Intrinsics.z("mainAdapter");
            bVar = null;
        }
        Iterator it = bVar.getData().iterator();
        while (it.hasNext()) {
            if (Intrinsics.c(((OperateItem) it.next()).getType(), PostItemType.NO_NETWORK.getValue())) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final boolean d1() {
        return false;
    }

    /* access modifiers changed from: private */
    public static final HomePreferencesViewModel e1(TrendingUGCFragment trendingUGCFragment) {
        Fragment requireParentFragment = trendingUGCFragment.requireParentFragment();
        Intrinsics.g(requireParentFragment, "requireParentFragment(...)");
        return (HomePreferencesViewModel) new v0((y0) requireParentFragment).a(HomePreferencesViewModel.class);
    }

    private final void f1() {
        boolean z10;
        int i11;
        CustomSwipeRefreshLayout customSwipeRefreshLayout;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        z zVar;
        RecyclerView recyclerView3;
        Context context = getContext();
        if (context == null || !com.transsion.baseui.util.b.a(context)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            i11 = 2;
        } else if (y.e() > y.c()) {
            i11 = 4;
        } else {
            i11 = 3;
        }
        com.transsion.home.adapter.operateUGC.b bVar = new com.transsion.home.adapter.operateUGC.b(i11, this.f54469g, z10, this.f54473k, this);
        bVar.h0().z(true);
        bVar.h0().y(true);
        bVar.h0().E(4);
        bVar.h0().D(new l2(this));
        bVar.R0(new d());
        bVar.U1(new m2(this));
        this.f54472j = bVar;
        NpaGridLayoutManager npaGridLayoutManager = new NpaGridLayoutManager(requireContext(), i11);
        e eVar = new e(this, i11);
        eVar.i(true);
        npaGridLayoutManager.d0(eVar);
        initExposureHelper();
        hl.b bVar2 = this.f54469g;
        if (!(bVar2 == null || (zVar = (z) getMViewBinding()) == null || (recyclerView3 = zVar.f61572d) == null)) {
            recyclerView3.addOnScrollListener(bVar2);
        }
        z zVar2 = (z) getMViewBinding();
        com.transsion.home.adapter.operateUGC.b bVar3 = null;
        if (!(zVar2 == null || (recyclerView2 = zVar2.f61572d) == null)) {
            recyclerView2.setLayoutManager(npaGridLayoutManager);
            npaGridLayoutManager.setInitialPrefetchItemCount(6);
            ig.h hVar = new ig.h(a0.a(12.0f), i11);
            hVar.d(a0.a(8.0f));
            recyclerView2.addItemDecoration(hVar);
            recyclerView2.setItemAnimator((RecyclerView.j) null);
            com.transsion.home.adapter.operateUGC.b bVar4 = this.f54472j;
            if (bVar4 == null) {
                Intrinsics.z("mainAdapter");
                bVar4 = null;
            }
            recyclerView2.setAdapter(bVar4);
            com.transsion.home.adapter.operateUGC.b bVar5 = this.f54472j;
            if (bVar5 == null) {
                Intrinsics.z("mainAdapter");
                bVar5 = null;
            }
            recyclerView2.addOnScrollListener(new fk.a(bVar5.h0()));
        }
        com.transsion.home.adapter.operateUGC.b bVar6 = this.f54472j;
        if (bVar6 == null) {
            Intrinsics.z("mainAdapter");
            bVar6 = null;
        }
        com.transsion.home.adapter.trending.provider.e S1 = bVar6.S1();
        HomePreferencesViewModel Z0 = Z0();
        com.transsion.home.adapter.operateUGC.b bVar7 = this.f54472j;
        if (bVar7 == null) {
            Intrinsics.z("mainAdapter");
        } else {
            bVar3 = bVar7;
        }
        int e02 = e0();
        String d02 = d0();
        if (d02 == null) {
            d02 = "";
        }
        HomePreferencesUiHelperKt.j(S1, Z0, bVar3, e02, d02);
        z zVar3 = (z) getMViewBinding();
        if (!(zVar3 == null || (recyclerView = zVar3.f61572d) == null)) {
            HomePreferencesUiHelperKt.h(this, recyclerView, npaGridLayoutManager, Z0(), new n2(this));
        }
        z zVar4 = (z) getMViewBinding();
        if (zVar4 != null && (customSwipeRefreshLayout = zVar4.f61573e) != null) {
            customSwipeRefreshLayout.setOnRefreshListener(new o2(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void g1(TrendingUGCFragment trendingUGCFragment) {
        trendingUGCFragment.c0();
    }

    private final View getEmptyView(Context context) {
        DefaultView defaultView = new DefaultView(context);
        defaultView.setDefaultImageViewVisibility(0);
        defaultView.setDefaultImage(R$mipmap.ic_no_content);
        String string = context.getString(R$string.no_content);
        Intrinsics.g(string, "getString(...)");
        defaultView.setDescText(string);
        defaultView.setStyle(DefaultView.DefaultViewStyle.STYLE_IMAGE_DESC_BTN);
        defaultView.setBtnVisibility(0);
        String string2 = context.getString(com.transsion.baseui.R$string.retry_text);
        Intrinsics.g(string2, "getString(...)");
        defaultView.setBtnText(string2);
        defaultView.setBtnClickListener(new b2(this, defaultView));
        defaultView.setVisibility(0);
        return defaultView;
    }

    private final String getPageName() {
        return "UgcTrending";
    }

    /* access modifiers changed from: private */
    public static final void h1(TrendingUGCFragment trendingUGCFragment) {
        TrendingUGCViewModel trendingUGCViewModel = trendingUGCFragment.f54473k;
        if (trendingUGCViewModel != null) {
            trendingUGCViewModel.J();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit i1(TrendingUGCFragment trendingUGCFragment) {
        if (m.f34545a.e()) {
            trendingUGCFragment.v1();
        }
        return Unit.f74408a;
    }

    private final void initExposureHelper() {
        this.f54471i = new hl.d(getPageName());
        hl.b bVar = new hl.b(0.6f, new c(this), false, 4, (DefaultConstructorMarker) null);
        this.f54469g = bVar;
        bVar.l(2);
    }

    private final void initViewModel() {
        b0 E;
        b0 z10;
        b0 y10;
        g2 g2Var = new g2(this);
        a.C0299a aVar = lg.a.f27369a;
        PreloadTrendingData.a aVar2 = PreloadTrendingData.f1831n;
        b0 J = aVar2.a().J();
        b0 K = aVar2.a().K();
        a.C0299a.f(aVar, "lgx", "preObserve fragment:" + this + " " + J + "  " + K, false, 4, (Object) null);
        TrendingUGCViewModel trendingUGCViewModel = this.f54473k;
        if (!(trendingUGCViewModel == null || (y10 = trendingUGCViewModel.y()) == null)) {
            y10.j(this, new h(new h2(this, g2Var)));
        }
        TrendingUGCViewModel trendingUGCViewModel2 = this.f54473k;
        if (!(trendingUGCViewModel2 == null || (z10 = trendingUGCViewModel2.z()) == null)) {
            z10.j(this, new h(new i2(this, g2Var)));
        }
        TrendingUGCViewModel trendingUGCViewModel3 = this.f54473k;
        if (trendingUGCViewModel3 != null && (E = trendingUGCViewModel3.E()) != null) {
            E.j(this, new h(new j2(this)));
        }
    }

    /* access modifiers changed from: private */
    public static final int j1(TrendingUGCFragment trendingUGCFragment) {
        com.transsion.home.adapter.operateUGC.b bVar = trendingUGCFragment.f54472j;
        if (bVar == null) {
            Intrinsics.z("mainAdapter");
            bVar = null;
        }
        return bVar.getData().size();
    }

    /* access modifiers changed from: private */
    public static final Unit k1(TrendingUGCFragment trendingUGCFragment, boolean z10) {
        int i11;
        List list;
        String str;
        boolean z11;
        int i12;
        String str2;
        HashMap g11;
        z zVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        List<OperateItem> items;
        TrendingUGCViewModel trendingUGCViewModel;
        Integer groupPos;
        hj.b logViewConfig = trendingUGCFragment.getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        MainOperateData mainOperateData = trendingUGCFragment.f54476n;
        boolean z12 = false;
        if (mainOperateData == null || (groupPos = mainOperateData.getGroupPos()) == null) {
            i11 = 0;
        } else {
            i11 = groupPos.intValue();
        }
        if (i11 > 0 && (trendingUGCViewModel = trendingUGCFragment.f54473k) != null) {
            trendingUGCViewModel.u(z10);
        }
        MainOperateData mainOperateData2 = trendingUGCFragment.f54476n;
        if (mainOperateData2 == null || (items = mainOperateData2.getItems()) == null || (list = CollectionsKt.U0(items)) == null) {
            list = new ArrayList();
        }
        MainOperateData mainOperateData3 = trendingUGCFragment.f54476n;
        com.transsion.home.adapter.operateUGC.b bVar = null;
        if (mainOperateData3 != null) {
            str = mainOperateData3.getOps();
        } else {
            str = null;
        }
        rl.h.c(list, str);
        String d02 = trendingUGCFragment.d0();
        List n11 = HomePreferencesUiHelperKt.n(list);
        trendingUGCFragment.f54478p = n11;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "TrendingUGCFragment", "HomePrefs-UGC buildBlocks, tab=" + d02 + ", rawSize=" + list.size() + ", blockSize=" + n11.size(), false, 4, (Object) null);
        if (d02 == null || d02.length() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11 && !n11.isEmpty()) {
            trendingUGCFragment.Z0().E(d02, n11);
            List t11 = trendingUGCFragment.Z0().t(d02, n11);
            a.C0299a.f(aVar, "TrendingUGCFragment", "HomePrefs-UGC initialInsert, tab=" + d02 + "， size:" + t11.size(), false, 4, (Object) null);
            if (!t11.isEmpty()) {
                HomePreferencesUiHelperKt.g(list, n11, t11);
            }
            trendingUGCFragment.r1();
        }
        com.transsion.home.adapter.operateUGC.b bVar2 = trendingUGCFragment.f54472j;
        if (bVar2 == null) {
            Intrinsics.z("mainAdapter");
        } else {
            bVar = bVar2;
        }
        bVar.n1(list);
        trendingUGCFragment.hideLoading();
        z zVar2 = (z) trendingUGCFragment.getMViewBinding();
        if (zVar2 == null || (recyclerView2 = zVar2.f61572d) == null) {
            i12 = 0;
        } else {
            i12 = recyclerView2.computeVerticalScrollOffset();
        }
        if (!(i12 <= 10 || (zVar = (z) trendingUGCFragment.getMViewBinding()) == null || (recyclerView = zVar.f61572d) == null)) {
            recyclerView.scrollBy(0, 1);
        }
        if (!z10) {
            com.transsion.home.preload.c.b(list);
        }
        hj.b logViewConfig2 = trendingUGCFragment.getLogViewConfig();
        if (logViewConfig2 != null && !logViewConfig2.i()) {
            z12 = true;
        }
        if (z12) {
            hj.b logViewConfig3 = trendingUGCFragment.getLogViewConfig();
            if (logViewConfig3 != null) {
                logViewConfig3.k(true);
            }
            if (trendingUGCFragment.f54475m > 0) {
                str2 = String.valueOf(System.currentTimeMillis() - trendingUGCFragment.f54475m);
            } else {
                str2 = "0";
            }
            hj.b logViewConfig4 = trendingUGCFragment.getLogViewConfig();
            if (!(logViewConfig4 == null || (g11 = logViewConfig4.g()) == null)) {
                String str3 = (String) g11.put("load_duration", str2);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit l1(TrendingUGCFragment trendingUGCFragment, Function1 function1, MainOperateData mainOperateData) {
        HashMap g11;
        Integer num;
        List<OperateItem> items;
        hj.b logViewConfig = trendingUGCFragment.getLogViewConfig();
        List<OperateItem> list = null;
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            if (mainOperateData == null || (items = mainOperateData.getItems()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(items.size());
            }
            g11.put("enterCache", String.valueOf(num));
        }
        com.transsion.home.adapter.operateUGC.b bVar = trendingUGCFragment.f54472j;
        if (bVar == null) {
            Intrinsics.z("mainAdapter");
            bVar = null;
        }
        if (bVar.getData().size() == 0) {
            if (mainOperateData != null) {
                list = mainOperateData.getItems();
            }
            Collection collection = list;
            if (collection != null && !collection.isEmpty()) {
                trendingUGCFragment.f54476n = mainOperateData;
                function1.invoke(Boolean.TRUE);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit m1(TrendingUGCFragment trendingUGCFragment, Function1 function1, MainOperateData mainOperateData) {
        Integer num;
        Integer num2;
        List<OperateItem> list;
        List<OperateItem> items;
        z zVar;
        CustomSwipeRefreshLayout customSwipeRefreshLayout;
        HashMap g11;
        Integer num3;
        Integer num4;
        List<OperateItem> items2;
        List<OperateItem> items3;
        List<OperateItem> items4;
        List<OperateItem> items5;
        MainOperateData mainOperateData2 = (MainOperateData) PreloadTrendingData.f1831n.a().J().f();
        a.C0299a aVar = lg.a.f27369a;
        List<OperateItem> list2 = null;
        if (mainOperateData2 == null || (items5 = mainOperateData2.getItems()) == null) {
            num = null;
        } else {
            num = Integer.valueOf(items5.size());
        }
        if (mainOperateData == null || (items4 = mainOperateData.getItems()) == null) {
            num2 = null;
        } else {
            num2 = Integer.valueOf(items4.size());
        }
        aVar.c("PreloadTrending", "operating preload cache " + num + "  net:" + num2, true);
        hj.b logViewConfig = trendingUGCFragment.getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            if (mainOperateData2 == null || (items3 = mainOperateData2.getItems()) == null) {
                num3 = null;
            } else {
                num3 = Integer.valueOf(items3.size());
            }
            if (mainOperateData == null || (items2 = mainOperateData.getItems()) == null) {
                num4 = null;
            } else {
                num4 = Integer.valueOf(items2.size());
            }
            g11.put("enterNet", "cache:" + num3 + " net:" + num4);
        }
        if (mainOperateData != null) {
            list = mainOperateData.getItems();
        } else {
            list = null;
        }
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            trendingUGCFragment.f54476n = mainOperateData;
        } else if (trendingUGCFragment.f54476n == null) {
            trendingUGCFragment.f54476n = mainOperateData2;
        }
        com.transsion.home.adapter.operateUGC.b bVar = trendingUGCFragment.f54472j;
        if (bVar == null) {
            Intrinsics.z("mainAdapter");
            bVar = null;
        }
        if (bVar.getData().size() > 0 && ((zVar = (z) trendingUGCFragment.getMViewBinding()) == null || (customSwipeRefreshLayout = zVar.f61573e) == null || !customSwipeRefreshLayout.isRefreshing())) {
            if (mainOperateData != null) {
                list2 = mainOperateData.getItems();
            }
            Collection collection2 = list2;
            if (collection2 == null || collection2.isEmpty()) {
                return Unit.f74408a;
            }
        }
        MainOperateData mainOperateData3 = trendingUGCFragment.f54476n;
        if (mainOperateData3 == null || (items = mainOperateData3.getItems()) == null || !(!items.isEmpty())) {
            TrendingUGCViewModel trendingUGCViewModel = trendingUGCFragment.f54473k;
            if (trendingUGCViewModel != null) {
                trendingUGCViewModel.J();
            }
        } else {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit n1(TrendingUGCFragment trendingUGCFragment, TrendingRespData trendingRespData) {
        trendingUGCFragment.z1(trendingRespData);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void o1() {
        int i11;
        if (!c1()) {
            TrendingUGCViewModel trendingUGCViewModel = this.f54473k;
            if (trendingUGCViewModel != null) {
                com.transsion.home.adapter.operateUGC.b bVar = this.f54472j;
                if (bVar == null) {
                    Intrinsics.z("mainAdapter");
                    bVar = null;
                }
                i11 = trendingUGCViewModel.x(bVar.getData());
            } else {
                i11 = 2;
            }
            if (i11 >= 0) {
                com.transsion.home.adapter.operateUGC.b bVar2 = this.f54472j;
                if (bVar2 == null) {
                    Intrinsics.z("mainAdapter");
                    bVar2 = null;
                }
                if (i11 < bVar2.getData().size()) {
                    com.transsion.home.adapter.operateUGC.b bVar3 = this.f54472j;
                    if (bVar3 == null) {
                        Intrinsics.z("mainAdapter");
                        bVar3 = null;
                    }
                    List<Object> data = bVar3.getData();
                    OperateItem operateItem = r5;
                    OperateItem operateItem2 = new OperateItem((String) null, PostItemType.NO_NETWORK.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147483645, (DefaultConstructorMarker) null);
                    data.add(i11, operateItem);
                    com.transsion.home.adapter.operateUGC.b bVar4 = this.f54472j;
                    if (bVar4 == null) {
                        Intrinsics.z("mainAdapter");
                        bVar4 = null;
                    }
                    bVar4.notifyItemInserted(i11);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void p1(boolean z10) {
        if (z10) {
            com.transsion.home.adapter.operateUGC.b bVar = this.f54472j;
            if (bVar == null) {
                Intrinsics.z("mainAdapter");
                bVar = null;
            }
            if (bVar.getData().size() <= 2) {
                startLoading();
            }
        }
        TrendingUGCViewModel trendingUGCViewModel = this.f54473k;
        if (trendingUGCViewModel != null) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            trendingUGCViewModel.A(requireContext);
        }
    }

    static /* synthetic */ void q1(TrendingUGCFragment trendingUGCFragment, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        trendingUGCFragment.p1(z10);
    }

    private final void r1() {
        Z0().u().j(getViewLifecycleOwner(), new h(new c2(this)));
    }

    /* access modifiers changed from: private */
    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x0017: MOVE  (r0v4 java.util.Collection) = (r5v2 java.util.List)
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    public static final kotlin.Unit s1(com.transsion.home.fragment.tab.TrendingUGCFragment r4, kotlin.Pair r5) {
        /*
            java.lang.Object r0 = r5.component1()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r5 = r5.component2()
            java.util.List r5 = (java.util.List) r5
            java.lang.String r1 = r4.d0()
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r1)
            if (r0 == 0) goto L_0x0052
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x0052
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0022
            goto L_0x0052
        L_0x0022:
            java.util.List r0 = r4.f54478p
            if (r0 != 0) goto L_0x0029
            kotlin.Unit r4 = kotlin.Unit.f74408a
            return r4
        L_0x0029:
            com.transsion.home.adapter.operateUGC.b r1 = r4.f54472j
            r2 = 0
            java.lang.String r3 = "mainAdapter"
            if (r1 != 0) goto L_0x0034
            kotlin.jvm.internal.Intrinsics.z(r3)
            r1 = r2
        L_0x0034:
            java.util.List r1 = r1.getData()
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.List r1 = kotlin.collections.CollectionsKt.U0(r1)
            com.transsion.home.fragment.tab.HomePreferencesUiHelperKt.g(r1, r0, r5)
            com.transsion.home.adapter.operateUGC.b r4 = r4.f54472j
            if (r4 != 0) goto L_0x0049
            kotlin.jvm.internal.Intrinsics.z(r3)
            goto L_0x004a
        L_0x0049:
            r2 = r4
        L_0x004a:
            java.util.Collection r1 = (java.util.Collection) r1
            r2.n1(r1)
            kotlin.Unit r4 = kotlin.Unit.f74408a
            return r4
        L_0x0052:
            kotlin.Unit r4 = kotlin.Unit.f74408a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.tab.TrendingUGCFragment.s1(com.transsion.home.fragment.tab.TrendingUGCFragment, kotlin.Pair):kotlin.Unit");
    }

    private final void showEmpty() {
        hideLoading();
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        View emptyView = getEmptyView(requireContext);
        com.transsion.home.adapter.operateUGC.b bVar = this.f54472j;
        if (bVar == null) {
            Intrinsics.z("mainAdapter");
            bVar = null;
        }
        bVar.Y0(emptyView);
    }

    /* access modifiers changed from: private */
    public static final void u1(TrendingUGCFragment trendingUGCFragment) {
        CustomSwipeRefreshLayout customSwipeRefreshLayout;
        z zVar = (z) trendingUGCFragment.getMViewBinding();
        if (!(zVar == null || (customSwipeRefreshLayout = zVar.f61573e) == null)) {
            customSwipeRefreshLayout.setRefreshing(true);
        }
        trendingUGCFragment.c0();
    }

    /* access modifiers changed from: private */
    public final void v1() {
        int a12 = a1();
        if (a12 >= 0) {
            com.transsion.home.adapter.operateUGC.b bVar = this.f54472j;
            com.transsion.home.adapter.operateUGC.b bVar2 = null;
            if (bVar == null) {
                Intrinsics.z("mainAdapter");
                bVar = null;
            }
            if (a12 < bVar.getData().size()) {
                com.transsion.home.adapter.operateUGC.b bVar3 = this.f54472j;
                if (bVar3 == null) {
                    Intrinsics.z("mainAdapter");
                    bVar3 = null;
                }
                bVar3.getData().remove(a12);
                com.transsion.home.adapter.operateUGC.b bVar4 = this.f54472j;
                if (bVar4 == null) {
                    Intrinsics.z("mainAdapter");
                } else {
                    bVar2 = bVar4;
                }
                bVar2.notifyItemRemoved(a12);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void w1(float f11) {
        View view;
        z zVar = (z) getMViewBinding();
        if (zVar != null && (view = zVar.f61574f) != null) {
            view.setAlpha(f11);
        }
    }

    private final void x1() {
        this.f54470h.postDelayed(new d2(this), 200);
    }

    /* access modifiers changed from: private */
    public static final void y1(TrendingUGCFragment trendingUGCFragment) {
        if (!trendingUGCFragment.isDetached() && trendingUGCFragment.isAdded() && trendingUGCFragment.getContext() != null) {
            trendingUGCFragment.hideLoading();
            Context requireContext = trendingUGCFragment.requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            View V0 = trendingUGCFragment.V0(requireContext);
            com.transsion.home.adapter.operateUGC.b bVar = trendingUGCFragment.f54472j;
            if (bVar == null) {
                Intrinsics.z("mainAdapter");
                bVar = null;
            }
            bVar.Y0(V0);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x0070: MOVE  (r2v7 java.util.Collection) = (r9v1 java.util.List<com.transsion.home.bean.OperateItem>)
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    private final void z1(com.transsion.home.bean.TrendingRespData r9) {
        /*
            r8 = this;
            java.lang.String r0 = "mainAdapter"
            r1 = 0
            if (r9 != 0) goto L_0x002b
            r8.x1()
            com.transsion.home.adapter.operateUGC.b r9 = r8.f54472j
            if (r9 != 0) goto L_0x0010
            kotlin.jvm.internal.Intrinsics.z(r0)
            r9 = r1
        L_0x0010:
            r6.f r9 = r9.h0()
            boolean r9 = r9.r()
            if (r9 == 0) goto L_0x002a
            com.transsion.home.adapter.operateUGC.b r9 = r8.f54472j
            if (r9 != 0) goto L_0x0022
            kotlin.jvm.internal.Intrinsics.z(r0)
            goto L_0x0023
        L_0x0022:
            r1 = r9
        L_0x0023:
            r6.f r9 = r1.h0()
            r9.v()
        L_0x002a:
            return
        L_0x002b:
            r8.hideLoading()
            lg.a$a r2 = lg.a.f27369a
            java.util.List r3 = r9.getItems()
            if (r3 == 0) goto L_0x003f
            int r3 = r3.size()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L_0x0040
        L_0x003f:
            r3 = r1
        L_0x0040:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "updateTrendingList subjectBean "
            r4.append(r5)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            r6 = 4
            r7 = 0
            java.lang.String r3 = "TrendingFragment"
            r5 = 0
            lg.a.C0299a.f(r2, r3, r4, r5, r6, r7)
            java.util.List r9 = r9.getTransferData()
            com.transsion.home.adapter.operateUGC.b r2 = r8.f54472j
            if (r2 != 0) goto L_0x0065
            kotlin.jvm.internal.Intrinsics.z(r0)
            r2 = r1
        L_0x0065:
            java.util.List r2 = r2.getData()
            int r2 = r2.size()
            if (r2 != 0) goto L_0x007e
            r2 = r9
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L_0x007a
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x007e
        L_0x007a:
            r8.showEmpty()
            goto L_0x00ad
        L_0x007e:
            r2 = 200(0xc8, double:9.9E-322)
            if (r9 != 0) goto L_0x008d
            android.os.Handler r9 = r8.f54470h
            com.transsion.home.fragment.tab.z1 r0 = new com.transsion.home.fragment.tab.z1
            r0.<init>(r8)
            r9.postDelayed(r0, r2)
            goto L_0x00ad
        L_0x008d:
            com.transsion.home.adapter.operateUGC.b r4 = r8.f54472j
            if (r4 != 0) goto L_0x0095
            kotlin.jvm.internal.Intrinsics.z(r0)
            goto L_0x0096
        L_0x0095:
            r1 = r4
        L_0x0096:
            r0 = r9
            java.util.Collection r0 = (java.util.Collection) r0
            r1.q(r0)
            android.content.Context r0 = r8.getContext()
            com.transsion.home.preload.c.a(r0, r9)
            android.os.Handler r0 = r8.f54470h
            com.transsion.home.fragment.tab.a2 r1 = new com.transsion.home.fragment.tab.a2
            r1.<init>(r8, r9)
            r0.postDelayed(r1, r2)
        L_0x00ad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.tab.TrendingUGCFragment.z1(com.transsion.home.bean.TrendingRespData):void");
    }

    /* renamed from: b1 */
    public z getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        z c11 = z.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void c0() {
        super.c0();
        TrendingUGCViewModel trendingUGCViewModel = this.f54473k;
        if (trendingUGCViewModel != null) {
            trendingUGCViewModel.I();
        }
    }

    public RecyclerView f0() {
        z zVar = (z) getMViewBinding();
        if (zVar != null) {
            return zVar.f61572d;
        }
        return null;
    }

    public void hideLoading() {
        CustomSwipeRefreshLayout customSwipeRefreshLayout;
        z zVar;
        CustomSwipeRefreshLayout customSwipeRefreshLayout2;
        CustomSwipeRefreshLayout customSwipeRefreshLayout3;
        m0 m0Var;
        ConstraintLayout constraintLayout;
        z zVar2 = (z) getMViewBinding();
        if (!(zVar2 == null || (m0Var = zVar2.f61571c) == null || (constraintLayout = m0Var.f61483h) == null)) {
            jg.c.g(constraintLayout);
        }
        z zVar3 = (z) getMViewBinding();
        if (!(zVar3 == null || (customSwipeRefreshLayout3 = zVar3.f61573e) == null)) {
            customSwipeRefreshLayout3.setEnabled(true);
        }
        z zVar4 = (z) getMViewBinding();
        if (zVar4 != null && (customSwipeRefreshLayout = zVar4.f61573e) != null && customSwipeRefreshLayout.isRefreshing() && (zVar = (z) getMViewBinding()) != null && (customSwipeRefreshLayout2 = zVar.f61573e) != null) {
            customSwipeRefreshLayout2.setRefreshing(false);
        }
    }

    public void initView(View view, Bundle bundle) {
        List list;
        View view2;
        ViewGroup.LayoutParams layoutParams;
        RecyclerView recyclerView;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initView(view, bundle);
        f1();
        AppStartReport appStartReport = AppStartReport.f2065a;
        appStartReport.l("trending_list");
        initViewModel();
        appStartReport.l("trending_vm");
        setNetListener(new f(this));
        z zVar = (z) getMViewBinding();
        if (!(zVar == null || (recyclerView = zVar.f61572d) == null || (viewTreeObserver = recyclerView.getViewTreeObserver()) == null)) {
            viewTreeObserver.addOnPreDrawListener(new g(this));
        }
        S0();
        this.f54474l = h0();
        z zVar2 = (z) getMViewBinding();
        if (!(zVar2 == null || (view2 = zVar2.f61574f) == null || (layoutParams = view2.getLayoutParams()) == null)) {
            layoutParams.height = this.f54474l;
        }
        T0();
        if (bundle != null && bundle.getBoolean("operate_items", false)) {
            TrendingUGCViewModel trendingUGCViewModel = this.f54473k;
            com.transsion.home.adapter.operateUGC.b bVar = null;
            if (trendingUGCViewModel != null) {
                list = trendingUGCViewModel.D();
            } else {
                list = null;
            }
            com.transsion.home.adapter.operateUGC.b bVar2 = this.f54472j;
            if (bVar2 == null) {
                Intrinsics.z("mainAdapter");
            } else {
                bVar = bVar2;
            }
            bVar.n1(list);
        }
        appStartReport.l("trending_view_init");
    }

    public void l0(int i11, BiddingNativeManager biddingNativeManager) {
        Intrinsics.h(biddingNativeManager, "wrapperNativeManager");
    }

    public void lazyLoadData() {
        com.transsion.home.adapter.operateUGC.b bVar = this.f54472j;
        if (bVar == null) {
            Intrinsics.z("mainAdapter");
            bVar = null;
        }
        if (bVar.getData().isEmpty()) {
            this.f54475m = System.currentTimeMillis();
            a.C0299a aVar = lg.a.f27369a;
            com.transsion.home.adapter.operateUGC.b bVar2 = this.f54472j;
            if (bVar2 == null) {
                Intrinsics.z("mainAdapter");
                bVar2 = null;
            }
            boolean isEmpty = bVar2.getData().isEmpty();
            com.transsion.home.adapter.operateUGC.b bVar3 = this.f54472j;
            if (bVar3 == null) {
                Intrinsics.z("mainAdapter");
                bVar3 = null;
            }
            aVar.c("PreloadTrending", "lazyLoadData " + isEmpty + " " + bVar3.getData().size(), true);
            q1(this, false, 1, (Object) null);
        }
    }

    public void logResume() {
        super.logResume();
        rm.e.f2496a.h();
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Context context = getContext();
        if (context != null && com.transsion.baseui.util.b.a(context)) {
            com.transsion.home.adapter.operateUGC.b bVar = this.f54472j;
            if (bVar == null) {
                Intrinsics.z("mainAdapter");
                bVar = null;
            }
            bVar.notifyDataSetChanged();
        }
    }

    public void onCreate(Bundle bundle) {
        AppStartReport.f2065a.f(new AppStartDotState(AppStartDotState.TRENDING_CREATE, 0, 2, (DefaultConstructorMarker) null));
        super.onCreate(bundle);
        TrendingUGCViewModel.a aVar = TrendingUGCViewModel.f54911l;
        Application application = requireActivity().getApplication();
        Intrinsics.g(application, "getApplication(...)");
        this.f54473k = aVar.a(application);
    }

    public void onDestroy() {
        super.onDestroy();
        this.f54470h.removeCallbacksAndMessages((Object) null);
        rl.c.f63044a.a();
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (isResumed()) {
            if (z10) {
                logPause();
                hl.b bVar = this.f54469g;
                if (bVar != null) {
                    bVar.e();
                }
            } else {
                logResume();
            }
        }
        k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public void onPause() {
        super.onPause();
        hl.b bVar = this.f54469g;
        if (bVar != null) {
            bVar.e();
        }
    }

    public void onResume() {
        Integer num;
        super.onResume();
        a.C0299a aVar = lg.a.f27369a;
        View view = this.f54479q;
        if (view != null) {
            num = Integer.valueOf(view.getVisibility());
        } else {
            num = null;
        }
        a.C0299a.f(aVar, "TrendingFragment", "visible = " + num + "  " + this, false, 4, (Object) null);
        View view2 = this.f54479q;
        if (view2 != null && view2.getVisibility() == 0 && m.f34545a.e()) {
            com.transsion.home.adapter.operateUGC.b bVar = this.f54472j;
            if (bVar == null) {
                Intrinsics.z("mainAdapter");
                bVar = null;
            }
            if (bVar.getData().size() < 2) {
                q1(this, false, 1, (Object) null);
            }
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        com.transsion.home.adapter.operateUGC.b bVar = this.f54472j;
        com.transsion.home.adapter.operateUGC.b bVar2 = null;
        if (bVar == null) {
            Intrinsics.z("mainAdapter");
            bVar = null;
        }
        if (bVar.getData().size() > 0) {
            TrendingUGCViewModel trendingUGCViewModel = this.f54473k;
            if (trendingUGCViewModel != null) {
                com.transsion.home.adapter.operateUGC.b bVar3 = this.f54472j;
                if (bVar3 == null) {
                    Intrinsics.z("mainAdapter");
                } else {
                    bVar2 = bVar3;
                }
                trendingUGCViewModel.N(bVar2.getData());
            }
            bundle.putBoolean("operate_items", true);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        AppStartReport.f2065a.f(new AppStartDotState(AppStartDotState.TRENDING_RENDER, 0, 2, (DefaultConstructorMarker) null));
    }

    public void p0() {
        RecyclerView recyclerView;
        z zVar = (z) getMViewBinding();
        if (zVar != null && (recyclerView = zVar.f61572d) != null) {
            recyclerView.smoothScrollToPosition(0);
        }
    }

    public void startLoading() {
        CustomSwipeRefreshLayout customSwipeRefreshLayout;
        m0 m0Var;
        ConstraintLayout constraintLayout;
        z zVar = (z) getMViewBinding();
        if (!(zVar == null || (m0Var = zVar.f61571c) == null || (constraintLayout = m0Var.f61483h) == null)) {
            jg.c.k(constraintLayout);
        }
        z zVar2 = (z) getMViewBinding();
        if (zVar2 != null && (customSwipeRefreshLayout = zVar2.f61573e) != null) {
            customSwipeRefreshLayout.setEnabled(false);
        }
    }

    public final void t1() {
        CustomSwipeRefreshLayout customSwipeRefreshLayout;
        RecyclerView recyclerView;
        if (isAdded()) {
            z zVar = (z) getMViewBinding();
            if (!(zVar == null || (recyclerView = zVar.f61572d) == null)) {
                recyclerView.scrollToPosition(0);
            }
            z zVar2 = (z) getMViewBinding();
            if (zVar2 != null && (customSwipeRefreshLayout = zVar2.f61573e) != null) {
                customSwipeRefreshLayout.post(new y1(this));
            }
        }
    }
}
