/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.google.android.material.tabs.TabLayout$TabView;
import com.gyf.immersionbar.ImmersionBar;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$dimen;
import com.tn.lib.widget.TnTextView;
import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.bidding.icon.BiddingIconAdManager$Companion;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager$Companion;
import com.transsion.ad.hi.HiSavanaAdManager;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.commercializationapi.ICommonDialogApi;
import com.transsion.home.bean.AppTab;
import com.transsion.home.bean.Badge;
import com.transsion.home.bean.BottomTabItem;
import com.transsion.home.bean.Icon;
import com.transsion.home.bean.Text;
import com.transsion.home.enum.BottomTabType;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.fragment.bottom.BottomOpFragment;
import com.transsion.home.fragment.bottom.BottomRoomFragment;
import com.transsion.home.fragment.home.HomeFragment;
import com.transsion.home.fragment.subscription.SubscriptionBottomOpFragment;
import com.transsion.home.preload.MainXMLPreloadControlImp;
import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import com.transsion.home.viewmodel.preload.PreloadTrendingData$a;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.player.config.RenderType;
import com.transsion.postdetail.helper.ShortTvImmVideoHelper;
import com.transsion.pushapi.NoticePermissionFrom;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment$a;
import com.transsion.startup.StartupManager;
import com.transsion.startup.StartupManager$a;
import com.transsion.startup.pref.consume.AppStartDotState;
import com.transsion.startup.pref.consume.AppStartReport;
import com.transsion.subroom.R$id;
import com.transsion.subroom.R$layout;
import com.transsion.subroom.R$string;
import com.transsion.subroom.activity.MainActivity$a;
import com.transsion.subroom.activity.MainActivity$b;
import com.transsion.subroom.activity.MainActivity$c;
import com.transsion.subroom.activity.MainActivity$createDelayTask$1;
import com.transsion.subroom.activity.MainActivity$d;
import com.transsion.subroom.activity.MainActivity$doShowKidsDialog$1;
import com.transsion.subroom.activity.MainActivity$e;
import com.transsion.subroom.activity.MainActivity$f;
import com.transsion.subroom.activity.MainActivity$routerToDownloadsFragment$1;
import com.transsion.subroom.activity.MainDialogAdManager;
import com.transsion.subroom.activity.SecondFloorHelper;
import com.transsion.subroom.activity.a;
import com.transsion.subroom.activity.b;
import com.transsion.subroom.activity.c;
import com.transsion.subroom.activity.d;
import com.transsion.subroom.activity.e;
import com.transsion.subroom.activity.f;
import com.transsion.subroom.activity.g;
import com.transsion.subroom.activity.h;
import com.transsion.subroom.activity.i;
import com.transsion.subroom.activity.j;
import com.transsion.subroom.activity.k;
import com.transsion.subroom.activity.l;
import com.transsion.subroom.activity.m;
import com.transsion.subroom.activity.n;
import com.transsion.subroom.activity.o;
import com.transsion.subroom.activity.p;
import com.transsion.subroom.activity.q;
import com.transsion.subroom.activity.r;
import com.transsion.subroom.activity.s;
import com.transsion.subroom.activity.t;
import com.transsion.subroom.activity.u;
import com.transsion.subroom.activity.v;
import com.transsion.subroom.activity.w;
import com.transsion.usercenter.me.MeFragment;
import com.transsion.usercenter.profile.report.ReportDialog;
import com.transsion.web.fragment.WebFragmentV2;
import com.transsnet.downloader.R$drawable;
import com.transsnet.downloader.R$mipmap;
import com.transsnet.downloader.fragment.DownloadMainFragment;
import com.transsnet.downloader.manager.DownloadStatusIconManager;
import com.transsnet.downloader.manager.DownloadStatusIconManager$a;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f$a;
import ej.f$b;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j0$a;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import uh.b$a;

public final class MainActivity
extends BaseActivity
implements com.transsion.home.preload.a,
vl.b {
    public static final MainActivity$a G;
    private long A;
    private boolean B;
    private MainDialogAdManager C;
    private SecondFloorHelper D;
    private boolean E;
    private final MainActivity$c F;
    private ny.e a;
    private HomeFragment b;
    private Map c;
    private Fragment d;
    private int e;
    private int f;
    private boolean g;
    private boolean h;
    private boolean i;
    private final Lazy j;
    public String k;
    public String l;
    public int m;
    public int n;
    private long o;
    private com.transsion.home.preload.b p;
    private AppTab q;
    private boolean r;
    private boolean s;
    private String t;
    private final Lazy u;
    private boolean v;
    private boolean w;
    private boolean x;
    private final Lazy y;
    private final Function0 z;

    static {
        MainActivity$a mainActivity$a;
        G = mainActivity$a = new MainActivity$a(null);
    }

    public MainActivity() {
        int n8;
        Object object = new LinkedHashMap();
        this.c = object;
        this.f = n8 = this.e;
        object = new p();
        this.j = object = LazyKt.b((Function0)object);
        this.k = "UgcTrending";
        this.l = "HOME";
        this.m = n8 = -1;
        this.n = n8;
        n8 = 1;
        this.s = n8;
        this.t = "";
        Object object2 = new q();
        this.u = object2 = LazyKt.b((Function0)object2);
        this.v = n8;
        this.x = n8;
        object2 = new r(this);
        this.y = object2 = LazyKt.b((Function0)object2);
        this.z = object2 = new s(this);
        this.B = n8;
        this.C = object2 = new MainDialogAdManager();
        this.E = n8;
        this.F = object = new MainActivity$c(this);
    }

    public static final /* synthetic */ int A0(MainActivity mainActivity, String string2, int n8) {
        return mainActivity.S0(string2, n8);
    }

    private final void A1() {
        Object object = BiddingNativeManager.y;
        int n8 = 2;
        BiddingNativeManager$Companion.b((BiddingNativeManager$Companion)object, "VideoStartBidScene", null, n8, null);
        BiddingNativeManager$Companion.b((BiddingNativeManager$Companion)object, "DownloadListScene", null, n8, null);
        BiddingNativeManager$Companion.b((BiddingNativeManager$Companion)object, "StreamingMediaContentScene", null, n8, null);
        BiddingNativeManager$Companion.b((BiddingNativeManager$Companion)object, "DownloadCenterAppDistributionScene", null, n8, null);
        BiddingNativeManager$Companion.b((BiddingNativeManager$Companion)object, "SearchHotNativeScene", null, n8, null);
        object = BiddingIconAdManager.s;
        BiddingIconAdManager$Companion.b((BiddingIconAdManager$Companion)object, "StreamerIconAdScene", null, n8, null);
        ((BiddingIconAdManager$Companion)object).a("StreamVideoBackInterstitialScene", null);
    }

    public static final /* synthetic */ void B0(MainActivity mainActivity, TabLayout$Tab tab) {
        mainActivity.z1(tab);
    }

    private final void B1() {
        HiSavanaAdManager hiSavanaAdManager = HiSavanaAdManager.a;
        boolean bl = hiSavanaAdManager.i();
        if (!bl) {
            MainActivity$c mainActivity$c = this.F;
            hiSavanaAdManager.e(mainActivity$c);
        } else {
            this.A1();
        }
    }

    public static final /* synthetic */ void C0(MainActivity mainActivity) {
        mainActivity.A1();
    }

    private final void C1() {
        Object object = PreloadTrendingData.n.a().F();
        this.I1((AppTab)object);
        object = this.q;
        if (object != null && (object = ((AppTab)object).getBottomTabs()) != null) {
            a$a a$a = lg.a.a;
            Object object2 = this.q;
            boolean bl = false;
            Boolean bl2 = null;
            object2 = object2 != null ? ((AppTab)object2).getVersion() : null;
            Object object3 = this.q;
            if (object3 != null) {
                bl = ((AppTab)object3).isUgcEnabled();
                bl2 = bl;
            }
            object3 = new StringBuilder();
            String string2 = "bottomTab build from cache1 ";
            ((StringBuilder)object3).append(string2);
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(" ugcMode ");
            ((StringBuilder)object3).append(bl2);
            object2 = ((StringBuilder)object3).toString();
            bl = true;
            object3 = "PreloadTrending";
            a$a.c((String)object3, (String)object2, bl);
            this.G0((List)object);
        }
    }

    public static final /* synthetic */ void D0(MainActivity mainActivity, int n8) {
        mainActivity.H1(n8);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void D1(BottomTabItem bottomTabItem) {
        TabLayout tabLayout = ((au.a)this.getMViewBinding()).m;
        int n8 = tabLayout.getTabCount();
        int n9 = 0;
        while (true) {
            block8: {
                Throwable throwable2;
                Object object;
                Object object2;
                block7: {
                    block6: {
                        block5: {
                            if (n9 >= n8) {
                                return;
                            }
                            try {
                                object2 = Result.Companion;
                                object2 = this.q;
                                object = null;
                                if (object2 == null || (object2 = ((AppTab)object2).getBottomTabs()) == null) break block5;
                                object2 = CollectionsKt.l0((List)object2, n9);
                                object2 = (BottomTabItem)object2;
                                break block6;
                            }
                            catch (Throwable throwable2) {
                                break block7;
                            }
                        }
                        object2 = null;
                    }
                    TabLayout$Tab tabLayout$Tab = tabLayout.getTabAt(n9);
                    if (tabLayout$Tab != null) {
                        object = tabLayout$Tab.view;
                    }
                    this.N1((BottomTabItem)object2, (View)object, bottomTabItem);
                    object2 = Unit.a;
                    Result.constructor-impl(object2);
                    break block8;
                }
                object = Result.Companion;
                object2 = ResultKt.a(throwable2);
                Result.constructor-impl(object2);
            }
            ++n9;
        }
    }

    public static final /* synthetic */ void E0(MainActivity mainActivity, int n8, int n9) {
        mainActivity.O1(n8, n9);
    }

    private final void E1() {
        Object object = this.q;
        if (object != null && (object = ((AppTab)object).getBottomTabs()) != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                Object object2 = (BottomTabItem)object.next();
                Object object3 = ((BottomTabItem)object2).getBtTabCode();
                object3 = TuplesKt.a("tab_code", object3);
                Pair[] pairArray = ((BottomTabItem)object2).getBtTabType();
                Object object4 = TuplesKt.a("tab_type", pairArray);
                object2 = ((BottomTabItem)object2).getName();
                object2 = TuplesKt.a("tab_name", object2);
                int n8 = 3;
                pairArray = new Pair[n8];
                pairArray[0] = object3;
                pairArray[1] = object4;
                int n9 = 2;
                pairArray[n9] = object2;
                object2 = MapsKt.m(pairArray);
                object3 = hj.i.a;
                object4 = "main_page";
                ((hj.i)object3).D((String)object4, (Map)object2);
            }
        }
    }

    private final void F0(View view) {
        boolean bl;
        String string2;
        int n8;
        int n9 = view.getId();
        if (n9 != (n8 = com.transsion.home.R$id.image_red_tips)) {
            return;
        }
        Object object = com.transsion.baselib.report.launch.b.a.b();
        n9 = ((MMKV)object).getBoolean(string2 = "k_is_family_mode_badge", bl = true) ? 1 : 0;
        if (n9 == 0 && (object = (Integer)this.Q0().h().f()) != null && (n9 = ((Integer)object).intValue()) == 0) {
            n9 = 8;
            view.setVisibility(n9);
        }
    }

    private final void F1(BottomTabItem object, boolean bl) {
        Pair[] pairArray = null;
        Object object2 = object != null ? ((BottomTabItem)object).getBtTabCode() : null;
        Object object3 = "tab_code";
        object2 = TuplesKt.a(object3, object2);
        object3 = object != null ? ((BottomTabItem)object).getBtTabType() : null;
        String string2 = "tab_type";
        object3 = TuplesKt.a(string2, object3);
        if (object != null) {
            pairArray = ((BottomTabItem)object).getName();
        }
        object = TuplesKt.a("tab_name", pairArray);
        Object object4 = String.valueOf(bl);
        object4 = TuplesKt.a("tab_user_click", object4);
        pairArray = new Pair[]{object2, object3, object, object4};
        object = MapsKt.m(pairArray);
        hj.i.a.p("main_page", (Map)object);
    }

    private final void G0(List object) {
        boolean bl;
        Object object2;
        List list2 = null;
        if (object != null) {
            object2 = object;
            object2 = CollectionsKt.U0((Collection)object);
        } else {
            object2 = null;
        }
        object = (Collection)object;
        if (object == null || (bl = object.isEmpty())) {
            object = lg.a.a;
            object2 = "bottom tabs \u5f02\u5e38\u515c\u5e95";
            boolean bl2 = true;
            String string2 = "MainActivity";
            ((a$a)object).c(string2, (String)object2, bl2);
            object = PreloadTrendingData.n.a().A(this);
            this.I1((AppTab)object);
            object = this.q;
            if (object != null) {
                list2 = ((AppTab)object).getBottomTabs();
            }
            object2 = list2;
        }
        this.E1();
        this.e1((List)object2);
        this.X0((List)object2);
        this.Y0();
        this.J1();
        this.L1();
        this.k1();
    }

    private final void G1() {
        nh.m m8 = nh.m.a;
        boolean bl = m8.e();
        if (bl) {
            return;
        }
        n0 n02 = o0.a(y0.c());
        MainActivity$routerToDownloadsFragment$1 mainActivity$routerToDownloadsFragment$1 = new MainActivity$routerToDownloadsFragment$1(this, null);
        kotlinx.coroutines.i.d(n02, null, null, mainActivity$routerToDownloadsFragment$1, 3, null);
    }

    private final void H0() {
        Object object = sm.f.c.a().c("sa_key_kid_mode_feature_enable", true);
        Object object2 = StartupManager.g;
        StartupManager startupManager = ((StartupManager$a)object2).a();
        boolean bl = startupManager.d0();
        if (!bl && object == null) {
            a$a.f(lg.a.a, "MainActivity", "config not loaded yet, wait for config callback.", false, 4, null);
            object = ((StartupManager$a)object2).a();
            object2 = this.z;
            ((StartupManager)object).z((Function0)object2);
            return;
        }
        this.N0();
    }

    private final void H1(int n8) {
        TabLayout tabLayout = ((au.a)this.getMViewBinding()).m;
        this.x = false;
        TabLayout$Tab tabLayout$Tab = tabLayout.getTabAt(n8);
        tabLayout.selectTab(tabLayout$Tab);
        this.x = true;
    }

    /*
     * WARNING - void declaration
     */
    private final boolean I0(List object) {
        void var3_9;
        void var3_5;
        void var3_6;
        Object object2;
        int n8;
        int n9;
        View view;
        boolean bl2 = false;
        if (object != null) {
            int bl = object.size();
        } else {
            boolean bl = false;
            view = null;
        }
        Object object3 = null;
        if (object != null) {
            boolean bl;
            n9 = object.size() / 2;
            object = ((Iterable)((Object)object)).iterator();
            int n10 = 0;
            Icon icon = null;
            n8 = 0;
            object2 = null;
            while (bl = object.hasNext()) {
                boolean bl3;
                Object object4 = object.next();
                int n11 = n10 + 1;
                if (n10 < 0) {
                    CollectionsKt.u();
                }
                if (bl3 = ((BottomTabItem)(object4 = (BottomTabItem)object4)).isLargeUiType()) {
                    if (n10 != n9) {
                        icon = ((BottomTabItem)object4).getIcon();
                        if (icon != null) {
                            icon.setDefaultBigIcon(null);
                        }
                        if ((icon = ((BottomTabItem)object4).getIcon()) != null) {
                            icon.setSelectBigIcon(null);
                        }
                    } else {
                        object2 = object4;
                    }
                }
                n10 = n11;
            }
            object3 = object2;
        }
        boolean bl = true;
        if (object3 != null && (var3_6 = var3_5 % 2) == bl) {
            boolean bl4 = bl;
        } else {
            boolean bl5 = false;
            view = null;
        }
        this.w = var3_9;
        view = ((au.a)this.getMViewBinding()).e;
        String string2 = "largeBottomBg";
        Intrinsics.g(view, string2);
        n9 = this.w ? 1 : 0;
        n8 = 8;
        if (n9 != 0) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = n8;
        }
        view.setVisibility(n9);
        view = ((au.a)this.getMViewBinding()).l;
        string2 = "tabBg";
        Intrinsics.g(view, string2);
        n9 = this.w ? 1 : 0;
        if (n9 == 0) {
            n8 = 0;
            object2 = null;
        }
        view.setVisibility(n8);
        if (object3 != null) {
            bl2 = bl;
        }
        return bl2;
    }

    private final void I1(AppTab appTab) {
        boolean bl;
        this.q = appTab;
        Object object = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        String string2 = "setCurrentHomeTab :";
        charSequence.append(string2);
        charSequence.append(appTab);
        charSequence = charSequence.toString();
        boolean bl2 = true;
        String string3 = "MainActivity";
        ((a$a)object).c(string3, (String)charSequence, bl2);
        object = ak.g.a;
        if (appTab != null) {
            bl = appTab.isUgcEnabled();
        } else {
            bl = false;
            appTab = null;
        }
        ((ak.g)object).e(bl);
    }

    private final void J0(float f9) {
        Object object = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        if ((object = (IMemberApi)TheRouter.d(clazz, (Object[])object)) != null) {
            object.x(f9);
        }
    }

    private final void J1() {
        String string2 = "HOME";
        int n8 = this.T0(string2);
        Object object = ((au.a)this.getMViewBinding()).m.getTabAt(n8);
        if (object != null && (object = ((TabLayout$Tab)object).view) != null) {
            k k8 = new k(this, n8);
            ((View)object).setOnClickListener(k8);
        }
    }

    static /* synthetic */ void K0(MainActivity mainActivity, float f9, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            f9 = 50.0f;
        }
        mainActivity.J0(f9);
    }

    private static final void K1(MainActivity mainActivity, int n8, View view) {
        int n9 = mainActivity.f;
        if (n9 != n8) {
            return;
        }
        long l8 = System.currentTimeMillis();
        long l9 = mainActivity.A;
        long l10 = (l8 -= l9) - (l9 = 500L);
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 < 0) {
            HomeFragment homeFragment = mainActivity.b;
            if (homeFragment != null) {
                homeFragment.c1();
            }
            mainActivity.A = l8 = 0L;
        } else {
            mainActivity.A = l8 = System.currentTimeMillis();
        }
    }

    private final void L0() {
        boolean bl = this.r;
        if (bl) {
            return;
        }
        this.r = true;
        j0$a j0$a = j0.k1;
        MainActivity$b mainActivity$b = new MainActivity$b(j0$a);
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        MainActivity$createDelayTask$1 mainActivity$createDelayTask$1 = new MainActivity$createDelayTask$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, mainActivity$b, null, mainActivity$createDelayTask$1, 2, null);
    }

    private final void L1() {
        String string2 = "COMMUNITY";
        int n8 = this.T0(string2);
        Object object = ((au.a)this.getMViewBinding()).m.getTabAt(n8);
        Object object2 = this.q;
        object2 = object2 != null && (object2 = ((AppTab)object2).getBottomTabs()) != null ? (BottomTabItem)CollectionsKt.l0((List)object2, n8) : null;
        if (object != null && (object = ((TabLayout$Tab)object).view) != null) {
            n n9 = new n(this, n8, (BottomTabItem)object2);
            ((View)object).setOnClickListener(n9);
        }
    }

    /*
     * Unable to fully structure code
     */
    private final Fragment M0(BottomTabItem var1_1) {
        block19: {
            block25: {
                block26: {
                    block24: {
                        block23: {
                            block22: {
                                block21: {
                                    block20: {
                                        var2_2 = 1;
                                        var3_3 = 2;
                                        var4_4 = null;
                                        var5_5 = false;
                                        var6_6 = null;
                                        if (var1_1 == null) {
                                            return null;
                                        }
                                        var7_7 = var1_1.getBtTabType();
                                        var9_9 = Intrinsics.c(var7_7, var8_8 = BottomTabType.HOME.getValue());
                                        if (!var9_9) break block20;
                                        var10_10 = lg.a.a;
                                        var11_16 = 4;
                                        var12_25 = false;
                                        var13_33 = "MainActivity";
                                        var14_42 = "createFragment() --> homeFragment";
                                        var15_51 = false;
                                        var16_56 = null;
                                        a$a.f(var10_10, var13_33, var14_42, false, var11_16, null);
                                        var17_64 = this.getSupportFragmentManager();
                                        var1_1 = var1_1.getBtTabCode();
                                        var1_1 = var17_64.k0((String)var1_1);
                                        var2_2 = var1_1 instanceof HomeFragment;
                                        var1_1 = var2_2 != 0 ? (HomeFragment)var1_1 : new HomeFragment();
                                        break block19;
                                    }
                                    var8_8 = BottomTabType.SHORT_TV.getValue();
                                    var9_9 = Intrinsics.c(var7_7, var8_8);
                                    if (!var9_9) break block21;
                                    var10_11 = lg.a.a;
                                    var11_17 = 4;
                                    var12_26 = false;
                                    var13_34 = "MainActivity";
                                    var14_43 = "createFragment() --> ShortTVDiscoverFragment";
                                    var15_52 = false;
                                    var16_57 = null;
                                    a$a.f(var10_11, var13_34, var14_43, false, var11_17, null);
                                    var17_65 = this.getSupportFragmentManager();
                                    var1_1 = var1_1.getBtTabCode();
                                    var1_1 = var17_65.k0((String)var1_1);
                                    var2_2 = var1_1 instanceof ShortTVDiscoverFragment;
                                    var1_1 = var2_2 != 0 ? (ShortTVDiscoverFragment)var1_1 : ShortTVDiscoverFragment$a.b(ShortTVDiscoverFragment.I, false, null, var3_3, null);
                                    break block19;
                                }
                                var8_8 = BottomTabType.OPERATION.getValue();
                                var9_9 = Intrinsics.c(var7_7, var8_8);
                                if (!var9_9) break block22;
                                var10_12 = lg.a.a;
                                var17_66 = var1_1.getOperateTabId();
                                var18_73 = new StringBuilder();
                                var4_4 = "createFragment() --> BottomOpFragment:";
                                var18_73.append(var4_4);
                                var18_73.append(var17_66);
                                var14_44 = var18_73.toString();
                                var11_18 = 4;
                                var12_27 = false;
                                var13_35 = "MainActivity";
                                var15_53 = false;
                                var16_58 = null;
                                a$a.f(var10_12, var13_35, var14_44, false, var11_18, null);
                                var17_66 = this.getSupportFragmentManager();
                                var18_73 = var1_1.getBtTabCode();
                                var17_66 = var17_66.k0((String)var18_73);
                                var3_3 = var17_66 instanceof BottomOpFragment;
                                if (var3_3 != 0) {
                                    var1_1 = var17_66 = (BottomOpFragment)var17_66;
                                } else {
                                    var17_66 = BottomOpFragment.c;
                                    var18_73 = var1_1.getOperateTabId();
                                    if (var18_73 != null) {
                                        var3_3 = var18_73.intValue();
                                    } else {
                                        var18_73 = HomeTabId.Companion;
                                        var3_3 = var18_73.e();
                                    }
                                    var1_1 = var1_1.getBtTabCode();
                                    var1_1 = var17_66.a(var3_3, (String)var1_1);
                                }
                                break block19;
                            }
                            var8_8 = BottomTabType.PREMIUM.getValue();
                            var9_9 = Intrinsics.c(var7_7, var8_8);
                            if (!var9_9) break block23;
                            var10_13 = lg.a.a;
                            var11_19 = 4;
                            var12_28 = false;
                            var13_36 = "MainActivity";
                            var14_45 = "createFragment() --> memberFragment";
                            var15_54 = false;
                            var16_59 = null;
                            a$a.f(var10_13, var13_36, var14_45, false, var11_19, null);
                            var17_67 = this.getSupportFragmentManager();
                            var1_1 = var1_1.getBtTabCode();
                            var1_1 = var17_67.k0((String)var1_1);
                            var17_67 = IMemberApi.class;
                            if (var1_1 == null) ** GOTO lbl-1000
                            var18_74 = new Object[]{};
                            if ((var18_74 = (IMemberApi)TheRouter.d((Class)var17_67, (Object[])var18_74)) != null) {
                                var3_3 = (int)var18_74.j((Fragment)var1_1);
                            } else {
                                var3_3 = 0;
                                var18_74 = null;
                            }
                            if (var3_3 != 0) {
                                var6_6 = var1_1;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var1_1 = new Object[]{};
                                if ((var1_1 = (IMemberApi)TheRouter.d((Class)var17_67, (Object[])var1_1)) != null) {
                                    var6_6 = var1_1.r();
                                }
                            }
lbl108:
                            // 6 sources

                            while (true) {
                                var1_1 = var6_6;
                                break block19;
                                break;
                            }
                        }
                        var6_6 = BottomTabType.DOWNLOAD.getValue();
                        var5_5 = Intrinsics.c(var7_7, var6_6);
                        if (!var5_5) break block24;
                        var8_8 = lg.a.a;
                        var15_55 = 4;
                        var11_20 = false;
                        var10_14 = "MainActivity";
                        var13_37 = "createFragment() --> DownloadMainFragment";
                        var14_46 = null;
                        a$a.f((a$a)var8_8, var10_14, var13_37, false, var15_55, null);
                        var17_68 = this.getSupportFragmentManager();
                        var1_1 = var1_1.getBtTabCode();
                        var1_1 = var17_68.k0((String)var1_1);
                        var2_2 = var1_1 instanceof DownloadMainFragment;
                        var1_1 = var2_2 != 0 ? (DownloadMainFragment)var1_1 : DownloadMainFragment.h.a(0);
                        break block19;
                    }
                    var6_6 = BottomTabType.H5TAB.getValue();
                    var5_5 = Intrinsics.c(var7_7, var6_6);
                    var8_8 = "tool_bar_hidden";
                    var10_15 = "url";
                    if (!var5_5) break block25;
                    var13_38 = lg.a.a;
                    var6_6 = var1_1.getUrl();
                    var7_7 = new StringBuilder();
                    var7_7.append("createFragment() --> WebFragmentV2 --> ");
                    var7_7.append((String)var6_6);
                    var16_60 = var7_7.toString();
                    var12_29 = 4;
                    var14_47 = "MainActivity";
                    var11_21 = false;
                    a$a.f((a$a)var13_38, var14_47, var16_60, false, var12_29, null);
                    var6_6 = this.getSupportFragmentManager();
                    var7_7 = var1_1.getBtTabCode();
                    var6_6 = var6_6.k0((String)var7_7);
                    var19_76 = var6_6 instanceof WebFragmentV2;
                    if (!var19_76) break block26;
                    var6_6 = (WebFragmentV2)var6_6;
                    ** GOTO lbl108
                }
                var6_6 = WebFragmentV2.A.b();
                var7_7 = var1_1.getUrl();
                var7_7 = TuplesKt.a(var10_15, var7_7);
                var10_15 = Boolean.TRUE;
                var8_8 = TuplesKt.a(var8_8, var10_15);
                var1_1 = var1_1.getBtTabCode();
                var1_1 = TuplesKt.a("tab_code", var1_1);
                var10_15 = this.getResources();
                var20_77 = R$dimen.tab_bottom_show_height;
                var21_78 = var10_15.getDimension(var20_77);
                var22_79 = (int)var21_78;
                var10_15 = var22_79;
                var10_15 = TuplesKt.a("bottom_margin", var10_15);
                var20_77 = 4;
                var13_38 = new Pair[var20_77];
                var13_38[0] = var7_7;
                var13_38[var2_2] = var8_8;
                var13_38[var3_3] = var1_1;
                var23_80 = 3;
                var13_38[var23_80] = var10_15;
                var1_1 = androidx.core.os.d.b(var13_38);
                var6_6.setArguments((Bundle)var1_1);
                ** while (true)
            }
            var6_6 = BottomTabType.ME.getValue();
            var5_5 = Intrinsics.c(var7_7, var6_6);
            if (var5_5) {
                var13_39 = lg.a.a;
                var12_30 = 4;
                var14_48 = "MainActivity";
                var16_61 = "createFragment() --> MeFragment";
                var11_22 = false;
                a$a.f(var13_39, var14_48, var16_61, false, var12_30, null);
                var17_69 = this.getSupportFragmentManager();
                var1_1 = var1_1.getBtTabCode();
                var1_1 = var17_69.k0((String)var1_1);
                var2_2 = var1_1 instanceof MeFragment;
                var1_1 = var2_2 != 0 ? (MeFragment)var1_1 : MeFragment.p.a();
            } else {
                var6_6 = BottomTabType.ROOM.getValue();
                var5_5 = Intrinsics.c(var7_7, var6_6);
                if (var5_5) {
                    var13_40 = lg.a.a;
                    var12_31 = 4;
                    var14_49 = "MainActivity";
                    var16_62 = "createFragment() --> BottomRoomFragment";
                    var11_23 = false;
                    a$a.f(var13_40, var14_49, var16_62, false, var12_31, null);
                    var17_70 = this.getSupportFragmentManager();
                    var1_1 = var1_1.getBtTabCode();
                    var1_1 = var17_70.k0((String)var1_1);
                    var2_2 = var1_1 instanceof BottomRoomFragment;
                    var1_1 = var2_2 != 0 ? (BottomRoomFragment)var1_1 : new BottomRoomFragment();
                } else {
                    var6_6 = BottomTabType.SUBSCRIPTION.getValue();
                    var5_5 = Intrinsics.c(var7_7, var6_6);
                    if (var5_5) {
                        var13_41 = lg.a.a;
                        var12_32 = 4;
                        var14_50 = "MainActivity";
                        var16_63 = "createFragment() --> SubscriptionBottomOpFragment";
                        var11_24 = false;
                        a$a.f(var13_41, var14_50, var16_63, false, var12_32, null);
                        var17_71 = this.getSupportFragmentManager();
                        var1_1 = var1_1.getBtTabCode();
                        var1_1 = var17_71.k0((String)var1_1);
                        var2_2 = var1_1 instanceof SubscriptionBottomOpFragment;
                        if (var2_2 != 0) {
                            var1_1 = (SubscriptionBottomOpFragment)var1_1;
                        } else {
                            var1_1 = SubscriptionBottomOpFragment.c;
                            var17_71 = "";
                            var1_1 = var1_1.a(0, (String)var17_71);
                        }
                    } else {
                        var1_1 = WebFragmentV2.A.b();
                        var6_6 = TuplesKt.a(var10_15, "https://moviebox.ng/home");
                        var7_7 = Boolean.TRUE;
                        var7_7 = TuplesKt.a(var8_8, var7_7);
                        var18_75 = new Pair[var3_3];
                        var18_75[0] = var6_6;
                        var18_75[var2_2] = var7_7;
                        var17_72 = androidx.core.os.d.b(var18_75);
                        var1_1.setArguments(var17_72);
                    }
                }
            }
        }
        return var1_1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void M1(MainActivity e9, int n8, BottomTabItem object, View view) {
        Throwable throwable2;
        Object object2;
        block5: {
            long l8;
            int n9 = ((MainActivity)e9).f;
            if (n9 != n8) {
                return;
            }
            object2 = com.transsion.baseui.util.c.a;
            int n10 = view.getId();
            n8 = ((com.transsion.baseui.util.c)object2).a(n10, l8 = 1000L) ? 1 : 0;
            if (n8 != 0) return;
            try {
                object2 = Result.Companion;
                e9 = ((MainActivity)e9).R0((BottomTabItem)object);
            }
            catch (Throwable throwable2) {
                break block5;
            }
            n8 = e9 instanceof BottomRoomFragment;
            object = null;
            e9 = n8 != 0 ? (BottomRoomFragment)e9 : null;
            if (e9 != null) {
                ((BottomRoomFragment)e9).b0();
                object = Unit.a;
            }
            Result.constructor-impl(object);
            return;
        }
        object2 = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
    }

    private final void N0() {
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        MainActivity$doShowKidsDialog$1 mainActivity$doShowKidsDialog$1 = new MainActivity$doShowKidsDialog$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, mainActivity$doShowKidsDialog$1, 3, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void N1(BottomTabItem object, View view, BottomTabItem object2) {
        block37: {
            block38: {
                Throwable throwable2;
                block36: {
                    int n8;
                    Object object3;
                    block33: {
                        block35: {
                            block34: {
                                int n9;
                                float f9;
                                int n10;
                                Object object4;
                                Object object5;
                                if (view == null) return;
                                Object object6 = this.q;
                                int n11 = object6 != null && (object6 = ((AppTab)object6).getBottomTabs()) != null ? object6.size() : 5;
                                int n12 = 4;
                                if (n11 >= n12) {
                                    n12 = com.blankj.utilcode.util.y.e() / n11;
                                    view.setMinimumWidth(n12);
                                }
                                n11 = com.transsion.home.R$id.tv_tab;
                                object6 = (TnTextView)view.findViewById(n11);
                                n12 = 0;
                                object3 = null;
                                if (object6 != null) {
                                    object5 = object != null ? ((BottomTabItem)object).getName() : null;
                                    ((TextView)object6).setText((CharSequence)object5);
                                }
                                n8 = Intrinsics.c(object2, object);
                                object6 = "";
                                object5 = "getContext(...)";
                                if (n8 != 0) {
                                    Object object7;
                                    if (object != null && (object2 = ((BottomTabItem)object).getSelectIcon()) != null) {
                                        object6 = object2;
                                    }
                                    object2 = com.transsion.subroom.activity.a.a;
                                    n8 = ((a)object2).b((BottomTabItem)object);
                                    object4 = view.getContext();
                                    Intrinsics.g(object4, (String)object5);
                                    object4 = jg.a.c((Context)object4);
                                    if (object != null && (object7 = ((BottomTabItem)object).getText()) != null) {
                                        object7 = ((Text)object7).getSelectColor();
                                    } else {
                                        n10 = 0;
                                        object7 = null;
                                        f9 = 0.0f;
                                    }
                                    if (object7 != null && (n10 = object7.length()) != 0) {
                                        if (object != null && (object7 = ((BottomTabItem)object).getText()) != null) {
                                            object7 = ((Text)object7).getSelectColor();
                                        } else {
                                            n10 = 0;
                                            object7 = null;
                                            f9 = 0.0f;
                                        }
                                        n10 = Color.parseColor((String)object7);
                                    } else {
                                        n10 = R$color.text_01;
                                        n10 = androidx.core.content.b.getColor(this, n10);
                                    }
                                } else {
                                    Object object8;
                                    if (object != null && (object2 = ((BottomTabItem)object).getDefaultIcon()) != null) {
                                        object6 = object2;
                                    }
                                    object2 = com.transsion.subroom.activity.a.a;
                                    n8 = ((a)object2).a((BottomTabItem)object);
                                    object4 = view.getContext();
                                    Intrinsics.g(object4, (String)object5);
                                    object4 = jg.a.d((Context)object4);
                                    if (object != null && (object8 = ((BottomTabItem)object).getText()) != null) {
                                        object8 = ((Text)object8).getDefaultColor();
                                    } else {
                                        n10 = 0;
                                        object8 = null;
                                        f9 = 0.0f;
                                    }
                                    if (object8 != null && (n10 = object8.length()) != 0) {
                                        if (object != null && (object8 = ((BottomTabItem)object).getText()) != null) {
                                            object8 = ((Text)object8).getDefaultColor();
                                        } else {
                                            n10 = 0;
                                            object8 = null;
                                            f9 = 0.0f;
                                        }
                                        n10 = Color.parseColor((String)object8);
                                    } else {
                                        n10 = R$color.text_02;
                                        n10 = androidx.core.content.b.getColor(this, n10);
                                    }
                                }
                                int n13 = com.transsion.home.R$id.tv_tab;
                                Object object9 = (AppCompatTextView)view.findViewById(n13);
                                if (object9 != null) {
                                    ((TextView)object9).setTextColor(n10);
                                    ((TextView)object9).setTypeface((Typeface)object4);
                                }
                                if ((object4 = (AppCompatImageView)view.findViewById(n9 = com.transsion.home.R$id.image_tab_icon)) != null) {
                                    if (object != null && (n10 = (int)(((BottomTabItem)object).isLargeUiType() ? 1 : 0)) == (n13 = 1)) {
                                        n10 = 1116733440;
                                        f9 = 72.0f;
                                    } else {
                                        n10 = 1103101952;
                                        f9 = 24.0f;
                                    }
                                    object9 = lg.a.a;
                                    Object object10 = object != null ? ((BottomTabItem)object).getName() : null;
                                    CharSequence charSequence = new StringBuilder();
                                    charSequence.append("setTabUI() -->name:");
                                    charSequence.append((String)object10);
                                    charSequence.append(" drawableUrl = ");
                                    charSequence.append((String)object6);
                                    charSequence.append(", width = ");
                                    charSequence.append(f9);
                                    charSequence = charSequence.toString();
                                    int n14 = 4;
                                    a$a.f((a$a)object9, "MainActivity", (String)charSequence, false, n14, null);
                                    object9 = ej.f.a;
                                    object10 = ((View)object4).getContext();
                                    Intrinsics.g(object10, (String)object5);
                                    object5 = ((f$a)object9).m((Context)object10);
                                    object6 = ((f$b)object5).g((String)object6);
                                    object2 = ((f$b)object6).i(n8);
                                    n11 = a0.a(f9);
                                    object2 = ((f$b)object2).m(n11);
                                    ((f$b)object2).d((ImageView)object4);
                                }
                                if ((object2 = (AppCompatImageView)view.findViewById(n8 = com.transsion.home.R$id.iv_download_fail)) != null) {
                                    n11 = R$mipmap.ic_download_status_fail_dark;
                                    ((AppCompatImageView)object2).setImageResource(n11);
                                }
                                if ((object2 = (AppCompatTextView)view.findViewById(n8 = com.transsion.home.R$id.tv_download_status)) != null) {
                                    n11 = R$drawable.shape_download_icon_status_dark;
                                    ((AppCompatTextView)object2).setBackgroundResource(n11);
                                }
                                n8 = com.transsion.home.R$id.tv_red_tips;
                                view = (AppCompatTextView)view.findViewById(n8);
                                if (object != null) {
                                    object2 = ((BottomTabItem)object).getBadge();
                                } else {
                                    n8 = 0;
                                    object2 = null;
                                }
                                if (object2 == null || (n8 = (int)(this.s ? 1 : 0)) == 0) break block37;
                                object2 = com.transsion.baselib.report.launch.b.a.b();
                                object6 = "tab_hot_tips_is_show";
                                object5 = null;
                                n8 = ((MMKV)object2).getBoolean((String)object6, false) ? 1 : 0;
                                if (n8 != 0) break block37;
                                if (view != null) {
                                    jg.c.k(view);
                                }
                                if (view != null) {
                                    object2 = Utils.a();
                                    n11 = R$string.bottom_tab_tips_hot;
                                    object2 = ((Context)object2).getString(n11);
                                    ((TextView)view).setText((CharSequence)object2);
                                }
                                try {
                                    object2 = Result.Companion;
                                    if (view == null) break block33;
                                    object2 = ((BottomTabItem)object).getBadge();
                                    if (object2 == null || (object2 = ((Badge)object2).getText()) == null) break block34;
                                    break block35;
                                }
                                catch (Throwable throwable2) {
                                    break block36;
                                }
                            }
                            object2 = "Hot";
                        }
                        ((TextView)view).setText((CharSequence)object2);
                    }
                    if (view != null) {
                        object2 = ((BottomTabItem)object).getBadge();
                        if (object2 != null) {
                            object3 = ((Badge)object2).getBgHue();
                        }
                        n8 = Color.parseColor(object3);
                        view.setBackgroundColor(n8);
                        object3 = Unit.a;
                    }
                    Result.constructor-impl(object3);
                    break block38;
                }
                object2 = Result.Companion;
                Object object11 = ResultKt.a(throwable2);
                Result.constructor-impl(object11);
            }
            this.t = object = ((BottomTabItem)object).getBtTabCode();
            return;
        }
        if (view == null) return;
        jg.c.g(view);
    }

    private final ILoginApi O0() {
        return (ILoginApi)this.j.getValue();
    }

    private final void O1(int n8, int n9) {
        int n10;
        View view;
        int n11;
        TabLayout$TabView tabLayout$TabView;
        Object object = BottomTabType.DOWNLOAD.getValue();
        int n12 = this.U0((String)object);
        object = ((au.a)this.getMViewBinding()).m.getTabAt(n12);
        int n13 = 0;
        Object object2 = null;
        if (object != null && (tabLayout$TabView = ((TabLayout$Tab)object).view) != null) {
            n11 = com.transsion.home.R$id.image_red_tips;
            tabLayout$TabView = tabLayout$TabView.findViewById(n11);
        } else {
            tabLayout$TabView = null;
        }
        if (object != null && (view = ((TabLayout$Tab)object).view) != null) {
            n10 = com.transsion.home.R$id.tv_download_status;
            view = (AppCompatTextView)view.findViewById(n10);
        } else {
            n11 = 0;
            view = null;
        }
        if (object != null && (object = ((TabLayout$Tab)object).view) != null) {
            n13 = com.transsion.home.R$id.iv_download_fail;
            object2 = object = ((View)object).findViewById(n13);
            object2 = (AppCompatImageView)object;
        }
        if (n8 != 0) {
            n12 = 1;
            if (n8 != n12) {
                n10 = 2;
                if (n8 != n10) {
                    n10 = 4;
                    if (n8 != n10) {
                        n10 = 5;
                        if (n8 != n10) {
                            n9 = 6;
                            if (n8 == n9 && tabLayout$TabView != null && (n8 = (int)(jg.c.i(tabLayout$TabView) ? 1 : 0)) == n12) {
                                this.F0(tabLayout$TabView);
                            }
                        } else {
                            this.Q1(tabLayout$TabView, (AppCompatTextView)view, (AppCompatImageView)object2, n9);
                        }
                    } else {
                        this.Q1(tabLayout$TabView, (AppCompatTextView)view, (AppCompatImageView)object2, n9);
                    }
                } else {
                    if (object2 != null) {
                        jg.c.k((View)object2);
                    }
                    if (tabLayout$TabView != null) {
                        this.F0(tabLayout$TabView);
                    }
                    if (view != null) {
                        jg.c.g(view);
                    }
                }
            } else {
                if (tabLayout$TabView != null) {
                    this.F0(tabLayout$TabView);
                }
                if (view != null) {
                    jg.c.g(view);
                }
                if (object2 != null) {
                    jg.c.g((View)object2);
                }
            }
        } else {
            if (tabLayout$TabView != null) {
                this.F0(tabLayout$TabView);
            }
            if (view != null) {
                jg.c.g(view);
            }
            if (object2 != null) {
                jg.c.g(object2);
            }
        }
    }

    private final du.b P0() {
        return (du.b)this.u.getValue();
    }

    private final void P1(Fragment fragment, String string2) {
        Object object = this.d;
        boolean bl = Intrinsics.c(object, fragment);
        if (!bl) {
            object = lg.a.a;
            int n8 = fragment.isAdded();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("showFragment() --> tag:");
            stringBuilder.append(string2);
            stringBuilder.append(" isAdded:");
            stringBuilder.append(n8 != 0);
            Object object2 = stringBuilder.toString();
            boolean bl2 = true;
            String string3 = "MainActivity";
            ((a$a)object).c(string3, (String)object2, bl2);
            object = this.getSupportFragmentManager().p();
            object2 = this.d;
            if (object2 != null) {
                ((androidx.fragment.app.w)object).p((Fragment)object2);
            }
            this.d = fragment;
            n8 = fragment.isAdded();
            if (n8 == 0) {
                n8 = R$id.container;
                ((androidx.fragment.app.w)object).c(n8, fragment, string2);
                ((androidx.fragment.app.w)object).y(fragment);
                ((androidx.fragment.app.w)object).l();
            } else {
                ((androidx.fragment.app.w)object).y(fragment);
                ((androidx.fragment.app.w)object).l();
            }
        }
    }

    private final com.transsion.usercenter.profile.f Q0() {
        return (com.transsion.usercenter.profile.f)this.y.getValue();
    }

    private final void Q1(View object, AppCompatTextView appCompatTextView, AppCompatImageView appCompatImageView, int n8) {
        if (object != null) {
            this.F0((View)object);
        }
        if (appCompatImageView != null) {
            jg.c.g(appCompatImageView);
        }
        if (n8 <= 0) {
            if (appCompatTextView != null) {
                jg.c.g(appCompatTextView);
            }
            return;
        }
        int n9 = 99;
        object = n8 > n9 ? "99+" : String.valueOf(n8);
        if (appCompatTextView != null) {
            jg.c.k(appCompatTextView);
        }
        if (appCompatTextView != null) {
            appCompatTextView.setText((CharSequence)object);
        }
    }

    private final Fragment R0(BottomTabItem object) {
        Object object2;
        if (object != null && (object2 = ((BottomTabItem)object).getBtTabCode()) != null) {
            Fragment fragment = (Fragment)this.c.get(object2);
            if (fragment != null) {
                return fragment;
            }
            fragment = this.getSupportFragmentManager().k0((String)object2);
            if (fragment != null) {
                object = this.c;
                object.put(object2, fragment);
                boolean bl = fragment instanceof HomeFragment;
                if (bl) {
                    object = fragment;
                    this.b = object = (HomeFragment)fragment;
                }
                return fragment;
            }
            fragment = this.M0((BottomTabItem)object);
            if (fragment != null) {
                boolean bl;
                Map map2 = this.c;
                map2.put(object2, fragment);
                boolean bl2 = fragment instanceof HomeFragment;
                if (bl2) {
                    object2 = fragment;
                    this.b = object2 = (HomeFragment)fragment;
                }
                if (bl = Intrinsics.c(object = ((BottomTabItem)object).getBtTabType(), object2 = BottomTabType.NOVEL.getValue())) {
                    object = uj.a.a;
                    ((uj.a)object).d(this);
                }
            }
            return fragment;
        }
        return null;
    }

    private final void R1() {
        Object object = this.l;
        int n8 = this.m;
        int n9 = this.S0((String)object, n8);
        Object object2 = this.q;
        int n10 = 0;
        String string2 = null;
        if (object2 != null) {
            object2 = ((AppTab)object2).getBottomTabs();
        } else {
            n8 = 0;
            object2 = null;
        }
        int n11 = object2 != null ? object2.size() : 0;
        if (n9 < n11 && n9 >= 0) {
            n11 = this.f;
            if (n9 != n11) {
                this.H1(n9);
            }
            if (object2 != null && (object = (BottomTabItem)object2.get(n9)) != null) {
                string2 = ((BottomTabItem)object).getBtTabCode();
            }
            if ((n9 = (int)(Intrinsics.c(string2, object = "HOME") ? 1 : 0)) != 0 && (object = this.b) != null) {
                object2 = this.k;
                n10 = this.n;
                ((HomeFragment)object).u1((String)object2, n10);
            }
        }
    }

    private final int S0(String string2, int n8) {
        int n9;
        int n10;
        if (n8 >= 0 && n8 < (n10 = 5)) {
            string2 = "HOME";
            if (n8 != 0 && n8 != (n9 = 1)) {
                n9 = 2;
                if (n8 != n9) {
                    n9 = 3;
                    if (n8 != n9) {
                        n9 = 4;
                        if (n8 != n9) {
                            if (n8 == n10) {
                                string2 = "MUSIC";
                            }
                        } else {
                            string2 = "PREMIUM";
                        }
                    } else {
                        string2 = "ME";
                    }
                } else {
                    string2 = "SHORTTV";
                }
            }
        }
        Iterator iterator = this.q;
        n10 = 0;
        if (iterator != null && (iterator = ((AppTab)((Object)iterator)).getBottomTabs()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            n9 = 0;
            while (bl = iterator.hasNext()) {
                Object object = iterator.next();
                int n11 = n9 + 1;
                if (n9 < 0) {
                    CollectionsKt.u();
                }
                if (bl = Intrinsics.c(object = ((BottomTabItem)object).getBtTabCode(), string2)) {
                    n10 = n9;
                }
                n9 = n11;
            }
        }
        return n10;
    }

    private final View S1(BottomTabItem bottomTabItem, TabLayout$TabView view, BottomTabItem bottomTabItem2) {
        LayoutInflater layoutInflater = LayoutInflater.from(this);
        int n8 = bottomTabItem.isLargeUiType();
        n8 = n8 != 0 ? R$layout.layout_center_bottom_tab : com.transsion.home.R$layout.tab_bottom;
        view = layoutInflater.inflate(n8, (ViewGroup)view, false);
        this.N1(bottomTabItem, view, bottomTabItem2);
        Intrinsics.g(view, "apply(...)");
        return view;
    }

    private final int T0(String string2) {
        Iterator iterator = this.q;
        int n8 = -1;
        if (iterator != null && (iterator = ((AppTab)((Object)iterator)).getBottomTabs()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            int n9 = 0;
            while (bl = iterator.hasNext()) {
                Object object = iterator.next();
                int n10 = n9 + 1;
                if (n9 < 0) {
                    CollectionsKt.u();
                }
                if (bl = Intrinsics.c(object = ((BottomTabItem)object).getBtTabCode(), string2)) {
                    n8 = n9;
                }
                n9 = n10;
            }
        }
        return n8;
    }

    private final int U0(String string2) {
        Iterator iterator = this.q;
        int n8 = 0;
        if (iterator != null && (iterator = ((AppTab)((Object)iterator)).getBottomTabs()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            int n9 = 0;
            while (bl = iterator.hasNext()) {
                Object object = iterator.next();
                int n10 = n9 + 1;
                if (n9 < 0) {
                    CollectionsKt.u();
                }
                if (bl = Intrinsics.c(object = ((BottomTabItem)object).getBtTabType(), string2)) {
                    n8 = n9;
                }
                n9 = n10;
            }
        }
        return n8;
    }

    private final void X0(List list2) {
        int n8;
        ((au.a)this.getMViewBinding()).m.removeAllTabs();
        Object object = com.transsion.baselib.report.launch.b.a;
        Iterator iterator = ((com.transsion.baselib.report.launch.b)object).b().getString("tab_hot_tips_version", "");
        Object object2 = this.q;
        if (object2 != null && (n8 = TextUtils.equals((CharSequence)((Object)iterator), (CharSequence)(object2 = ((AppTab)object2).getBadgeVer()))) == 0) {
            object = ((com.transsion.baselib.report.launch.b)object).b();
            iterator = "tab_hot_tips_is_show";
            ((MMKV)object).putBoolean((String)((Object)iterator), false);
        }
        this.I0(list2);
        this.x = false;
        int n9 = this.f;
        if (list2 != null) {
            n8 = list2.size();
        } else {
            n8 = 0;
            iterator = null;
        }
        if (n9 >= n8) {
            this.f = n9 = this.e;
        }
        n9 = 1;
        if (list2 != null) {
            int n10;
            iterator = list2;
            iterator = ((Iterable)list2).iterator();
            int n11 = 0;
            object2 = null;
            while ((n10 = iterator.hasNext()) != 0) {
                Object object3 = iterator.next();
                int n12 = n11 + 1;
                if (n11 < 0) {
                    CollectionsKt.u();
                }
                object3 = (BottomTabItem)object3;
                TabLayout tabLayout = ((au.a)this.getMViewBinding()).m;
                TabLayout$Tab tabLayout$Tab = ((au.a)this.getMViewBinding()).m.newTab();
                Object object4 = ((BottomTabItem)object3).getBtTabCode();
                tabLayout$Tab.setTag(object4);
                object4 = tabLayout$Tab.view;
                Intrinsics.g(object4, "view");
                int n13 = this.f;
                BottomTabItem bottomTabItem = (BottomTabItem)list2.get(n13);
                object3 = this.S1((BottomTabItem)object3, (TabLayout$TabView)object4, bottomTabItem);
                tabLayout$Tab.setCustomView((View)object3);
                n10 = this.f;
                if (n10 == n11) {
                    n11 = n9;
                } else {
                    n11 = 0;
                    object2 = null;
                }
                tabLayout.addTab(tabLayout$Tab, n11 != 0);
                n11 = n12;
            }
        }
        this.x = n9;
        this.f1();
    }

    private final void Y0() {
        Object object = new MainActivity$d(this);
        this.a = object;
        object = DownloadStatusIconManager.h;
        DownloadStatusIconManager downloadStatusIconManager = ((DownloadStatusIconManager$a)object).a();
        ny.e e9 = this.a;
        Intrinsics.f(e9, "null cannot be cast to non-null type com.transsnet.downloader.callback.OnDownloadIconStatusListener");
        downloadStatusIconManager.o(e9);
        ((DownloadStatusIconManager$a)object).a().r();
    }

    private final void Z0() {
        Function1 function1 = new t(this);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class<FlowEventBus> clazz = FlowEventBus.class;
        FlowEventBus flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        String string2 = aq.f.class.getName();
        String string3 = "getName(...)";
        Intrinsics.g(string2, string3);
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
        function1 = new u(this);
        flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        string2 = cx.a.class.getName();
        Intrinsics.g(string2, string3);
        a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
        function1 = new v(this);
        flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        string2 = ak.n.class.getName();
        Intrinsics.g(string2, string3);
        a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
        function1 = new w(this);
        flowEventBus = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel(clazz);
        string2 = vl.a.class.getName();
        Intrinsics.g(string2, string3);
        a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, function1);
    }

    private static final Unit a1(MainActivity mainActivity, aq.f f9) {
        Intrinsics.h(f9, "it");
        com.transsion.room.helper.n.a.c(mainActivity);
        return Unit.a;
    }

    private static final Unit b1(MainActivity object, cx.a a9) {
        int n8;
        Intrinsics.h(a9, "it");
        ((MainActivity)object).f = n8 = ((MainActivity)object).e;
        object = PreloadTrendingData.n;
        ((PreloadTrendingData$a)object).a().z();
        ((PreloadTrendingData$a)object).a().Q("");
        return Unit.a;
    }

    private static final Unit c1(MainActivity object, ak.n n8) {
        int n9;
        Intrinsics.h(n8, "it");
        ((MainActivity)object).f = n9 = ((MainActivity)object).e;
        object = PreloadTrendingData.n;
        ((PreloadTrendingData$a)object).a().z();
        ((PreloadTrendingData$a)object).a().G();
        return Unit.a;
    }

    private static final Unit d1(MainActivity object, vl.a a9) {
        int n8;
        Intrinsics.h(a9, "it");
        ((MainActivity)object).f = n8 = ((MainActivity)object).e;
        object = PreloadTrendingData.n;
        ((PreloadTrendingData$a)object).a().z();
        ((PreloadTrendingData$a)object).a().Q("");
        return Unit.a;
    }

    public static /* synthetic */ void e0(MainActivity mainActivity) {
        MainActivity.s1(mainActivity);
    }

    private final void e1(List object) {
        a$a a$a = lg.a.a;
        int n8 = 4;
        Object object2 = "initFragment() --> \u521d\u59cb\u5316Fragment\u6570\u636e\uff0c\u5ef6\u8fdf\u52a0\u8f7d\u6a21\u5f0f";
        String string2 = null;
        Object object3 = a$a;
        a$a.f(a$a, "MainActivity", (String)object2, false, n8, null);
        object3 = this.getSupportFragmentManager();
        boolean bl = false;
        Object object4 = null;
        int n9 = 1;
        ((FragmentManager)object3).l1(null, n9);
        object3 = this.c;
        object3.clear();
        this.b = null;
        int n10 = this.f;
        n8 = object != null ? object.size() : 0;
        if (n10 < n8) {
            if (object != null) {
                n10 = this.f;
                object = (BottomTabItem)object.get(n10);
            } else {
                boolean bl2 = false;
                object = null;
            }
            if (object != null && (n10 = (int)(((BottomTabItem)object).isOpenLandPage() ? 1 : 0)) == n9) {
                if ((object = ((BottomTabItem)object).getUrl()) != null) {
                    ak.k.h((String)object, null, n9, null);
                }
                object = ((au.a)this.getMViewBinding()).m;
                this.x = false;
                n10 = this.f;
                object3 = ((TabLayout)object).getTabAt(n10);
                ((TabLayout)object).selectTab((TabLayout$Tab)object3);
                this.x = n9;
                return;
            }
            object3 = this.M0((BottomTabItem)object);
            if (object3 != null) {
                object4 = this.c;
                object2 = "";
                if (object == null || (string2 = ((BottomTabItem)object).getBtTabCode()) == null) {
                    string2 = object2;
                }
                object4.put(string2, object3);
                bl = object3 instanceof HomeFragment;
                if (bl) {
                    object4 = object3;
                    this.b = object4 = (HomeFragment)object3;
                }
                if (object != null && (object = ((BottomTabItem)object).getBtTabCode()) != null) {
                    object2 = object;
                }
                this.P1((Fragment)object3, (String)object2);
            }
        } else {
            int n11 = this.f;
            object3 = new StringBuilder();
            object4 = "showFragment index error : ";
            ((StringBuilder)object3).append((String)object4);
            ((StringBuilder)object3).append(n11);
            ((StringBuilder)object3).append(", ");
            object = ((StringBuilder)object3).toString();
            object3 = "MainActivity";
            a$a.i((String)object3, (String)object, n9 != 0);
        }
    }

    public static /* synthetic */ Unit f0(MainActivity mainActivity, aq.f f9) {
        return MainActivity.a1(mainActivity, f9);
    }

    private final void f1() {
        int n8;
        boolean bl;
        Object object;
        Object object2 = BottomTabType.ME.getValue();
        int n82 = this.U0((String)object2);
        Object object3 = com.transsion.baselib.report.launch.b.a.b();
        boolean n9 = ((MMKV)object3).getBoolean((String)(object = "k_is_family_mode_badge"), bl = true);
        if (n9 && (object2 = ((TabLayout)(object3 = ((au.a)this.getMViewBinding()).m)).getTabAt(n82)) != null && (object2 = ((TabLayout$Tab)object2).view) != null && (object2 = (ImageView)((View)object2).findViewById(n8 = com.transsion.home.R$id.image_red_tips)) != null) {
            jg.c.k((View)object2);
            l l8 = new l(this, (ImageView)object2);
            object3 = object2 = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            object3 = (FlowEventBus)object2;
            String string2 = cx.b.class.getName();
            Intrinsics.g(string2, "getName(...)");
            Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
            object2 = y0.c();
            a2 a22 = ((a2)object2).d();
            object = this;
            ((FlowEventBus)object3).observeEvent(this, string2, lifecycle$State, a22, false, l8);
        }
    }

    public static /* synthetic */ du.b g0() {
        return MainActivity.p1();
    }

    private static final Unit g1(MainActivity mainActivity, ImageView imageView, cx.b b9) {
        Intrinsics.h(b9, "it");
        mainActivity.F0(imageView);
        return Unit.a;
    }

    public static /* synthetic */ Unit h0(MainActivity mainActivity, AppTab appTab) {
        return MainActivity.i1(mainActivity, appTab);
    }

    private final void h1() {
        Object object = lg.a.a;
        int n8 = 4;
        a$a.f((a$a)object, "MainActivity", "initTabs() --> \u5f00\u59cb\u521b\u5efaTab\u4e86", false, n8, null);
        object = ((au.a)this.getMViewBinding()).m;
        Object object2 = new MainActivity$e(this);
        ((TabLayout)object).addOnTabSelectedListener((TabLayout$OnTabSelectedListener)object2);
        this.C1();
        object = PreloadTrendingData.n;
        object2 = ((PreloadTrendingData$a)object).a().C();
        Function1 function1 = new h(this);
        MainActivity$f mainActivity$f = new MainActivity$f(function1);
        ((LiveData)object2).j(this, mainActivity$f);
        object2 = ((PreloadTrendingData$a)object).a().D();
        function1 = new i(this);
        mainActivity$f = new MainActivity$f(function1);
        ((LiveData)object2).j(this, mainActivity$f);
        object2 = ((PreloadTrendingData$a)object).a();
        boolean bl = ((PreloadTrendingData)object2).M();
        if (!bl) {
            object = ((PreloadTrendingData$a)object).a();
            ((PreloadTrendingData)object).z();
        }
    }

    public static /* synthetic */ Unit i0(MainActivity mainActivity, ak.n n8) {
        return MainActivity.c1(mainActivity, n8);
    }

    private static final Unit i1(MainActivity mainActivity, AppTab appTab) {
        block9: {
            boolean bl;
            Object object;
            List list2;
            Object object2;
            block8: {
                boolean bl2;
                object2 = mainActivity.q;
                list2 = null;
                if (object2 == null) break block8;
                if (appTab != null) {
                    object2 = appTab.getVersion();
                } else {
                    bl2 = false;
                    object2 = null;
                }
                if (object2 == null || (bl2 = Intrinsics.c(object2 = appTab.getVersion(), object = (object = mainActivity.q) != null ? ((AppTab)object).getVersion() : null))) break block9;
            }
            mainActivity.I1(appTab);
            object2 = lg.a.a;
            object = mainActivity.q;
            object = object != null ? ((AppTab)object).getVersion() : null;
            Object object3 = mainActivity.q;
            if (object3 != null) {
                bl = ((AppTab)object3).isUgcEnabled();
                object3 = bl;
            } else {
                bl = false;
                object3 = null;
            }
            CharSequence charSequence = new StringBuilder();
            String string2 = "bottomTab build from cache2: ";
            charSequence.append(string2);
            charSequence.append((String)object);
            charSequence.append(" ugcMode ");
            charSequence.append(object3);
            object = charSequence.toString();
            bl = true;
            charSequence = "PreloadTrending";
            ((a$a)object2).c((String)charSequence, (String)object, bl);
            if (appTab != null) {
                list2 = appTab.getBottomTabs();
            }
            mainActivity.G0(list2);
        }
        return Unit.a;
    }

    private final void initPlayer() {
        bo.b b9 = bo.b.a;
        RenderType renderType = RenderType.SURFACE_VIEW;
        bo.d d9 = new bo.d(renderType, false, 0, 0, 0, 0, 0, 0, 0L, 0, 0, false, false, false, false, false, null, 131070, null);
        b9.d(d9);
    }

    public static /* synthetic */ void j0(MainActivity mainActivity, int n8, BottomTabItem bottomTabItem, View view) {
        MainActivity.M1(mainActivity, n8, bottomTabItem, view);
    }

    private static final Unit j1(MainActivity mainActivity, AppTab object) {
        Object object2;
        boolean bl;
        Object object3;
        boolean bl2;
        Object object4;
        a$a a$a = lg.a.a;
        Object object5 = null;
        if (object != null) {
            object4 = ((AppTab)object).getVersion();
        } else {
            bl2 = false;
            object4 = null;
        }
        if (object != null) {
            object3 = ((AppTab)object).getBottomTabs();
        } else {
            bl = false;
            object3 = null;
        }
        if (object != null) {
            boolean n8 = ((AppTab)object).isUgcEnabled();
            object2 = n8;
        } else {
            boolean bl3 = false;
            object2 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "bottomTab has observed ";
        stringBuilder.append(string2);
        stringBuilder.append((String)object4);
        stringBuilder.append(" ");
        stringBuilder.append(object3);
        stringBuilder.append(" ugcMode");
        stringBuilder.append(object2);
        object4 = stringBuilder.toString();
        bl = true;
        object2 = "PreloadTrending";
        a$a.c((String)object2, (String)object4, bl);
        if (object != null) {
            object4 = ((AppTab)object).getVersion();
        } else {
            bl2 = false;
            object4 = null;
        }
        if (object4 != null) {
            object4 = ((AppTab)object).getVersion();
            object3 = mainActivity.q;
            if (object3 != null) {
                object3 = ((AppTab)object3).getVersion();
            } else {
                bl = false;
                object3 = null;
            }
            bl2 = Intrinsics.c(object4, object3);
            if (!bl2 && (object4 = (Collection)((AppTab)object).getBottomTabs()) != null && !(bl2 = object4.isEmpty())) {
                mainActivity.I1((AppTab)object);
                object4 = mainActivity.q;
                if (object4 != null) {
                    object5 = ((AppTab)object4).getBottomTabs();
                }
                object4 = new StringBuilder();
                ((StringBuilder)object4).append("bottomTab build from net:");
                ((StringBuilder)object4).append(object5);
                object4 = ((StringBuilder)object4).toString();
                int n8 = 4;
                stringBuilder = null;
                object5 = "PreloadTrending";
                bl = false;
                object3 = null;
                a$a.f(a$a, (String)object5, (String)object4, false, n8, null);
                object = ((AppTab)object).getBottomTabs();
                mainActivity.G0((List)object);
            }
        }
        return Unit.a;
    }

    public static /* synthetic */ com.transsion.usercenter.profile.f k0(MainActivity mainActivity) {
        return MainActivity.q1(mainActivity);
    }

    private final void k1() {
        Object object = BottomTabType.ME.getValue();
        Object object2 = ((au.a)this.getMViewBinding()).m;
        int n8 = this.U0((String)object);
        if ((object = ((TabLayout)object2).getTabAt(n8)) != null) {
            object = ((TabLayout$Tab)object).view;
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null) {
            object2 = new j(this, (TabLayout$TabView)object);
            ((View)object).post((Runnable)object2);
        }
    }

    public static /* synthetic */ Unit l0(MainActivity mainActivity, ImageView imageView, cx.b b9) {
        return MainActivity.g1(mainActivity, imageView, b9);
    }

    private static final void l1(MainActivity mainActivity, TabLayout$TabView object) {
        b0 b02 = mainActivity.Q0().h();
        o o8 = new o((TabLayout$TabView)object, mainActivity);
        object = new MainActivity$f(o8);
        b02.j(mainActivity, (c0)object);
        mainActivity.Q0().d();
    }

    public static /* synthetic */ Unit m0(MainActivity mainActivity) {
        return MainActivity.n1(mainActivity);
    }

    private static final Unit m1(TabLayout$TabView tabLayout$TabView, MainActivity mainActivity, Integer n8) {
        int n9 = com.transsion.home.R$id.image_red_tips;
        if ((tabLayout$TabView = tabLayout$TabView.findViewById(n9)) != null) {
            int n10 = n8;
            if (n10 > 0) {
                jg.c.k(tabLayout$TabView);
            } else {
                mainActivity.F0(tabLayout$TabView);
            }
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit n0(MainActivity mainActivity) {
        return MainActivity.r1(mainActivity);
    }

    private static final Unit n1(MainActivity mainActivity) {
        a$a.f(lg.a.a, "MainActivity", "MainActivity second floor guide finished", false, 4, null);
        mainActivity.C.E(mainActivity);
        return Unit.a;
    }

    public static /* synthetic */ void o0(MainActivity mainActivity) {
        MainActivity.t1(mainActivity);
    }

    private static final ILoginApi o1() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    public static /* synthetic */ Unit p0(MainActivity mainActivity, AppTab appTab) {
        return MainActivity.j1(mainActivity, appTab);
    }

    private static final du.b p1() {
        du.b b9 = new du.b();
        return b9;
    }

    public static /* synthetic */ String q0(ILoginApi iLoginApi) {
        return MainActivity.u1(iLoginApi);
    }

    private static final com.transsion.usercenter.profile.f q1(MainActivity mainActivity) {
        v0 v02 = new v0(mainActivity);
        return (com.transsion.usercenter.profile.f)v02.a(com.transsion.usercenter.profile.f.class);
    }

    public static /* synthetic */ ILoginApi r0() {
        return MainActivity.o1();
    }

    private static final Unit r1(MainActivity mainActivity) {
        c c9 = new c(mainActivity);
        mainActivity.runOnUiThread(c9);
        return Unit.a;
    }

    public static /* synthetic */ Unit s0(TabLayout$TabView tabView, MainActivity mainActivity, Integer n8) {
        return MainActivity.m1(tabView, mainActivity, n8);
    }

    private static final void s1(MainActivity mainActivity) {
        boolean bl = mainActivity.isDestroyed();
        if (!bl && !(bl = mainActivity.isFinishing())) {
            mainActivity.N0();
        }
    }

    public static /* synthetic */ Unit t0(MainActivity mainActivity, vl.a a9) {
        return MainActivity.d1(mainActivity, a9);
    }

    private static final void t1(MainActivity object) {
        Object object2 = ((MainActivity)object).O0();
        hr.a a9 = hr.a.a;
        int n8 = com.transsion.baseui.R$string.base_app_name;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        e e9 = new e((ILoginApi)object2);
        object2 = new f();
        g g9 = new g();
        a9.d((String)object, e9, (Function4)object2, g9);
    }

    public static /* synthetic */ Unit u0(MainActivity mainActivity) {
        return MainActivity.y1(mainActivity);
    }

    private static final String u1(ILoginApi object) {
        object = object != null && (object = object.i()) != null ? ((UserInfo)object).getUserId() : null;
        return object;
    }

    public static /* synthetic */ Unit v0(MainActivity mainActivity, cx.a a9) {
        return MainActivity.b1(mainActivity, a9);
    }

    private static final Unit v1(Context context, String object, String string2, com.transsion.share.share.a a9) {
        Intrinsics.h(context, "content");
        Intrinsics.h(string2, "mSubjectId");
        object = ReportDialog.h.a((String)object, string2);
        ((ReportDialog)object).A0(a9);
        ((BaseDialog)object).k0(context, "report");
        return Unit.a;
    }

    public static /* synthetic */ void w0(MainActivity mainActivity, int n8, View view) {
        MainActivity.K1(mainActivity, n8, view);
    }

    private static final Unit w1(String string2) {
        Intrinsics.h(string2, "it");
        com.tn.lib.widget.toast.core.h.a.l(string2);
        return Unit.a;
    }

    public static /* synthetic */ Unit x0(String string2) {
        return MainActivity.w1(string2);
    }

    private final void x1() {
        Object object = lg.a.a;
        int n8 = 4;
        String string2 = "onCreateNext() --> \u9996\u9875\u5f00\u59cb\u521d\u59cb\u5316\u4e86";
        a$a.f((a$a)object, "MainActivity", string2, false, n8, null);
        this.h1();
        this.initPlayer();
        object = ((au.a)this.getMViewBinding()).d;
        int n9 = R$color.bg_04;
        ((View)object).setBackgroundResource(n9);
        this.G1();
        object = tp.e.a;
        Object object2 = NoticePermissionFrom.APP_START;
        boolean bl = ((tp.e)object).f(this, (NoticePermissionFrom)((Object)object2));
        if (!bl) {
            object = com.transsion.mbwidget.d.a;
            object2 = new d(this);
            this.i = bl = ((com.transsion.mbwidget.d)object).i((Function0)object2);
        }
        bl = false;
        object = new Object[]{};
        object2 = IMemberApi.class;
        if ((object = (IMemberApi)TheRouter.d((Class)object2, (Object[])object)) != null) {
            object.h();
        }
        ox.e.a.b().e();
    }

    public static /* synthetic */ void y0(MainActivity mainActivity, TabLayout$TabView tabView) {
        MainActivity.l1(mainActivity, tabView);
    }

    private static final Unit y1(MainActivity mainActivity) {
        mainActivity.i = false;
        boolean bl = mainActivity.h;
        if (!bl) {
            mainActivity.h = bl = true;
            mainActivity.H0();
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit z0(Context context, String string2, String string3, com.transsion.share.share.a a9) {
        return MainActivity.v1(context, string2, string3, a9);
    }

    private final void z1(TabLayout$Tab object) {
        int n8;
        if (object == null) {
            return;
        }
        Object object2 = new Object[0];
        Object object3 = (IMemberApi)TheRouter.d(IMemberApi.class, object2);
        if (object3 != null) {
            object3.G();
        }
        object3 = this.q;
        object2 = null;
        if (object3 != null) {
            object3 = ((AppTab)object3).getBottomTabs();
        } else {
            n8 = 0;
            object3 = null;
        }
        int n9 = object3 != null ? object3.size() : 0;
        int n10 = ((TabLayout$Tab)object).getPosition();
        if (n10 >= 0 && n10 < n9) {
            int n11;
            Object object4;
            if (object3 != null) {
                n9 = ((TabLayout$Tab)object).getPosition();
                object3 = (BottomTabItem)CollectionsKt.l0((List)object3, n9);
            } else {
                n8 = 0;
                object3 = null;
            }
            n9 = this.x ? 1 : 0;
            this.F1((BottomTabItem)object3, n9 != 0);
            n9 = 1;
            if (object3 != null && (n10 = (int)(((BottomTabItem)object3).isOpenLandPage() ? 1 : 0)) == n9) {
                object = ((BottomTabItem)object3).getUrl();
                if (object != null) {
                    ak.k.h((String)object, null, n9, null);
                }
                object = ((au.a)this.getMViewBinding()).m;
                this.x = false;
                n8 = this.f;
                object3 = ((TabLayout)object).getTabAt(n8);
                ((TabLayout)object).selectTab((TabLayout$Tab)object3);
                this.x = n9;
                return;
            }
            if (object3 != null) {
                object4 = ((BottomTabItem)object3).getBtTabCode();
            } else {
                n10 = 0;
                object4 = null;
            }
            Object object5 = this.t;
            n10 = Intrinsics.c(object4, object5) ? 1 : 0;
            if (n10 != 0) {
                this.s = false;
                object4 = com.transsion.baselib.report.launch.b.a;
                object5 = ((com.transsion.baselib.report.launch.b)object4).b();
                Object object6 = this.q;
                object6 = object6 != null ? ((AppTab)object6).getBadgeVer() : null;
                String string2 = "tab_hot_tips_version";
                ((MMKV)object5).putString(string2, (String)object6);
                object4 = ((com.transsion.baselib.report.launch.b)object4).b();
                object5 = "tab_hot_tips_is_show";
                ((MMKV)object4).putBoolean((String)object5, n9 != 0);
            }
            this.D1((BottomTabItem)object3);
            this.f = n11 = ((TabLayout$Tab)object).getPosition();
            object = this.R0((BottomTabItem)object3);
            if (object == null) {
                object = lg.a.a;
                if (object3 != null) {
                    object2 = ((BottomTabItem)object3).getBtTabCode();
                }
                object3 = new StringBuilder();
                ((StringBuilder)object3).append("onTabSelected() --> fragment is null for tab:");
                ((StringBuilder)object3).append((String)object2);
                object3 = ((StringBuilder)object3).toString();
                ((a$a)object).i("MainActivity", (String)object3, n9 != 0);
                return;
            }
            if (object3 == null || (object4 = ((BottomTabItem)object3).getBtTabCode()) == null) {
                object4 = "";
            }
            this.P1((Fragment)object, (String)object4);
            if (object3 != null) {
                object = ((BottomTabItem)object3).getBtTabType();
            } else {
                n11 = 0;
                object = null;
            }
            object4 = BottomTabType.HOME;
            object5 = ((BottomTabType)((Object)object4)).getValue();
            n11 = Intrinsics.c(object, object5) ? 1 : 0;
            int n12 = 2;
            if (n11 != 0) {
                n11 = this.v ? 1 : 0;
                BaseActivity.changeStatusFontColor$default(this, n11 != 0, false, n12, null);
            } else {
                if (object3 != null && (n11 = (int)(((BottomTabItem)object3).getStatusWhite() ? 1 : 0)) == n9) {
                    n11 = n9;
                } else {
                    n11 = 0;
                    object = null;
                }
                BaseActivity.changeStatusFontColor$default(this, n11 != 0, false, n12, null);
            }
            if (object3 != null) {
                object = ((BottomTabItem)object3).getBtTabType();
            } else {
                n11 = 0;
                object = null;
            }
            object4 = ((BottomTabType)((Object)object4)).getValue();
            n11 = Intrinsics.c(object, object4);
            if (n11 == 0) {
                if (object3 != null) {
                    object = ((BottomTabItem)object3).getBtTabType();
                } else {
                    n11 = 0;
                    object = null;
                }
                object4 = BottomTabType.PREMIUM.getValue();
                n11 = Intrinsics.c(object, object4);
                if (n11 == 0) {
                    n11 = 0;
                    object = null;
                    MainActivity.K0(this, 0.0f, n9, null);
                }
            }
            if (object3 != null) {
                object2 = ((BottomTabItem)object3).getBtTabType();
            }
            if ((n11 = Intrinsics.c(object2, object = BottomTabType.DOWNLOAD.getValue())) != 0) {
                n11 = 6;
                this.O1(n11, 0);
            }
        }
    }

    public au.a V0() {
        au.a a9 = au.a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public final void W0() {
        boolean bl;
        SecondFloorHelper secondFloorHelper;
        au.a a9 = (au.a)this.getMViewBinding();
        this.D = secondFloorHelper = new SecondFloorHelper(a9);
        this.E = bl = secondFloorHelper.S();
        if (!bl) {
            bl = false;
            secondFloorHelper = null;
            this.B = false;
        }
    }

    public void changeStatusFontColor(boolean bl, boolean bl2) {
        if (bl2) {
            this.v = bl;
        }
        super.changeStatusFontColor(bl, bl2);
    }

    public com.transsion.home.preload.b d() {
        return this.p;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        com.transsion.home.view.g g9;
        boolean bl;
        int n8;
        if (motionEvent != null && (n8 = motionEvent.getAction()) == 0 && !(bl = (g9 = com.transsion.home.view.g.a).a())) {
            bl = true;
            g9.e(bl);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getTipViewBottomMargin() {
        int n8 = ImmersionBar.hasNavigationBar(this);
        int n9 = 1116209152;
        float f9 = 68.0f;
        if (n8 != 0) {
            n8 = a0.a(f9);
            n9 = ImmersionBar.getNavigationBarHeight(this);
            n8 += n9;
        } else {
            n8 = a0.a(f9);
        }
        return n8;
    }

    public boolean hasAd() {
        boolean bl;
        SecondFloorHelper secondFloorHelper = this.D;
        if (secondFloorHelper != null) {
            bl = secondFloorHelper.Q();
        } else {
            bl = false;
            secondFloorHelper = null;
        }
        return bl;
    }

    public boolean i() {
        return this.w;
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isShowMemberPushViewTip() {
        return true;
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void loadTwoLevelAd() {
        b b9;
        SecondFloorHelper secondFloorHelper;
        boolean bl = this.E;
        if (bl && (secondFloorHelper = this.D) != null) {
            b9 = new b(this);
            secondFloorHelper.Z(b9);
        }
        secondFloorHelper = this.D;
        b9 = null;
        if (secondFloorHelper != null) {
            boolean bl2 = this.E;
            int n8 = 2;
            SecondFloorHelper.V(secondFloorHelper, bl2, false, n8, null);
        }
        this.E = false;
    }

    public void onAction(String string2, float f9, float f10) {
        Intrinsics.h(string2, "action");
        SecondFloorHelper secondFloorHelper = this.D;
        if (secondFloorHelper != null) {
            secondFloorHelper.X(string2, f9, f10);
        }
    }

    protected void onActivityResult(int n8, int n9, Intent intent) {
        super.onActivityResult(n8, n9, intent);
        this.P0().a(n8, n9, intent);
    }

    public void onBackPressed() {
        boolean bl;
        String string2;
        Object object = com.transsion.subroom.deeplink.b.a;
        boolean n9 = ((com.transsion.subroom.deeplink.b)object).a();
        if (n9) {
            ((com.transsion.subroom.deeplink.b)object).b(false);
            super.onBackPressed();
            return;
        }
        object = this.d;
        boolean bl2 = object instanceof WebFragmentV2;
        if (bl2) {
            string2 = "null cannot be cast to non-null type com.transsion.web.fragment.WebFragmentV2";
            Intrinsics.f(object, string2);
            object = (WebFragmentV2)object;
            boolean bl3 = ((WebFragmentV2)object).u1();
            if (bl3) {
                return;
            }
        }
        if (bl = (object = this.d) instanceof HomeFragment) {
            string2 = "null cannot be cast to non-null type com.transsion.home.fragment.home.HomeFragment";
            Intrinsics.f(object, string2);
            object = (HomeFragment)object;
            boolean bl4 = ((HomeFragment)object).Y0();
            if (bl4) {
                return;
            }
        }
        long l8 = System.currentTimeMillis();
        long l9 = this.o;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long l10 = 3;
        long l11 = timeUnit.toMillis(l10);
        long l12 = (l9 = l8 - l9) - l11;
        long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (l13 > 0) {
            boolean bl5;
            boolean bl6;
            this.o = l8;
            object = uh.b.a;
            int n8 = com.transsion.baseui.R$string.tap_again_to_exit;
            ((b$a)object).d(n8);
            object = nh.m.a;
            boolean bl7 = ((nh.m)object).e();
            if (bl7 && (object = this.b) != null && (bl6 = ((Fragment)object).isVisible()) == (bl5 = true) && (object = this.b) != null) {
                ((HomeFragment)object).v1();
            }
            return;
        }
        super.onBackPressed();
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        HomeFragment homeFragment = this.b;
        if (homeFragment != null) {
            homeFragment.onConfigurationChanged(configuration);
        }
    }

    protected void onCreate(Bundle object) {
        boolean bl;
        AppStartDotState appStartDotState;
        Object[] objectArray = AppStartReport.a;
        int n8 = 2;
        int n9 = 0;
        Object object2 = "main_create";
        long l8 = 0L;
        Object object3 = appStartDotState;
        appStartDotState = new AppStartDotState((String)object2, l8, n8, null);
        objectArray.f(appStartDotState);
        int n10 = Build.VERSION.SDK_INT;
        int n11 = 28;
        if (n10 > n11) {
            this.p = object3 = new MainXMLPreloadControlImp(this);
        }
        TheRouter.l(this);
        super.onCreate((Bundle)object);
        object3 = "main_super";
        objectArray.l((String)object3);
        if (object != null) {
            object3 = "current_fragment_index";
            n10 = ((BaseBundle)object).getInt((String)object3);
        } else {
            n10 = this.e;
        }
        this.f = n10;
        n10 = 0;
        object3 = null;
        if (object != null) {
            object2 = "video_tab_is_white";
            bl = ((BaseBundle)object).getBoolean((String)object2);
        } else {
            bl = false;
            object = null;
        }
        this.g = bl;
        com.transsion.startup.pref.consume.c.a.k(this);
        this.x1();
        objectArray.l("main_create_next");
        object2 = lg.a.a;
        bl = com.transsion.home.view.g.a.a();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("MainActivity onCreate ");
        charSequence.append(bl);
        String string2 = charSequence.toString();
        n9 = 4;
        appStartDotState = null;
        charSequence = "MainActivity";
        n8 = 0;
        a$a.f((a$a)object2, (String)charSequence, string2, false, n9, null);
        bl = true;
        this.changeStatusFontColor(false, bl);
        object = ((au.a)this.getMViewBinding()).b();
        object2 = new m(this);
        ((View)object).post((Runnable)object2);
        object = ((au.a)this.getMViewBinding()).h;
        this.fitAndroidV((View)object);
        this.W0();
        objectArray.l("main_ad_init");
        this.Z0();
        this.B1();
        qw.c.a.b();
        objectArray = new Object[]{};
        object = (IPremiumApi)TheRouter.d(IPremiumApi.class, objectArray);
        if (object != null) {
            object.v();
        }
    }

    protected void onDestroy() {
        Object object;
        super.onDestroy();
        Object object2 = this.p;
        if (object2 != null) {
            object2.reset();
        }
        object2 = null;
        this.r = false;
        AppStartReport.a.k();
        this.P0().b();
        Object object3 = this.a;
        if (object3 != null) {
            object = DownloadStatusIconManager.h.a();
            ((DownloadStatusIconManager)object).v((ny.e)object3);
        }
        object3 = StartupManager.g.a();
        object = this.z;
        ((StartupManager)object3).k0((Function0)object);
        com.transsion.subtitle.h.a.b().destroy();
        ShortTvImmVideoHelper.k.a().y();
        com.transsion.home.view.g.a.d();
        bf.c.a.a();
        object3 = ICommonDialogApi.class;
        object2 = new Object[]{};
        object2 = (ICommonDialogApi)TheRouter.d(object3, (Object[])object2);
        if (object2 != null) {
            object2.onDestroy();
        }
        hr.a.a.a();
        object2 = this.D;
        if (object2 != null) {
            ((SecondFloorHelper)object2).D();
        }
        object2 = HiSavanaAdManager.a;
        object3 = this.F;
        ((HiSavanaAdManager)object2).k((com.transsion.ad.hi.a)object3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected void onNewIntent(Intent intent) {
        String string2 = "intent";
        Intrinsics.h(intent, string2);
        super.onNewIntent(intent);
        try {
            this.setIntent(intent);
            TheRouter.l(this);
            this.R1();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public void onRequestPermissionsResult(int n8, String[] stringArray, int[] nArray) {
        Intrinsics.h(stringArray, "permissions");
        Intrinsics.h(nArray, "grantResults");
        super.onRequestPermissionsResult(n8, stringArray, nArray);
    }

    public void onResume() {
        super.onResume();
        this.L0();
        boolean bl = this.B;
        if (bl) {
            bl = false;
            Object var2_2 = null;
            this.B = false;
        } else {
            MainDialogAdManager mainDialogAdManager = this.C;
            mainDialogAdManager.E(this);
        }
        bl = this.h;
        if (!bl && !(bl = this.i)) {
            this.h = bl = true;
            this.H0();
        }
    }

    protected void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        int bl = this.f;
        bundle.putInt("current_fragment_index", bl);
        boolean bl2 = this.g;
        bundle.putBoolean("video_tab_is_white", bl2);
    }

    public void setStateCallback(Function1 function1) {
        SecondFloorHelper secondFloorHelper = this.D;
        if (secondFloorHelper != null) {
            secondFloorHelper.a0(function1);
        }
    }

    public int statusColor() {
        return R$color.text_01;
    }
}

