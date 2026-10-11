package com.transsion.usercenter.tvlink;

import android.content.Context;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.widget.m;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.w;
import androidx.lifecycle.c0;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.android.material.tabs.TabLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$style;
import com.tn.lib.widget.TnTextView;
import com.transsion.base.report.athena.ClickType;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.tvlink.d;
import com.transsion.web.api.WebConstants;
import com.transsion.web.fragment.WebFragmentV2;
import fw.p0;
import hj.i;
import java.util.HashMap;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u0000 Z2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001HB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\u0004J\u001f\u0010&\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0019H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,J'\u00103\u001a\u0002022\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020/H\u0002¢\u0006\u0004\b3\u00104J\u0011\u00106\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020/2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020/2\u0006\u00101\u001a\u00020/H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\rH\u0002¢\u0006\u0004\b<\u0010\u0004J\u0017\u0010>\u001a\u00020\r2\u0006\u0010=\u001a\u00020\u0019H\u0002¢\u0006\u0004\b>\u0010?J\u001f\u0010B\u001a\u00020\r2\u0006\u0010@\u001a\u00020/2\u0006\u0010A\u001a\u00020/H\u0002¢\u0006\u0004\bB\u0010CJ\u0011\u0010E\u001a\u0004\u0018\u00010DH\u0002¢\u0006\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020G8BX\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0016\u0010O\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010V\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Y\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006["}, d2 = {"Lcom/transsion/usercenter/tvlink/TvDownloadWebLinkFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lfw/p0;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "k0", "(Landroid/view/LayoutInflater;)Lfw/p0;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initData", "initListener", "lazyLoadData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "", "m0", "()Z", "w0", "Lcom/transsion/usercenter/tvlink/d$b;", "urls", "t0", "(Lcom/transsion/usercenter/tvlink/d$b;)V", "u0", "s0", "Lcom/google/android/material/tabs/TabLayout$Tab;", "tab", "selected", "x0", "(Lcom/google/android/material/tabs/TabLayout$Tab;Z)V", "", "textRes", "Lcom/tn/lib/widget/TnTextView;", "g0", "(I)Lcom/tn/lib/widget/TnTextView;", "Landroidx/fragment/app/w;", "transaction", "", "tag", "url", "Landroidx/fragment/app/Fragment;", "i0", "(Landroidx/fragment/app/w;Ljava/lang/String;Ljava/lang/String;)Landroidx/fragment/app/Fragment;", "Lcom/transsion/web/fragment/WebFragmentV2;", "h0", "()Lcom/transsion/web/fragment/WebFragmentV2;", "r0", "(Lcom/transsion/usercenter/tvlink/d$b;)Ljava/lang/String;", "f0", "(Ljava/lang/String;)Ljava/lang/String;", "v0", "isSuccess", "j0", "(Z)V", "moduleName", "type", "p0", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/fragment/app/FragmentActivity;", "q0", "()Landroidx/fragment/app/FragmentActivity;", "Lcom/transsion/usercenter/tvlink/d;", "a", "Lkotlin/Lazy;", "l0", "()Lcom/transsion/usercenter/tvlink/d;", "viewModel", "b", "I", "selectedTab", "", "c", "J", "loadStartedAt", "d", "Z", "isInitializingTabs", "e", "Lcom/transsion/usercenter/tvlink/d$b;", "currentUrls", "f", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TvDownloadWebLinkFragment extends BaseFragment<p0> {

    /* renamed from: f  reason: collision with root package name */
    public static final a f69597f = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f69598a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public int f69599b;

    /* renamed from: c  reason: collision with root package name */
    private long f69600c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f69601d;

    /* renamed from: e  reason: collision with root package name */
    private d.b f69602e;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TvDownloadWebLinkFragment a(int i11) {
            TvDownloadWebLinkFragment tvDownloadWebLinkFragment = new TvDownloadWebLinkFragment();
            tvDownloadWebLinkFragment.setArguments(androidx.core.os.d.b(TuplesKt.a("arg_initial_tab_index", Integer.valueOf(i11))));
            return tvDownloadWebLinkFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69603a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69603a = function1;
        }

        public final Function a() {
            return this.f69603a;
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
            this.f69603a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class c implements TabLayout.OnTabSelectedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TvDownloadWebLinkFragment f69604a;

        c(TvDownloadWebLinkFragment tvDownloadWebLinkFragment) {
            this.f69604a = tvDownloadWebLinkFragment;
        }

        public void onTabReselected(TabLayout.Tab tab) {
            Intrinsics.h(tab, "tab");
        }

        public void onTabSelected(TabLayout.Tab tab) {
            Intrinsics.h(tab, "tab");
            this.f69604a.f69599b = tab.getPosition();
            this.f69604a.x0(tab, true);
            this.f69604a.u0();
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            Intrinsics.h(tab, "tab");
            this.f69604a.x0(tab, false);
        }
    }

    public TvDownloadWebLinkFragment() {
        TvDownloadWebLinkFragment$special$$inlined$viewModels$default$1 tvDownloadWebLinkFragment$special$$inlined$viewModels$default$1 = new TvDownloadWebLinkFragment$special$$inlined$viewModels$default$1(this);
        this.f69598a = FragmentViewModelLazyKt.a(this, Reflection.b(d.class), new TvDownloadWebLinkFragment$special$$inlined$viewModels$default$2(tvDownloadWebLinkFragment$special$$inlined$viewModels$default$1), new TvDownloadWebLinkFragment$special$$inlined$viewModels$default$3(tvDownloadWebLinkFragment$special$$inlined$viewModels$default$1, this));
    }

    private final String f0(String str) {
        String obj = StringsKt.n1(str).toString();
        if (StringsKt.q0(obj)) {
            return "";
        }
        String uri = Uri.parse(obj).buildUpon().appendQueryParameter("pageFrom", "/profile/tv_download_web_link").build().toString();
        Intrinsics.g(uri, "toString(...)");
        return uri;
    }

    private final TnTextView g0(int i11) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        TnTextView tnTextView = new TnTextView(requireContext);
        tnTextView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        tnTextView.setGravity(17);
        tnTextView.setText(i11);
        return tnTextView;
    }

    private final WebFragmentV2 h0() {
        String str;
        d.b bVar = this.f69602e;
        if (bVar == null || StringsKt.q0(r0(bVar))) {
            return null;
        }
        if (this.f69599b == 0) {
            str = "tag_tv_download_web";
        } else {
            str = "tag_web_link_web";
        }
        Fragment k02 = getChildFragmentManager().k0(str);
        if (k02 instanceof WebFragmentV2) {
            return (WebFragmentV2) k02;
        }
        return null;
    }

    private final Fragment i0(w wVar, String str, String str2) {
        boolean z10;
        Fragment fragment;
        Fragment k02 = getChildFragmentManager().k0(str);
        if (StringsKt.q0(str2)) {
            z10 = k02 instanceof TvDownloadWebEmptyFragment;
        } else {
            z10 = k02 instanceof WebFragmentV2;
        }
        if (z10 && k02 != null) {
            return k02;
        }
        if (k02 != null) {
            wVar.r(k02);
        }
        if (StringsKt.q0(str2)) {
            fragment = new TvDownloadWebEmptyFragment();
        } else {
            WebFragmentV2 b11 = WebFragmentV2.A.b();
            Pair a11 = TuplesKt.a("url", str2);
            Boolean bool = Boolean.TRUE;
            b11.setArguments(androidx.core.os.d.b(a11, TuplesKt.a(WebConstants.FIELD_TOOL_BAR_HIDDEN, bool), TuplesKt.a(WebConstants.FIELD_STATUS_BAR_HIDDEN, bool)));
            fragment = b11;
        }
        wVar.c(R$id.webFragmentContainer, fragment, str);
        return fragment;
    }

    private final void j0(boolean z10) {
        long j11;
        HashMap g11;
        hj.b logViewConfig;
        if (this.f69600c > 0) {
            j11 = SystemClock.elapsedRealtime() - this.f69600c;
        } else {
            j11 = 0;
        }
        if (z10 && (logViewConfig = getLogViewConfig()) != null) {
            logViewConfig.k(true);
        }
        hj.b logViewConfig2 = getLogViewConfig();
        if (!(logViewConfig2 == null || (g11 = logViewConfig2.g()) == null)) {
            String str = (String) g11.put("load_duration", String.valueOf(j11));
        }
        this.f69600c = 0;
    }

    private final d l0() {
        return (d) this.f69598a.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit n0(TvDownloadWebLinkFragment tvDownloadWebLinkFragment, d.b bVar) {
        if (tvDownloadWebLinkFragment.q0() == null || tvDownloadWebLinkFragment.getChildFragmentManager().T0()) {
            return Unit.f74408a;
        }
        d.b a11 = bVar.a(tvDownloadWebLinkFragment.f0(bVar.b()), tvDownloadWebLinkFragment.f0(bVar.c()));
        tvDownloadWebLinkFragment.f69602e = a11;
        if (a11 != null) {
            tvDownloadWebLinkFragment.t0(a11);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void o0(TvDownloadWebLinkFragment tvDownloadWebLinkFragment, View view) {
        tvDownloadWebLinkFragment.p0("scan_code", "banner");
        Navigator.x(TheRouter.c("/profile/qr_code"), tvDownloadWebLinkFragment.requireContext(), (bg.c) null, 2, (Object) null);
    }

    private final void p0(String str, String str2) {
        i.f61672a.q("/profile/tv_download_web_link", MapsKt.j(TuplesKt.a("module_name", str), TuplesKt.a(NativeComponentConstants.KEY_COMPONENT_TYPE, str2)), ClickType.FEATURE);
    }

    private final FragmentActivity q0() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return null;
        }
        return activity;
    }

    private final String r0(d.b bVar) {
        if (this.f69599b == 0) {
            return bVar.b();
        }
        return bVar.c();
    }

    private final void s0() {
        TabLayout tabLayout;
        boolean z10;
        p0 p0Var = (p0) getMViewBinding();
        if (p0Var != null && (tabLayout = p0Var.f73467i) != null) {
            this.f69601d = true;
            tabLayout.removeAllTabs();
            tabLayout.addTab(tabLayout.newTab().setCustomView((View) g0(R$string.user_center_tv_download_web_link_tv_download)), false);
            tabLayout.addTab(tabLayout.newTab().setCustomView((View) g0(R$string.user_center_tv_download_web_link_web_link)), false);
            tabLayout.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new c(this));
            int m11 = RangesKt.m(this.f69599b, 0, 1);
            this.f69599b = m11;
            TabLayout.Tab tabAt = tabLayout.getTabAt(m11);
            if (tabAt != null) {
                tabAt.select();
            }
            for (int i11 = 0; i11 < 2; i11++) {
                TabLayout.Tab tabAt2 = tabLayout.getTabAt(i11);
                if (tabAt2 != null) {
                    if (tabAt2.getPosition() == this.f69599b) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    x0(tabAt2, z10);
                }
            }
            this.f69601d = false;
        }
    }

    private final void t0(d.b bVar) {
        boolean z10;
        w p11 = getChildFragmentManager().p();
        Intrinsics.g(p11, "beginTransaction(...)");
        Fragment i02 = i0(p11, "tag_tv_download_web", bVar.b());
        Fragment i03 = i0(p11, "tag_web_link_web", bVar.c());
        if (this.f69599b == 0) {
            p11.y(i02);
            p11.p(i03);
        } else {
            p11.p(i02);
            p11.y(i03);
        }
        p11.i();
        if (StringsKt.q0(bVar.b()) || StringsKt.q0(bVar.c())) {
            z10 = false;
        } else {
            z10 = true;
        }
        j0(z10);
    }

    /* access modifiers changed from: private */
    public final void u0() {
        Fragment fragment;
        Fragment fragment2;
        if (this.f69602e != null) {
            Fragment k02 = getChildFragmentManager().k0("tag_tv_download_web");
            Fragment k03 = getChildFragmentManager().k0("tag_web_link_web");
            if (!getChildFragmentManager().T0()) {
                w p11 = getChildFragmentManager().p();
                if (k02 != null) {
                    if (k02.isAdded()) {
                        fragment2 = k02;
                    } else {
                        fragment2 = null;
                    }
                    if (fragment2 != null) {
                        p11.p(fragment2);
                    }
                }
                if (k03 != null) {
                    if (k03.isAdded()) {
                        fragment = k03;
                    } else {
                        fragment = null;
                    }
                    if (fragment != null) {
                        p11.p(fragment);
                    }
                }
                if (this.f69599b == 0) {
                    if (k02 != null) {
                        if (!k02.isAdded()) {
                            k02 = null;
                        }
                        if (k02 != null) {
                            p11.y(k02);
                        }
                    }
                } else if (k03 != null) {
                    if (!k03.isAdded()) {
                        k03 = null;
                    }
                    if (k03 != null) {
                        p11.y(k03);
                    }
                }
                p11.i();
            }
        }
    }

    private final void v0() {
        HashMap g11;
        this.f69600c = SystemClock.elapsedRealtime();
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
            String str = (String) g11.remove("load_duration");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0012, code lost:
        if (r1.u() == true) goto L_0x0016;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void w0() {
        /*
            r3 = this;
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Class<com.transsion.memberapi.IPremiumApi> r2 = com.transsion.memberapi.IPremiumApi.class
            java.lang.Object r1 = com.therouter.TheRouter.d(r2, r1)
            com.transsion.memberapi.IPremiumApi r1 = (com.transsion.memberapi.IPremiumApi) r1
            if (r1 == 0) goto L_0x0015
            boolean r1 = r1.u()
            r2 = 1
            if (r1 != r2) goto L_0x0015
            goto L_0x0016
        L_0x0015:
            r2 = r0
        L_0x0016:
            g4.a r1 = r3.getMViewBinding()
            fw.p0 r1 = (fw.p0) r1
            if (r1 == 0) goto L_0x002a
            androidx.constraintlayout.widget.Group r1 = r1.f73465g
            if (r1 == 0) goto L_0x002a
            if (r2 == 0) goto L_0x0025
            goto L_0x0027
        L_0x0025:
            r0 = 8
        L_0x0027:
            r1.setVisibility(r0)
        L_0x002a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.tvlink.TvDownloadWebLinkFragment.w0():void");
    }

    /* access modifiers changed from: private */
    public final void x0(TabLayout.Tab tab, boolean z10) {
        TnTextView tnTextView;
        int i11;
        float f11;
        int i12;
        View customView = tab.getCustomView();
        if (customView instanceof TnTextView) {
            tnTextView = (TnTextView) customView;
        } else {
            tnTextView = null;
        }
        if (tnTextView != null) {
            if (z10) {
                i11 = R$style.style_import_text;
            } else {
                i11 = R$style.style_regular_text;
            }
            if (z10) {
                f11 = 16.0f;
            } else {
                f11 = 14.0f;
            }
            if (z10) {
                i12 = R$color.white_100;
            } else {
                i12 = R$color.white_80;
            }
            m.q(tnTextView, i11);
            tnTextView.setTextSize(2, f11);
            tnTextView.setTextColor(androidx.core.content.b.getColor(requireContext(), i12));
        }
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        l0().b().j(getViewLifecycleOwner(), new b(new c(this)));
    }

    public void initListener() {
        p0 p0Var = (p0) getMViewBinding();
        if (p0Var != null) {
            p0Var.f73460b.setOnClickListener(new b(this));
        }
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        int i11 = 0;
        if (bundle != null) {
            i11 = bundle.getInt("state_selected_tab", 0);
        } else {
            Bundle arguments = getArguments();
            if (arguments != null) {
                i11 = arguments.getInt("arg_initial_tab_index", 0);
            }
        }
        this.f69599b = i11;
        ImageView imageView = (ImageView) view.findViewById(com.tn.lib.widget.R$id.iv_back);
        if (imageView != null) {
            imageView.setImageTintList(ColorStateList.valueOf(androidx.core.content.b.getColor(requireContext(), R$color.white_100)));
        }
        w0();
        s0();
    }

    /* renamed from: k0 */
    public p0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        p0 c11 = p0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void lazyLoadData() {
        v0();
        l0().c();
    }

    public final boolean m0() {
        WebFragmentV2 h02 = h0();
        if (h02 == null || !h02.u1()) {
            return false;
        }
        return true;
    }

    public hj.b newLogViewConfig() {
        return new hj.b("/profile/tv_download_web_link", false, 2, (DefaultConstructorMarker) null);
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        bundle.putInt("state_selected_tab", this.f69599b);
        super.onSaveInstanceState(bundle);
    }
}
