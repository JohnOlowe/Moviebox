/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.tvlink;

import android.content.Context;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.m;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$style;
import com.tn.lib.widget.TnTextView;
import com.transsion.base.report.athena.ClickType;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.tvlink.TvDownloadWebEmptyFragment;
import com.transsion.usercenter.tvlink.TvDownloadWebLinkFragment$a;
import com.transsion.usercenter.tvlink.TvDownloadWebLinkFragment$b;
import com.transsion.usercenter.tvlink.TvDownloadWebLinkFragment$c;
import com.transsion.usercenter.tvlink.TvDownloadWebLinkFragment$special$$inlined$viewModels$default$1;
import com.transsion.usercenter.tvlink.TvDownloadWebLinkFragment$special$$inlined$viewModels$default$2;
import com.transsion.usercenter.tvlink.TvDownloadWebLinkFragment$special$$inlined$viewModels$default$3;
import com.transsion.usercenter.tvlink.b;
import com.transsion.usercenter.tvlink.c;
import com.transsion.usercenter.tvlink.d;
import com.transsion.usercenter.tvlink.d$b;
import com.transsion.web.fragment.WebFragmentV2;
import fw.p0;
import hj.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;

public final class TvDownloadWebLinkFragment
extends BaseFragment {
    public static final TvDownloadWebLinkFragment$a f;
    private final Lazy a;
    private int b;
    private long c;
    private boolean d;
    private d$b e;

    static {
        TvDownloadWebLinkFragment$a tvDownloadWebLinkFragment$a;
        f = tvDownloadWebLinkFragment$a = new TvDownloadWebLinkFragment$a(null);
    }

    public TvDownloadWebLinkFragment() {
        Object object = new TvDownloadWebLinkFragment$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(d.class);
        TvDownloadWebLinkFragment$special$$inlined$viewModels$default$2 tvDownloadWebLinkFragment$special$$inlined$viewModels$default$2 = new TvDownloadWebLinkFragment$special$$inlined$viewModels$default$2((Function0)object);
        TvDownloadWebLinkFragment$special$$inlined$viewModels$default$3 tvDownloadWebLinkFragment$special$$inlined$viewModels$default$3 = new TvDownloadWebLinkFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.a = object = FragmentViewModelLazyKt.a(this, kClass, tvDownloadWebLinkFragment$special$$inlined$viewModels$default$2, tvDownloadWebLinkFragment$special$$inlined$viewModels$default$3);
    }

    public static /* synthetic */ Unit a0(TvDownloadWebLinkFragment tvDownloadWebLinkFragment, d$b b9) {
        return TvDownloadWebLinkFragment.n0(tvDownloadWebLinkFragment, b9);
    }

    public static /* synthetic */ void b0(TvDownloadWebLinkFragment tvDownloadWebLinkFragment, View view) {
        TvDownloadWebLinkFragment.o0(tvDownloadWebLinkFragment, view);
    }

    public static final /* synthetic */ void c0(TvDownloadWebLinkFragment tvDownloadWebLinkFragment, int n8) {
        tvDownloadWebLinkFragment.b = n8;
    }

    public static final /* synthetic */ void d0(TvDownloadWebLinkFragment tvDownloadWebLinkFragment) {
        tvDownloadWebLinkFragment.u0();
    }

    public static final /* synthetic */ void e0(TvDownloadWebLinkFragment tvDownloadWebLinkFragment, TabLayout$Tab tabLayout$Tab, boolean bl) {
        tvDownloadWebLinkFragment.x0(tabLayout$Tab, bl);
    }

    private final String f0(String string2) {
        boolean bl = StringsKt.q0(string2 = ((Object)StringsKt.n1(string2)).toString());
        if (bl) {
            return "";
        }
        string2 = Uri.parse(string2).buildUpon().appendQueryParameter("pageFrom", "/profile/tv_download_web_link").build().toString();
        Intrinsics.g(string2, "toString(...)");
        return string2;
    }

    private final TnTextView g0(int n8) {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        TnTextView tnTextView = new TnTextView((Context)object);
        int n9 = -1;
        object = new ViewGroup.LayoutParams(n9, n9);
        tnTextView.setLayoutParams((ViewGroup.LayoutParams)object);
        tnTextView.setGravity(17);
        tnTextView.setText(n8);
        return tnTextView;
    }

    private final WebFragmentV2 h0() {
        Object object = this.e;
        Object object2 = null;
        if (object == null) {
            return null;
        }
        int n8 = StringsKt.q0((CharSequence)(object = this.r0((d$b)object)));
        if (n8 != 0) {
            return null;
        }
        n8 = this.b;
        object = n8 == 0 ? "tag_tv_download_web" : "tag_web_link_web";
        FragmentManager fragmentManager = this.getChildFragmentManager();
        object = fragmentManager.k0((String)object);
        boolean bl = object instanceof WebFragmentV2;
        if (bl) {
            object2 = object;
            object2 = (WebFragmentV2)object;
        }
        return object2;
    }

    private final Fragment i0(w w8, String string2, String object) {
        int n8;
        Fragment fragment = this.getChildFragmentManager().k0(string2);
        boolean bl = StringsKt.q0((CharSequence)object);
        bl = bl ? fragment instanceof TvDownloadWebEmptyFragment : fragment instanceof WebFragmentV2;
        if (bl && fragment != null) {
            return fragment;
        }
        if (fragment != null) {
            w8.r(fragment);
        }
        if ((n8 = StringsKt.q0((CharSequence)object)) != 0) {
            object = new TvDownloadWebEmptyFragment();
        } else {
            fragment = WebFragmentV2.A.b();
            object = TuplesKt.a("url", object);
            Serializable serializable = Boolean.TRUE;
            Pair pair = TuplesKt.a("tool_bar_hidden", serializable);
            serializable = TuplesKt.a("tool_status_bar_hidden", serializable);
            int n9 = 3;
            Pair[] pairArray = new Pair[n9];
            pairArray[0] = object;
            pairArray[1] = pair;
            int n10 = 2;
            pairArray[n10] = serializable;
            object = androidx.core.os.d.b(pairArray);
            fragment.setArguments((Bundle)object);
            object = fragment;
        }
        n8 = R$id.webFragmentContainer;
        w8.c(n8, (Fragment)object, string2);
        return object;
    }

    private final void j0(boolean bl) {
        Object object;
        long l8 = this.c;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            l8 = SystemClock.elapsedRealtime();
            long l12 = this.c;
            l8 -= l12;
        } else {
            l8 = l9;
        }
        if (bl && (object = this.getLogViewConfig()) != null) {
            boolean bl2 = true;
            ((hj.b)object).k(bl2);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            String string2 = "load_duration";
            String string3 = String.valueOf(l8);
            object = ((HashMap)object).put(string2, string3);
        }
        this.c = l9;
    }

    private final d l0() {
        return (d)this.a.getValue();
    }

    private static final Unit n0(TvDownloadWebLinkFragment tvDownloadWebLinkFragment, d$b d$b) {
        boolean bl;
        Object object = tvDownloadWebLinkFragment.q0();
        if (object != null && !(bl = ((FragmentManager)(object = tvDownloadWebLinkFragment.getChildFragmentManager())).T0())) {
            object = d$b.b();
            object = tvDownloadWebLinkFragment.f0((String)object);
            String string2 = d$b.c();
            string2 = tvDownloadWebLinkFragment.f0(string2);
            tvDownloadWebLinkFragment.e = d$b = d$b.a((String)object, string2);
            if (d$b != null) {
                tvDownloadWebLinkFragment.t0(d$b);
            }
            return Unit.a;
        }
        return Unit.a;
    }

    private static final void o0(TvDownloadWebLinkFragment object, View object2) {
        ((TvDownloadWebLinkFragment)object).p0("scan_code", "banner");
        object2 = TheRouter.c("/profile/qr_code");
        object = ((Fragment)object).requireContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    private final void p0(String object, String object2) {
        i i8 = i.a;
        object = TuplesKt.a("module_name", object);
        object2 = TuplesKt.a("type", object2);
        Pair[] pairArray = new Pair[]{object, object2};
        object = MapsKt.j(pairArray);
        object2 = ClickType.FEATURE;
        i8.q("/profile/tv_download_web_link", (Map)object, (ClickType)((Object)object2));
    }

    private final FragmentActivity q0() {
        boolean bl;
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity == null || (bl = fragmentActivity.isDestroyed()) || (bl = fragmentActivity.isFinishing())) {
            fragmentActivity = null;
        }
        return fragmentActivity;
    }

    private final String r0(d$b object) {
        int n8 = this.b;
        object = n8 == 0 ? ((d$b)object).b() : ((d$b)object).c();
        return object;
    }

    private final void s0() {
        Object object = (p0)this.getMViewBinding();
        if (object != null && (object = ((p0)object).i) != null) {
            int n8;
            int n9;
            this.d = n9 = 1;
            ((TabLayout)object).removeAllTabs();
            Object object2 = ((TabLayout)object).newTab();
            int n10 = R$string.user_center_tv_download_web_link_tv_download;
            TnTextView tnTextView = this.g0(n10);
            object2 = ((TabLayout$Tab)object2).setCustomView(tnTextView);
            n10 = 0;
            tnTextView = null;
            ((TabLayout)object).addTab((TabLayout$Tab)object2, false);
            object2 = ((TabLayout)object).newTab();
            int n11 = R$string.user_center_tv_download_web_link_web_link;
            Object object3 = this.g0(n11);
            object2 = ((TabLayout$Tab)object2).setCustomView((View)object3);
            ((TabLayout)object).addTab((TabLayout$Tab)object2, false);
            object2 = new TvDownloadWebLinkFragment$c(this);
            ((TabLayout)object).addOnTabSelectedListener((TabLayout$OnTabSelectedListener)object2);
            this.b = n8 = RangesKt.m(this.b, 0, n9);
            object2 = ((TabLayout)object).getTabAt(n8);
            if (object2 != null) {
                ((TabLayout$Tab)object2).select();
            }
            object2 = null;
            for (n8 = 0; n8 < (n11 = 2); ++n8) {
                int n12;
                object3 = ((TabLayout)object).getTabAt(n8);
                if (object3 == null) continue;
                int n13 = ((TabLayout$Tab)object3).getPosition();
                n13 = n13 == (n12 = this.b) ? n9 : 0;
                this.x0((TabLayout$Tab)object3, n13 != 0);
            }
            this.d = false;
        }
    }

    private final void t0(d$b object) {
        boolean bl;
        Object object2 = this.getChildFragmentManager().p();
        Intrinsics.g(object2, "beginTransaction(...)");
        Object object3 = ((d$b)object).b();
        object3 = this.i0((w)object2, "tag_tv_download_web", (String)object3);
        String string2 = ((d$b)object).c();
        Fragment fragment = this.i0((w)object2, "tag_web_link_web", string2);
        int n8 = this.b;
        if (n8 == 0) {
            ((w)object2).y((Fragment)object3);
            ((w)object2).p(fragment);
        } else {
            ((w)object2).p((Fragment)object3);
            ((w)object2).y(fragment);
        }
        ((w)object2).i();
        object2 = ((d$b)object).b();
        boolean bl2 = StringsKt.q0((CharSequence)object2);
        if (!bl2 && !(bl = StringsKt.q0((CharSequence)(object = ((d$b)object).c())))) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        this.j0(bl);
    }

    private final void u0() {
        int n8;
        Object object;
        Object object2 = this.e;
        if (object2 == null) {
            return;
        }
        object2 = this.getChildFragmentManager().k0("tag_tv_download_web");
        Fragment fragment = this.getChildFragmentManager().k0("tag_web_link_web");
        Object object3 = this.getChildFragmentManager();
        boolean bl = ((FragmentManager)object3).T0();
        if (bl) {
            return;
        }
        object3 = this.getChildFragmentManager().p();
        if (object2 != null) {
            boolean n82 = ((Fragment)object2).isAdded();
            if (n82) {
                object = object2;
            } else {
                boolean bl2 = false;
                object = null;
            }
            if (object != null) {
                ((w)object3).p((Fragment)object);
            }
        }
        if (fragment != null) {
            boolean bl3 = fragment.isAdded();
            if (bl3) {
                object = fragment;
            } else {
                boolean bl4 = false;
                object = null;
            }
            if (object != null) {
                ((w)object3).p((Fragment)object);
            }
        }
        if ((n8 = this.b) == 0) {
            if (object2 != null) {
                boolean bl5 = ((Fragment)object2).isAdded();
                if (!bl5) {
                    boolean bl6 = false;
                    object2 = null;
                }
                if (object2 != null) {
                    ((w)object3).y((Fragment)object2);
                }
            }
        } else if (fragment != null) {
            boolean bl7 = fragment.isAdded();
            if (!bl7) {
                boolean bl8 = false;
                fragment = null;
            }
            if (fragment != null) {
                ((w)object3).y(fragment);
            }
        }
        ((w)object3).i();
    }

    private final void v0() {
        long l8;
        this.c = l8 = SystemClock.elapsedRealtime();
        Object object = this.getLogViewConfig();
        if (object != null && (object = ((hj.b)object).g()) != null) {
            String string2 = "load_duration";
            object = (String)((HashMap)object).remove(string2);
        }
    }

    private final void w0() {
        boolean bl;
        boolean bl2;
        int n8 = 0;
        Object object = new Object[]{};
        Class<IPremiumApi> clazz = IPremiumApi.class;
        if ((object = (IPremiumApi)TheRouter.d(clazz, (Object[])object)) == null || (bl2 = object.u()) != (bl = true)) {
            bl = false;
            clazz = null;
        }
        object = (p0)this.getMViewBinding();
        if (object != null && (object = ((p0)object).g) != null) {
            if (!bl) {
                n8 = 8;
            }
            ((Group)object).setVisibility(n8);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void x0(TabLayout$Tab object, boolean bl) {
        void var2_5;
        int n8 = (object = ((TabLayout$Tab)object).getCustomView()) instanceof TnTextView;
        if ((object = n8 != 0 ? (TnTextView)object : null) == null) {
            return;
        }
        n8 = bl ? R$style.style_import_text : R$style.style_regular_text;
        float f9 = bl ? 16.0f : 14.0f;
        if (bl) {
            int n9 = R$color.white_100;
        } else {
            int n10 = R$color.white_80;
        }
        m.q((TextView)object, n8);
        ((AppCompatTextView)object).setTextSize(2, f9);
        int n11 = androidx.core.content.b.getColor(this.requireContext(), (int)var2_5);
        ((TextView)object).setTextColor(n11);
    }

    public void initData(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        object = this.l0().b();
        object2 = this.getViewLifecycleOwner();
        c c9 = new c(this);
        TvDownloadWebLinkFragment$b tvDownloadWebLinkFragment$b = new TvDownloadWebLinkFragment$b(c9);
        ((LiveData)object).j((u)object2, tvDownloadWebLinkFragment$b);
    }

    public void initListener() {
        Object object = (p0)this.getMViewBinding();
        if (object != null) {
            object = ((p0)object).b;
            b b9 = new b(this);
            ((View)object).setOnClickListener(b9);
        }
    }

    public void initView(View view, Bundle object) {
        Intrinsics.h(view, "view");
        int n8 = 0;
        if (object != null) {
            String string2 = "state_selected_tab";
            n8 = ((BaseBundle)object).getInt(string2, 0);
        } else {
            object = this.getArguments();
            if (object != null) {
                String string3 = "arg_initial_tab_index";
                n8 = ((BaseBundle)object).getInt(string3, 0);
            }
        }
        this.b = n8;
        int n9 = com.tn.lib.widget.R$id.iv_back;
        view = (ImageView)view.findViewById(n9);
        if (view != null) {
            object = this.requireContext();
            n8 = R$color.white_100;
            n9 = androidx.core.content.b.getColor((Context)object, n8);
            object = ColorStateList.valueOf(n9);
            ((ImageView)view).setImageTintList((ColorStateList)object);
        }
        this.w0();
        this.s0();
    }

    public p0 k0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = p0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void lazyLoadData() {
        this.v0();
        this.l0().c();
    }

    public final boolean m0() {
        boolean bl;
        boolean bl2;
        WebFragmentV2 webFragmentV2 = this.h0();
        boolean bl3 = false;
        if (webFragmentV2 != null && (bl2 = webFragmentV2.u1()) == (bl = true)) {
            bl3 = bl;
        }
        return bl3;
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("/profile/tv_download_web_link", false, 2, null);
        return b9;
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        int n8 = this.b;
        bundle.putInt("state_selected_tab", n8);
        super.onSaveInstanceState(bundle);
    }
}

