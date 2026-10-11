package com.transsion.home.fragment.bottom;

import ak.g;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.a0;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.commercializationapi.IPsLinkApi;
import com.transsion.home.R$id;
import com.transsion.home.adapter.d;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.web.api.WebConstants;
import gl.j;
import java.util.LinkedHashMap;
import jl.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004R\u0016\u0010#\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/transsion/home/fragment/bottom/BottomOpFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lgl/j;", "<init>", "()V", "", "k0", "j0", "f0", "e0", "i0", "Landroid/view/LayoutInflater;", "inflater", "d0", "(Landroid/view/LayoutInflater;)Lgl/j;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "hidden", "onHiddenChanged", "(Z)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "", "c0", "()I", "lazyLoadData", "onResume", "a", "I", "tabId", "", "b", "Ljava/lang/String;", "tabCode", "c", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class BottomOpFragment extends BaseFragment<j> {

    /* renamed from: c  reason: collision with root package name */
    public static final a f53997c = new a((DefaultConstructorMarker) null);

    /* renamed from: d  reason: collision with root package name */
    public static final int f53998d = 8;

    /* renamed from: a  reason: collision with root package name */
    private int f53999a = HomeTabId.Companion.e();

    /* renamed from: b  reason: collision with root package name */
    private String f54000b;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BottomOpFragment a(int i11, String str) {
            Bundle bundle = new Bundle();
            bundle.putInt("tab_id", i11);
            bundle.putString(WebConstants.TAB_CODE, str);
            BottomOpFragment bottomOpFragment = new BottomOpFragment();
            bottomOpFragment.setArguments(bundle);
            return bottomOpFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BottomOpFragment f54001a;

        b(BottomOpFragment bottomOpFragment) {
            this.f54001a = bottomOpFragment;
        }

        /* access modifiers changed from: private */
        public static final void b(BottomOpFragment bottomOpFragment, int i11) {
            MagicIndicator magicIndicator;
            j jVar = (j) bottomOpFragment.getMViewBinding();
            if (jVar != null && (magicIndicator = jVar.f61441h) != null) {
                magicIndicator.onPageSelected(i11);
            }
        }

        public void onPageScrollStateChanged(int i11) {
            MagicIndicator magicIndicator;
            super.onPageScrollStateChanged(i11);
            j jVar = (j) this.f54001a.getMViewBinding();
            if (jVar != null && (magicIndicator = jVar.f61441h) != null) {
                magicIndicator.onPageScrollStateChanged(i11);
            }
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            MagicIndicator magicIndicator;
            super.onPageScrolled(i11, f11, i12);
            j jVar = (j) this.f54001a.getMViewBinding();
            if (jVar != null && (magicIndicator = jVar.f61441h) != null) {
                magicIndicator.onPageScrolled(i11, f11, i12);
            }
        }

        public void onPageSelected(int i11) {
            View view;
            View view2;
            MagicIndicator magicIndicator;
            super.onPageSelected(i11);
            j jVar = (j) this.f54001a.getMViewBinding();
            if (!(jVar == null || (magicIndicator = jVar.f61441h) == null)) {
                magicIndicator.post(new c(this.f54001a, i11));
            }
            if (i11 == 0) {
                j jVar2 = (j) this.f54001a.getMViewBinding();
                if (jVar2 != null && (view2 = jVar2.f61443j) != null) {
                    view2.setVisibility(8);
                    return;
                }
                return;
            }
            j jVar3 = (j) this.f54001a.getMViewBinding();
            if (jVar3 != null && (view = jVar3.f61443j) != null) {
                view.setVisibility(0);
            }
        }
    }

    private final void e0() {
        MagicIndicator magicIndicator;
        FrameLayout frameLayout;
        j jVar = (j) getMViewBinding();
        if (!(jVar == null || (frameLayout = jVar.f61435b) == null)) {
            jg.c.h(frameLayout);
        }
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        commonNavigator.setAdapter(new d((j) getMViewBinding()));
        j jVar2 = (j) getMViewBinding();
        if (jVar2 != null && (magicIndicator = jVar2.f61441h) != null) {
            magicIndicator.setNavigator(commonNavigator);
        }
    }

    private final void f0() {
        String str;
        View view;
        MagicIndicator magicIndicator;
        ViewPager2 viewPager2;
        j jVar = (j) getMViewBinding();
        if (!(jVar == null || (viewPager2 = jVar.f61444k) == null)) {
            jg.c.h(viewPager2);
        }
        j jVar2 = (j) getMViewBinding();
        if (!(jVar2 == null || (magicIndicator = jVar2.f61441h) == null)) {
            jg.c.h(magicIndicator);
        }
        j jVar3 = (j) getMViewBinding();
        if (!(jVar3 == null || (view = jVar3.f61443j) == null)) {
            jg.c.h(view);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString(WebConstants.TAB_CODE);
        } else {
            str = null;
        }
        getChildFragmentManager().p().s(R$id.bottom_op_container, SubTabFragment.f54435u.b(this.f53999a, str)).i();
    }

    /* access modifiers changed from: private */
    public static final void g0(BottomOpFragment bottomOpFragment, View view) {
        yj.b bVar = (yj.b) yj.a.f64358a.a(yj.b.class);
        if (bVar != null) {
            Context requireContext = bottomOpFragment.requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            bVar.c("", requireContext);
        }
        bottomOpFragment.k0();
    }

    /* access modifiers changed from: private */
    public static final void h0(BottomOpFragment bottomOpFragment, View view) {
        Navigator.x(TheRouter.c("/commercial/playstore"), bottomOpFragment.requireContext(), (bg.c) null, 2, (Object) null);
        bottomOpFragment.j0();
    }

    private final void i0() {
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        j jVar = (j) getMViewBinding();
        if (jVar != null) {
            viewPager2 = jVar.f61444k;
        } else {
            viewPager2 = null;
        }
        com.transsion.home.adapter.c cVar = new com.transsion.home.adapter.c(viewPager2, this.f53999a, this.f54000b, this);
        j jVar2 = (j) getMViewBinding();
        if (jVar2 != null) {
            jVar2.f61444k.setAdapter(cVar);
        }
        j jVar3 = (j) getMViewBinding();
        if (jVar3 != null && (viewPager22 = jVar3.f61444k) != null) {
            viewPager22.registerOnPageChangeCallback(new b(this));
        }
    }

    private final void j0() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("module_name", "app_center");
        com.transsion.baselib.helper.a.f52514a.i(SubTabFragment.f54435u.a(this.f53999a), linkedHashMap);
    }

    private final void k0() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("module_name", "search");
        linkedHashMap.put("hot_search_word", "");
        com.transsion.baselib.helper.a.f52514a.i(SubTabFragment.f54435u.a(this.f53999a), linkedHashMap);
    }

    public final int c0() {
        int a11 = a0.a(56.0f) + com.blankj.utilcode.util.d.c();
        if (this.f53999a == HomeTabId.Companion.e()) {
            return a11 + a0.a(22.0f);
        }
        return a11;
    }

    /* renamed from: d0 */
    public j getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        j c11 = j.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(View view, Bundle bundle) {
        int i11;
        String str;
        j jVar;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        TnTextView tnTextView;
        ConstraintLayout constraintLayout;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Bundle arguments = getArguments();
        if (arguments != null) {
            i11 = arguments.getInt("tab_id");
        } else {
            i11 = this.f53999a;
        }
        this.f53999a = i11;
        Bundle arguments2 = getArguments();
        ViewGroup.LayoutParams layoutParams = null;
        if (arguments2 != null) {
            str = arguments2.getString(WebConstants.TAB_CODE);
        } else {
            str = null;
        }
        this.f54000b = str;
        if (this.f53999a != HomeTabId.Companion.e() || g.f50097a.b()) {
            f0();
        } else {
            i0();
            e0();
        }
        j jVar2 = (j) getMViewBinding();
        if (!(jVar2 == null || (constraintLayout = jVar2.f61439f) == null)) {
            layoutParams = constraintLayout.getLayoutParams();
        }
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.b) layoutParams).topMargin = com.blankj.utilcode.util.d.c();
        j jVar3 = (j) getMViewBinding();
        if (!(jVar3 == null || (tnTextView = jVar3.f61440g) == null)) {
            tnTextView.setOnClickListener(new jl.a(this));
        }
        j jVar4 = (j) getMViewBinding();
        if (!(jVar4 == null || (appCompatImageView2 = jVar4.f61437d) == null)) {
            appCompatImageView2.setOnClickListener(new jl.b(this));
        }
        IPsLinkApi iPsLinkApi = (IPsLinkApi) TheRouter.d(IPsLinkApi.class, new Object[0]);
        if ((iPsLinkApi == null || !iPsLinkApi.a() || rl.a.f63042a.a()) && (jVar = (j) getMViewBinding()) != null && (appCompatImageView = jVar.f61437d) != null) {
            jg.c.g(appCompatImageView);
        }
    }

    public hj.b newLogViewConfig() {
        String str = this.f54000b;
        if (str == null) {
            str = "BottomOpFragment: " + this.f53999a;
        }
        return new hj.b(str, false, 2, (DefaultConstructorMarker) null);
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (isResumed()) {
            if (z10) {
                logPause();
            } else {
                logResume();
            }
        }
        k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public void onResume() {
        super.onResume();
    }

    public void lazyLoadData() {
    }
}
