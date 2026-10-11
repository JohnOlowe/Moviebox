/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.fragment;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.b0;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.NoNetworkBigView;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.transsion.base.report.athena.ClickType;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.fragment.LazyFragment;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.home.R$drawable;
import com.transsion.home.R$layout;
import com.transsion.home.R$string;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.tv.TVChannelHomeViewModel;
import com.transsion.home.tv.TvCountrySelectDialog;
import com.transsion.home.tv.TvCountrySelectDialog$a;
import com.transsion.home.tv.bean.CountryItem;
import com.transsion.home.tv.bean.ImageInfo;
import com.transsion.home.tv.bean.StreamItem;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.home.tv.bean.TvChannelLoadMoreResult;
import com.transsion.home.tv.bean.TvChannelRefreshResult;
import com.transsion.home.tv.fragment.TVChannelHomeFragment$a;
import com.transsion.home.tv.fragment.TVChannelHomeFragment$b;
import com.transsion.home.tv.fragment.TVChannelHomeFragment$c;
import com.transsion.home.tv.fragment.TVChannelHomeFragment$special$$inlined$viewModels$default$1;
import com.transsion.home.tv.fragment.TVChannelHomeFragment$special$$inlined$viewModels$default$2;
import com.transsion.home.tv.fragment.TVChannelHomeFragment$special$$inlined$viewModels$default$3;
import com.transsion.home.tv.fragment.TVChannelHomeFragment$timeUpdateRunnable$1;
import com.transsion.home.tv.fragment.a;
import com.transsion.home.tv.fragment.b;
import com.transsion.home.tv.fragment.c;
import com.transsion.home.tv.fragment.d;
import com.transsion.home.tv.fragment.e;
import com.transsion.home.tv.fragment.f;
import com.transsion.home.tv.fragment.g;
import com.transsion.home.tv.fragment.h;
import com.transsion.home.tv.fragment.i;
import com.transsion.home.tv.fragment.j;
import com.transsion.home.tv.fragment.k;
import com.transsion.home.tv.fragment.l;
import com.transsion.home.tv.fragment.m;
import ej.f$a;
import ej.f$b;
import gl.a0;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;

public final class TVChannelHomeFragment
extends LazyFragment {
    public static final TVChannelHomeFragment$a k;
    public static final int l;
    private static String m;
    private static final Map n;
    private final Lazy a;
    private com.transsion.home.tv.adapter.f b;
    private hl.b c;
    private final HashSet d;
    private List e;
    private boolean f;
    private String g;
    private long h;
    private final Handler i;
    private final TVChannelHomeFragment$timeUpdateRunnable$1 j;

    static {
        LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<Integer, String>(null);
        k = linkedHashMap;
        l = 8;
        m = "TVChannel";
        linkedHashMap = new LinkedHashMap<Integer, String>();
        Integer n8 = HomeTabId.TVChannel.getValue();
        String string2 = m;
        linkedHashMap.put(n8, string2);
        n8 = HomeTabId.UGC_TVChannel.getValue();
        linkedHashMap.put(n8, "ugc_tv_channel");
        n = linkedHashMap;
    }

    public TVChannelHomeFragment() {
        Object object = new TVChannelHomeFragment$special$$inlined$viewModels$default$1(this);
        Object object2 = Reflection.b(TVChannelHomeViewModel.class);
        TVChannelHomeFragment$special$$inlined$viewModels$default$2 tVChannelHomeFragment$special$$inlined$viewModels$default$2 = new TVChannelHomeFragment$special$$inlined$viewModels$default$2((Function0)object);
        TVChannelHomeFragment$special$$inlined$viewModels$default$3 tVChannelHomeFragment$special$$inlined$viewModels$default$3 = new TVChannelHomeFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.a = object = FragmentViewModelLazyKt.a(this, (KClass)object2, tVChannelHomeFragment$special$$inlined$viewModels$default$2, tVChannelHomeFragment$special$$inlined$viewModels$default$3);
        object = new HashSet();
        this.d = object;
        object = CollectionsKt.l();
        this.e = object;
        this.h = -1;
        object2 = Looper.getMainLooper();
        this.i = object = new Handler((Looper)object2);
        this.j = object = new TVChannelHomeFragment$timeUpdateRunnable$1(this);
    }

    public static final /* synthetic */ String A0() {
        return m;
    }

    public static final /* synthetic */ Handler B0(TVChannelHomeFragment tVChannelHomeFragment) {
        return tVChannelHomeFragment.i;
    }

    public static final /* synthetic */ void C0(String string2) {
        m = string2;
    }

    public static final /* synthetic */ void D0(TVChannelHomeFragment tVChannelHomeFragment) {
        tVChannelHomeFragment.Z0();
    }

    private final TVChannelHomeViewModel F0() {
        return (TVChannelHomeViewModel)this.a.getValue();
    }

    private static final void G0(TVChannelHomeFragment tVChannelHomeFragment, View hashMap) {
        hashMap = new HashMap<String, String>();
        hashMap.put("module_name", "country_select");
        hashMap.put("type", "icon");
        hj.i i8 = hj.i.a;
        String string2 = m;
        ClickType clickType = ClickType.FEATURE;
        i8.q(string2, hashMap, clickType);
        tVChannelHomeFragment.T0();
    }

    private static final void H0(TVChannelHomeFragment tVChannelHomeFragment) {
        tVChannelHomeFragment.F0().x();
    }

    private static final Unit I0(TVChannelHomeFragment tVChannelHomeFragment, TvChannelItem tvChannelItem, int n8) {
        Intrinsics.h(tvChannelItem, "item");
        tVChannelHomeFragment.R0(tvChannelItem, n8);
        return Unit.a;
    }

    private static final Unit J0(TVChannelHomeFragment object, int n8) {
        boolean bl;
        Object object2 = (a0)((PageStatusFragment)object).getMViewBinding();
        Object object3 = null;
        if (object2 != null && (object2 = ((a0)object2).g) != null) {
            object2 = ((RecyclerView)object2).getLayoutManager();
        } else {
            bl = false;
            object2 = null;
        }
        boolean bl2 = object2 instanceof LinearLayoutManager;
        if (bl2) {
            object3 = object2;
            object3 = (LinearLayoutManager)object2;
        }
        if (object3 != null && (object = ((TVChannelHomeFragment)object).c) != null) {
            bl = true;
            ((hl.b)object).h((LinearLayoutManager)object3, n8, bl);
        }
        return Unit.a;
    }

    private static final String K0(TVChannelHomeFragment tVChannelHomeFragment) {
        return tVChannelHomeFragment.F0().n();
    }

    private static final void L0(TVChannelHomeFragment tVChannelHomeFragment) {
        tVChannelHomeFragment.F0().u();
    }

    private static final Unit M0(TVChannelHomeFragment tVChannelHomeFragment, TvChannelRefreshResult object) {
        Object object2 = tVChannelHomeFragment.S0();
        if (object2 == null) {
            return Unit.a;
        }
        object2 = (a0)tVChannelHomeFragment.getMViewBinding();
        if (object2 == null) {
            return Unit.a;
        }
        com.transsion.home.tv.adapter.f f9 = tVChannelHomeFragment.b;
        if (f9 == null) {
            return Unit.a;
        }
        tVChannelHomeFragment.showContentView();
        object2 = ((a0)object2).h;
        int n8 = 0;
        ((SwipeRefreshLayout)object2).setRefreshing(false);
        int n9 = 1;
        if (object == null) {
            int bl;
            object = f9.h0();
            boolean n10 = ((r6.f)object).r();
            if (n10) {
                object = f9.h0();
                ((r6.f)object).v();
            }
            if ((bl = f9.getItemCount()) == 0) {
                n8 = n9;
            }
            tVChannelHomeFragment.Y0(n8 != 0);
            return Unit.a;
        }
        Object object3 = tVChannelHomeFragment.c;
        if (object3 != null) {
            ((hl.b)object3).e();
        }
        object3 = ((TvChannelRefreshResult)object).getList();
        f9.n1((Collection)object3);
        int n10 = tVChannelHomeFragment.f;
        if (n10 != 0) {
            object3 = (a0)tVChannelHomeFragment.getMViewBinding();
            if (object3 != null && (object3 = ((a0)object3).g) != null) {
                ((RecyclerView)object3).scrollToPosition(0);
            }
            tVChannelHomeFragment.f = false;
        }
        if ((n10 = f9.getItemCount()) == 0) {
            n10 = n9;
        } else {
            n10 = 0;
            object3 = null;
        }
        tVChannelHomeFragment.Y0(n10 != 0);
        boolean bl = ((TvChannelRefreshResult)object).getHasMore();
        if (!bl) {
            object = f9.h0();
            f9 = null;
            r6.f.u((r6.f)object, false, n9, null);
        } else {
            object = f9.h0();
            ((r6.f)object).s();
        }
        object = (a0)tVChannelHomeFragment.getMViewBinding();
        if (object != null && (object = ((a0)object).g) != null) {
            object2 = new b(tVChannelHomeFragment);
            ((View)object).post((Runnable)object2);
        }
        return Unit.a;
    }

    private static final void N0(TVChannelHomeFragment object) {
        boolean bl;
        Object object2 = (a0)((PageStatusFragment)object).getMViewBinding();
        Object object3 = null;
        if (object2 != null && (object2 = ((a0)object2).g) != null) {
            object2 = ((RecyclerView)object2).getLayoutManager();
        } else {
            bl = false;
            object2 = null;
        }
        boolean bl2 = object2 instanceof LinearLayoutManager;
        if (bl2) {
            object3 = object2;
            object3 = (LinearLayoutManager)object2;
        }
        if (object3 == null) {
            return;
        }
        object = ((TVChannelHomeFragment)object).c;
        if (object != null) {
            bl = true;
            ((hl.b)object).i((LinearLayoutManager)object3, bl);
        }
    }

    private static final Unit O0(TVChannelHomeFragment object, TvChannelLoadMoreResult object2) {
        int n8;
        Object object3 = super.S0();
        if (object3 == null) {
            return Unit.a;
        }
        object3 = ((TVChannelHomeFragment)object).b;
        if (object3 == null) {
            return Unit.a;
        }
        if (object2 == null) {
            object = ((BaseQuickAdapter)object3).h0();
            boolean bl = ((r6.f)object).r();
            if (bl) {
                object = ((BaseQuickAdapter)object3).h0();
                ((r6.f)object).v();
            }
            return Unit.a;
        }
        Object object4 = ((TvChannelLoadMoreResult)object2).getAppendList();
        ((BaseQuickAdapter)object3).q((Collection)object4);
        object4 = ((BaseQuickAdapter)object3).h0();
        boolean bl = ((r6.f)object4).r();
        if (bl) {
            object4 = ((BaseQuickAdapter)object3).h0();
            ((r6.f)object4).s();
        }
        boolean n82 = ((TvChannelLoadMoreResult)object2).getHasMore();
        bl = true;
        if (!n82) {
            object2 = ((BaseQuickAdapter)object3).h0();
            r6.f.u((r6.f)object2, false, bl ? 1 : 0, null);
        }
        if ((n8 = ((BaseQuickAdapter)object3).getItemCount()) != 0) {
            bl = false;
            object4 = null;
        }
        super.Y0(bl);
        return Unit.a;
    }

    private static final Unit P0(TVChannelHomeFragment object, List object2) {
        Intrinsics.e(object2);
        ((TVChannelHomeFragment)object).e = object2;
        boolean bl = object2.isEmpty();
        if (bl) {
            return Unit.a;
        }
        object2 = ((PageStatusFragment)object).getLogViewConfig();
        if (object2 != null && !(bl = ((hj.b)object2).i())) {
            object2 = ((PageStatusFragment)object).getLogViewConfig();
            if (object2 != null) {
                boolean bl2 = true;
                ((hj.b)object2).k(bl2);
            }
            if ((object2 = ((PageStatusFragment)object).getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
                long l8 = System.currentTimeMillis();
                long l9 = ((TVChannelHomeFragment)object).h;
                object = String.valueOf(l8 -= l9);
                String string2 = "load_duration";
                object = (String)((HashMap)object2).put(string2, object);
            }
        }
        return Unit.a;
    }

    private static final Unit Q0(TVChannelHomeFragment object, CountryItem countryItem) {
        int n8;
        int n9;
        Object object2;
        Object object3 = ((TVChannelHomeFragment)object).S0();
        if (object3 == null) {
            return Unit.a;
        }
        object3 = (a0)((PageStatusFragment)object).getMViewBinding();
        if (object3 == null) {
            return Unit.a;
        }
        Object object4 = ((a0)object3).j;
        String string2 = null;
        if (countryItem != null) {
            object2 = countryItem.getCountryName();
        } else {
            n9 = 0;
            object2 = null;
        }
        String string3 = "";
        if (object2 == null) {
            object2 = string3;
        }
        ((TextView)object4).setText((CharSequence)object2);
        object4 = countryItem != null && (object4 = countryItem.getCountryFlagImage()) != null ? ((ImageInfo)object4).getUrl() : null;
        if (object4 == null) {
            object4 = string3;
        }
        if ((n9 = TextUtils.isEmpty((CharSequence)object4)) != 0) {
            object4 = ((a0)object3).e;
            n9 = R$drawable.ic_tv_country_flag_default;
            ((AppCompatImageView)object4).setImageResource(n9);
        } else {
            object2 = ej.f.a;
            Object object5 = ((a0)object3).b().getContext();
            String string4 = "getContext(...)";
            Intrinsics.g(object5, string4);
            object4 = ((f$a)object2).m((Context)object5).g((String)object4).l((String)object4);
            n9 = R$drawable.ic_tv_country_flag_default;
            object4 = ((f$b)object4).i(n9);
            object2 = ((a0)object3).e;
            object5 = "ivCountryFlag";
            Intrinsics.g(object2, (String)object5);
            ((f$b)object4).d((ImageView)object2);
        }
        if (countryItem != null) {
            string2 = countryItem.getTimezone();
        }
        if (string2 != null && (n8 = string2.length()) != 0) {
            super.W0(string2);
        } else {
            ((TVChannelHomeFragment)object).X0();
            object = ((a0)object3).l;
            ((TextView)object).setText(string3);
        }
        return Unit.a;
    }

    private final void R0(TvChannelItem object, int n8) {
        String string2;
        Object object2;
        Object object3;
        HashMap<String, Object> hashMap;
        FragmentActivity fragmentActivity;
        block7: {
            block6: {
                fragmentActivity = this.S0();
                if (fragmentActivity == null) {
                    return;
                }
                hashMap = new HashMap<String, Object>();
                object3 = ((TvChannelItem)object).getStreams();
                object2 = "";
                if (object3 == null) break block6;
                string2 = null;
                if ((object3 = (StreamItem)object3.get(0)) != null && (object3 = ((StreamItem)object3).getUrl()) != null) break block7;
            }
            object3 = object2;
        }
        string2 = "content_id";
        hashMap.put(string2, object3);
        object3 = ((TvChannelItem)object).getTitle();
        if (object3 != null) {
            object2 = object3;
        }
        hashMap.put("opt_title", object2);
        Object object4 = String.valueOf(n8);
        hashMap.put("position", object4);
        object4 = hj.i.a;
        object3 = m;
        object2 = ClickType.CONTENT;
        ((hj.i)object4).q((String)object3, hashMap, (ClickType)((Object)object2));
        object4 = ((TvChannelItem)object).getChannelId();
        n8 = TextUtils.isEmpty((CharSequence)object4) ? 1 : 0;
        if (n8 != 0) {
            uh.b.a.e("This page is unavailable");
            return;
        }
        object4 = TheRouter.c("/home/tv_live_detail");
        object3 = ((TvChannelItem)object).getChannelId();
        object4 = ((Navigator)object4).K("channelId", (String)object3);
        object = ((TvChannelItem)object).getCountryCode();
        Navigator.x(((Navigator)object4).K("countryCode", (String)object), fragmentActivity, null, 2, null);
    }

    private final FragmentActivity S0() {
        boolean bl;
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity == null || (bl = fragmentActivity.isDestroyed()) || (bl = fragmentActivity.isFinishing())) {
            fragmentActivity = null;
        }
        return fragmentActivity;
    }

    private final void T0() {
        Object object = this.e;
        int n8 = object.isEmpty();
        if (n8 != 0) {
            return;
        }
        object = this.getParentFragment();
        int n9 = object instanceof BaseHomeSubFragment;
        String string2 = null;
        if (n9 != 0) {
            object = (BaseHomeSubFragment)object;
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null) {
            n8 = ((BaseHomeSubFragment)object).h0();
        } else {
            n8 = 0;
            object = null;
        }
        n9 = y.c() - n8;
        object = (CountryItem)this.F0().q().f();
        if (object != null) {
            string2 = ((CountryItem)object).getCountryCode();
        }
        object = TvCountrySelectDialog.j;
        List list2 = this.e;
        object = ((TvCountrySelectDialog$a)object).a(list2, n9, string2);
        Object object2 = new c(this);
        ((TvCountrySelectDialog)object).x0((Function1)object2);
        object2 = new d();
        ((TvCountrySelectDialog)object).y0((Function0)object2);
        ((BaseDialog)object).l0(this, "tv_country_select");
        object = new Object();
        object.put("dialog_name", "country_select");
        object2 = hj.i.a;
        string2 = m;
        ((hj.i)object2).s(string2, "dialog_show", (Map)object);
    }

    private static final Unit U0(TVChannelHomeFragment hashMap, CountryItem object) {
        boolean bl;
        String string2 = "country";
        Intrinsics.h(object, string2);
        ((TVChannelHomeFragment)((Object)hashMap)).f = bl = true;
        ((TVChannelHomeFragment)((Object)hashMap)).F0().B((CountryItem)object);
        hashMap = new HashMap<String, Object>();
        object = ((CountryItem)object).getCountryName();
        if (object == null) {
            object = "";
        }
        hashMap.put("module_name", object);
        hashMap.put("dialog_name", "country_select");
        object = hj.i.a;
        string2 = m;
        ClickType clickType = ClickType.FEATURE;
        ((hj.i)object).q(string2, hashMap, clickType);
        return Unit.a;
    }

    private static final Unit V0() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("module_name", "close");
        hashMap.put("dialog_name", "country_select");
        hj.i i8 = hj.i.a;
        String string2 = m;
        ClickType clickType = ClickType.FEATURE;
        i8.q(string2, hashMap, clickType);
        return Unit.a;
    }

    private final void W0(String string2) {
        Handler handler = this.i;
        TVChannelHomeFragment$timeUpdateRunnable$1 tVChannelHomeFragment$timeUpdateRunnable$1 = this.j;
        handler.removeCallbacks(tVChannelHomeFragment$timeUpdateRunnable$1);
        this.g = string2;
        this.j.run();
    }

    private final void X0() {
        Handler handler = this.i;
        TVChannelHomeFragment$timeUpdateRunnable$1 tVChannelHomeFragment$timeUpdateRunnable$1 = this.j;
        handler.removeCallbacks(tVChannelHomeFragment$timeUpdateRunnable$1);
        this.g = null;
    }

    private final void Y0(boolean bl) {
        Object object = (a0)this.getMViewBinding();
        if (object == null) {
            return;
        }
        ConstraintLayout constraintLayout = ((a0)object).b;
        int n8 = 8;
        int n9 = bl ? 0 : n8;
        constraintLayout.setVisibility(n9);
        object = ((a0)object).g;
        if (!bl) {
            n8 = 0;
        }
        ((View)object).setVisibility(n8);
    }

    private final void Z0() {
        Object object = this.g;
        if (object == null) {
            return;
        }
        Object object2 = this.S0();
        if (object2 == null) {
            return;
        }
        Object object3 = (a0)this.getMViewBinding();
        if (object3 == null) {
            return;
        }
        Object[] objectArray = "h:mm a";
        Locale locale = Locale.ENGLISH;
        Object object4 = new SimpleDateFormat((String)objectArray, locale);
        object = TimeZone.getTimeZone((String)object);
        ((DateFormat)object4).setTimeZone((TimeZone)object);
        object = ((a0)object3).l;
        int n8 = R$string.home_tv_local_time;
        objectArray = new Date();
        object4 = ((DateFormat)object4).format((Date)objectArray);
        int n9 = 1;
        objectArray = new Object[n9];
        objectArray[0] = object4;
        object2 = ((Context)object2).getString(n8, objectArray);
        try {
            ((TextView)object).setText((CharSequence)object2);
        }
        catch (Exception exception) {
            object2 = lg.a.a;
            String string2 = exception.getMessage();
            object3 = new StringBuilder();
            object4 = "updateLocalTime error: ";
            ((StringBuilder)object3).append((String)object4);
            ((StringBuilder)object3).append(string2);
            string2 = ((StringBuilder)object3).toString();
            object3 = "TVChannelHomeFragment";
            ((a$a)object2).i((String)object3, string2, false);
        }
    }

    private final void initExposureHelper() {
        hl.b b9 = this.c;
        if (b9 != null) {
            return;
        }
        TVChannelHomeFragment$b tVChannelHomeFragment$b = new TVChannelHomeFragment$b(this);
        this.c = b9 = new hl.b(0.6f, tVChannelHomeFragment$b, false, 4, null);
        b9.l(2);
    }

    public static /* synthetic */ void k0(TVChannelHomeFragment tVChannelHomeFragment) {
        TVChannelHomeFragment.H0(tVChannelHomeFragment);
    }

    public static /* synthetic */ String l0(TVChannelHomeFragment tVChannelHomeFragment) {
        return TVChannelHomeFragment.K0(tVChannelHomeFragment);
    }

    public static /* synthetic */ Unit m0(TVChannelHomeFragment tVChannelHomeFragment, int n8) {
        return TVChannelHomeFragment.J0(tVChannelHomeFragment, n8);
    }

    public static /* synthetic */ void n0(TVChannelHomeFragment tVChannelHomeFragment, View view) {
        TVChannelHomeFragment.G0(tVChannelHomeFragment, view);
    }

    public static /* synthetic */ Unit o0(TVChannelHomeFragment tVChannelHomeFragment, CountryItem countryItem) {
        return TVChannelHomeFragment.Q0(tVChannelHomeFragment, countryItem);
    }

    public static /* synthetic */ Unit p0() {
        return TVChannelHomeFragment.V0();
    }

    public static /* synthetic */ void q0(TVChannelHomeFragment tVChannelHomeFragment) {
        TVChannelHomeFragment.N0(tVChannelHomeFragment);
    }

    public static /* synthetic */ Unit r0(TVChannelHomeFragment tVChannelHomeFragment, TvChannelItem tvChannelItem, int n8) {
        return TVChannelHomeFragment.I0(tVChannelHomeFragment, tvChannelItem, n8);
    }

    public static /* synthetic */ void s0(TVChannelHomeFragment tVChannelHomeFragment) {
        TVChannelHomeFragment.L0(tVChannelHomeFragment);
    }

    public static /* synthetic */ Unit t0(TVChannelHomeFragment tVChannelHomeFragment, List list2) {
        return TVChannelHomeFragment.P0(tVChannelHomeFragment, list2);
    }

    public static /* synthetic */ Unit u0(TVChannelHomeFragment tVChannelHomeFragment, TvChannelLoadMoreResult tvChannelLoadMoreResult) {
        return TVChannelHomeFragment.O0(tVChannelHomeFragment, tvChannelLoadMoreResult);
    }

    public static /* synthetic */ Unit v0(TVChannelHomeFragment tVChannelHomeFragment, TvChannelRefreshResult tvChannelRefreshResult) {
        return TVChannelHomeFragment.M0(tVChannelHomeFragment, tvChannelRefreshResult);
    }

    public static /* synthetic */ Unit w0(TVChannelHomeFragment tVChannelHomeFragment, CountryItem countryItem) {
        return TVChannelHomeFragment.U0(tVChannelHomeFragment, countryItem);
    }

    public static final /* synthetic */ Map x0() {
        return n;
    }

    public static final /* synthetic */ com.transsion.home.tv.adapter.f y0(TVChannelHomeFragment tVChannelHomeFragment) {
        return tVChannelHomeFragment.b;
    }

    public static final /* synthetic */ HashSet z0(TVChannelHomeFragment tVChannelHomeFragment) {
        return tVChannelHomeFragment.d;
    }

    public a0 E0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = a0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public View getLoadingView() {
        LayoutInflater layoutInflater = LayoutInflater.from(this.requireContext());
        int n8 = R$layout.default_tv_live_home_skeleton_drawing_layout;
        FrameLayout frameLayout = this.getFlStateView();
        return layoutInflater.inflate(n8, (ViewGroup)frameLayout, false);
    }

    public View getNoNetworkView() {
        View view;
        View view2 = super.getNoNetworkView();
        boolean bl = view2 instanceof NoNetworkBigView;
        if (bl) {
            view = view2;
            view = (NoNetworkBigView)view2;
        } else {
            bl = false;
            view = null;
        }
        if (view != null) {
            int n8 = 2;
            NoNetworkBigView.showTitle$default((NoNetworkBigView)view, false, null, n8, null);
        }
        return view2;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        Object object;
        Object object2 = (a0)this.getMViewBinding();
        if (object2 != null && (object2 = ((a0)object2).c) != null) {
            object = new a(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = (a0)this.getMViewBinding()) != null && (object2 = ((a0)object2).h) != null) {
            object = new e(this);
            ((SwipeRefreshLayout)object2).setOnRefreshListener((SwipeRefreshLayout$j)object);
        }
    }

    public void initViewData() {
        int n8;
        Object object;
        Object object2 = this.getParentFragment();
        boolean bl = object2 instanceof BaseHomeSubFragment;
        Object object3 = null;
        Object object4 = bl ? (object2 = (BaseHomeSubFragment)object2) : null;
        if (object4 == null) {
            lg.a.a.i("TVChannelHomeFragment", "initViewData hostFragment is null", true);
            return;
        }
        object2 = this.getArguments();
        if (object2 != null) {
            object = "tab_id";
            n8 = ((BaseBundle)object2).getInt((String)object);
        } else {
            n8 = ((BaseHomeSubFragment)object4).e0();
        }
        f f9 = new f(this);
        g g9 = new g(this);
        h h9 = new h(this);
        int n9 = 88;
        Object object5 = object2;
        this.b = object2 = new com.transsion.home.tv.adapter.f((BaseHomeSubFragment)object4, f9, n8, false, 0, g9, null, h9, n9, null);
        object = (a0)this.getMViewBinding();
        if (object != null && (object = ((a0)object).g) != null) {
            object4 = ((View)object).getContext();
            object5 = new NpaLinearLayoutManager((Context)object4);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object5);
            ((RecyclerView)object).setItemAnimator(null);
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
        this.initExposureHelper();
        object = this.c;
        if (object != null) {
            object3 = (a0)this.getMViewBinding();
            if (object3 != null && (object3 = ((a0)object3).g) != null) {
                ((RecyclerView)object3).removeOnScrollListener((RecyclerView$r)object);
            }
            if ((object3 = (a0)this.getMViewBinding()) != null && (object3 = ((a0)object3).g) != null) {
                ((RecyclerView)object3).addOnScrollListener((RecyclerView$r)object);
            }
        }
        object2 = ((BaseQuickAdapter)object2).h0();
        object = new i(this);
        ((r6.f)object2).D((p6.f)object);
    }

    public void initViewModel() {
        b0 b02 = this.F0().m();
        u u8 = this.getViewLifecycleOwner();
        Function1 function1 = new j(this);
        TVChannelHomeFragment$c tVChannelHomeFragment$c = new TVChannelHomeFragment$c(function1);
        b02.j(u8, tVChannelHomeFragment$c);
        b02 = this.F0().q();
        u8 = this.getViewLifecycleOwner();
        function1 = new k(this);
        tVChannelHomeFragment$c = new TVChannelHomeFragment$c(function1);
        b02.j(u8, tVChannelHomeFragment$c);
        b02 = this.F0().p();
        u8 = this.getViewLifecycleOwner();
        function1 = new l(this);
        tVChannelHomeFragment$c = new TVChannelHomeFragment$c(function1);
        b02.j(u8, tVChannelHomeFragment$c);
        b02 = this.F0().o();
        u8 = this.getViewLifecycleOwner();
        function1 = new m(this);
        tVChannelHomeFragment$c = new TVChannelHomeFragment$c(function1);
        b02.j(u8, tVChannelHomeFragment$c);
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public void lazyLoadData() {
        long l8;
        this.showLoadingView();
        this.F0().t();
        this.h = l8 = System.currentTimeMillis();
    }

    public hj.b newLogViewConfig() {
        String string2 = m;
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.X0();
        hl.b b9 = this.c;
        if (b9 != null) {
            b9.e();
        }
        this.b = null;
        this.c = null;
    }

    public void onPause() {
        super.onPause();
        hl.b b9 = this.c;
        if (b9 != null) {
            b9.e();
        }
    }

    public void retryLoadData() {
        this.F0().t();
    }
}

