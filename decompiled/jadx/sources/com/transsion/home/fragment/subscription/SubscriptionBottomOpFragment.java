package com.transsion.home.fragment.subscription;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import bg.c;
import com.blankj.utilcode.util.d;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.commercializationapi.IPsLinkApi;
import com.transsion.home.R$id;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.room.sub.fragment.subscription.SubscriptionFragment;
import com.transsion.web.api.WebConstants;
import gl.k;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import yj.b;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/transsion/home/fragment/subscription/SubscriptionBottomOpFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lgl/k;", "<init>", "()V", "", "h0", "g0", "d0", "Landroid/view/LayoutInflater;", "inflater", "c0", "(Landroid/view/LayoutInflater;)Lgl/k;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "hidden", "onHiddenChanged", "(Z)V", "lazyLoadData", "onResume", "", "a", "I", "tabId", "", "b", "Ljava/lang/String;", "tabCode", "c", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubscriptionBottomOpFragment extends BaseFragment<k> {

    /* renamed from: c  reason: collision with root package name */
    public static final a f54383c = new a((DefaultConstructorMarker) null);

    /* renamed from: d  reason: collision with root package name */
    public static final int f54384d = 8;

    /* renamed from: a  reason: collision with root package name */
    private int f54385a = HomeTabId.Companion.e();

    /* renamed from: b  reason: collision with root package name */
    private String f54386b;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SubscriptionBottomOpFragment a(int i11, String str) {
            Bundle bundle = new Bundle();
            bundle.putInt("tab_id", i11);
            bundle.putString(WebConstants.TAB_CODE, str);
            SubscriptionBottomOpFragment subscriptionBottomOpFragment = new SubscriptionBottomOpFragment();
            subscriptionBottomOpFragment.setArguments(bundle);
            return subscriptionBottomOpFragment;
        }

        private a() {
        }
    }

    private final void d0() {
        getChildFragmentManager().p().s(R$id.bottom_op_container, SubscriptionFragment.f60580z.a()).i();
    }

    /* access modifiers changed from: private */
    public static final void e0(SubscriptionBottomOpFragment subscriptionBottomOpFragment, View view) {
        b bVar = (b) yj.a.f64358a.a(b.class);
        if (bVar != null) {
            Context requireContext = subscriptionBottomOpFragment.requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            bVar.c("", requireContext);
        }
        subscriptionBottomOpFragment.h0();
    }

    /* access modifiers changed from: private */
    public static final void f0(SubscriptionBottomOpFragment subscriptionBottomOpFragment, View view) {
        Navigator.x(TheRouter.c("/commercial/playstore"), subscriptionBottomOpFragment.requireContext(), (c) null, 2, (Object) null);
        subscriptionBottomOpFragment.g0();
    }

    private final void g0() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("module_name", "app_center");
        com.transsion.baselib.helper.a.f52514a.i(SubTabFragment.f54435u.a(this.f54385a), linkedHashMap);
    }

    private final void h0() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("module_name", "search");
        linkedHashMap.put("hot_search_word", "");
        com.transsion.baselib.helper.a.f52514a.i(SubTabFragment.f54435u.a(this.f54385a), linkedHashMap);
    }

    /* renamed from: c0 */
    public k getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        k c11 = k.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(View view, Bundle bundle) {
        int i11;
        String str;
        k kVar;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        AppCompatImageView appCompatImageView3;
        ConstraintLayout constraintLayout;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Bundle arguments = getArguments();
        if (arguments != null) {
            i11 = arguments.getInt("tab_id");
        } else {
            i11 = this.f54385a;
        }
        this.f54385a = i11;
        Bundle arguments2 = getArguments();
        ViewGroup.LayoutParams layoutParams = null;
        if (arguments2 != null) {
            str = arguments2.getString(WebConstants.TAB_CODE);
        } else {
            str = null;
        }
        this.f54386b = str;
        d0();
        k kVar2 = (k) getMViewBinding();
        if (!(kVar2 == null || (constraintLayout = kVar2.f61453f) == null)) {
            layoutParams = constraintLayout.getLayoutParams();
        }
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.b) layoutParams).topMargin = d.c();
        k kVar3 = (k) getMViewBinding();
        if (!(kVar3 == null || (appCompatImageView3 = kVar3.f61450c) == null)) {
            appCompatImageView3.setOnClickListener(new ml.a(this));
        }
        k kVar4 = (k) getMViewBinding();
        if (!(kVar4 == null || (appCompatImageView2 = kVar4.f61451d) == null)) {
            appCompatImageView2.setOnClickListener(new ml.b(this));
        }
        IPsLinkApi iPsLinkApi = (IPsLinkApi) TheRouter.d(IPsLinkApi.class, new Object[0]);
        if ((iPsLinkApi == null || !iPsLinkApi.a() || rl.a.f63042a.a()) && (kVar = (k) getMViewBinding()) != null && (appCompatImageView = kVar.f61451d) != null) {
            jg.c.g(appCompatImageView);
        }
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
        com.transsion.baseui.activity.k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public void onResume() {
        super.onResume();
    }

    public void lazyLoadData() {
    }
}
