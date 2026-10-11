package com.transsion.home.fragment.home;

import ak.g;
import ak.k;
import ak.o;
import android.app.Application;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.integration.constants.IntegrationConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.widget.BlurredSectorView;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsion.edcation.CourseManager;
import com.transsion.home.R$drawable;
import com.transsion.home.bean.AppTab;
import com.transsion.home.bean.GradeItem;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.HomeTabItem;
import com.transsion.home.fragment.dialog.CategoryDiscoverDialog;
import com.transsion.home.fragment.dialog.GradeSelectDialog;
import com.transsion.home.fragment.dialog.HomePreferencesEnterPopDialog;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.fragment.tab.EmptyFragment;
import com.transsion.home.fragment.tab.MovieFragment;
import com.transsion.home.fragment.tab.SubShortTvFragment;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.TopRoomFragment;
import com.transsion.home.fragment.tab.TrendingFragment;
import com.transsion.home.fragment.tab.TrendingUGCFragment;
import com.transsion.home.fragment.tab.TvChannelTabFragment;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.home.p000enum.HomeTabType;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.memberapi.IMemberApi;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.startup.pref.consume.AppStartReport;
import com.transsion.web.api.WebConstants;
import com.transsion.web.fragment.WebFragmentV2;
import com.transsnet.downloader.util.DownloadSDCardUtil;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import gl.r;
import hj.i;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import nh.n;

@SourceDebugExtension
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001jB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0004J!\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u000bJ\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u0019\u0010\u0018\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u0004J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010\u0004J\u0015\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u001a¢\u0006\u0004\b(\u0010\u001dJ\r\u0010)\u001a\u00020\t¢\u0006\u0004\b)\u0010\u0004J\u001d\u0010,\u001a\u00020\t2\u0006\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\f¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u0007H\u0016¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u001a¢\u0006\u0004\b1\u00102J\u001d\u00105\u001a\u00020\t2\u0006\u00103\u001a\u00020\"2\u0006\u00104\u001a\u00020\u001a¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\t¢\u0006\u0004\b7\u0010\u0004J\u0015\u00109\u001a\b\u0012\u0004\u0012\u00020\"08H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\t2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\t2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b?\u0010>J\u000f\u0010@\u001a\u00020\tH\u0002¢\u0006\u0004\b@\u0010\u0004J\u000f\u0010A\u001a\u00020\tH\u0002¢\u0006\u0004\bA\u0010\u0004J\u000f\u0010B\u001a\u00020\tH\u0002¢\u0006\u0004\bB\u0010\u0004J\u000f\u0010C\u001a\u00020\tH\u0002¢\u0006\u0004\bC\u0010\u0004J\u0019\u0010E\u001a\u00020\t2\b\u0010D\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bE\u0010FJ\u0019\u0010I\u001a\u00020\t2\b\u0010H\u001a\u0004\u0018\u00010GH\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\tH\u0002¢\u0006\u0004\bK\u0010\u0004J\u000f\u0010L\u001a\u00020\u001aH\u0002¢\u0006\u0004\bL\u00102J\u000f\u0010M\u001a\u00020\tH\u0002¢\u0006\u0004\bM\u0010\u0004J\u0017\u0010P\u001a\u00020O2\u0006\u0010N\u001a\u00020\fH\u0002¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\tH\u0002¢\u0006\u0004\bR\u0010\u0004J\u001f\u0010T\u001a\u00020\f2\u0006\u0010S\u001a\u00020\"2\u0006\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\tH\u0002¢\u0006\u0004\bV\u0010\u0004J\u000f\u0010W\u001a\u00020\tH\u0002¢\u0006\u0004\bW\u0010\u0004J\u001f\u0010Y\u001a\u00020\t2\u0006\u0010N\u001a\u00020\f2\u0006\u0010X\u001a\u00020\u001aH\u0002¢\u0006\u0004\bY\u0010ZJ\u001b\u0010^\u001a\u0004\u0018\u00010]2\b\u0010\\\u001a\u0004\u0018\u00010[H\u0002¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020\tH\u0002¢\u0006\u0004\b`\u0010\u0004J\u0017\u0010b\u001a\u00020\t2\u0006\u0010a\u001a\u00020\fH\u0002¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020\tH\u0002¢\u0006\u0004\bd\u0010\u0004J\u000f\u0010e\u001a\u00020\tH\u0002¢\u0006\u0004\be\u0010\u0004J\u0019\u0010h\u001a\u00020\t2\b\u0010g\u001a\u0004\u0018\u00010fH\u0002¢\u0006\u0004\bh\u0010iR\u0018\u0010H\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010n\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u001c\u0010r\u001a\b\u0012\u0002\b\u0003\u0018\u00010o8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u001b\u0010x\u001a\u00020s8BX\u0002¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u0016\u0010{\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010}\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b|\u0010zR\u001a\u0010\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010zR\u0018\u0010\u0001\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010mR\u001b\u0010\u0001\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010mR\u0018\u0010\u0001\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010mR\u0018\u0010\u0001\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010zR\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/transsion/home/fragment/home/HomeFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lgl/r;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "I0", "()I", "Landroid/view/LayoutInflater;", "inflater", "K0", "(Landroid/view/LayoutInflater;)Lgl/r;", "c1", "initData", "lazyLoadData", "Landroid/content/Intent;", "intent", "newIntent", "(Landroid/content/Intent;)V", "", "hidden", "onHiddenChanged", "(Z)V", "logPause", "logResume", "onResume", "onPause", "", "J0", "()Ljava/lang/String;", "onDestroyView", "onDestroy", "isWhite", "D0", "v1", "tabCode", "tabId", "u1", "(Ljava/lang/String;I)V", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "Y0", "()Z", "pageTabName", "isRefresh", "b1", "(Ljava/lang/String;Z)V", "x1", "", "L0", "()Ljava/util/List;", "Lcom/transsion/home/bean/HomePreferencesConfig;", "config", "N0", "(Lcom/transsion/home/bean/HomePreferencesConfig;)V", "n1", "g1", "X0", "R0", "y1", "value", "s1", "(Ljava/lang/String;)V", "Lcom/transsion/home/bean/AppTab;", "appTab", "z1", "(Lcom/transsion/home/bean/AppTab;)V", "Z0", "w1", "initViewPager", "position", "Landroidx/fragment/app/Fragment;", "E0", "(I)Landroidx/fragment/app/Fragment;", "B0", "code", "H0", "(Ljava/lang/String;I)I", "e1", "k1", "smoothScroll", "d1", "(IZ)V", "", "navigator", "Landroid/widget/HorizontalScrollView;", "G0", "(Ljava/lang/Object;)Landroid/widget/HorizontalScrollView;", "l1", "scrollX", "O0", "(I)V", "q1", "a1", "Lcom/transsion/home/bean/HomeTabItem;", "tabItem", "M0", "(Lcom/transsion/home/bean/HomeTabItem;)V", "a", "Lcom/transsion/home/bean/AppTab;", "b", "I", "mSelectTabIndex", "Lcom/transsion/home/fragment/tab/BaseHomeSubFragment;", "c", "Lcom/transsion/home/fragment/tab/BaseHomeSubFragment;", "trendingFragment", "Lcom/transsion/home/viewmodel/HomePreferencesViewModel;", "d", "Lkotlin/Lazy;", "F0", "()Lcom/transsion/home/viewmodel/HomePreferencesViewModel;", "homePreferencesViewModel", "e", "Z", "viewPagerInitialized", "f", "lazyLoadAttempted", "Lcom/transsion/home/fragment/home/HomeSearchViewManager;", "g", "Lcom/transsion/home/fragment/home/HomeSearchViewManager;", "mHomeSearchViewManager", "h", "Landroid/os/Bundle;", "mSavedInstanceState", "i", "isHandlingRedirect", "j", "lastValidPosition", "k", "Landroid/widget/HorizontalScrollView;", "cachedScrollView", "l", "lastTopTabScrollX", "m", "scrollStartSelectIndex", "n", "isTopTabScrolling", "", "o", "J", "resumeTimeStamp", "Landroid/os/Handler;", "p", "Landroid/os/Handler;", "scrollStopHandler", "Ljava/lang/Runnable;", "q", "Ljava/lang/Runnable;", "scrollStopRunnable", "r", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class HomeFragment extends BaseFragment<r> {

    /* renamed from: r  reason: collision with root package name */
    public static final a f54227r = new a((DefaultConstructorMarker) null);

    /* renamed from: s  reason: collision with root package name */
    public static final int f54228s = 8;

    /* renamed from: t  reason: collision with root package name */
    private static int f54229t;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public AppTab f54230a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public int f54231b = f54229t;

    /* renamed from: c  reason: collision with root package name */
    private BaseHomeSubFragment f54232c;

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f54233d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f54234e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f54235f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public HomeSearchViewManager f54236g;

    /* renamed from: h  reason: collision with root package name */
    private Bundle f54237h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f54238i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f54239j;

    /* renamed from: k  reason: collision with root package name */
    private HorizontalScrollView f54240k;

    /* renamed from: l  reason: collision with root package name */
    private int f54241l;

    /* renamed from: m  reason: collision with root package name */
    private int f54242m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f54243n;

    /* renamed from: o  reason: collision with root package name */
    private long f54244o;

    /* renamed from: p  reason: collision with root package name */
    private Handler f54245p;

    /* renamed from: q  reason: collision with root package name */
    private Runnable f54246q;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f54247a;

        /* JADX WARNING: Can't wrap try/catch for region: R(17:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|17) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.transsion.home.enum.HomeTabType[] r0 = com.transsion.home.p000enum.HomeTabType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.home.enum.HomeTabType r1 = com.transsion.home.p000enum.HomeTabType.SUB_OPERATION     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.home.enum.HomeTabType r1 = com.transsion.home.p000enum.HomeTabType.SUBJECT     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.home.enum.HomeTabType r1 = com.transsion.home.p000enum.HomeTabType.H5TAB     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.transsion.home.enum.HomeTabType r1 = com.transsion.home.p000enum.HomeTabType.TRENDING     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.transsion.home.enum.HomeTabType r1 = com.transsion.home.p000enum.HomeTabType.SHORT_TV_TAB     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.transsion.home.enum.HomeTabType r1 = com.transsion.home.p000enum.HomeTabType.SUB_ROOM     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                com.transsion.home.enum.HomeTabType r1 = com.transsion.home.p000enum.HomeTabType.TV_CHANNEL_TAB     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                f54247a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.home.HomeFragment.b.<clinit>():void");
        }
    }

    /* compiled from: source */
    public static final class c extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ HomeFragment f54248a;

        c(HomeFragment homeFragment) {
            this.f54248a = homeFragment;
        }

        /* access modifiers changed from: private */
        public static final void b(HomeFragment homeFragment, int i11) {
            MagicIndicator magicIndicator;
            r rVar = (r) homeFragment.getMViewBinding();
            if (!(rVar == null || (magicIndicator = rVar.f61524k) == null)) {
                magicIndicator.onPageSelected(i11);
            }
            homeFragment.d1(i11, false);
        }

        public void onPageScrollStateChanged(int i11) {
            MagicIndicator magicIndicator;
            super.onPageScrollStateChanged(i11);
            r rVar = (r) this.f54248a.getMViewBinding();
            if (rVar != null && (magicIndicator = rVar.f61524k) != null) {
                magicIndicator.onPageScrollStateChanged(i11);
            }
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            MagicIndicator magicIndicator;
            super.onPageScrolled(i11, f11, i12);
            r rVar = (r) this.f54248a.getMViewBinding();
            if (rVar != null && (magicIndicator = rVar.f61524k) != null) {
                magicIndicator.onPageScrolled(i11, f11, i12);
            }
        }

        public void onPageSelected(int i11) {
            HomeTabItem homeTabItem;
            HomeTabItem homeTabItem2;
            String str;
            List<HomeTabItem> homeTabs;
            MagicIndicator magicIndicator;
            List<HomeTabItem> homeTabs2;
            super.onPageSelected(i11);
            if (!this.f54248a.f54238i && i11 >= 0 && this.f54248a.f54231b != i11) {
                AppTab r02 = this.f54248a.f54230a;
                String str2 = null;
                if (r02 == null || (homeTabs2 = r02.getHomeTabs()) == null) {
                    homeTabItem = null;
                } else {
                    homeTabItem = homeTabs2.get(i11);
                }
                if (homeTabItem == null || !homeTabItem.isOpenLandPage()) {
                    this.f54248a.f54239j = i11;
                    r rVar = (r) this.f54248a.getMViewBinding();
                    if (!(rVar == null || (magicIndicator = rVar.f61524k) == null)) {
                        magicIndicator.post(new s(this.f54248a, i11));
                    }
                } else {
                    this.f54248a.f54238i = true;
                    k.h(homeTabItem.getUrl(), (String) null, 1, (Object) null);
                }
                AppTab r03 = this.f54248a.f54230a;
                if (r03 == null || (homeTabs = r03.getHomeTabs()) == null) {
                    homeTabItem2 = null;
                } else {
                    homeTabItem2 = homeTabs.get(i11);
                }
                com.transsion.baselib.helper.a aVar = com.transsion.baselib.helper.a.f52514a;
                String J0 = this.f54248a.J0();
                if (homeTabItem2 == null || (str = homeTabItem2.getName()) == null) {
                    str = "";
                }
                aVar.n(J0, str);
                this.f54248a.f54231b = i11;
                HomeFragment homeFragment = this.f54248a;
                homeFragment.b1(homeFragment.J0(), false);
                if (this.f54248a.isAdded()) {
                    Fragment k02 = this.f54248a.getChildFragmentManager().k0("f" + this.f54248a.f54231b);
                    if (k02 instanceof BaseHomeSubFragment) {
                        ((BaseHomeSubFragment) k02).o0();
                    } else {
                        this.f54248a.D0(false);
                    }
                }
                if (homeTabItem2 != null) {
                    str2 = homeTabItem2.getTabCode();
                }
                if (Intrinsics.c(str2, "Education") && this.f54248a.isAdded() && !this.f54248a.isDetached() && !this.f54248a.isRemoving()) {
                    CourseManager courseManager = CourseManager.f53240a;
                    FragmentManager supportFragmentManager = this.f54248a.requireActivity().getSupportFragmentManager();
                    Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
                    courseManager.h(supportFragmentManager);
                }
                this.f54248a.x1();
            }
        }
    }

    /* compiled from: source */
    public static final class d extends FragmentStateAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ HomeFragment f54249a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(HomeFragment homeFragment) {
            super((Fragment) homeFragment);
            this.f54249a = homeFragment;
        }

        public Fragment createFragment(int i11) {
            return this.f54249a.E0(i11);
        }

        public int getItemCount() {
            List<HomeTabItem> homeTabs;
            AppTab r02 = this.f54249a.f54230a;
            if (r02 == null || (homeTabs = r02.getHomeTabs()) == null) {
                return 0;
            }
            return homeTabs.size();
        }
    }

    /* compiled from: source */
    static final class e implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f54250a;

        e(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f54250a = function1;
        }

        public final Function a() {
            return this.f54250a;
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
            this.f54250a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class f implements n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ HomeFragment f54251a;

        f(HomeFragment homeFragment) {
            this.f54251a = homeFragment;
        }

        public void onConnected() {
            n.a.a(this);
        }

        public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
            Intrinsics.h(network, "network");
            Intrinsics.h(networkCapabilities, "networkCapabilities");
            HomeSearchViewManager t02 = this.f54251a.f54236g;
            if (t02 != null) {
                t02.I(network, networkCapabilities);
            }
        }

        public void onDisconnected() {
        }
    }

    public HomeFragment() {
        HomeFragment$special$$inlined$viewModels$default$1 homeFragment$special$$inlined$viewModels$default$1 = new HomeFragment$special$$inlined$viewModels$default$1(this);
        this.f54233d = FragmentViewModelLazyKt.a(this, Reflection.b(HomePreferencesViewModel.class), new HomeFragment$special$$inlined$viewModels$default$2(homeFragment$special$$inlined$viewModels$default$1), new HomeFragment$special$$inlined$viewModels$default$3(homeFragment$special$$inlined$viewModels$default$1, this));
        this.f54242m = -1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00b1, code lost:
        if (r4 < r0) goto L_0x00b6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void B0() {
        /*
            r12 = this;
            g4.a r0 = r12.getMViewBinding()
            gl.r r0 = (gl.r) r0
            if (r0 == 0) goto L_0x0014
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f61532s
            if (r0 == 0) goto L_0x0014
            com.transsion.home.fragment.home.HomeFragment$c r1 = new com.transsion.home.fragment.home.HomeFragment$c
            r1.<init>(r12)
            r0.registerOnPageChangeCallback(r1)
        L_0x0014:
            com.transsion.home.bean.AppTab r0 = r12.f54230a
            r1 = 0
            if (r0 == 0) goto L_0x0024
            com.transsion.home.bean.BottomTabItem r0 = r0.getHomeBottomTab()
            if (r0 == 0) goto L_0x0024
            java.lang.String r0 = r0.getDefaultSubTabCode()
            goto L_0x0025
        L_0x0024:
            r0 = r1
        L_0x0025:
            com.transsion.home.bean.AppTab r2 = r12.f54230a
            r3 = 0
            r4 = -1
            if (r2 == 0) goto L_0x008e
            java.util.List r2 = r2.getHomeTabs()
            if (r2 == 0) goto L_0x008e
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
            r7 = r3
            r5 = r4
            r6 = r5
        L_0x003a:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto L_0x0090
            java.lang.Object r8 = r2.next()
            int r9 = r7 + 1
            if (r7 >= 0) goto L_0x004b
            kotlin.collections.CollectionsKt.u()
        L_0x004b:
            com.transsion.home.bean.HomeTabItem r8 = (com.transsion.home.bean.HomeTabItem) r8
            if (r0 == 0) goto L_0x005e
            if (r8 == 0) goto L_0x0056
            java.lang.String r10 = r8.getTabCode()
            goto L_0x0057
        L_0x0056:
            r10 = r1
        L_0x0057:
            boolean r10 = kotlin.jvm.internal.Intrinsics.c(r0, r10)
            if (r10 == 0) goto L_0x005e
            r6 = r7
        L_0x005e:
            if (r8 == 0) goto L_0x0065
            java.lang.String r10 = r8.getType()
            goto L_0x0066
        L_0x0065:
            r10 = r1
        L_0x0066:
            com.transsion.home.enum.HomeTabType r11 = com.transsion.home.p000enum.HomeTabType.TRENDING
            java.lang.String r11 = r11.getValue()
            boolean r10 = kotlin.jvm.internal.Intrinsics.c(r10, r11)
            if (r10 == 0) goto L_0x0073
            r5 = r7
        L_0x0073:
            if (r8 == 0) goto L_0x0080
            java.lang.Boolean r7 = r8.isEducationTab()
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r7, r10)
            goto L_0x0081
        L_0x0080:
            r7 = r3
        L_0x0081:
            if (r7 == 0) goto L_0x008c
            com.transsion.home.enum.HomeTabId$a r7 = com.transsion.home.p000enum.HomeTabId.Companion
            java.lang.Integer r8 = r8.getTabId()
            r7.a(r8)
        L_0x008c:
            r7 = r9
            goto L_0x003a
        L_0x008e:
            r5 = r4
            r6 = r5
        L_0x0090:
            if (r6 < 0) goto L_0x0093
            r5 = r6
        L_0x0093:
            f54229t = r5
            android.os.Bundle r0 = r12.f54237h
            if (r0 == 0) goto L_0x009f
            java.lang.String r1 = "current_tab"
            int r4 = r0.getInt(r1, r4)
        L_0x009f:
            if (r4 < 0) goto L_0x00b4
            com.transsion.home.bean.AppTab r0 = r12.f54230a
            if (r0 == 0) goto L_0x00b0
            java.util.List r0 = r0.getHomeTabs()
            if (r0 == 0) goto L_0x00b0
            int r0 = r0.size()
            goto L_0x00b1
        L_0x00b0:
            r0 = r3
        L_0x00b1:
            if (r4 >= r0) goto L_0x00b4
            goto L_0x00b6
        L_0x00b4:
            int r4 = f54229t
        L_0x00b6:
            r12.f54231b = r4
            g4.a r0 = r12.getMViewBinding()
            gl.r r0 = (gl.r) r0
            if (r0 == 0) goto L_0x00c9
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f61532s
            if (r0 == 0) goto L_0x00c9
            int r1 = r12.f54231b
            r0.setCurrentItem(r1, r3)
        L_0x00c9:
            g4.a r0 = r12.getMViewBinding()
            gl.r r0 = (gl.r) r0
            if (r0 == 0) goto L_0x00dd
            net.lucode.hackware.magicindicator.MagicIndicator r0 = r0.f61524k
            if (r0 == 0) goto L_0x00dd
            com.transsion.home.fragment.home.c r1 = new com.transsion.home.fragment.home.c
            r1.<init>(r12)
            r0.post(r1)
        L_0x00dd:
            g4.a r0 = r12.getMViewBinding()
            gl.r r0 = (gl.r) r0
            if (r0 == 0) goto L_0x00ed
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f61532s
            if (r0 == 0) goto L_0x00ed
            r1 = 1
            r0.setOffscreenPageLimit(r1)
        L_0x00ed:
            r12.x1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.home.HomeFragment.B0():void");
    }

    /* access modifiers changed from: private */
    public static final void C0(HomeFragment homeFragment) {
        MagicIndicator magicIndicator;
        r rVar = (r) homeFragment.getMViewBinding();
        if (!(rVar == null || (magicIndicator = rVar.f61524k) == null)) {
            magicIndicator.onPageSelected(homeFragment.f54231b);
        }
        homeFragment.b1(homeFragment.J0(), true);
        homeFragment.l1();
    }

    /* access modifiers changed from: private */
    public final Fragment E0(int i11) {
        HomeTabItem homeTabItem;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i12;
        Integer tabId;
        Integer tabId2;
        String str6;
        Integer tabId3;
        Integer tabId4;
        int i13;
        Integer tabId5;
        int i14;
        Integer tabId6;
        Integer tabId7;
        List<HomeTabItem> homeTabs;
        int i15 = 1;
        AppTab appTab = this.f54230a;
        String str7 = null;
        if (appTab == null || (homeTabs = appTab.getHomeTabs()) == null) {
            homeTabItem = null;
        } else {
            homeTabItem = homeTabs.get(i11);
        }
        a.C0299a aVar = lg.a.f27369a;
        if (homeTabItem != null) {
            str = homeTabItem.getType();
        } else {
            str = null;
        }
        if (homeTabItem != null) {
            str2 = homeTabItem.getTabCode();
        } else {
            str2 = null;
        }
        if (homeTabItem != null) {
            str3 = homeTabItem.getDisplayType();
        } else {
            str3 = null;
        }
        aVar.c("HomeFragment", "getFragment: " + str + "&position:" + i11 + "&tabCode:" + str2 + "&displayType:" + str3, true);
        HomeTabType.a aVar2 = HomeTabType.Companion;
        if (homeTabItem != null) {
            str4 = homeTabItem.getType();
        } else {
            str4 = null;
        }
        if (aVar2.a(str4) == HomeTabType.SUB_NOVEL) {
            uj.a aVar3 = uj.a.f63753a;
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            aVar3.d(a11);
        }
        if (homeTabItem == null || !homeTabItem.isOpenLandPage()) {
            if (homeTabItem != null) {
                str5 = homeTabItem.getType();
            } else {
                str5 = null;
            }
            HomeTabType a12 = aVar2.a(str5);
            if (a12 == null) {
                i12 = -1;
            } else {
                i12 = b.f54247a[a12.ordinal()];
            }
            switch (i12) {
                case 1:
                    SubTabFragment.a aVar4 = SubTabFragment.f54435u;
                    if (!(homeTabItem == null || (tabId = homeTabItem.getTabId()) == null)) {
                        i15 = tabId.intValue();
                    }
                    if (homeTabItem != null) {
                        str7 = homeTabItem.getTabCode();
                    }
                    return aVar4.b(i15, str7);
                case 2:
                    MovieFragment.a aVar5 = MovieFragment.A;
                    if (!(homeTabItem == null || (tabId2 = homeTabItem.getTabId()) == null)) {
                        i15 = tabId2.intValue();
                    }
                    if (homeTabItem != null) {
                        str7 = homeTabItem.getTabCode();
                    }
                    return MovieFragment.a.b(aVar5, i15, false, (String) null, str7, 6, (Object) null);
                case 3:
                    WebFragmentV2 b11 = WebFragmentV2.A.b();
                    if (homeTabItem != null) {
                        str6 = homeTabItem.getUrl();
                    } else {
                        str6 = null;
                    }
                    Pair a13 = TuplesKt.a("url", str6);
                    Boolean bool = Boolean.TRUE;
                    Pair a14 = TuplesKt.a(WebConstants.FIELD_TOOL_BAR_HIDDEN, bool);
                    if (homeTabItem != null) {
                        str7 = homeTabItem.getTabCode();
                    }
                    b11.setArguments(androidx.core.os.d.b(a13, a14, TuplesKt.a(WebConstants.TAB_CODE, str7), TuplesKt.a(WebConstants.NEED_HEADER, bool), TuplesKt.a("nested_scroll_intercept", bool), TuplesKt.a(WebConstants.HEADER_BG, Integer.valueOf(R$drawable.home_title_gradient_bg))));
                    return b11;
                case 4:
                    g gVar = g.f50097a;
                    if ((gVar.b() && (this.f54232c instanceof TrendingFragment)) || (!gVar.b() && (this.f54232c instanceof TrendingUGCFragment))) {
                        this.f54232c = null;
                    }
                    BaseHomeSubFragment baseHomeSubFragment = this.f54232c;
                    if (baseHomeSubFragment != null) {
                        return baseHomeSubFragment;
                    }
                    if (gVar.b()) {
                        TrendingUGCFragment.a aVar6 = TrendingUGCFragment.f54467r;
                        if (!(homeTabItem == null || (tabId4 = homeTabItem.getTabId()) == null)) {
                            i15 = tabId4.intValue();
                        }
                        if (homeTabItem != null) {
                            str7 = homeTabItem.getTabCode();
                        }
                        TrendingUGCFragment a15 = aVar6.a(i15, str7);
                        this.f54232c = a15;
                        return a15;
                    }
                    TrendingFragment.a aVar7 = TrendingFragment.B;
                    if (!(homeTabItem == null || (tabId3 = homeTabItem.getTabId()) == null)) {
                        i15 = tabId3.intValue();
                    }
                    if (homeTabItem != null) {
                        str7 = homeTabItem.getTabCode();
                    }
                    TrendingFragment a16 = aVar7.a(i15, str7);
                    this.f54232c = a16;
                    return a16;
                case 5:
                    SubShortTvFragment.a aVar8 = SubShortTvFragment.f54427l;
                    if (homeTabItem == null || (tabId5 = homeTabItem.getTabId()) == null) {
                        i13 = 13;
                    } else {
                        i13 = tabId5.intValue();
                    }
                    return aVar8.a(i13);
                case 6:
                    return new TopRoomFragment();
                case 7:
                    TvChannelTabFragment.a aVar9 = TvChannelTabFragment.f54487h;
                    if (homeTabItem != null && (tabId6 = homeTabItem.getTabId()) != null) {
                        i14 = tabId6.intValue();
                    } else if (g.f50097a.b()) {
                        i14 = 1033;
                    } else {
                        i14 = 42;
                    }
                    if (homeTabItem != null) {
                        str7 = homeTabItem.getTabCode();
                    }
                    return aVar9.a(i14, str7);
                default:
                    MovieFragment.a aVar10 = MovieFragment.A;
                    if (!(homeTabItem == null || (tabId7 = homeTabItem.getTabId()) == null)) {
                        i15 = tabId7.intValue();
                    }
                    int i16 = i15;
                    if (homeTabItem != null) {
                        str7 = homeTabItem.getTabCode();
                    }
                    return MovieFragment.a.b(aVar10, i16, false, (String) null, str7, 6, (Object) null);
            }
        } else {
            a.C0299a.f(aVar, "HomeFragment", "getFragment isOpenLandPage", false, 4, (Object) null);
            return new EmptyFragment();
        }
    }

    private final HomePreferencesViewModel F0() {
        return (HomePreferencesViewModel) this.f54233d.getValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final android.widget.HorizontalScrollView G0(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.String r0 = "a"
            boolean r1 = r11 instanceof net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x003d
            java.lang.Class<net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator> r4 = net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator.class
            java.lang.reflect.Field r0 = r4.getDeclaredField(r0)     // Catch:{ Exception -> 0x001c }
            r0.setAccessible(r2)     // Catch:{ Exception -> 0x001c }
            java.lang.Object r0 = r0.get(r11)     // Catch:{ Exception -> 0x001c }
            boolean r2 = r0 instanceof android.widget.HorizontalScrollView     // Catch:{ Exception -> 0x001c }
            if (r2 == 0) goto L_0x0075
            android.widget.HorizontalScrollView r0 = (android.widget.HorizontalScrollView) r0     // Catch:{ Exception -> 0x001c }
            goto L_0x0076
        L_0x001c:
            r0 = move-exception
            lg.a$a r4 = lg.a.f27369a
            java.lang.String r0 = r0.getMessage()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "setupTopTabScrollListener: failed to get scrollView from CommonNavigator, "
            r2.append(r5)
            r2.append(r0)
            java.lang.String r6 = r2.toString()
            r8 = 4
            r9 = 0
            java.lang.String r5 = "HomeFragment"
            r7 = 0
            lg.a.C0299a.f(r4, r5, r6, r7, r8, r9)
            goto L_0x0075
        L_0x003d:
            boolean r4 = r11 instanceof com.transsion.baseui.widget.magicindicator.ORCommonNavigator
            if (r4 == 0) goto L_0x0075
            java.lang.Class<com.transsion.baseui.widget.magicindicator.ORCommonNavigator> r4 = com.transsion.baseui.widget.magicindicator.ORCommonNavigator.class
            java.lang.reflect.Field r0 = r4.getDeclaredField(r0)     // Catch:{ Exception -> 0x0055 }
            r0.setAccessible(r2)     // Catch:{ Exception -> 0x0055 }
            java.lang.Object r0 = r0.get(r11)     // Catch:{ Exception -> 0x0055 }
            boolean r2 = r0 instanceof android.widget.HorizontalScrollView     // Catch:{ Exception -> 0x0055 }
            if (r2 == 0) goto L_0x0075
            android.widget.HorizontalScrollView r0 = (android.widget.HorizontalScrollView) r0     // Catch:{ Exception -> 0x0055 }
            goto L_0x0076
        L_0x0055:
            r0 = move-exception
            lg.a$a r4 = lg.a.f27369a
            java.lang.String r0 = r0.getMessage()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "setupTopTabScrollListener: failed to get scrollView from ORCommonNavigator, "
            r2.append(r5)
            r2.append(r0)
            java.lang.String r6 = r2.toString()
            r8 = 4
            r9 = 0
            java.lang.String r5 = "HomeFragment"
            r7 = 0
            lg.a.C0299a.f(r4, r5, r6, r7, r8, r9)
        L_0x0075:
            r0 = r3
        L_0x0076:
            if (r0 != 0) goto L_0x00a8
            if (r1 == 0) goto L_0x0081
            net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator r11 = (net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator) r11
            android.widget.LinearLayout r11 = r11.getTitleContainer()
            goto L_0x008d
        L_0x0081:
            boolean r0 = r11 instanceof com.transsion.baseui.widget.magicindicator.ORCommonNavigator
            if (r0 == 0) goto L_0x008c
            com.transsion.baseui.widget.magicindicator.ORCommonNavigator r11 = (com.transsion.baseui.widget.magicindicator.ORCommonNavigator) r11
            android.widget.LinearLayout r11 = r11.getTitleContainer()
            goto L_0x008d
        L_0x008c:
            r11 = r3
        L_0x008d:
            if (r11 == 0) goto L_0x0094
            android.view.ViewParent r11 = r11.getParent()
            goto L_0x0095
        L_0x0094:
            r11 = r3
        L_0x0095:
            if (r11 == 0) goto L_0x00a0
            boolean r0 = r11 instanceof android.widget.HorizontalScrollView
            if (r0 != 0) goto L_0x00a0
            android.view.ViewParent r11 = r11.getParent()
            goto L_0x0095
        L_0x00a0:
            boolean r0 = r11 instanceof android.widget.HorizontalScrollView
            if (r0 == 0) goto L_0x00a7
            r3 = r11
            android.widget.HorizontalScrollView r3 = (android.widget.HorizontalScrollView) r3
        L_0x00a7:
            r0 = r3
        L_0x00a8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.home.HomeFragment.G0(java.lang.Object):android.widget.HorizontalScrollView");
    }

    private final int H0(String str, int i11) {
        List<HomeTabItem> homeTabs;
        String str2;
        AppTab appTab;
        List<HomeTabItem> homeTabs2;
        Integer tabId;
        int i12 = 0;
        if (!(i11 < 0 || (appTab = this.f54230a) == null || (homeTabs2 = appTab.getHomeTabs()) == null)) {
            int i13 = 0;
            for (Object next : homeTabs2) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    CollectionsKt.u();
                }
                HomeTabItem homeTabItem = (HomeTabItem) next;
                if (homeTabItem != null && (tabId = homeTabItem.getTabId()) != null && tabId.intValue() == i11) {
                    return i13;
                }
                i13 = i14;
            }
        }
        AppTab appTab2 = this.f54230a;
        if (!(appTab2 == null || (homeTabs = appTab2.getHomeTabs()) == null)) {
            for (Object next2 : homeTabs) {
                int i15 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.u();
                }
                HomeTabItem homeTabItem2 = (HomeTabItem) next2;
                if (homeTabItem2 != null) {
                    str2 = homeTabItem2.getTabCode();
                } else {
                    str2 = null;
                }
                if (Intrinsics.c(str2, str)) {
                    return i12;
                }
                i12 = i15;
            }
        }
        return f54229t;
    }

    private final List L0() {
        MagicIndicator magicIndicator;
        h00.a aVar;
        LinearLayout linearLayout;
        int i11;
        int i12;
        HomeTabItem homeTabItem;
        String name;
        List<HomeTabItem> homeTabs;
        ArrayList arrayList = new ArrayList();
        r rVar = (r) getMViewBinding();
        if (rVar != null) {
            magicIndicator = rVar.f61524k;
        } else {
            magicIndicator = null;
        }
        if (magicIndicator != null) {
            aVar = magicIndicator.getNavigator();
        } else {
            aVar = null;
        }
        if (!(this.f54230a == null || aVar == null)) {
            if (aVar instanceof CommonNavigator) {
                linearLayout = ((CommonNavigator) aVar).getTitleContainer();
            } else if (aVar instanceof ORCommonNavigator) {
                linearLayout = ((ORCommonNavigator) aVar).getTitleContainer();
            } else {
                linearLayout = null;
            }
            if (linearLayout == null) {
                return arrayList;
            }
            HorizontalScrollView horizontalScrollView = this.f54240k;
            if (horizontalScrollView == null) {
                horizontalScrollView = G0(aVar);
            }
            if (horizontalScrollView != null) {
                i11 = horizontalScrollView.getScrollX();
            } else {
                i11 = 0;
            }
            if (horizontalScrollView != null) {
                i12 = horizontalScrollView.getWidth();
            } else {
                i12 = linearLayout.getMeasuredWidth();
            }
            int childCount = linearLayout.getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = linearLayout.getChildAt(i13);
                AppTab appTab = this.f54230a;
                if (appTab == null || (homeTabs = appTab.getHomeTabs()) == null) {
                    homeTabItem = null;
                } else {
                    homeTabItem = (HomeTabItem) CollectionsKt.l0(homeTabs, i13);
                }
                int left = childAt.getLeft() - i11;
                int right = childAt.getRight() - i11;
                if (left < i12 && right > 0 && homeTabItem != null && (name = homeTabItem.getName()) != null) {
                    arrayList.add(name);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:48:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void M0(com.transsion.home.bean.HomeTabItem r7) {
        /*
            r6 = this;
            if (r7 != 0) goto L_0x0003
            return
        L_0x0003:
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x0029 }
            com.transsion.home.bean.AppTab r0 = r6.f54230a     // Catch:{ all -> 0x0029 }
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L_0x0041
            java.util.List r0 = r0.getHomeTabs()     // Catch:{ all -> 0x0029 }
            if (r0 == 0) goto L_0x0041
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0029 }
            r3 = r2
        L_0x0016:
            boolean r4 = r0.hasNext()     // Catch:{ all -> 0x0029 }
            if (r4 == 0) goto L_0x003b
            java.lang.Object r4 = r0.next()     // Catch:{ all -> 0x0029 }
            com.transsion.home.bean.HomeTabItem r4 = (com.transsion.home.bean.HomeTabItem) r4     // Catch:{ all -> 0x0029 }
            if (r4 == 0) goto L_0x002c
            java.lang.Integer r4 = r4.getTabId()     // Catch:{ all -> 0x0029 }
            goto L_0x002d
        L_0x0029:
            r7 = move-exception
            goto L_0x00c2
        L_0x002c:
            r4 = r1
        L_0x002d:
            java.lang.Integer r5 = r7.getTabId()     // Catch:{ all -> 0x0029 }
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r5)     // Catch:{ all -> 0x0029 }
            if (r4 == 0) goto L_0x0038
            goto L_0x003c
        L_0x0038:
            int r3 = r3 + 1
            goto L_0x0016
        L_0x003b:
            r3 = -1
        L_0x003c:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0029 }
            goto L_0x0042
        L_0x0041:
            r0 = r1
        L_0x0042:
            if (r0 == 0) goto L_0x00a0
            int r3 = r0.intValue()     // Catch:{ all -> 0x0029 }
            if (r3 < 0) goto L_0x00a0
            int r3 = r0.intValue()     // Catch:{ all -> 0x0029 }
            g4.a r4 = r6.getMViewBinding()     // Catch:{ all -> 0x0029 }
            gl.r r4 = (gl.r) r4     // Catch:{ all -> 0x0029 }
            if (r4 == 0) goto L_0x0065
            androidx.viewpager2.widget.ViewPager2 r4 = r4.f61532s     // Catch:{ all -> 0x0029 }
            if (r4 == 0) goto L_0x0065
            androidx.recyclerview.widget.RecyclerView$Adapter r4 = r4.getAdapter()     // Catch:{ all -> 0x0029 }
            if (r4 == 0) goto L_0x0065
            int r4 = r4.getItemCount()     // Catch:{ all -> 0x0029 }
            goto L_0x0066
        L_0x0065:
            r4 = r2
        L_0x0066:
            if (r3 >= r4) goto L_0x00a0
            java.util.HashMap r3 = new java.util.HashMap     // Catch:{ all -> 0x0029 }
            r3.<init>()     // Catch:{ all -> 0x0029 }
            java.lang.String r4 = "dialog_name"
            java.lang.String r5 = "home_switch_tab"
            r3.put(r4, r5)     // Catch:{ all -> 0x0029 }
            java.lang.String r4 = "module_name"
            java.lang.String r7 = r7.getName()     // Catch:{ all -> 0x0029 }
            if (r7 != 0) goto L_0x007e
            java.lang.String r7 = ""
        L_0x007e:
            r3.put(r4, r7)     // Catch:{ all -> 0x0029 }
            hj.i r7 = hj.i.f61672a     // Catch:{ all -> 0x0029 }
            java.lang.String r4 = r6.J0()     // Catch:{ all -> 0x0029 }
            r7.p(r4, r3)     // Catch:{ all -> 0x0029 }
            g4.a r7 = r6.getMViewBinding()     // Catch:{ all -> 0x0029 }
            gl.r r7 = (gl.r) r7     // Catch:{ all -> 0x0029 }
            if (r7 == 0) goto L_0x00bd
            androidx.viewpager2.widget.ViewPager2 r7 = r7.f61532s     // Catch:{ all -> 0x0029 }
            if (r7 == 0) goto L_0x00bd
            int r0 = r0.intValue()     // Catch:{ all -> 0x0029 }
            r7.setCurrentItem(r0, r2)     // Catch:{ all -> 0x0029 }
            kotlin.Unit r1 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0029 }
            goto L_0x00bd
        L_0x00a0:
            lg.a$a r0 = lg.a.f27369a     // Catch:{ all -> 0x0029 }
            java.lang.String r1 = "HomeFragment"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0029 }
            r2.<init>()     // Catch:{ all -> 0x0029 }
            java.lang.String r3 = "Category not found in current tabs: "
            r2.append(r3)     // Catch:{ all -> 0x0029 }
            r2.append(r7)     // Catch:{ all -> 0x0029 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0029 }
            r4 = 4
            r5 = 0
            r3 = 0
            lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)     // Catch:{ all -> 0x0029 }
            kotlin.Unit r1 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0029 }
        L_0x00bd:
            java.lang.Object r7 = kotlin.Result.m1constructorimpl(r1)     // Catch:{ all -> 0x0029 }
            goto L_0x00cc
        L_0x00c2:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.a(r7)
            java.lang.Object r7 = kotlin.Result.m1constructorimpl(r7)
        L_0x00cc:
            java.lang.Throwable r7 = kotlin.Result.m4exceptionOrNullimpl(r7)
            if (r7 == 0) goto L_0x00f1
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r7 = r7.getMessage()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "handleCategorySelection: failed to find tab, "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r2 = r1.toString()
            r4 = 4
            r5 = 0
            java.lang.String r1 = "HomeFragment"
            r3 = 0
            lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)
        L_0x00f1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.home.HomeFragment.M0(com.transsion.home.bean.HomeTabItem):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ac A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00ad  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void N0(com.transsion.home.bean.HomePreferencesConfig r12) {
        /*
            r11 = this;
            java.lang.String r0 = r12.getRefreshType()
            com.transsion.home.bean.HomePreferencesRefreshType r1 = com.transsion.home.bean.HomePreferencesRefreshType.ALL_TOP_TAB
            java.lang.String r1 = r1.getValue()
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r0, r1)
            r2 = -1
            if (r1 == 0) goto L_0x0056
            java.lang.String r0 = r12.getTabCode()
            java.lang.Integer r12 = r12.getTabId()
            if (r12 == 0) goto L_0x001f
            int r2 = r12.intValue()
        L_0x001f:
            int r12 = r11.H0(r0, r2)
            if (r12 >= 0) goto L_0x0026
            return
        L_0x0026:
            lg.a$a r0 = lg.a.f27369a
            r4 = 4
            r5 = 0
            java.lang.String r1 = "HomePreferences"
            java.lang.String r2 = "refresh all tab----2"
            r3 = 0
            lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)
            r11.c1()
            vl.a r12 = new vl.a
            r12.<init>()
            com.transsnet.flow.event.AppScopeVMlProvider r0 = com.transsnet.flow.event.AppScopeVMlProvider.INSTANCE
            java.lang.Class<com.transsnet.flow.event.FlowEventBus> r1 = com.transsnet.flow.event.FlowEventBus.class
            androidx.lifecycle.t0 r0 = r0.getApplicationScopeViewModel(r1)
            com.transsnet.flow.event.FlowEventBus r0 = (com.transsnet.flow.event.FlowEventBus) r0
            java.lang.Class<vl.a> r1 = vl.a.class
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)
            r2 = 0
            r0.postEvent(r1, r12, r2)
            goto L_0x00fb
        L_0x0056:
            com.transsion.home.bean.HomePreferencesRefreshType r1 = com.transsion.home.bean.HomePreferencesRefreshType.CUR_PAGE
            java.lang.String r1 = r1.getValue()
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r0, r1)
            if (r1 == 0) goto L_0x00f2
            com.transsion.home.bean.AppTab r0 = r11.f54230a
            r1 = 0
            if (r0 == 0) goto L_0x006c
            java.util.List r0 = r0.getHomeTabs()
            goto L_0x006d
        L_0x006c:
            r0 = r1
        L_0x006d:
            int r3 = r11.f54231b
            r4 = 0
            if (r3 < 0) goto L_0x0085
            if (r0 == 0) goto L_0x0079
            int r5 = r0.size()
            goto L_0x007a
        L_0x0079:
            r5 = r4
        L_0x007a:
            if (r3 >= r5) goto L_0x0085
            if (r0 == 0) goto L_0x0085
            java.lang.Object r0 = r0.get(r3)
            com.transsion.home.bean.HomeTabItem r0 = (com.transsion.home.bean.HomeTabItem) r0
            goto L_0x0086
        L_0x0085:
            r0 = r1
        L_0x0086:
            if (r0 == 0) goto L_0x008c
            java.lang.String r1 = r0.getTabCode()
        L_0x008c:
            java.lang.String r0 = r12.getTabCode()
            r5 = 1
            boolean r0 = kotlin.text.StringsKt.H(r1, r0, r5)
            if (r0 == 0) goto L_0x0098
            goto L_0x00aa
        L_0x0098:
            java.lang.String r1 = r12.getTabCode()
            java.lang.Integer r12 = r12.getTabId()
            if (r12 == 0) goto L_0x00a6
            int r2 = r12.intValue()
        L_0x00a6:
            int r3 = r11.H0(r1, r2)
        L_0x00aa:
            if (r3 >= 0) goto L_0x00ad
            return
        L_0x00ad:
            lg.a$a r5 = lg.a.f27369a
            r9 = 4
            r10 = 0
            java.lang.String r6 = "HomePreferences"
            java.lang.String r7 = "refresh cur page----2"
            r8 = 0
            lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
            if (r0 != 0) goto L_0x00cc
            g4.a r12 = r11.getMViewBinding()
            gl.r r12 = (gl.r) r12
            if (r12 == 0) goto L_0x00ca
            androidx.viewpager2.widget.ViewPager2 r12 = r12.f61532s
            if (r12 == 0) goto L_0x00ca
            r12.setCurrentItem(r3, r4)
        L_0x00ca:
            r11.f54231b = r3
        L_0x00cc:
            r11.c1()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r0 = "f"
            r12.append(r0)
            r12.append(r3)
            java.lang.String r12 = r12.toString()
            androidx.fragment.app.FragmentManager r0 = r11.getChildFragmentManager()
            androidx.fragment.app.Fragment r12 = r0.k0(r12)
            boolean r0 = r12 instanceof com.transsion.home.fragment.tab.BaseHomeSubFragment
            if (r0 == 0) goto L_0x00fb
            com.transsion.home.fragment.tab.BaseHomeSubFragment r12 = (com.transsion.home.fragment.tab.BaseHomeSubFragment) r12
            r12.c0()
            goto L_0x00fb
        L_0x00f2:
            com.transsion.home.bean.HomePreferencesRefreshType r12 = com.transsion.home.bean.HomePreferencesRefreshType.NO_REFRESH
            java.lang.String r12 = r12.getValue()
            kotlin.jvm.internal.Intrinsics.c(r0, r12)
        L_0x00fb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.home.HomeFragment.N0(com.transsion.home.bean.HomePreferencesConfig):void");
    }

    private final void O0(int i11) {
        Handler handler;
        if (i11 != this.f54241l) {
            if (!this.f54243n) {
                this.f54242m = this.f54231b;
                this.f54243n = true;
            }
            Runnable runnable = this.f54246q;
            if (!(runnable == null || (handler = this.f54245p) == null)) {
                handler.removeCallbacks(runnable);
            }
            this.f54246q = new i(this);
            Handler handler2 = new Handler(Looper.getMainLooper());
            this.f54245p = handler2;
            Runnable runnable2 = this.f54246q;
            if (runnable2 != null) {
                handler2.postDelayed(runnable2, 100);
            }
        } else if (this.f54243n) {
            this.f54243n = false;
            this.f54242m = this.f54231b;
        }
        this.f54241l = i11;
    }

    /* access modifiers changed from: private */
    public static final void P0(HomeFragment homeFragment) {
        homeFragment.f54243n = false;
        String J0 = homeFragment.J0();
        if (J0.length() > 0) {
            homeFragment.b1(J0, false);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit Q0(HomeFragment homeFragment, ak.n nVar) {
        boolean z10;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        ViewPager2 viewPager2;
        Intrinsics.h(nVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        String a11 = nVar.a();
        if (a11 == null || a11.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        r rVar = (r) homeFragment.getMViewBinding();
        if (!(rVar == null || (viewPager2 = rVar.f61532s) == null)) {
            viewPager2.setUserInputEnabled(z10);
        }
        if (!z10) {
            HomeSearchViewManager homeSearchViewManager = homeFragment.f54236g;
            if (homeSearchViewManager != null) {
                homeSearchViewManager.n();
            }
            HomeSearchViewManager homeSearchViewManager2 = homeFragment.f54236g;
            if (homeSearchViewManager2 != null) {
                homeSearchViewManager2.C(homeFragment.f54230a);
            }
            r rVar2 = (r) homeFragment.getMViewBinding();
            if (!(rVar2 == null || (appCompatImageView2 = rVar2.f61522i) == null)) {
                jg.c.g(appCompatImageView2);
            }
            r rVar3 = (r) homeFragment.getMViewBinding();
            if (!(rVar3 == null || (appCompatImageView = rVar3.f61521h) == null)) {
                jg.c.g(appCompatImageView);
            }
        } else {
            HomeSearchViewManager homeSearchViewManager3 = homeFragment.f54236g;
            if (homeSearchViewManager3 != null) {
                homeSearchViewManager3.C(homeFragment.f54230a);
            }
        }
        return Unit.f74408a;
    }

    private final void R0() {
        PreloadTrendingData.a aVar = PreloadTrendingData.f1831n;
        AppTab appTab = (AppTab) aVar.a().C().f();
        this.f54230a = appTab;
        a.C0299a aVar2 = lg.a.f27369a;
        a.C0299a.f(aVar2, "HomeFragment", "homeTabFromCache = " + appTab, false, 4, (Object) null);
        if (this.f54230a == null) {
            aVar.a().C().j(getViewLifecycleOwner(), new e(new p(this)));
        }
        aVar.a().D().p(this);
        aVar.a().D().j(getViewLifecycleOwner(), new e(new q(this)));
        y1();
    }

    /* access modifiers changed from: private */
    public static final Unit S0(HomeFragment homeFragment, AppTab appTab) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "HomeFragment", "homeTabFromCache2 = " + appTab, false, 4, (Object) null);
        if (homeFragment.isAdded()) {
            homeFragment.z1(appTab);
            homeFragment.Z0();
        }
        PreloadTrendingData.f1831n.a().C().p(homeFragment);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit T0(HomeFragment homeFragment, AppTab appTab) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "HomeFragment", "LanguageRestart homeTabFromNet2 = " + appTab, false, 4, (Object) null);
        new Handler(Looper.getMainLooper()).postDelayed(new f(homeFragment, appTab), 100);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void U0(HomeFragment homeFragment, AppTab appTab) {
        if (homeFragment.isAdded()) {
            homeFragment.z1(appTab);
            homeFragment.Z0();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit V0(HomeFragment homeFragment, HomePreferencesConfig homePreferencesConfig) {
        Intrinsics.e(homePreferencesConfig);
        homeFragment.N0(homePreferencesConfig);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit W0(HomeFragment homeFragment, HomePreferencesConfig homePreferencesConfig) {
        Intrinsics.e(homePreferencesConfig);
        homeFragment.n1(homePreferencesConfig);
        return Unit.f74408a;
    }

    private final void X0() {
        ViewPager2 viewPager2;
        try {
            Field declaredField = ViewPager2.class.getDeclaredField("mRecyclerView");
            Intrinsics.g(declaredField, "getDeclaredField(...)");
            declaredField.setAccessible(true);
            r rVar = (r) getMViewBinding();
            if (rVar != null) {
                viewPager2 = rVar.f61532s;
            } else {
                viewPager2 = null;
            }
            Object obj = declaredField.get(viewPager2);
            Intrinsics.f(obj, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            RecyclerView recyclerView = (RecyclerView) obj;
            Field declaredField2 = RecyclerView.class.getDeclaredField("mTouchSlop");
            Intrinsics.g(declaredField2, "getDeclaredField(...)");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(recyclerView);
            Intrinsics.f(obj2, "null cannot be cast to non-null type kotlin.Int");
            declaredField2.set(recyclerView, Integer.valueOf(((Integer) obj2).intValue() * 2));
            a.C0299a.f(lg.a.f27369a, "invoke", "testOver", false, 4, (Object) null);
        } catch (Exception e11) {
            a.C0299a aVar = lg.a.f27369a;
            String message = e11.getMessage();
            a.C0299a.f(aVar, "invoke", "Exception " + message, false, 4, (Object) null);
        }
    }

    private final void Z0() {
        if (this.f54235f) {
            w1();
        }
    }

    private final void a1() {
        List<HomeTabItem> homeTabs;
        AppTab appTab = this.f54230a;
        if (appTab != null && (homeTabs = appTab.getHomeTabs()) != null) {
            Iterator<HomeTabItem> it = homeTabs.iterator();
            int i11 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i11 = -1;
                    break;
                }
                HomeTabItem next = it.next();
                if (next != null) {
                    Integer tabId = next.getTabId();
                    int value = HomeTabId.UGC_Kids_Education.getValue();
                    if (tabId != null && tabId.intValue() == value) {
                        break;
                    }
                }
                i11++;
            }
            if (i11 >= 0) {
                FragmentManager childFragmentManager = getChildFragmentManager();
                Fragment k02 = childFragmentManager.k0("f" + i11);
                if (k02 instanceof BaseHomeSubFragment) {
                    ((BaseHomeSubFragment) k02).c0();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void d1(int i11, boolean z10) {
        Object obj;
        boolean z11;
        r rVar;
        LinearLayout linearLayout;
        String value;
        Boolean m12;
        try {
            Result.Companion companion = Result.Companion;
            ConfigBean c11 = sm.f.f2508c.a().c("home_tab_menu_show", true);
            if (c11 == null || (value = c11.getValue()) == null || (m12 = StringsKt.m1(value)) == null) {
                z11 = false;
            } else {
                z11 = m12.booleanValue();
            }
            if (z11 && (rVar = (r) getMViewBinding()) != null) {
                MagicIndicator magicIndicator = rVar.f61524k;
                if (magicIndicator != null) {
                    h00.a navigator = magicIndicator.getNavigator();
                    if (navigator != null) {
                        if (navigator instanceof CommonNavigator) {
                            linearLayout = ((CommonNavigator) navigator).getTitleContainer();
                        } else if (navigator instanceof ORCommonNavigator) {
                            linearLayout = ((ORCommonNavigator) navigator).getTitleContainer();
                        } else {
                            linearLayout = null;
                        }
                        if (linearLayout == null || i11 < 0) {
                            return;
                        }
                        if (i11 < linearLayout.getChildCount()) {
                            HorizontalScrollView horizontalScrollView = this.f54240k;
                            if (horizontalScrollView == null) {
                                horizontalScrollView = G0(navigator);
                                this.f54240k = horizontalScrollView;
                                if (horizontalScrollView == null) {
                                    return;
                                }
                            }
                            View childAt = linearLayout.getChildAt(i11);
                            int left = (childAt.getLeft() + (childAt.getWidth() / 2)) - (horizontalScrollView.getWidth() / 2);
                            int f11 = RangesKt.f(linearLayout.getWidth() - horizontalScrollView.getWidth(), 0);
                            if (left < 0) {
                                left = 0;
                            } else if (left > f11) {
                                left = f11;
                            }
                            if (z10) {
                                horizontalScrollView.smoothScrollTo(left, 0);
                            } else {
                                horizontalScrollView.scrollTo(left, 0);
                            }
                            obj = Result.m1constructorimpl(Unit.f74408a);
                            Throwable r72 = Result.m4exceptionOrNullimpl(obj);
                            if (r72 != null) {
                                a.C0299a.f(lg.a.f27369a, "HomeFragment", "scrollTopTabToPosition: failed to scroll top tab, " + r72.getMessage(), false, 4, (Object) null);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    private final void e1() {
        ConstraintLayout b11;
        int i11 = this.f54239j;
        r rVar = (r) getMViewBinding();
        if (rVar != null && (b11 = rVar.getRoot()) != null) {
            b11.postDelayed(new r(this, i11), 1000);
        }
    }

    /* access modifiers changed from: private */
    public static final void f1(HomeFragment homeFragment, int i11) {
        ViewPager2 viewPager2;
        MagicIndicator magicIndicator;
        if (homeFragment.isAdded()) {
            r rVar = (r) homeFragment.getMViewBinding();
            if (!(rVar == null || (magicIndicator = rVar.f61524k) == null)) {
                magicIndicator.onPageSelected(i11);
            }
            r rVar2 = (r) homeFragment.getMViewBinding();
            if (!(rVar2 == null || (viewPager2 = rVar2.f61532s) == null)) {
                viewPager2.setCurrentItem(i11, false);
            }
            homeFragment.f54238i = false;
            homeFragment.f54231b = i11;
            homeFragment.D0(false);
        }
    }

    private final void g1() {
        AppCompatImageButton appCompatImageButton;
        ConstraintLayout constraintLayout;
        X0();
        k1();
        r rVar = (r) getMViewBinding();
        if (!(rVar == null || (constraintLayout = rVar.f61518e) == null)) {
            constraintLayout.setOnClickListener(new l(this));
        }
        r rVar2 = (r) getMViewBinding();
        if (rVar2 != null && (appCompatImageButton = rVar2.f61515b) != null) {
            appCompatImageButton.setOnClickListener(new m(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void h1(HomeFragment homeFragment, View view) {
        Object obj;
        List<HomeTabItem> list;
        int i11;
        ViewPager2 viewPager2;
        com.transsion.baselib.helper.a.f52514a.n(homeFragment.J0(), "home_top_tab_more_menu");
        a.C0299a.f(lg.a.f27369a, "HomeFragment", "Menu button clicked, showing category discover dialog", false, 4, (Object) null);
        try {
            Result.Companion companion = Result.Companion;
            CategoryDiscoverDialog a11 = CategoryDiscoverDialog.f54003f.a();
            AppTab appTab = homeFragment.f54230a;
            if (appTab != null) {
                list = appTab.getHomeTabs();
            } else {
                list = null;
            }
            a11.s0(list);
            r rVar = (r) homeFragment.getMViewBinding();
            if (rVar == null || (viewPager2 = rVar.f61532s) == null) {
                i11 = 0;
            } else {
                i11 = viewPager2.getCurrentItem();
            }
            a11.r0(i11);
            a11.q0(new g(homeFragment));
            a11.l0(homeFragment, "category_discover");
            HashMap hashMap = new HashMap();
            hashMap.put("dialog_name", "home_switch_tab");
            i.f61672a.s(homeFragment.J0(), "dialog_show", hashMap);
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r82 = Result.m4exceptionOrNullimpl(obj);
        if (r82 != null) {
            a.C0299a aVar = lg.a.f27369a;
            String message = r82.getMessage();
            a.C0299a.f(aVar, "HomeFragment", "Failed to show category discover dialog: " + message, false, 4, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit i1(HomeFragment homeFragment, HomeTabItem homeTabItem) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "HomeFragment", "Selected category: " + homeTabItem, false, 4, (Object) null);
        homeFragment.M0(homeTabItem);
        return Unit.f74408a;
    }

    private final void initViewPager() {
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "HomeFragment", "initViewPager", false, 4, (Object) null);
        if (isAdded()) {
            r rVar = (r) getMViewBinding();
            if (!(rVar == null || (viewPager22 = rVar.f61532s) == null)) {
                viewPager22.setUserInputEnabled(!o.f50104a.i());
            }
            int size = getChildFragmentManager().y0().size();
            a.C0299a.f(aVar, "HomeFragment", "initViewPager fragment count " + size, false, 4, (Object) null);
            r rVar2 = (r) getMViewBinding();
            if (!(rVar2 == null || (viewPager2 = rVar2.f61532s) == null)) {
                viewPager2.setAdapter(new d(this));
            }
            B0();
            AppStartReport.f2065a.l("home_vp_ready");
        }
    }

    /* access modifiers changed from: private */
    public static final void j1(HomeFragment homeFragment, View view) {
        homeFragment.q1();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("module_name", "grade_select");
        com.transsion.baselib.helper.a.f52514a.i(homeFragment.J0(), linkedHashMap);
    }

    private final void k1() {
        setNetListener(new f(this));
    }

    private final void l1() {
        MagicIndicator magicIndicator;
        h00.a navigator;
        r rVar = (r) getMViewBinding();
        if (rVar != null && (magicIndicator = rVar.f61524k) != null && (navigator = magicIndicator.getNavigator()) != null) {
            HorizontalScrollView G0 = G0(navigator);
            this.f54240k = G0;
            if (G0 != null) {
                this.f54241l = G0.getScrollX();
                this.f54242m = this.f54231b;
                G0.getViewTreeObserver().addOnScrollChangedListener(new h(G0, this));
                return;
            }
            a.C0299a.f(lg.a.f27369a, "HomeFragment", "setupTopTabScrollListener: scrollView is null, cannot setup scroll listener", false, 4, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void m1(HorizontalScrollView horizontalScrollView, HomeFragment homeFragment) {
        homeFragment.O0(horizontalScrollView.getScrollX());
    }

    private final void n1(HomePreferencesConfig homePreferencesConfig) {
        Object obj;
        FragmentActivity activity = getActivity();
        if (activity == null || !activity.isDestroyed()) {
            FragmentActivity activity2 = getActivity();
            if (activity2 == null || !activity2.isFinishing()) {
                try {
                    Result.Companion companion = Result.Companion;
                    HomePreferencesEnterPopDialog a11 = HomePreferencesEnterPopDialog.f54034g.a();
                    a11.t0(homePreferencesConfig);
                    rl.c.f63044a.n(homePreferencesConfig);
                    F0().D(homePreferencesConfig);
                    a11.u0(new n(this, homePreferencesConfig));
                    a11.v0(new o(this, homePreferencesConfig));
                    a11.l0(this, "HomePreferencesEnterPopDialog");
                    obj = Result.m1constructorimpl(Unit.f74408a);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m1constructorimpl(ResultKt.a(th2));
                }
                Throwable r72 = Result.m4exceptionOrNullimpl(obj);
                if (r72 != null) {
                    a.C0299a aVar = lg.a.f27369a;
                    String message = r72.getMessage();
                    a.C0299a.l(aVar, "HomeFragment", "showEnterPopDialog error: " + message, false, 4, (Object) null);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit o1(HomeFragment homeFragment, HomePreferencesConfig homePreferencesConfig, List list) {
        Intrinsics.h(list, "selected");
        homeFragment.F0().B(homePreferencesConfig);
        homeFragment.F0().L(homePreferencesConfig, list);
        rl.c.f63044a.m(homePreferencesConfig, list);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit p1(HomeFragment homeFragment, HomePreferencesConfig homePreferencesConfig) {
        homeFragment.F0().C(homePreferencesConfig);
        rl.c.f63044a.o(homePreferencesConfig);
        return Unit.f74408a;
    }

    private final void q1() {
        List list;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (activity.isDestroyed() || activity.isFinishing()) {
                activity = null;
            }
            if (activity != null) {
                GradeSelectDialog gradeSelectDialog = new GradeSelectDialog();
                AppTab appTab = this.f54230a;
                if (appTab == null || (list = appTab.getHomeGradeList()) == null) {
                    list = new ArrayList();
                }
                gradeSelectDialog.x0(list, J0());
                gradeSelectDialog.z0(o.f50104a.e());
                gradeSelectDialog.y0(new d(this));
                FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
                gradeSelectDialog.show(supportFragmentManager, "GradeSelectDialog");
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit r1(HomeFragment homeFragment, GradeItem gradeItem) {
        String str;
        String str2;
        String str3;
        TnTextView tnTextView;
        String name;
        String str4 = "";
        if (gradeItem == null || (str = gradeItem.getName()) == null) {
            str = str4;
        }
        if (gradeItem == null || (str2 = gradeItem.getGrade()) == null) {
            str2 = str4;
        }
        o oVar = o.f50104a;
        oVar.m(str);
        oVar.l(str2);
        rl.e eVar = rl.e.f63050a;
        eVar.b().putString("selected_grade_name", str);
        eVar.b().putString("selected_grade", str2);
        r rVar = (r) homeFragment.getMViewBinding();
        if (!(rVar == null || (tnTextView = rVar.f61528o) == null)) {
            if (!(gradeItem == null || (name = gradeItem.getName()) == null)) {
                str4 = name;
            }
            tnTextView.setText(str4);
        }
        a.C0299a aVar = lg.a.f27369a;
        if (gradeItem != null) {
            str3 = gradeItem.getName();
        } else {
            str3 = null;
        }
        a.C0299a.f(aVar, "HomeFragment", "Grade selected: " + str3 + ", saved: " + str, false, 4, (Object) null);
        homeFragment.a1();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void s1(String str) {
        boolean z10;
        r rVar;
        AppCompatImageButton appCompatImageButton;
        AppCompatImageButton appCompatImageButton2;
        Boolean m12;
        int i11 = 0;
        if (str == null || (m12 = StringsKt.m1(str)) == null) {
            z10 = false;
        } else {
            z10 = m12.booleanValue();
        }
        r rVar2 = (r) getMViewBinding();
        if (!(rVar2 == null || (appCompatImageButton2 = rVar2.f61515b) == null)) {
            if (!z10) {
                i11 = 8;
            }
            appCompatImageButton2.setVisibility(i11);
        }
        a.C0299a.f(lg.a.f27369a, "HomeFragment", "Menu button visibility: " + z10, false, 4, (Object) null);
        if (z10 && (rVar = (r) getMViewBinding()) != null && (appCompatImageButton = rVar.f61515b) != null) {
            appCompatImageButton.post(new e(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void t1(HomeFragment homeFragment) {
        com.transsion.baselib.helper.a.f52514a.m(homeFragment.J0(), CollectionsKt.e("home_top_tab_more_menu"), false);
    }

    private final boolean w1() {
        int i11;
        List<HomeTabItem> homeTabs;
        if (this.f54234e) {
            return false;
        }
        if (!isAdded() || getMViewBinding() == null) {
            a.C0299a.f(lg.a.f27369a, "HomeFragment", "tryLazyInitViewPager skip, not attached", false, 4, (Object) null);
            return false;
        }
        AppTab appTab = this.f54230a;
        if (appTab == null || (homeTabs = appTab.getHomeTabs()) == null) {
            i11 = 0;
        } else {
            i11 = homeTabs.size();
        }
        if (i11 <= 0) {
            a.C0299a.f(lg.a.f27369a, "HomeFragment", "tryLazyInitViewPager skip, tabSize=" + i11, false, 4, (Object) null);
            return false;
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "HomeFragment", "tryLazyInitViewPager initViewPager tabSize=" + i11, false, 4, (Object) null);
        initViewPager();
        if (!isAdded()) {
            return false;
        }
        this.f54234e = true;
        a.C0299a.f(aVar, "HomeFragment", "tryLazyInitViewPager done", false, 4, (Object) null);
        return true;
    }

    private final void y1() {
        String str;
        ConfigBean c11 = sm.f.f2508c.a().c("home_tab_menu_show", true);
        if (c11 != null) {
            str = c11.getValue();
        } else {
            str = null;
        }
        s1(str);
        if (str == null || str.length() == 0) {
            t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new HomeFragment$updateMenuButtonVisibility$1(this, (Continuation<? super HomeFragment$updateMenuButtonVisibility$1>) null), 3, (Object) null);
        }
    }

    private final void z1(AppTab appTab) {
        int i11;
        String str;
        String str2;
        String str3;
        Integer num;
        Integer num2;
        List<HomeTabItem> homeTabs;
        List<HomeTabItem> homeTabs2;
        HomeTabItem homeTabItem;
        HomeTabItem homeTabItem2;
        if (appTab != null) {
            List<HomeTabItem> homeTabs3 = appTab.getHomeTabs();
            if (homeTabs3 != null) {
                i11 = homeTabs3.size();
            } else {
                i11 = 0;
            }
            if (i11 > 0) {
                String version = appTab.getVersion();
                AppTab appTab2 = this.f54230a;
                if (appTab2 != null) {
                    str = appTab2.getVersion();
                } else {
                    str = null;
                }
                if (Intrinsics.c(version, str)) {
                    List<HomeTabItem> homeTabs4 = appTab.getHomeTabs();
                    if (homeTabs4 == null || (homeTabItem2 = homeTabs4.get(0)) == null) {
                        str2 = null;
                    } else {
                        str2 = homeTabItem2.getName();
                    }
                    AppTab appTab3 = this.f54230a;
                    if (appTab3 == null || (homeTabs2 = appTab3.getHomeTabs()) == null || (homeTabItem = homeTabs2.get(0)) == null) {
                        str3 = null;
                    } else {
                        str3 = homeTabItem.getName();
                    }
                    if (Intrinsics.c(str2, str3)) {
                        List<HomeTabItem> homeTabs5 = appTab.getHomeTabs();
                        if (homeTabs5 != null) {
                            num = Integer.valueOf(homeTabs5.size());
                        } else {
                            num = null;
                        }
                        AppTab appTab4 = this.f54230a;
                        if (appTab4 == null || (homeTabs = appTab4.getHomeTabs()) == null) {
                            num2 = null;
                        } else {
                            num2 = Integer.valueOf(homeTabs.size());
                        }
                        if (Intrinsics.c(num, num2)) {
                            return;
                        }
                    }
                }
                this.f54230a = appTab;
                this.f54232c = null;
                HomeSearchViewManager homeSearchViewManager = this.f54236g;
                if (homeSearchViewManager != null) {
                    homeSearchViewManager.O(appTab);
                }
                if (this.f54234e) {
                    this.f54232c = null;
                    initViewPager();
                }
            }
        }
    }

    public final void D0(boolean z10) {
        BaseActivity baseActivity;
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null) {
            baseActivity.changeStatusFontColor(z10, true);
        }
        HomeSearchViewManager homeSearchViewManager = this.f54236g;
        if (homeSearchViewManager != null) {
            homeSearchViewManager.l(z10);
        }
    }

    public final int I0() {
        return this.f54231b;
    }

    public final String J0() {
        List<HomeTabItem> list;
        int i11;
        HomeTabItem homeTabItem;
        String tabCode;
        AppTab appTab = this.f54230a;
        if (appTab != null) {
            list = appTab.getHomeTabs();
        } else {
            list = null;
        }
        int i12 = this.f54231b;
        if (i12 < 0) {
            return "";
        }
        if (list != null) {
            i11 = list.size();
        } else {
            i11 = 0;
        }
        if (i12 >= i11 || list == null || (homeTabItem = list.get(this.f54231b)) == null || (tabCode = homeTabItem.getTabCode()) == null) {
            return "";
        }
        return tabCode;
    }

    /* renamed from: K0 */
    public r getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        r c11 = r.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final boolean Y0() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        int i11 = this.f54231b;
        Fragment k02 = childFragmentManager.k0("f" + i11);
        if (!(k02 instanceof WebFragmentV2) || !((WebFragmentV2) k02).u1()) {
            return false;
        }
        return true;
    }

    public final void b1(String str, boolean z10) {
        Intrinsics.h(str, "pageTabName");
        com.transsion.baselib.helper.a.f52514a.m(str, L0(), z10);
    }

    public final void c1() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        int i11 = this.f54231b;
        Fragment k02 = childFragmentManager.k0("f" + i11);
        if (k02 instanceof BaseHomeSubFragment) {
            ((BaseHomeSubFragment) k02).p0();
        }
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        DownloadSDCardUtil.f2278a.c();
        ox.b.f76203a.c().d();
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.p();
        }
        IRewardsCenterApi iRewardsCenterApi = (IRewardsCenterApi) TheRouter.d(IRewardsCenterApi.class, new Object[0]);
        if (iRewardsCenterApi != null) {
            iRewardsCenterApi.b();
        }
        b bVar = new b(this);
        String name = ak.n.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, bVar);
    }

    public void initView(View view, Bundle bundle) {
        r rVar;
        BlurredSectorView blurredSectorView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        v.a(this);
        this.f54237h = bundle;
        R0();
        g1();
        r rVar2 = (r) getMViewBinding();
        if (rVar2 != null) {
            HomeSearchViewManager homeSearchViewManager = new HomeSearchViewManager(rVar2, this);
            this.f54236g = homeSearchViewManager;
            homeSearchViewManager.C(this.f54230a);
        }
        rl.e eVar = rl.e.f63050a;
        String string = eVar.b().getString("selected_grade_name", "All");
        if (!(string == null || string.length() == 0)) {
            o.f50104a.m(string);
        }
        String string2 = eVar.b().getString("selected_grade", "UN_GRADE");
        if (!(string2 == null || string2.length() == 0)) {
            o.f50104a.l(string2);
        }
        x1();
        AppStartReport.f2065a.l("home_init_view");
        if (!(Build.VERSION.SDK_INT > 23 || (rVar = (r) getMViewBinding()) == null || (blurredSectorView = rVar.f61527n) == null)) {
            blurredSectorView.setVisibility(8);
        }
        if (!o.f50104a.i()) {
            F0().A();
            F0().x().j(getViewLifecycleOwner(), new e(new j(this)));
            F0().s().j(getViewLifecycleOwner(), new e(new k(this)));
        }
    }

    public void lazyLoadData() {
        this.f54235f = true;
        w1();
    }

    public void logPause() {
        super.logPause();
        if (this.f54244o != 0) {
            com.transsion.baselib.report.e.f1667a.n(IntegrationConstants.NAVIGATION_BAR_HOME_ACTION_DEFAULT, Long.valueOf(SystemClock.elapsedRealtime() - this.f54244o), getContext());
        }
    }

    public void logResume() {
        super.logResume();
        this.f54244o = SystemClock.elapsedRealtime();
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x001b A[Catch:{ Exception -> 0x0014 }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0033 A[Catch:{ Exception -> 0x0014 }] */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void newIntent(android.content.Intent r7) {
        /*
            r6 = this;
            super.newIntent(r7)
            boolean r0 = r6.isAdded()     // Catch:{ Exception -> 0x0014 }
            if (r0 == 0) goto L_0x0039
            if (r7 == 0) goto L_0x0016
            java.lang.String r0 = "topTab"
            java.lang.String r0 = r7.getStringExtra(r0)     // Catch:{ Exception -> 0x0014 }
            if (r0 != 0) goto L_0x0018
            goto L_0x0016
        L_0x0014:
            r7 = move-exception
            goto L_0x0045
        L_0x0016:
            java.lang.String r0 = "Trending"
        L_0x0018:
            r1 = -1
            if (r7 == 0) goto L_0x0021
            java.lang.String r2 = "secondTabIndex"
            int r1 = r7.getIntExtra(r2, r1)     // Catch:{ Exception -> 0x0014 }
        L_0x0021:
            int r7 = r6.H0(r0, r1)     // Catch:{ Exception -> 0x0014 }
            r6.f54231b = r7     // Catch:{ Exception -> 0x0014 }
            g4.a r7 = r6.getMViewBinding()     // Catch:{ Exception -> 0x0014 }
            gl.r r7 = (gl.r) r7     // Catch:{ Exception -> 0x0014 }
            if (r7 == 0) goto L_0x0064
            androidx.viewpager2.widget.ViewPager2 r7 = r7.f61532s     // Catch:{ Exception -> 0x0014 }
            if (r7 == 0) goto L_0x0064
            int r0 = r6.f54231b     // Catch:{ Exception -> 0x0014 }
            r7.setCurrentItem(r0)     // Catch:{ Exception -> 0x0014 }
            goto L_0x0064
        L_0x0039:
            if (r7 == 0) goto L_0x0040
            android.os.Bundle r7 = r7.getExtras()     // Catch:{ Exception -> 0x0014 }
            goto L_0x0041
        L_0x0040:
            r7 = 0
        L_0x0041:
            r6.setArguments(r7)     // Catch:{ Exception -> 0x0014 }
            goto L_0x0064
        L_0x0045:
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r7 = r7.getMessage()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "error= "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r2 = r1.toString()
            r4 = 4
            r5 = 0
            java.lang.String r1 = "HomeFragment"
            r3 = 0
            lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)
        L_0x0064:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.fragment.home.HomeFragment.newIntent(android.content.Intent):void");
    }

    public void onDestroy() {
        super.onDestroy();
        DownloadSDCardUtil.f2278a.e();
        PreloadTrendingData.f1831n.a().D().p(this);
        HomeSearchViewManager homeSearchViewManager = this.f54236g;
        if (homeSearchViewManager != null) {
            homeSearchViewManager.L();
        }
        HomeSearchViewManager homeSearchViewManager2 = this.f54236g;
        if (homeSearchViewManager2 != null) {
            homeSearchViewManager2.n();
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.f54232c = null;
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (isResumed()) {
            if (z10) {
                logPause();
                HomeSearchViewManager homeSearchViewManager = this.f54236g;
                if (homeSearchViewManager != null) {
                    homeSearchViewManager.L();
                }
            } else {
                logResume();
                HomeSearchViewManager homeSearchViewManager2 = this.f54236g;
                if (homeSearchViewManager2 != null) {
                    homeSearchViewManager2.M(true);
                }
                HomeSearchViewManager homeSearchViewManager3 = this.f54236g;
                if (homeSearchViewManager3 != null) {
                    homeSearchViewManager3.G();
                }
            }
        }
        com.transsion.baseui.activity.k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public void onPause() {
        super.onPause();
        com.transsion.baseui.activity.k.l((String) null, this, (String) null, 5, (Object) null);
        a.C0299a aVar = lg.a.f27369a;
        int size = getChildFragmentManager().y0().size();
        aVar.d("onPause fragment count " + size, true);
        HomeSearchViewManager homeSearchViewManager = this.f54236g;
        if (homeSearchViewManager != null) {
            homeSearchViewManager.L();
        }
        if (this.f54238i) {
            e1();
        }
    }

    public void onResume() {
        Integer num;
        super.onResume();
        boolean z10 = true;
        com.transsion.baseui.activity.k.p((String) null, this, "visible=" + isVisible() + " fragment:" + this, 1, (Object) null);
        HomeSearchViewManager homeSearchViewManager = this.f54236g;
        if (homeSearchViewManager != null) {
            homeSearchViewManager.M(true);
        }
        Bundle bundle = this.f54237h;
        if (bundle != null) {
            num = Integer.valueOf(bundle.getInt("saved_search_color", 2));
        } else {
            num = null;
        }
        if ((num != null && num.intValue() == 0) || (num != null && num.intValue() == 1)) {
            Fragment k02 = getChildFragmentManager().k0("f" + this.f54231b);
            if (k02 instanceof BaseHomeSubFragment) {
                BaseHomeSubFragment baseHomeSubFragment = (BaseHomeSubFragment) k02;
                if (num == null || num.intValue() != 1) {
                    z10 = false;
                }
                baseHomeSubFragment.b0(z10);
            } else {
                if (num == null || num.intValue() != 1) {
                    z10 = false;
                }
                D0(z10);
            }
            this.f54237h = null;
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putInt("current_tab", this.f54231b);
        HomeSearchViewManager homeSearchViewManager = this.f54236g;
        int i11 = 0;
        if (homeSearchViewManager != null && homeSearchViewManager.D()) {
            i11 = 1;
        }
        bundle.putInt("saved_search_color", i11);
    }

    public final void u1(String str, int i11) {
        ViewPager2 viewPager2;
        Intrinsics.h(str, "tabCode");
        int H0 = H0(str, i11);
        r rVar = (r) getMViewBinding();
        if (rVar != null && (viewPager2 = rVar.f61532s) != null) {
            viewPager2.setCurrentItem(H0, false);
        }
    }

    public final void v1() {
        ViewPager2 viewPager2;
        BaseHomeSubFragment baseHomeSubFragment = this.f54232c;
        if (baseHomeSubFragment instanceof TrendingFragment) {
            Intrinsics.f(baseHomeSubFragment, "null cannot be cast to non-null type com.transsion.home.fragment.tab.TrendingFragment");
            ((TrendingFragment) baseHomeSubFragment).h2();
        } else if (baseHomeSubFragment instanceof TrendingUGCFragment) {
            Intrinsics.f(baseHomeSubFragment, "null cannot be cast to non-null type com.transsion.home.fragment.tab.TrendingUGCFragment");
            ((TrendingUGCFragment) baseHomeSubFragment).t1();
        }
        r rVar = (r) getMViewBinding();
        if (rVar != null && (viewPager2 = rVar.f61532s) != null) {
            viewPager2.setCurrentItem(f54229t, false);
        }
    }

    public final void x1() {
        HomeTabItem homeTabItem;
        boolean z10;
        r rVar;
        TnTextView tnTextView;
        AppCompatImageView appCompatImageView;
        ConstraintLayout constraintLayout;
        int i11;
        List<HomeTabItem> homeTabs;
        AppTab appTab = this.f54230a;
        Integer num = null;
        if (appTab == null || (homeTabs = appTab.getHomeTabs()) == null) {
            homeTabItem = null;
        } else {
            homeTabItem = (HomeTabItem) CollectionsKt.l0(homeTabs, this.f54231b);
        }
        HomeTabId.a aVar = HomeTabId.Companion;
        if (homeTabItem != null) {
            num = homeTabItem.getTabId();
        }
        int i12 = 0;
        boolean h11 = aVar.h(num, false);
        o oVar = o.f50104a;
        if (!oVar.i() || !h11) {
            z10 = false;
        } else {
            z10 = true;
        }
        r rVar2 = (r) getMViewBinding();
        if (!(rVar2 == null || (constraintLayout = rVar2.f61518e) == null)) {
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            constraintLayout.setVisibility(i11);
        }
        r rVar3 = (r) getMViewBinding();
        if (!(rVar3 == null || (appCompatImageView = rVar3.f61520g) == null)) {
            if (z10) {
                i12 = 8;
            }
            appCompatImageView.setVisibility(i12);
        }
        if (z10 && (rVar = (r) getMViewBinding()) != null && (tnTextView = rVar.f61528o) != null) {
            tnTextView.setText(oVar.f());
        }
    }
}
