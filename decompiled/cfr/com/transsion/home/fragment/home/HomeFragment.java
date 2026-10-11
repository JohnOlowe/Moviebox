/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.blankj.utilcode.util.Utils;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import com.transsion.home.R$drawable;
import com.transsion.home.bean.AppTab;
import com.transsion.home.bean.BottomTabItem;
import com.transsion.home.bean.GradeItem;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.HomePreferencesRefreshType;
import com.transsion.home.bean.HomeTabItem;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.enum.HomeTabId$a;
import com.transsion.home.enum.HomeTabType;
import com.transsion.home.enum.HomeTabType$a;
import com.transsion.home.fragment.dialog.CategoryDiscoverDialog;
import com.transsion.home.fragment.dialog.CategoryDiscoverDialog$b;
import com.transsion.home.fragment.dialog.GradeSelectDialog;
import com.transsion.home.fragment.dialog.HomePreferencesEnterPopDialog;
import com.transsion.home.fragment.dialog.HomePreferencesEnterPopDialog$a;
import com.transsion.home.fragment.home.HomeFragment$a;
import com.transsion.home.fragment.home.HomeFragment$b;
import com.transsion.home.fragment.home.HomeFragment$c;
import com.transsion.home.fragment.home.HomeFragment$d;
import com.transsion.home.fragment.home.HomeFragment$e;
import com.transsion.home.fragment.home.HomeFragment$f;
import com.transsion.home.fragment.home.HomeFragment$special$$inlined$viewModels$default$1;
import com.transsion.home.fragment.home.HomeFragment$special$$inlined$viewModels$default$2;
import com.transsion.home.fragment.home.HomeFragment$special$$inlined$viewModels$default$3;
import com.transsion.home.fragment.home.HomeFragment$updateMenuButtonVisibility$1;
import com.transsion.home.fragment.home.HomeSearchViewManager;
import com.transsion.home.fragment.home.b;
import com.transsion.home.fragment.home.c;
import com.transsion.home.fragment.home.d;
import com.transsion.home.fragment.home.e;
import com.transsion.home.fragment.home.f;
import com.transsion.home.fragment.home.g;
import com.transsion.home.fragment.home.h;
import com.transsion.home.fragment.home.i;
import com.transsion.home.fragment.home.j;
import com.transsion.home.fragment.home.k;
import com.transsion.home.fragment.home.l;
import com.transsion.home.fragment.home.m;
import com.transsion.home.fragment.home.n;
import com.transsion.home.fragment.home.o;
import com.transsion.home.fragment.home.p;
import com.transsion.home.fragment.home.q;
import com.transsion.home.fragment.home.r;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.fragment.tab.EmptyFragment;
import com.transsion.home.fragment.tab.MovieFragment;
import com.transsion.home.fragment.tab.MovieFragment$a;
import com.transsion.home.fragment.tab.SubShortTvFragment;
import com.transsion.home.fragment.tab.SubShortTvFragment$a;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.home.fragment.tab.TopRoomFragment;
import com.transsion.home.fragment.tab.TrendingFragment;
import com.transsion.home.fragment.tab.TrendingFragment$a;
import com.transsion.home.fragment.tab.TrendingUGCFragment;
import com.transsion.home.fragment.tab.TrendingUGCFragment$a;
import com.transsion.home.fragment.tab.TvChannelTabFragment;
import com.transsion.home.fragment.tab.TvChannelTabFragment$a;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import com.transsion.home.viewmodel.preload.PreloadTrendingData$a;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.memberapi.IMemberApi;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.startup.pref.consume.AppStartReport;
import com.transsion.web.fragment.WebFragmentV2;
import com.transsnet.downloader.util.DownloadSDCardUtil;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a$a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;

public final class HomeFragment
extends BaseFragment {
    public static final HomeFragment$a r;
    public static final int s;
    private static int t;
    private AppTab a;
    private int b;
    private BaseHomeSubFragment c;
    private final Lazy d;
    private boolean e;
    private boolean f;
    private HomeSearchViewManager g;
    private Bundle h;
    private boolean i;
    private int j;
    private HorizontalScrollView k;
    private int l;
    private int m;
    private boolean n;
    private long o;
    private Handler p;
    private Runnable q;

    static {
        HomeFragment$a homeFragment$a;
        r = homeFragment$a = new HomeFragment$a(null);
        s = 8;
    }

    public HomeFragment() {
        int n8;
        this.b = n8 = t;
        Object object = new HomeFragment$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(HomePreferencesViewModel.class);
        HomeFragment$special$$inlined$viewModels$default$2 homeFragment$special$$inlined$viewModels$default$2 = new HomeFragment$special$$inlined$viewModels$default$2((Function0)object);
        HomeFragment$special$$inlined$viewModels$default$3 homeFragment$special$$inlined$viewModels$default$3 = new HomeFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.d = object = FragmentViewModelLazyKt.a(this, kClass, homeFragment$special$$inlined$viewModels$default$2, homeFragment$special$$inlined$viewModels$default$3);
        this.m = -1;
    }

    public static final /* synthetic */ void A0(HomeFragment homeFragment, String string2) {
        homeFragment.s1(string2);
    }

    private final void B0() {
        int n8;
        int n9;
        Object object;
        Object object2;
        block28: {
            block27: {
                int n10;
                int n11;
                int n12;
                object2 = (gl.r)this.getMViewBinding();
                if (object2 != null && (object2 = ((gl.r)object2).s) != null) {
                    object = new HomeFragment$c(this);
                    ((ViewPager2)object2).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object);
                }
                object2 = this.a;
                n9 = 0;
                object = null;
                if (object2 != null && (object2 = ((AppTab)object2).getHomeBottomTab()) != null) {
                    object2 = ((BottomTabItem)object2).getDefaultSubTabCode();
                } else {
                    n12 = 0;
                    object2 = null;
                }
                Iterator iterator = this.a;
                n8 = -1;
                if (iterator != null && (iterator = ((AppTab)((Object)iterator)).getHomeTabs()) != null) {
                    boolean bl;
                    iterator = ((Iterable)((Object)iterator)).iterator();
                    int n13 = 0;
                    Object object3 = null;
                    n11 = n8;
                    n10 = n8;
                    while (bl = iterator.hasNext()) {
                        boolean bl2;
                        Object object4;
                        Object object5 = iterator.next();
                        int n14 = n13 + 1;
                        if (n13 < 0) {
                            CollectionsKt.u();
                        }
                        object5 = (HomeTabItem)object5;
                        if (object2 != null) {
                            if (object5 != null) {
                                object4 = ((HomeTabItem)object5).getTabCode();
                            } else {
                                bl2 = false;
                                object4 = null;
                            }
                            bl2 = Intrinsics.c(object2, object4);
                            if (bl2) {
                                n10 = n13;
                            }
                        }
                        if (object5 != null) {
                            object4 = ((HomeTabItem)object5).getType();
                        } else {
                            bl2 = false;
                            object4 = null;
                        }
                        String string2 = HomeTabType.TRENDING.getValue();
                        bl2 = Intrinsics.c(object4, string2);
                        if (bl2) {
                            n11 = n13;
                        }
                        if (object5 != null) {
                            object3 = ((HomeTabItem)object5).isEducationTab();
                            object4 = Boolean.TRUE;
                            n13 = Intrinsics.c(object3, object4) ? 1 : 0;
                        } else {
                            n13 = 0;
                            object3 = null;
                        }
                        if (n13 != 0) {
                            object3 = HomeTabId.Companion;
                            object5 = ((HomeTabItem)object5).getTabId();
                            ((HomeTabId$a)object3).a((Integer)object5);
                        }
                        n13 = n14;
                    }
                } else {
                    n11 = n8;
                    n10 = n8;
                }
                if (n10 >= 0) {
                    n11 = n10;
                }
                t = n11;
                object2 = this.h;
                if (object2 != null) {
                    object = "current_tab";
                    n8 = ((BaseBundle)object2).getInt((String)object, n8);
                }
                if (n8 < 0) break block27;
                object2 = this.a;
                if (object2 != null && (object2 = ((AppTab)object2).getHomeTabs()) != null) {
                    n12 = object2.size();
                } else {
                    n12 = 0;
                    object2 = null;
                }
                if (n8 < n12) break block28;
            }
            n8 = t;
        }
        this.b = n8;
        object2 = (gl.r)this.getMViewBinding();
        if (object2 != null && (object2 = ((gl.r)object2).s) != null) {
            n9 = this.b;
            ((ViewPager2)object2).setCurrentItem(n9, false);
        }
        if ((object2 = (gl.r)this.getMViewBinding()) != null && (object2 = ((gl.r)object2).k) != null) {
            object = new c(this);
            ((View)object2).post((Runnable)object);
        }
        if ((object2 = (gl.r)this.getMViewBinding()) != null && (object2 = ((gl.r)object2).s) != null) {
            n9 = 1;
            ((ViewPager2)object2).setOffscreenPageLimit(n9);
        }
        this.x1();
    }

    private static final void C0(HomeFragment homeFragment) {
        Object object = (gl.r)homeFragment.getMViewBinding();
        if (object != null && (object = ((gl.r)object).k) != null) {
            int n8 = homeFragment.b;
            ((MagicIndicator)object).onPageSelected(n8);
        }
        object = homeFragment.J0();
        homeFragment.b1((String)object, true);
        homeFragment.l1();
    }

    private final Fragment E0(int object) {
        boolean bl;
        int n8;
        Object object2;
        int n9;
        Object object3;
        int n10 = 1;
        Object object4 = this.a;
        Object object5 = null;
        object4 = object4 != null && (object4 = ((AppTab)object4).getHomeTabs()) != null ? (HomeTabItem)object4.get((int)object) : null;
        Object object6 = lg.a.a;
        if (object4 != null) {
            object3 = ((HomeTabItem)object4).getType();
        } else {
            n9 = 0;
            object3 = null;
        }
        Object object7 = object4 != null ? ((HomeTabItem)object4).getTabCode() : null;
        if (object4 != null) {
            object2 = ((HomeTabItem)object4).getDisplayType();
        } else {
            n8 = 0;
            object2 = null;
        }
        Pair[] pairArray = new StringBuilder();
        String string2 = "getFragment: ";
        pairArray.append(string2);
        pairArray.append((String)object3);
        pairArray.append("&position:");
        pairArray.append((int)object);
        pairArray.append("&tabCode:");
        pairArray.append((String)object7);
        pairArray.append("&displayType:");
        pairArray.append((String)object2);
        Object object8 = pairArray.toString();
        object3 = "HomeFragment";
        ((a$a)object6).c((String)object3, (String)object8, n10 != 0);
        object8 = HomeTabType.Companion;
        if (object4 != null) {
            object3 = ((HomeTabItem)object4).getType();
        } else {
            n9 = 0;
            object3 = null;
        }
        object3 = ((HomeTabType$a)object8).a((String)object3);
        object7 = HomeTabType.SUB_NOVEL;
        if (object3 == object7) {
            object3 = uj.a.a;
            object7 = Utils.a();
            object2 = "getApp(...)";
            Intrinsics.g(object7, (String)object2);
            ((uj.a)object3).d((Context)object7);
        }
        if (object4 != null && (n9 = ((HomeTabItem)object4).isOpenLandPage()) == n10) {
            a$a.f((a$a)object6, "HomeFragment", "getFragment isOpenLandPage", false, 4, null);
            object8 = new EmptyFragment();
            return object8;
        }
        if (object4 != null) {
            object6 = ((HomeTabItem)object4).getType();
        } else {
            bl = false;
            object6 = null;
        }
        object8 = ((HomeTabType$a)object8).a((String)object6);
        if (object8 == null) {
            object = -1;
        } else {
            object6 = HomeFragment$b.a;
            object = ((Enum)object8).ordinal();
            object = object6[object];
        }
        switch (object) {
            default: {
                object6 = MovieFragment.A;
                if (object4 != null && (object8 = ((HomeTabItem)object4).getTabId()) != null) {
                    n10 = (Integer)object8;
                }
                n9 = n10;
                if (object4 != null) {
                    object5 = ((HomeTabItem)object4).getTabCode();
                }
                pairArray = object5;
                int n11 = 6;
                object7 = null;
                n8 = 0;
                object2 = null;
                object8 = MovieFragment$a.b((MovieFragment$a)object6, n9, false, null, (String)object5, n11, null);
                break;
            }
            case 7: {
                Object object9;
                object8 = TvChannelTabFragment.h;
                n10 = object4 != null && (object9 = ((HomeTabItem)object4).getTabId()) != null ? (Integer)object9 : ((n10 = (int)(((ak.g)(object9 = ak.g.a)).b() ? 1 : 0)) != 0 ? 1033 : 42);
                if (object4 != null) {
                    object5 = ((HomeTabItem)object4).getTabCode();
                }
                object8 = ((TvChannelTabFragment$a)object8).a(n10, (String)object5);
                break;
            }
            case 6: {
                object8 = new TopRoomFragment();
                break;
            }
            case 5: {
                Integer n12;
                object8 = SubShortTvFragment.l;
                n10 = object4 != null && (n12 = ((HomeTabItem)object4).getTabId()) != null ? n12 : 13;
                object8 = ((SubShortTvFragment$a)object8).a(n10);
                break;
            }
            case 4: {
                object8 = ak.g.a;
                bl = ((ak.g)object8).b();
                if (bl && (bl = (object6 = this.c) instanceof TrendingFragment) || !(bl = ((ak.g)object8).b()) && (bl = (object6 = this.c) instanceof TrendingUGCFragment)) {
                    this.c = null;
                }
                if ((object6 = this.c) == null) {
                    object = ((ak.g)object8).b();
                    if (object != 0) {
                        object8 = TrendingUGCFragment.r;
                        if (object4 != null && (object6 = ((HomeTabItem)object4).getTabId()) != null) {
                            n10 = (Integer)object6;
                        }
                        if (object4 != null) {
                            object5 = ((HomeTabItem)object4).getTabCode();
                        }
                        this.c = object8 = ((TrendingUGCFragment$a)object8).a(n10, (String)object5);
                        break;
                    }
                    object8 = TrendingFragment.B;
                    if (object4 != null && (object6 = ((HomeTabItem)object4).getTabId()) != null) {
                        n10 = (Integer)object6;
                    }
                    if (object4 != null) {
                        object5 = ((HomeTabItem)object4).getTabCode();
                    }
                    this.c = object8 = ((TrendingFragment$a)object8).a(n10, (String)object5);
                    break;
                }
                object8 = object6;
                break;
            }
            case 3: {
                object8 = WebFragmentV2.A.b();
                if (object4 != null) {
                    object6 = ((HomeTabItem)object4).getUrl();
                } else {
                    bl = false;
                    object6 = null;
                }
                object6 = TuplesKt.a("url", object6);
                object3 = Boolean.TRUE;
                object7 = TuplesKt.a("tool_bar_hidden", object3);
                if (object4 != null) {
                    object5 = ((HomeTabItem)object4).getTabCode();
                }
                object4 = TuplesKt.a("tab_code", object5);
                object5 = TuplesKt.a("need_header", object3);
                object3 = TuplesKt.a("nested_scroll_intercept", object3);
                n8 = R$drawable.home_title_gradient_bg;
                object2 = n8;
                object2 = TuplesKt.a("header_GB", object2);
                int n13 = 6;
                pairArray = new Pair[n13];
                boolean bl2 = false;
                string2 = null;
                pairArray[0] = object6;
                pairArray[n10] = object7;
                pairArray[2] = object4;
                pairArray[3] = object5;
                pairArray[4] = object3;
                n10 = 5;
                pairArray[n10] = object2;
                Bundle bundle = androidx.core.os.d.b(pairArray);
                ((Fragment)object8).setArguments(bundle);
                break;
            }
            case 2: {
                object8 = MovieFragment.A;
                if (object4 != null && (object6 = ((HomeTabItem)object4).getTabId()) != null) {
                    n10 = (Integer)object6;
                }
                if (object4 != null) {
                    object5 = ((HomeTabItem)object4).getTabCode();
                }
                object7 = object5;
                n8 = 6;
                boolean bl3 = false;
                pairArray = null;
                bl = false;
                object6 = null;
                n9 = 0;
                object3 = null;
                object4 = object8;
                object8 = MovieFragment$a.b((MovieFragment$a)object8, n10, false, null, (String)object5, n8, null);
                break;
            }
            case 1: {
                object8 = SubTabFragment.u;
                if (object4 != null && (object6 = ((HomeTabItem)object4).getTabId()) != null) {
                    n10 = (Integer)object6;
                }
                if (object4 != null) {
                    object5 = ((HomeTabItem)object4).getTabCode();
                }
                object8 = ((SubTabFragment$a)object8).b(n10, (String)object5);
            }
        }
        return object8;
    }

    private final HomePreferencesViewModel F0() {
        return (HomePreferencesViewModel)this.d.getValue();
    }

    private final HorizontalScrollView G0(Object object) {
        boolean bl;
        Object object2;
        boolean bl2;
        Object object3;
        block13: {
            block14: {
                String string2;
                int n8;
                String string3;
                StringBuilder stringBuilder;
                Object object4;
                boolean bl3;
                block15: {
                    object3 = "a";
                    bl2 = object instanceof CommonNavigator;
                    bl3 = true;
                    object2 = null;
                    if (!bl2) break block15;
                    object4 = CommonNavigator.class;
                    try {
                        object3 = ((Class)object4).getDeclaredField((String)object3);
                    }
                    catch (Exception exception) {
                        object4 = lg.a.a;
                        object3 = exception.getMessage();
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("setupTopTabScrollListener: failed to get scrollView from CommonNavigator, ");
                        stringBuilder.append((String)object3);
                        string3 = stringBuilder.toString();
                        n8 = 4;
                        string2 = "HomeFragment";
                        a$a.f((a$a)object4, string2, string3, false, n8, null);
                        break block14;
                    }
                    ((AccessibleObject)object3).setAccessible(bl3);
                    object3 = ((Field)object3).get(object);
                    bl3 = object3 instanceof HorizontalScrollView;
                    if (!bl3) break block14;
                    object3 = (HorizontalScrollView)object3;
                    break block13;
                }
                boolean bl4 = object instanceof ORCommonNavigator;
                if (!bl4) break block14;
                object4 = ORCommonNavigator.class;
                object3 = ((Class)object4).getDeclaredField((String)object3);
                ((AccessibleObject)object3).setAccessible(bl3);
                object3 = ((Field)object3).get(object);
                bl3 = object3 instanceof HorizontalScrollView;
                if (!bl3) break block14;
                try {
                    object3 = (HorizontalScrollView)object3;
                    break block13;
                }
                catch (Exception exception) {
                    object4 = lg.a.a;
                    object3 = exception.getMessage();
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("setupTopTabScrollListener: failed to get scrollView from ORCommonNavigator, ");
                    stringBuilder.append((String)object3);
                    string3 = stringBuilder.toString();
                    n8 = 4;
                    string2 = "HomeFragment";
                    a$a.f((a$a)object4, string2, string3, false, n8, null);
                }
            }
            bl = false;
            object3 = null;
        }
        if (object3 == null) {
            object = bl2 ? ((CommonNavigator)object).getTitleContainer() : ((bl = object instanceof ORCommonNavigator) ? ((ORCommonNavigator)object).getTitleContainer() : null);
            for (object = object != null ? ((View)object).getParent() : null; object != null && !(bl = object instanceof HorizontalScrollView); object = object.getParent()) {
            }
            bl = object instanceof HorizontalScrollView;
            if (bl) {
                object2 = object;
                object2 = (HorizontalScrollView)object;
            }
            object3 = object2;
        }
        return object3;
    }

    private final int H0(String string2, int n8) {
        Iterator iterator;
        int n9;
        Object object;
        int n10 = 0;
        if (n8 >= 0 && (object = this.a) != null && (object = ((AppTab)object).getHomeTabs()) != null) {
            int n11;
            object = ((Iterable)object).iterator();
            n9 = 0;
            while ((n11 = object.hasNext()) != 0) {
                Object object2 = object.next();
                int n12 = n9 + 1;
                if (n9 < 0) {
                    CollectionsKt.u();
                }
                if ((object2 = (HomeTabItem)object2) != null && (object2 = ((HomeTabItem)object2).getTabId()) != null && (n11 = ((Integer)object2).intValue()) == n8) {
                    return n9;
                }
                n9 = n12;
            }
        }
        if ((iterator = this.a) != null && (iterator = ((AppTab)((Object)iterator)).getHomeTabs()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            while (bl = iterator.hasNext()) {
                object = iterator.next();
                n9 = n10 + 1;
                if (n10 < 0) {
                    CollectionsKt.u();
                }
                if ((object = (HomeTabItem)object) != null) {
                    object = ((HomeTabItem)object).getTabCode();
                } else {
                    bl = false;
                    object = null;
                }
                bl = Intrinsics.c(object, string2);
                if (bl) {
                    return n10;
                }
                n10 = n9;
            }
        }
        return t;
    }

    private final List L0() {
        int n8;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Object object = (gl.r)this.getMViewBinding();
        if (object != null) {
            object = ((gl.r)object).k;
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null) {
            object = ((MagicIndicator)object).getNavigator();
        } else {
            n8 = 0;
            object = null;
        }
        Object object2 = this.a;
        if (object2 != null && object != null) {
            boolean bl = object instanceof CommonNavigator;
            if (bl) {
                object2 = object;
                object2 = ((CommonNavigator)object).getTitleContainer();
            } else {
                bl = object instanceof ORCommonNavigator;
                if (bl) {
                    object2 = object;
                    object2 = ((ORCommonNavigator)object).getTitleContainer();
                } else {
                    bl = false;
                    object2 = null;
                }
            }
            if (object2 == null) {
                return arrayList;
            }
            HorizontalScrollView horizontalScrollView = this.k;
            if (horizontalScrollView == null) {
                horizontalScrollView = this.G0(object);
            }
            object = null;
            int n9 = horizontalScrollView != null ? horizontalScrollView.getScrollX() : 0;
            int n10 = horizontalScrollView != null ? horizontalScrollView.getWidth() : ((View)object2).getMeasuredWidth();
            int n11 = ((ViewGroup)object2).getChildCount();
            for (n8 = 0; n8 < n11; ++n8) {
                Object object3 = ((ViewGroup)object2).getChildAt(n8);
                Object object4 = this.a;
                object4 = object4 != null && (object4 = ((AppTab)object4).getHomeTabs()) != null ? (HomeTabItem)CollectionsKt.l0((List)object4, n8) : null;
                int n12 = ((View)object3).getLeft() - n9;
                int n13 = ((View)object3).getRight() - n9;
                if (n12 >= n10 || n13 <= 0 || object4 == null || (object3 = ((HomeTabItem)object4).getName()) == null) continue;
                arrayList.add(object3);
            }
        }
        return arrayList;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void M0(HomeTabItem var1_1) {
        block19: {
            block18: {
                block17: {
                    block15: {
                        block16: {
                            block14: {
                                if (var1_1 == null) {
                                    return;
                                }
                                try {
                                    var2_3 = Result.Companion;
                                    var2_3 = this.a;
                                    var3_4 = null;
                                    var4_5 = null;
                                    if (var2_3 == null || (var2_3 = var2_3.getHomeTabs()) == null) break block14;
                                    var2_3 = var2_3.iterator();
                                    var5_6 = 0;
                                    var6_7 = null;
                                    break block15;
                                }
                                catch (Throwable var1_2) {
                                    break block16;
                                }
                            }
                            var10_11 = 0;
                            var2_3 = null;
                            break block18;
                        }
                        var2_3 = Result.Companion;
                        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
                        break block19;
                    }
                    while ((var7_8 = var2_3.hasNext()) != 0) {
                        var8_9 = var2_3.next();
                        if ((var8_9 = (HomeTabItem)var8_9) != null) {
                            var8_9 = var8_9.getTabId();
                        } else {
                            var7_8 = 0;
                            var8_9 = null;
                        }
                        var9_10 = var1_1.getTabId();
                        var7_8 = (int)Intrinsics.c(var8_9, var9_10);
                        if (var7_8 == 0) {
                            ++var5_6;
                            continue;
                        }
                        break block17;
                    }
                    var5_6 = -1;
                }
                var2_3 = var5_6;
            }
            if (var2_3 == null || (var5_6 = var2_3.intValue()) < 0) ** GOTO lbl-1000
            var5_6 = var2_3.intValue();
            var8_9 = this.getMViewBinding();
            if ((var8_9 = (gl.r)var8_9) != null && (var8_9 = var8_9.s) != null && (var8_9 = var8_9.getAdapter()) != null) {
                var7_8 = var8_9.getItemCount();
            } else {
                var7_8 = 0;
                var8_9 = null;
            }
            if (var5_6 < var7_8) {
                var6_7 = new HashMap<Object, Object>();
                var8_9 = "dialog_name";
                var9_10 = "home_switch_tab";
                var6_7.put(var8_9, var9_10);
                var8_9 = "module_name";
                var1_1 = var1_1.getName();
                if (var1_1 == null) {
                    var1_1 = "";
                }
                var6_7.put(var8_9, var1_1);
                var1_1 = hj.i.a;
                var8_9 = this.J0();
                var1_1.p((String)var8_9, var6_7);
                var1_1 = this.getMViewBinding();
                var1_1 = (gl.r)var1_1;
                if (var1_1 != null && (var1_1 = var1_1.s) != null) {
                    var10_11 = var2_3.intValue();
                    var1_1.setCurrentItem(var10_11, false);
                    var3_4 = Unit.a;
                }
            } else lbl-1000:
            // 2 sources

            {
                var2_3 = lg.a.a;
                var3_4 = "HomeFragment";
                var4_5 = new StringBuilder();
                var6_7 = "Category not found in current tabs: ";
                var4_5.append((String)var6_7);
                var4_5.append(var1_1);
                var4_5 = var4_5.toString();
                var7_8 = 4;
                var9_10 = null;
                var5_6 = 0;
                var6_7 = null;
                a$a.f((a$a)var2_3, (String)var3_4, (String)var4_5, false, var7_8, null);
                var3_4 = Unit.a;
            }
            var1_1 = Result.constructor-impl(var3_4);
        }
        var1_1 = Result.exceptionOrNull-impl(var1_1);
        if (var1_1 != null) {
            var2_3 = lg.a.a;
            var1_1 = var1_1.getMessage();
            var3_4 = new StringBuilder();
            var3_4.append("handleCategorySelection: failed to find tab, ");
            var3_4.append((String)var1_1);
            var4_5 = var3_4.toString();
            var7_8 = 4;
            var9_10 = null;
            var3_4 = "HomeFragment";
            var5_6 = 0;
            var6_7 = null;
            a$a.f((a$a)var2_3, (String)var3_4, (String)var4_5, false, var7_8, null);
        }
    }

    /*
     * Unable to fully structure code
     */
    private final void N0(HomePreferencesConfig var1_1) {
        block16: {
            block17: {
                block15: {
                    var2_2 = var1_1.getRefreshType();
                    var3_3 = HomePreferencesRefreshType.ALL_TOP_TAB.getValue();
                    var4_4 = Intrinsics.c(var2_2, var3_3);
                    var5_5 = -1;
                    if (!var4_4) break block15;
                    var2_2 = var1_1.getTabCode();
                    if ((var1_1 = var1_1.getTabId()) != null) {
                        var5_5 = var1_1.intValue();
                    }
                    if ((var6_6 = this.H0((String)var2_2, var5_5)) < 0) {
                        return;
                    }
                    var2_2 = lg.a.a;
                    var7_7 = 4;
                    var8_9 = false;
                    var9_11 = null;
                    var10_13 = false;
                    a$a.f((a$a)var2_2, "HomePreferences", "refresh all tab----2", false, var7_7, null);
                    this.c1();
                    var1_1 = new vl.a();
                    var2_2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
                    var3_3 = vl.a.class.getName();
                    var11_15 = "getName(...)";
                    Intrinsics.g(var3_3, var11_15);
                    var12_16 = 0L;
                    var2_2.postEvent(var3_3, var1_1, var12_16);
                    break block16;
                }
                var3_3 = HomePreferencesRefreshType.CUR_PAGE.getValue();
                var4_4 = Intrinsics.c(var2_2, var3_3);
                if (!var4_4) break block17;
                var2_2 = this.a;
                var4_4 = false;
                var3_3 = null;
                if (var2_2 != null) {
                    var2_2 = var2_2.getHomeTabs();
                } else {
                    var14_17 = false;
                    var2_2 = null;
                }
                var10_14 = this.b;
                var7_8 = false;
                if (var10_14 < 0) ** GOTO lbl-1000
                if (var2_2 != null) {
                    var8_10 = var2_2.size();
                } else {
                    var8_10 = 0;
                    var9_12 = null;
                }
                if (var10_14 < var8_10 && var2_2 != null) {
                    var2_2 = (HomeTabItem)var2_2.get(var10_14);
                } else lbl-1000:
                // 2 sources

                {
                    var14_17 = false;
                    var2_2 = null;
                }
                if (var2_2 != null) {
                    var3_3 = var2_2.getTabCode();
                }
                if (!(var14_17 = StringsKt.H(var3_3, (String)(var2_2 = var1_1.getTabCode()), (boolean)(var8_10 = 1)))) {
                    var3_3 = var1_1.getTabCode();
                    if ((var1_1 = var1_1.getTabId()) != null) {
                        var5_5 = var1_1.intValue();
                    }
                    var10_14 = this.H0(var3_3, var5_5);
                }
                if (var10_14 < 0) {
                    return;
                }
                var9_12 = lg.a.a;
                var15_18 = 4;
                var16_19 = "HomePreferences";
                var17_20 = "refresh cur page----2";
                a$a.f(var9_12, var16_19, var17_20, false, var15_18, null);
                if (!var14_17) {
                    var1_1 = (gl.r)this.getMViewBinding();
                    if (var1_1 != null && (var1_1 = var1_1.s) != null) {
                        var1_1.setCurrentItem(var10_14, false);
                    }
                    this.b = var10_14;
                }
                this.c1();
                var1_1 = new StringBuilder();
                var1_1.append("f");
                var1_1.append(var10_14);
                var1_1 = var1_1.toString();
                var2_2 = this.getChildFragmentManager();
                var1_1 = var2_2.k0((String)var1_1);
                var14_17 = var1_1 instanceof BaseHomeSubFragment;
                if (var14_17) {
                    var1_1 = (BaseHomeSubFragment)var1_1;
                    var1_1.c0();
                }
                break block16;
            }
            var1_1 = HomePreferencesRefreshType.NO_REFRESH.getValue();
            Intrinsics.c(var2_2, var1_1);
        }
    }

    private final void O0(int n8) {
        int n9 = this.l;
        if (n8 != n9) {
            Object object;
            Object object2;
            n9 = this.n ? 1 : 0;
            if (n9 == 0) {
                this.m = n9 = this.b;
                n9 = 1;
                this.n = n9;
            }
            if ((object2 = this.q) != null && (object = this.p) != null) {
                ((Handler)object).removeCallbacks((Runnable)object2);
            }
            object2 = new i(this);
            this.q = object2;
            object = Looper.getMainLooper();
            this.p = object2 = new Handler((Looper)object);
            object = this.q;
            if (object != null) {
                long l8 = 100;
                ((Handler)object2).postDelayed((Runnable)object, l8);
            }
        } else {
            n9 = this.n ? 1 : 0;
            if (n9 != 0) {
                Object var3_4 = null;
                this.n = false;
                this.m = n9 = this.b;
            }
        }
        this.l = n8;
    }

    private static final void P0(HomeFragment homeFragment) {
        homeFragment.n = false;
        String string2 = homeFragment.J0();
        int n8 = string2.length();
        if (n8 > 0) {
            homeFragment.b1(string2, false);
        }
    }

    private static final Unit Q0(HomeFragment object, ak.n object2) {
        boolean bl;
        Object object3 = "value";
        Intrinsics.h(object2, (String)object3);
        object2 = ((ak.n)object2).a();
        if (object2 != null && (bl = object2.length())) {
            bl = false;
            object2 = null;
        } else {
            bl = true;
        }
        object3 = (gl.r)((BaseFragment)object).getMViewBinding();
        if (object3 != null && (object3 = ((gl.r)object3).s) != null) {
            ((ViewPager2)object3).setUserInputEnabled(bl);
        }
        if (!bl) {
            object2 = ((HomeFragment)object).g;
            if (object2 != null) {
                ((HomeSearchViewManager)object2).n();
            }
            if ((object2 = ((HomeFragment)object).g) != null) {
                object3 = ((HomeFragment)object).a;
                ((HomeSearchViewManager)object2).C((AppTab)object3);
            }
            if ((object2 = (gl.r)((BaseFragment)object).getMViewBinding()) != null && (object2 = ((gl.r)object2).i) != null) {
                jg.c.g((View)object2);
            }
            if ((object = (gl.r)((BaseFragment)object).getMViewBinding()) != null && (object = ((gl.r)object).h) != null) {
                jg.c.g((View)object);
            }
        } else {
            object2 = ((HomeFragment)object).g;
            if (object2 != null) {
                object = ((HomeFragment)object).a;
                ((HomeSearchViewManager)object2).C((AppTab)object);
            }
        }
        return Unit.a;
    }

    private final void R0() {
        Object object = PreloadTrendingData.n;
        Object object2 = (AppTab)((PreloadTrendingData$a)object).a().C().f();
        this.a = object2;
        Object object3 = lg.a.a;
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("homeTabFromCache = ");
        ((StringBuilder)object4).append(object2);
        Object object5 = ((StringBuilder)object4).toString();
        int n8 = 4;
        object4 = "HomeFragment";
        a$a.f((a$a)object3, (String)object4, (String)object5, false, n8, null);
        object2 = this.a;
        if (object2 == null) {
            object2 = ((PreloadTrendingData$a)object).a().C();
            object3 = this.getViewLifecycleOwner();
            object4 = new p(this);
            object5 = new HomeFragment$e((Function1)object4);
            ((LiveData)object2).j((u)object3, (c0)object5);
        }
        ((PreloadTrendingData$a)object).a().D().p(this);
        object = ((PreloadTrendingData$a)object).a().D();
        object2 = this.getViewLifecycleOwner();
        object3 = new q(this);
        object4 = new HomeFragment$e((Function1)object3);
        ((LiveData)object).j((u)object2, (c0)object4);
        this.y1();
    }

    private static final Unit S0(HomeFragment homeFragment, AppTab appTab) {
        a$a a$a = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("homeTabFromCache2 = ");
        charSequence.append(appTab);
        String string2 = charSequence.toString();
        int n8 = 4;
        charSequence = "HomeFragment";
        a$a.f(a$a, (String)charSequence, string2, false, n8, null);
        boolean bl = homeFragment.isAdded();
        if (bl) {
            homeFragment.z1(appTab);
            homeFragment.Z0();
        }
        PreloadTrendingData.n.a().C().p(homeFragment);
        return Unit.a;
    }

    private static final Unit T0(HomeFragment homeFragment, AppTab appTab) {
        Object object = lg.a.a;
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("LanguageRestart homeTabFromNet2 = ");
        ((StringBuilder)object2).append(appTab);
        String string2 = ((StringBuilder)object2).toString();
        a$a.f((a$a)object, "HomeFragment", string2, false, 4, null);
        object2 = Looper.getMainLooper();
        object = new Handler((Looper)object2);
        object2 = new f(homeFragment, appTab);
        ((Handler)object).postDelayed((Runnable)object2, 100);
        return Unit.a;
    }

    private static final void U0(HomeFragment homeFragment, AppTab appTab) {
        boolean bl = homeFragment.isAdded();
        if (bl) {
            homeFragment.z1(appTab);
            homeFragment.Z0();
        }
    }

    private static final Unit V0(HomeFragment homeFragment, HomePreferencesConfig homePreferencesConfig) {
        Intrinsics.e(homePreferencesConfig);
        homeFragment.N0(homePreferencesConfig);
        return Unit.a;
    }

    private static final Unit W0(HomeFragment homeFragment, HomePreferencesConfig homePreferencesConfig) {
        Intrinsics.e(homePreferencesConfig);
        homeFragment.n1(homePreferencesConfig);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void X0() {
        Object object;
        Exception exception2;
        Object object2;
        CharSequence charSequence;
        Object object3;
        block3: {
            boolean bl;
            Object object4 = "getDeclaredField(...)";
            object3 = ViewPager2.class;
            charSequence = "mRecyclerView";
            try {
                object3 = ((Class)object3).getDeclaredField((String)charSequence);
                Intrinsics.g(object3, (String)object4);
                bl = true;
                ((AccessibleObject)object3).setAccessible(bl);
                object2 = this.getMViewBinding();
                object2 = (gl.r)object2;
                object2 = object2 != null ? ((gl.r)object2).s : null;
            }
            catch (Exception exception2) {
                break block3;
            }
            object3 = ((Field)object3).get(object2);
            object2 = "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView";
            Intrinsics.f(object3, (String)object2);
            object3 = (RecyclerView)object3;
            object2 = RecyclerView.class;
            object = "mTouchSlop";
            object2 = ((Class)object2).getDeclaredField((String)object);
            Intrinsics.g(object2, (String)object4);
            ((AccessibleObject)object2).setAccessible(bl);
            object4 = ((Field)object2).get(object3);
            charSequence = "null cannot be cast to non-null type kotlin.Int";
            Intrinsics.f(object4, (String)charSequence);
            object4 = (Integer)object4;
            int n8 = (Integer)object4 * 2;
            object4 = n8;
            ((Field)object2).set(object3, object4);
            object = lg.a.a;
            String string2 = "invoke";
            String string3 = "testOver";
            int n9 = 4;
            a$a.f((a$a)object, string2, string3, false, n9, null);
            return;
        }
        object3 = lg.a.a;
        String string4 = exception2.getMessage();
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("Exception ");
        ((StringBuilder)charSequence).append(string4);
        object2 = ((StringBuilder)charSequence).toString();
        int n10 = 4;
        Object var9_12 = null;
        charSequence = "invoke";
        object = null;
        a$a.f((a$a)object3, (String)charSequence, object2, false, n10, null);
    }

    private final void Z0() {
        boolean bl = this.f;
        if (bl) {
            this.w1();
        }
    }

    public static /* synthetic */ void a0(HomeFragment homeFragment, View view) {
        HomeFragment.j1(homeFragment, view);
    }

    private final void a1() {
        Object object = this.a;
        if (object != null && (object = ((AppTab)object).getHomeTabs()) != null) {
            Object object2;
            Object object3;
            String string2;
            int n8;
            block6: {
                int n9;
                object = object.iterator();
                n8 = 0;
                string2 = null;
                while ((n9 = object.hasNext()) != 0) {
                    object3 = (HomeTabItem)object.next();
                    if (object3 != null) {
                        object3 = ((HomeTabItem)object3).getTabId();
                        object2 = HomeTabId.UGC_Kids_Education;
                        int n10 = object2.getValue();
                        if (object3 != null && (n9 = ((Integer)object3).intValue()) == n10) break block6;
                    }
                    ++n8;
                }
                n8 = -1;
            }
            if (n8 < 0) {
                return;
            }
            object = this.getChildFragmentManager();
            object3 = new StringBuilder();
            object2 = "f";
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(n8);
            string2 = ((StringBuilder)object3).toString();
            object = ((FragmentManager)object).k0(string2);
            n8 = object instanceof BaseHomeSubFragment;
            if (n8 != 0) {
                object = (BaseHomeSubFragment)object;
                ((BaseHomeSubFragment)object).c0();
            }
        }
    }

    public static /* synthetic */ Unit b0(HomeFragment homeFragment, HomePreferencesConfig homePreferencesConfig) {
        return HomeFragment.V0(homeFragment, homePreferencesConfig);
    }

    public static /* synthetic */ Unit c0(HomeFragment homeFragment, AppTab appTab) {
        return HomeFragment.T0(homeFragment, appTab);
    }

    public static /* synthetic */ void d0(HorizontalScrollView horizontalScrollView, HomeFragment homeFragment) {
        HomeFragment.m1(horizontalScrollView, homeFragment);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void d1(int var1_1, boolean var2_2) {
        block19: {
            block18: {
                block20: {
                    try {
                        var3_3 = Result.Companion;
                        var3_3 = sm.f.c;
                        var3_3 = var3_3.a();
                        var4_4 = "home_tab_menu_show";
                        var5_5 = 1;
                        var3_3 = var3_3.c(var4_4, (boolean)var5_5);
                        var4_4 = null;
                        if (var3_3 == null) return;
                        if ((var3_3 = var3_3.getValue()) == null) return;
                        if ((var3_3 = StringsKt.m1((String)var3_3)) == null) return;
                        var6_6 = var3_3.booleanValue();
                    }
                    catch (Throwable var7_7) {
                        break block18;
                    }
                    if (var6_6 == 0) {
                        return;
                    }
                    var3_3 = this.getMViewBinding();
                    if ((var3_3 = (gl.r)var3_3) == null) return;
                    var3_3 = var3_3.k;
                    if (var3_3 == null) {
                        return;
                    }
                    if ((var3_3 = var3_3.getNavigator()) == null) {
                        return;
                    }
                    var5_5 = var3_3 instanceof CommonNavigator;
                    if (var5_5 == 0) break block20;
                    var8_9 = var3_3;
                    {
                        var8_9 = (CommonNavigator)var3_3;
                        var8_9 = var8_9.getTitleContainer();
                        ** GOTO lbl37
                    }
                }
                var5_5 = var3_3 instanceof ORCommonNavigator;
                if (var5_5 == 0) return;
                var8_9 = var3_3;
                {
                    var8_9 = (ORCommonNavigator)var3_3;
                    var8_9 = var8_9.getTitleContainer();
lbl37:
                    // 2 sources

                    if (var8_9 == null) {
                        return;
                    }
                    if (var1_1 < 0) return;
                    var9_10 = var8_9.getChildCount();
                    if (var1_1 >= var9_10) {
                        return;
                    }
                    var10_11 = this.k;
                    if (var10_11 == null) {
                        this.k = var10_11 = this.G0(var3_3);
                        if (var10_11 == null) {
                            return;
                        }
                    }
                    var7_8 = var8_9.getChildAt(var1_1);
                    var6_6 = var7_8.getLeft();
                    var1_1 = var7_8.getWidth();
                    var6_6 += (var1_1 /= 2);
                    var1_1 = var10_11.getWidth();
                }
                {
                    var1_1 = var8_9.getWidth();
                    var5_5 = var10_11.getWidth();
                    var1_1 -= var5_5;
                }
                {
                    var1_1 = RangesKt.f(var1_1, 0);
                    if ((var6_6 -= (var1_1 /= 2)) < 0) {
                        var6_6 = 0;
                        var3_3 = null;
                    } else if (var6_6 > var1_1) {
                        var6_6 = var1_1;
                    }
                    if (var2_2) {
                        var10_11.smoothScrollTo(var6_6, 0);
                    } else {
                        var10_11.scrollTo(var6_6, 0);
                    }
                    var7_8 = Unit.a;
                    var7_8 = Result.constructor-impl(var7_8);
                    break block19;
                }
            }
            var11_12 = Result.Companion;
            var7_8 = Result.constructor-impl(ResultKt.a(var7_7));
        }
        var7_8 = Result.exceptionOrNull-impl(var7_8);
        if (var7_8 == null) return;
        var3_3 = lg.a.a;
        var7_8 = var7_8.getMessage();
        var11_12 = new StringBuilder();
        var11_12.append("scrollTopTabToPosition: failed to scroll top tab, ");
        var11_12.append((String)var7_8);
        var8_9 = var11_12.toString();
        var12_13 = 4;
        var4_4 = "HomeFragment";
        var9_10 = 0;
        var10_11 = null;
        a$a.f((a$a)var3_3, var4_4, (String)var8_9, false, var12_13, null);
    }

    public static /* synthetic */ void e0(HomeFragment homeFragment) {
        HomeFragment.t1(homeFragment);
    }

    private final void e1() {
        int n8 = this.j;
        Object object = (gl.r)this.getMViewBinding();
        if (object != null && (object = ((gl.r)object).b()) != null) {
            r r8 = new r(this, n8);
            long l8 = 1000L;
            ((View)object).postDelayed(r8, l8);
        }
    }

    public static /* synthetic */ void f0(HomeFragment homeFragment, View view) {
        HomeFragment.h1(homeFragment, view);
    }

    private static final void f1(HomeFragment homeFragment, int n8) {
        boolean bl = homeFragment.isAdded();
        if (bl) {
            Object object = (gl.r)homeFragment.getMViewBinding();
            if (object != null && (object = ((gl.r)object).k) != null) {
                ((MagicIndicator)object).onPageSelected(n8);
            }
            if ((object = (gl.r)homeFragment.getMViewBinding()) != null && (object = ((gl.r)object).s) != null) {
                ((ViewPager2)object).setCurrentItem(n8, false);
            }
            homeFragment.i = false;
            homeFragment.b = n8;
            homeFragment.D0(false);
        }
    }

    public static /* synthetic */ Unit g0(HomeFragment homeFragment, ak.n n8) {
        return HomeFragment.Q0(homeFragment, n8);
    }

    private final void g1() {
        View.OnClickListener onClickListener;
        this.X0();
        this.k1();
        Object object = (gl.r)this.getMViewBinding();
        if (object != null && (object = ((gl.r)object).e) != null) {
            onClickListener = new l(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (gl.r)this.getMViewBinding()) != null && (object = ((gl.r)object).b) != null) {
            onClickListener = new m(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    public static /* synthetic */ void h0(HomeFragment homeFragment, int n8) {
        HomeFragment.f1(homeFragment, n8);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void h1(HomeFragment object, View hashMap) {
        String string2;
        Object object2;
        String string3;
        Object object3;
        block8: {
            Throwable throwable2;
            block7: {
                int n8;
                block6: {
                    block5: {
                        hashMap = com.transsion.baselib.helper.a.a;
                        object3 = ((HomeFragment)object).J0();
                        string3 = "home_top_tab_more_menu";
                        ((a)((Object)hashMap)).n((String)object3, string3);
                        object2 = lg.a.a;
                        int n9 = 4;
                        string2 = "HomeFragment";
                        String string4 = "Menu button clicked, showing category discover dialog";
                        a$a.f((a$a)object2, string2, string4, false, n9, null);
                        try {
                            hashMap = Result.Companion;
                            hashMap = CategoryDiscoverDialog.f;
                            hashMap = ((CategoryDiscoverDialog$b)((Object)hashMap)).a();
                            object3 = ((HomeFragment)object).a;
                            if (object3 == null) break block5;
                            object3 = ((AppTab)object3).getHomeTabs();
                            break block6;
                        }
                        catch (Throwable throwable2) {
                            break block7;
                        }
                    }
                    n8 = 0;
                    object3 = null;
                }
                ((CategoryDiscoverDialog)((Object)hashMap)).s0((List)object3);
                object3 = ((BaseFragment)object).getMViewBinding();
                object3 = (gl.r)object3;
                if (object3 != null && (object3 = ((gl.r)object3).s) != null) {
                    n8 = ((ViewPager2)object3).getCurrentItem();
                } else {
                    n8 = 0;
                    object3 = null;
                }
                ((CategoryDiscoverDialog)((Object)hashMap)).r0(n8);
                object3 = new g((HomeFragment)object);
                ((CategoryDiscoverDialog)((Object)hashMap)).q0((Function1)object3);
                object3 = "category_discover";
                ((BaseDialog)((Object)hashMap)).l0((Fragment)object, (String)object3);
                hashMap = new HashMap<Object, String>();
                object3 = "dialog_name";
                string3 = "home_switch_tab";
                hashMap.put(object3, string3);
                object3 = hj.i.a;
                object = ((HomeFragment)object).J0();
                string3 = "dialog_show";
                ((hj.i)object3).s((String)object, string3, hashMap);
                object = Unit.a;
                object = Result.constructor-impl(object);
                break block8;
            }
            hashMap = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            object3 = lg.a.a;
            object = ((Throwable)object).getMessage();
            hashMap = new HashMap<Object, String>();
            ((StringBuilder)((Object)hashMap)).append("Failed to show category discover dialog: ");
            ((StringBuilder)((Object)hashMap)).append((String)object);
            object2 = ((StringBuilder)((Object)hashMap)).toString();
            int n10 = 4;
            string3 = "HomeFragment";
            string2 = null;
            a$a.f((a$a)object3, string3, (String)object2, false, n10, null);
        }
    }

    public static /* synthetic */ void i0(HomeFragment homeFragment) {
        HomeFragment.P0(homeFragment);
    }

    private static final Unit i1(HomeFragment homeFragment, HomeTabItem homeTabItem) {
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Selected category: ");
        stringBuilder.append(homeTabItem);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "HomeFragment", string2, false, 4, null);
        homeFragment.M0(homeTabItem);
        return Unit.a;
    }

    private final void initViewPager() {
        a$a a$a = lg.a.a;
        int n8 = 4;
        Object object = "HomeFragment";
        String string2 = "initViewPager";
        Object object2 = a$a;
        a$a.f(a$a, (String)object, string2, false, n8, null);
        int n9 = this.isAdded();
        if (n9 == 0) {
            return;
        }
        object2 = (gl.r)this.getMViewBinding();
        if (object2 != null && (object2 = ((gl.r)object2).s) != null) {
            object = ak.o.a;
            boolean bl = ((ak.o)object).i() ^ true;
            ((ViewPager2)object2).setUserInputEnabled(bl);
        }
        n9 = this.getChildFragmentManager().y0().size();
        object = new StringBuilder();
        ((StringBuilder)object).append("initViewPager fragment count ");
        ((StringBuilder)object).append(n9);
        string2 = ((StringBuilder)object).toString();
        n8 = 4;
        object = "HomeFragment";
        object2 = a$a;
        a$a.f(a$a, (String)object, string2, false, n8, null);
        object2 = (gl.r)this.getMViewBinding();
        if (object2 != null && (object2 = ((gl.r)object2).s) != null) {
            object = new HomeFragment$d(this);
            ((ViewPager2)object2).setAdapter((RecyclerView$Adapter)object);
        }
        this.B0();
        AppStartReport.a.l("home_vp_ready");
    }

    public static /* synthetic */ void j0(HomeFragment homeFragment, AppTab appTab) {
        HomeFragment.U0(homeFragment, appTab);
    }

    private static final void j1(HomeFragment object, View linkedHashMap) {
        ((HomeFragment)object).q1();
        linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("module_name", "grade_select");
        a a9 = com.transsion.baselib.helper.a.a;
        object = ((HomeFragment)object).J0();
        a9.i((String)object, linkedHashMap);
    }

    public static /* synthetic */ Unit k0(HomeFragment homeFragment, AppTab appTab) {
        return HomeFragment.S0(homeFragment, appTab);
    }

    private final void k1() {
        HomeFragment$f homeFragment$f = new HomeFragment$f(this);
        this.setNetListener(homeFragment$f);
    }

    public static /* synthetic */ Unit l0(HomeFragment homeFragment, HomePreferencesConfig homePreferencesConfig) {
        return HomeFragment.p1(homeFragment, homePreferencesConfig);
    }

    private final void l1() {
        Object object = (gl.r)this.getMViewBinding();
        if (object != null && (object = ((gl.r)object).k) != null) {
            if ((object = ((MagicIndicator)object).getNavigator()) == null) {
                return;
            }
            this.k = object = this.G0(object);
            if (object != null) {
                int n8;
                this.l = n8 = ((View)object).getScrollX();
                this.m = n8 = this.b;
                h h9 = new h((HorizontalScrollView)object, this);
                object = ((View)object).getViewTreeObserver();
                ((ViewTreeObserver)object).addOnScrollChangedListener(h9);
            } else {
                a$a a$a = lg.a.a;
                int n9 = 4;
                String string2 = "HomeFragment";
                String string3 = "setupTopTabScrollListener: scrollView is null, cannot setup scroll listener";
                a$a.f(a$a, string2, string3, false, n9, null);
            }
        }
    }

    public static /* synthetic */ Unit m0(HomeFragment homeFragment, HomeTabItem homeTabItem) {
        return HomeFragment.i1(homeFragment, homeTabItem);
    }

    private static final void m1(HorizontalScrollView horizontalScrollView, HomeFragment homeFragment) {
        int n8 = horizontalScrollView.getScrollX();
        homeFragment.O0(n8);
    }

    public static /* synthetic */ Unit n0(HomeFragment homeFragment, HomePreferencesConfig homePreferencesConfig) {
        return HomeFragment.W0(homeFragment, homePreferencesConfig);
    }

    private final void n1(HomePreferencesConfig object) {
        boolean bl;
        Object object2 = this.getActivity();
        boolean bl2 = true;
        if (object2 != null && (bl = ((Activity)object2).isDestroyed()) == bl2 || (object2 = this.getActivity()) != null && (bl = ((Activity)object2).isFinishing()) == bl2) {
            return;
        }
        object2 = Result.Companion;
        object2 = HomePreferencesEnterPopDialog.g;
        object2 = ((HomePreferencesEnterPopDialog$a)object2).a();
        ((HomePreferencesEnterPopDialog)object2).t0((HomePreferencesConfig)object);
        Object object3 = rl.c.a;
        ((rl.c)object3).n((HomePreferencesConfig)object);
        object3 = this.F0();
        ((HomePreferencesViewModel)object3).D((HomePreferencesConfig)object);
        object3 = new n(this, (HomePreferencesConfig)object);
        ((HomePreferencesEnterPopDialog)object2).u0((Function1)object3);
        object3 = new o(this, (HomePreferencesConfig)object);
        ((HomePreferencesEnterPopDialog)object2).v0((Function0)object3);
        object = "HomePreferencesEnterPopDialog";
        ((BaseDialog)object2).l0(this, (String)object);
        object = Unit.a;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            object2 = lg.a.a;
            object = ((Throwable)object).getMessage();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("showEnterPopDialog error: ");
            ((StringBuilder)object3).append((String)object);
            String string2 = ((StringBuilder)object3).toString();
            int n8 = 4;
            object3 = "HomeFragment";
            a$a.l((a$a)object2, (String)object3, string2, false, n8, null);
        }
    }

    public static /* synthetic */ Unit o0(HomeFragment homeFragment, HomePreferencesConfig homePreferencesConfig, List list2) {
        return HomeFragment.o1(homeFragment, homePreferencesConfig, list2);
    }

    private static final Unit o1(HomeFragment homeFragment, HomePreferencesConfig homePreferencesConfig, List list2) {
        Intrinsics.h(list2, "selected");
        homeFragment.F0().B(homePreferencesConfig);
        homeFragment.F0().L(homePreferencesConfig, list2);
        rl.c.a.m(homePreferencesConfig, list2);
        return Unit.a;
    }

    public static /* synthetic */ Unit p0(HomeFragment homeFragment, GradeItem gradeItem) {
        return HomeFragment.r1(homeFragment, gradeItem);
    }

    private static final Unit p1(HomeFragment homeFragment, HomePreferencesConfig homePreferencesConfig) {
        homeFragment.F0().C(homePreferencesConfig);
        rl.c.a.o(homePreferencesConfig);
        return Unit.a;
    }

    public static /* synthetic */ void q0(HomeFragment homeFragment) {
        HomeFragment.C0(homeFragment);
    }

    private final void q1() {
        Object object = this.getActivity();
        if (object != null) {
            boolean bl = ((Activity)object).isDestroyed();
            if (bl || (bl = ((Activity)object).isFinishing())) {
                object = null;
            }
            if (object != null) {
                GradeSelectDialog gradeSelectDialog = new GradeSelectDialog();
                Object object2 = this.a;
                if (object2 == null || (object2 = ((AppTab)object2).getHomeGradeList()) == null) {
                    object2 = new ArrayList();
                }
                String string2 = this.J0();
                gradeSelectDialog.x0((List)object2, string2);
                object2 = ak.o.a.e();
                gradeSelectDialog.z0((String)object2);
                object2 = new d(this);
                gradeSelectDialog.y0((Function1)object2);
                object = ((FragmentActivity)object).getSupportFragmentManager();
                Intrinsics.g(object, "getSupportFragmentManager(...)");
                object2 = "GradeSelectDialog";
                gradeSelectDialog.show((FragmentManager)object, (String)object2);
            }
        }
    }

    public static final /* synthetic */ AppTab r0(HomeFragment homeFragment) {
        return homeFragment.a;
    }

    private static final Unit r1(HomeFragment homeFragment, GradeItem object) {
        Object object2;
        String string2;
        Object object3 = "";
        if (object == null || (string2 = ((GradeItem)object).getName()) == null) {
            string2 = object3;
        }
        if (object == null || (object2 = ((GradeItem)object).getGrade()) == null) {
            object2 = object3;
        }
        Object object4 = ak.o.a;
        ((ak.o)object4).m(string2);
        ((ak.o)object4).l((String)object2);
        object4 = rl.e.a;
        Object object5 = ((rl.e)object4).b();
        String string3 = "selected_grade_name";
        ((MMKV)object5).putString(string3, string2);
        object4 = ((rl.e)object4).b();
        object5 = "selected_grade";
        ((MMKV)object4).putString((String)object5, (String)object2);
        object2 = (gl.r)homeFragment.getMViewBinding();
        if (object2 != null && (object2 = ((gl.r)object2).o) != null) {
            if (object != null && (object4 = ((GradeItem)object).getName()) != null) {
                object3 = object4;
            }
            ((TextView)object2).setText((CharSequence)object3);
        }
        object4 = lg.a.a;
        object = object != null ? ((GradeItem)object).getName() : null;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("Grade selected: ");
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append(", saved: ");
        ((StringBuilder)object3).append(string2);
        string3 = ((StringBuilder)object3).toString();
        a$a.f((a$a)object4, "HomeFragment", string3, false, 4, null);
        homeFragment.a1();
        return Unit.a;
    }

    public static final /* synthetic */ Fragment s0(HomeFragment homeFragment, int n8) {
        return homeFragment.E0(n8);
    }

    private final void s1(String object) {
        boolean bl;
        int n8 = 0;
        Object object2 = null;
        if (object != null && (object = StringsKt.m1((String)object)) != null) {
            bl = (Boolean)object;
        } else {
            bl = false;
            object = null;
        }
        Object object3 = (gl.r)this.getMViewBinding();
        if (object3 != null && (object3 = ((gl.r)object3).b) != null) {
            if (!bl) {
                n8 = 8;
            }
            ((View)object3).setVisibility(n8);
        }
        a$a a$a = lg.a.a;
        object2 = new StringBuilder();
        object3 = "Menu button visibility: ";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(bl);
        String string2 = ((StringBuilder)object2).toString();
        int n9 = 4;
        String string3 = "HomeFragment";
        a$a.f(a$a, string3, string2, false, n9, null);
        if (bl && (object = (gl.r)this.getMViewBinding()) != null && (object = ((gl.r)object).b) != null) {
            object2 = new e(this);
            ((View)object).post((Runnable)object2);
        }
    }

    public static final /* synthetic */ HomeSearchViewManager t0(HomeFragment homeFragment) {
        return homeFragment.g;
    }

    private static final void t1(HomeFragment object) {
        a a9 = com.transsion.baselib.helper.a.a;
        object = ((HomeFragment)object).J0();
        List list2 = CollectionsKt.e("home_top_tab_more_menu");
        a9.m((String)object, list2, false);
    }

    public static final /* synthetic */ int u0(HomeFragment homeFragment) {
        return homeFragment.b;
    }

    public static final /* synthetic */ boolean v0(HomeFragment homeFragment) {
        return homeFragment.i;
    }

    public static final /* synthetic */ void w0(HomeFragment homeFragment, int n8, boolean bl) {
        homeFragment.d1(n8, bl);
    }

    private final boolean w1() {
        Object object;
        int n8 = this.e;
        if (n8) {
            return false;
        }
        n8 = this.isAdded();
        if (n8 && (object = this.getMViewBinding()) != null) {
            object = this.a;
            if (object != null && (object = ((AppTab)object).getHomeTabs()) != null) {
                n8 = object.size();
            } else {
                n8 = 0;
                object = null;
            }
            if (n8 <= 0) {
                a$a a$a = lg.a.a;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("tryLazyInitViewPager skip, tabSize=");
                stringBuilder.append(n8);
                String string2 = stringBuilder.toString();
                a$a.f(a$a, "HomeFragment", string2, false, 4, null);
                return false;
            }
            a$a a$a = lg.a.a;
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "tryLazyInitViewPager initViewPager tabSize=";
            stringBuilder.append(string3);
            stringBuilder.append(n8);
            String string4 = stringBuilder.toString();
            int n9 = 4;
            String string5 = "HomeFragment";
            a$a.f(a$a, string5, string4, false, n9, null);
            this.initViewPager();
            n8 = this.isAdded() ? 1 : 0;
            if (!n8) {
                return false;
            }
            this.e = n8 = 1;
            a$a.f(a$a, "HomeFragment", "tryLazyInitViewPager done", false, 4, null);
            return n8 != 0;
        }
        a$a.f(lg.a.a, "HomeFragment", "tryLazyInitViewPager skip, not attached", false, 4, null);
        return false;
    }

    public static final /* synthetic */ void x0(HomeFragment homeFragment, boolean bl) {
        homeFragment.i = bl;
    }

    public static final /* synthetic */ void y0(HomeFragment homeFragment, int n8) {
        homeFragment.j = n8;
    }

    private final void y1() {
        int n8;
        Object object = sm.f.c.a();
        boolean bl = true;
        if ((object = ((sm.f)object).c("home_tab_menu_show", bl)) != null) {
            object = ((ConfigBean)object).getValue();
        } else {
            n8 = 0;
            object = null;
        }
        this.s1((String)object);
        if (object == null || (n8 = object.length()) == 0) {
            LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
            HomeFragment$updateMenuButtonVisibility$1 homeFragment$updateMenuButtonVisibility$1 = new HomeFragment$updateMenuButtonVisibility$1(this, null);
            int n9 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, homeFragment$updateMenuButtonVisibility$1, n9, null);
        }
    }

    public static final /* synthetic */ void z0(HomeFragment homeFragment, int n8) {
        homeFragment.b = n8;
    }

    private final void z1(AppTab appTab) {
        block15: {
            boolean bl;
            Object object;
            block16: {
                Object object2;
                int n8;
                if (appTab == null) break block15;
                object = appTab.getHomeTabs();
                int n9 = 0;
                Object object3 = null;
                if (object != null) {
                    n8 = object.size();
                } else {
                    n8 = 0;
                    object = null;
                }
                if (n8 <= 0) break block15;
                object = appTab.getVersion();
                n8 = Intrinsics.c(object, object2 = (object2 = this.a) != null ? ((AppTab)object2).getVersion() : null) ? 1 : 0;
                if (n8 == 0) break block16;
                object = appTab.getHomeTabs();
                if (object != null && (object = (HomeTabItem)object.get(0)) != null) {
                    object = ((HomeTabItem)object).getName();
                } else {
                    n8 = 0;
                    object = null;
                }
                object2 = this.a;
                if (object2 != null && (object2 = ((AppTab)object2).getHomeTabs()) != null && (object3 = (HomeTabItem)object2.get(0)) != null) {
                    object3 = ((HomeTabItem)object3).getName();
                } else {
                    n9 = 0;
                    object3 = null;
                }
                n8 = Intrinsics.c(object, object3) ? 1 : 0;
                if (n8 == 0) break block16;
                object = appTab.getHomeTabs();
                if (object != null) {
                    n8 = object.size();
                    object = n8;
                } else {
                    n8 = 0;
                    object = null;
                }
                object3 = this.a;
                if (object3 != null && (object3 = ((AppTab)object3).getHomeTabs()) != null) {
                    n9 = object3.size();
                    object3 = n9;
                } else {
                    n9 = 0;
                    object3 = null;
                }
                n8 = Intrinsics.c(object, object3) ? 1 : 0;
                if (n8 != 0) break block15;
            }
            this.a = appTab;
            this.c = null;
            object = this.g;
            if (object != null) {
                ((HomeSearchViewManager)object).O(appTab);
            }
            if (bl = this.e) {
                this.c = null;
                this.initViewPager();
            }
        }
    }

    public final void D0(boolean bl) {
        Object object = this.getActivity();
        boolean bl2 = object instanceof BaseActivity;
        object = bl2 ? (BaseActivity)object : null;
        if (object != null) {
            bl2 = true;
            ((BaseActivity)object).changeStatusFontColor(bl, bl2);
        }
        if ((object = this.g) != null) {
            ((HomeSearchViewManager)object).l(bl);
        }
    }

    public final int I0() {
        return this.b;
    }

    public final String J0() {
        int n8;
        Object object = this.a;
        object = object != null ? ((AppTab)object).getHomeTabs() : null;
        int n9 = this.b;
        Object object2 = "";
        if (n9 >= 0 && n9 < (n8 = object != null ? object.size() : 0) && object != null && (object = (HomeTabItem)object.get(n9 = this.b)) != null && (object = ((HomeTabItem)object).getTabCode()) != null) {
            object2 = object;
        }
        return object2;
    }

    public gl.r K0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = gl.r.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public final boolean Y0() {
        boolean bl;
        Object object = this.getChildFragmentManager();
        int n8 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "f";
        stringBuilder.append(string2);
        stringBuilder.append(n8);
        String string3 = stringBuilder.toString();
        object = ((FragmentManager)object).k0(string3);
        n8 = object instanceof WebFragmentV2;
        if (n8 != 0 && (bl = ((WebFragmentV2)(object = (WebFragmentV2)object)).u1())) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public final void b1(String string2, boolean bl) {
        Intrinsics.h(string2, "pageTabName");
        List list2 = this.L0();
        com.transsion.baselib.helper.a.a.m(string2, list2, bl);
    }

    public final void c1() {
        Object object = this.getChildFragmentManager();
        int n8 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "f";
        stringBuilder.append(string2);
        stringBuilder.append(n8);
        String string3 = stringBuilder.toString();
        object = ((FragmentManager)object).k0(string3);
        n8 = object instanceof BaseHomeSubFragment;
        if (n8 != 0) {
            object = (BaseHomeSubFragment)object;
            ((BaseHomeSubFragment)object).p0();
        }
    }

    public void initData(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        DownloadSDCardUtil.a.c();
        ox.b.a.c().d();
        object = null;
        object2 = new Object[]{};
        Object object3 = IMemberApi.class;
        object2 = (IMemberApi)TheRouter.d(object3, (Object[])object2);
        if (object2 != null) {
            object2.p();
        }
        object2 = IRewardsCenterApi.class;
        object = new Object[]{};
        if ((object = (IRewardsCenterApi)TheRouter.d((Class)object2, (Object[])object)) != null) {
            object.b();
        }
        b b9 = new b(this);
        object3 = object = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object3 = (FlowEventBus)object;
        String string2 = ak.n.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        ((FlowEventBus)object3).observeEvent(this, string2, lifecycle$State, a22, false, b9);
    }

    public void initView(View object, Bundle object2) {
        int n8;
        int n9;
        Object object3 = "view";
        Intrinsics.h(object, (String)object3);
        v.a(this);
        this.h = object2;
        this.R0();
        this.g1();
        object = (gl.r)this.getMViewBinding();
        if (object != null) {
            this.g = object2 = new HomeSearchViewManager((gl.r)object, this);
            object = this.a;
            ((HomeSearchViewManager)object2).C((AppTab)object);
        }
        object = rl.e.a;
        object2 = ((rl.e)object).b();
        object3 = "selected_grade_name";
        Object object4 = "All";
        if ((object2 = ((MMKV)object2).getString((String)object3, (String)object4)) != null && (n9 = object2.length()) != 0) {
            object3 = ak.o.a;
            ((ak.o)object3).m((String)object2);
        }
        object = ((rl.e)object).b();
        object2 = "selected_grade";
        object3 = "UN_GRADE";
        if ((object = ((MMKV)object).getString((String)object2, (String)object3)) != null && (n8 = object.length()) != 0) {
            object2 = ak.o.a;
            ((ak.o)object2).l((String)object);
        }
        this.x1();
        object = AppStartReport.a;
        object2 = "home_init_view";
        ((AppStartReport)object).l((String)object2);
        int n10 = Build.VERSION.SDK_INT;
        n8 = 23;
        if (n10 <= n8 && (object = (gl.r)this.getMViewBinding()) != null && (object = ((gl.r)object).n) != null) {
            n8 = 8;
            ((View)object).setVisibility(n8);
        }
        if ((n10 = (int)(((ak.o)(object = ak.o.a)).i() ? 1 : 0)) == 0) {
            this.F0().A();
            object = this.F0().x();
            object2 = this.getViewLifecycleOwner();
            object3 = new j(this);
            object4 = new HomeFragment$e((Function1)object3);
            ((LiveData)object).j((u)object2, (c0)object4);
            object = this.F0().s();
            object2 = this.getViewLifecycleOwner();
            object3 = new k(this);
            object4 = new HomeFragment$e((Function1)object3);
            ((LiveData)object).j((u)object2, (c0)object4);
        }
    }

    public void lazyLoadData() {
        this.f = true;
        this.w1();
    }

    public void logPause() {
        super.logPause();
        long l8 = this.o;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 != false) {
            l8 = SystemClock.elapsedRealtime();
            l9 = this.o;
            com.transsion.baselib.report.e e9 = com.transsion.baselib.report.e.a;
            Long l11 = l8 -= l9;
            Context context = this.getContext();
            String string2 = "home";
            e9.n(string2, l11, context);
        }
    }

    public void logResume() {
        long l8;
        super.logResume();
        this.o = l8 = SystemClock.elapsedRealtime();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void newIntent(Intent object) {
        Exception exception2;
        block8: {
            block5: {
                int n8;
                String string2;
                int n9;
                block7: {
                    block6: {
                        super.newIntent((Intent)object);
                        try {
                            n9 = this.isAdded();
                            if (n9 == 0) break block5;
                            if (object == null) break block6;
                            string2 = "topTab";
                            if ((string2 = ((Intent)object).getStringExtra(string2)) != null) break block7;
                        }
                        catch (Exception exception2) {
                            break block8;
                        }
                    }
                    string2 = "Trending";
                }
                int n10 = -1;
                if (object != null) {
                    String string3 = "secondTabIndex";
                    n10 = ((Intent)object).getIntExtra(string3, n10);
                }
                this.b = n8 = this.H0(string2, n10);
                object = this.getMViewBinding();
                if ((object = (gl.r)object) == null) return;
                object = ((gl.r)object).s;
                if (object == null) return;
                n9 = this.b;
                ((ViewPager2)object).setCurrentItem(n9);
                return;
            }
            if (object != null) {
                object = ((Intent)object).getExtras();
            } else {
                boolean bl = false;
                object = null;
            }
            this.setArguments((Bundle)object);
            return;
        }
        a$a a$a = lg.a.a;
        String string4 = exception2.getMessage();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("error= ");
        charSequence.append(string4);
        String string5 = charSequence.toString();
        int n11 = 4;
        charSequence = "HomeFragment";
        a$a.f(a$a, (String)charSequence, string5, false, n11, null);
    }

    public void onDestroy() {
        super.onDestroy();
        DownloadSDCardUtil.a.e();
        PreloadTrendingData.n.a().D().p(this);
        HomeSearchViewManager homeSearchViewManager = this.g;
        if (homeSearchViewManager != null) {
            homeSearchViewManager.L();
        }
        if ((homeSearchViewManager = this.g) != null) {
            homeSearchViewManager.n();
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.c = null;
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
                HomeSearchViewManager homeSearchViewManager = this.g;
                if (homeSearchViewManager != null) {
                    homeSearchViewManager.L();
                }
            } else {
                this.logResume();
                HomeSearchViewManager homeSearchViewManager = this.g;
                if (homeSearchViewManager != null) {
                    boolean bl3 = true;
                    homeSearchViewManager.M(bl3);
                }
                if ((homeSearchViewManager = this.g) != null) {
                    homeSearchViewManager.G();
                }
            }
        }
        com.transsion.baseui.activity.k.h(null, this, bl, null, 9, null);
    }

    public void onPause() {
        super.onPause();
        boolean bl = false;
        com.transsion.baseui.activity.k.l(null, this, null, 5, null);
        Object object = lg.a.a;
        int n8 = this.getChildFragmentManager().y0().size();
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "onPause fragment count ";
        stringBuilder.append(string2);
        stringBuilder.append(n8);
        String string3 = stringBuilder.toString();
        boolean bl2 = true;
        ((a$a)object).d(string3, bl2);
        object = this.g;
        if (object != null) {
            ((HomeSearchViewManager)object).L();
        }
        if (bl = this.i) {
            this.e1();
        }
    }

    public void onResume() {
        int n8;
        int n9;
        Object object;
        super.onResume();
        boolean bl2 = this.isVisible();
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "visible=";
        stringBuilder.append(string2);
        stringBuilder.append(bl2);
        stringBuilder.append(" fragment:");
        stringBuilder.append(this);
        Object object2 = stringBuilder.toString();
        stringBuilder = null;
        int n10 = 1;
        com.transsion.baseui.activity.k.p(null, this, (String)object2, n10, null);
        object2 = this.g;
        if (object2 != null) {
            ((HomeSearchViewManager)object2).M(n10 != 0);
        }
        if ((object2 = this.h) != null) {
            object = "saved_search_color";
            n9 = 2;
            int n11 = ((BaseBundle)object2).getInt((String)object, n9);
            object2 = n11;
        } else {
            boolean bl = false;
            object2 = null;
        }
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == 0 || object2 != null && (n8 = ((Integer)object2).intValue()) == n10) {
            object = this.getChildFragmentManager();
            n9 = this.b;
            StringBuilder stringBuilder2 = new StringBuilder();
            String string3 = "f";
            stringBuilder2.append(string3);
            stringBuilder2.append(n9);
            String string4 = stringBuilder2.toString();
            object = ((FragmentManager)object).k0(string4);
            n9 = object instanceof BaseHomeSubFragment;
            stringBuilder2 = null;
            if (n9 != 0) {
                int n12;
                object = (BaseHomeSubFragment)object;
                if (object2 == null || (n12 = ((Integer)object2).intValue()) != n10) {
                    n10 = 0;
                    string2 = null;
                }
                ((BaseHomeSubFragment)object).b0(n10 != 0);
            } else {
                int n13;
                if (object2 == null || (n13 = ((Integer)object2).intValue()) != n10) {
                    n10 = 0;
                    string2 = null;
                }
                this.D0(n10 != 0);
            }
            this.h = null;
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        boolean bl;
        boolean bl2;
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        int n8 = this.b;
        bundle.putInt("current_tab", n8);
        HomeSearchViewManager homeSearchViewManager = this.g;
        n8 = 0;
        if (homeSearchViewManager != null && (bl2 = homeSearchViewManager.D()) == (bl = true)) {
            n8 = bl ? 1 : 0;
        }
        bundle.putInt("saved_search_color", n8);
    }

    public final void u1(String string2, int n8) {
        String string3 = "tabCode";
        Intrinsics.h(string2, string3);
        int n9 = this.H0(string2, n8);
        Object object = (gl.r)this.getMViewBinding();
        if (object != null && (object = ((gl.r)object).s) != null) {
            string3 = null;
            ((ViewPager2)object).setCurrentItem(n9, false);
        }
    }

    public final void v1() {
        Object object = this.c;
        int n8 = object instanceof TrendingFragment;
        if (n8 != 0) {
            String string2 = "null cannot be cast to non-null type com.transsion.home.fragment.tab.TrendingFragment";
            Intrinsics.f(object, string2);
            object = (TrendingFragment)object;
            ((TrendingFragment)object).h2();
        } else {
            n8 = object instanceof TrendingUGCFragment;
            if (n8 != 0) {
                String string3 = "null cannot be cast to non-null type com.transsion.home.fragment.tab.TrendingUGCFragment";
                Intrinsics.f(object, string3);
                object = (TrendingUGCFragment)object;
                ((TrendingUGCFragment)object).t1();
            }
        }
        object = (gl.r)this.getMViewBinding();
        if (object != null && (object = ((gl.r)object).s) != null) {
            n8 = t;
            ((ViewPager2)object).setCurrentItem(n8, false);
        }
    }

    public final void x1() {
        int n8;
        Object object = this.a;
        boolean bl = false;
        Object object2 = null;
        if (object != null && (object = ((AppTab)object).getHomeTabs()) != null) {
            int n9 = this.b;
            object = (HomeTabItem)CollectionsKt.l0((List)object, n9);
        } else {
            n8 = 0;
            object = null;
        }
        Object object3 = HomeTabId.Companion;
        if (object != null) {
            object2 = ((HomeTabItem)object).getTabId();
        }
        n8 = 0;
        object = null;
        bl = ((HomeTabId$a)object3).h((Integer)object2, false);
        object3 = ak.o.a;
        boolean bl2 = ((ak.o)object3).i();
        if (bl2 && bl) {
            bl = true;
        } else {
            bl = false;
            object2 = null;
        }
        Object object4 = (gl.r)this.getMViewBinding();
        int n10 = 8;
        if (object4 != null && (object4 = ((gl.r)object4).e) != null) {
            int n11 = bl ? 0 : n10;
            ((View)object4).setVisibility(n11);
        }
        if ((object4 = (gl.r)this.getMViewBinding()) != null && (object4 = ((gl.r)object4).g) != null) {
            if (bl) {
                n8 = n10;
            }
            ((View)object4).setVisibility(n8);
        }
        if (bl && (object = (gl.r)this.getMViewBinding()) != null && (object = ((gl.r)object).o) != null) {
            object2 = ((ak.o)object3).f();
            ((TextView)object).setText((CharSequence)object2);
        }
    }
}

