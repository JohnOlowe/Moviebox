package com.transsion.postdetail.myactivity;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.m;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$style;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import f.j;
import java.util.HashMap;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import so.n;
import wo.d;
import wo.e;
import wo.f;
import wo.h;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 U2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001<B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\u0005J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J!\u00102\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u0010\u0005J\u0017\u00105\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b5\u0010\u0016J\u000f\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u0010\u0005J\u000f\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0005J\u000f\u00109\u001a\u000208H\u0016¢\u0006\u0004\b9\u0010:R\u001d\u0010@\u001a\u0004\u0018\u00010;8BX\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010N\u001a\u00020K8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\"\u0010T\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010P0P0O8\u0002X\u0004¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006V"}, d2 = {"Lcom/transsion/postdetail/myactivity/MyActivityFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lso/n;", "Ldz/a;", "<init>", "()V", "", "q0", "", "o0", "()Z", "", "position", "i0", "(Ljava/lang/Integer;)V", "Landroidx/fragment/app/FragmentActivity;", "x0", "()Landroidx/fragment/app/FragmentActivity;", "v0", "Lcom/transsnet/loginapi/bean/UserInfo;", "user", "m0", "(Lcom/transsnet/loginapi/bean/UserInfo;)V", "titleRes", "selected", "Landroid/widget/TextView;", "k0", "(IZ)Landroid/widget/TextView;", "Lcom/google/android/material/tabs/TabLayout$Tab;", "tab", "z0", "(Lcom/google/android/material/tabs/TabLayout$Tab;Z)V", "tabView", "A0", "(Landroid/widget/TextView;Z)V", "Landroid/content/res/ColorStateList;", "j0", "()Landroid/content/res/ColorStateList;", "y0", "isSuccess", "l0", "(Z)V", "Landroid/view/LayoutInflater;", "inflater", "n0", "(Landroid/view/LayoutInflater;)Lso/n;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "onLogin", "onResume", "onDestroyView", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lcom/transsnet/loginapi/ILoginApi;", "a", "Lkotlin/Lazy;", "getLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "loginApi", "Lcom/google/android/material/tabs/TabLayoutMediator;", "b", "Lcom/google/android/material/tabs/TabLayoutMediator;", "tabMediator", "c", "Ljava/lang/Integer;", "pendingRefreshTabIndex", "d", "Z", "isLoginDialogShowing", "", "e", "J", "loadStartedAt", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "f", "Landroidx/activity/result/b;", "loginDialogLauncher", "g", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MyActivityFragment extends BaseFragment<n> implements dz.a {

    /* renamed from: g  reason: collision with root package name */
    public static final a f58033g = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f58034a = LazyKt.b(new wo.a());

    /* renamed from: b  reason: collision with root package name */
    private TabLayoutMediator f58035b;

    /* renamed from: c  reason: collision with root package name */
    private Integer f58036c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f58037d;

    /* renamed from: e  reason: collision with root package name */
    private long f58038e;

    /* renamed from: f  reason: collision with root package name */
    private final androidx.activity.result.b f58039f;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MyActivityFragment a() {
            return new MyActivityFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements TabLayout.OnTabSelectedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MyActivityFragment f58040a;

        b(MyActivityFragment myActivityFragment) {
            this.f58040a = myActivityFragment;
        }

        public void onTabReselected(TabLayout.Tab tab) {
            Integer num;
            MyActivityFragment myActivityFragment = this.f58040a;
            if (tab != null) {
                num = Integer.valueOf(tab.getPosition());
            } else {
                num = null;
            }
            myActivityFragment.i0(num);
        }

        public void onTabSelected(TabLayout.Tab tab) {
            Integer num;
            this.f58040a.z0(tab, true);
            MyActivityFragment myActivityFragment = this.f58040a;
            if (tab != null) {
                num = Integer.valueOf(tab.getPosition());
            } else {
                num = null;
            }
            myActivityFragment.i0(num);
        }

        public void onTabUnselected(TabLayout.Tab tab) {
            this.f58040a.z0(tab, false);
        }
    }

    public MyActivityFragment() {
        androidx.activity.result.b registerForActivityResult = registerForActivityResult(new j(), new wo.b(this));
        Intrinsics.g(registerForActivityResult, "registerForActivityResult(...)");
        this.f58039f = registerForActivityResult;
    }

    private final void A0(TextView textView, boolean z10) {
        int i11;
        float f11;
        int i12;
        if (z10) {
            i11 = R$style.style_import_text;
        } else {
            i11 = R$style.style_regular_text;
        }
        m.q(textView, i11);
        if (z10) {
            f11 = 16.0f;
        } else {
            f11 = 14.0f;
        }
        textView.setTextSize(f11);
        Context requireContext = requireContext();
        if (z10) {
            i12 = R$color.white_100;
        } else {
            i12 = R$color.white_80;
        }
        textView.setTextColor(androidx.core.content.b.getColor(requireContext, i12));
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi) this.f58034a.getValue();
    }

    /* access modifiers changed from: private */
    public final void i0(Integer num) {
        FragmentActivity x02;
        Intent o11;
        if (num != null && num.intValue() != 0) {
            ILoginApi loginApi = getLoginApi();
            if ((loginApi == null || !loginApi.a()) && (x02 = x0()) != null) {
                this.f58036c = num;
                if (!this.f58037d) {
                    this.f58037d = true;
                    ILoginApi loginApi2 = getLoginApi();
                    if (loginApi2 != null && (o11 = loginApi2.o(x02)) != null) {
                        this.f58039f.a(o11);
                    }
                }
            }
        }
    }

    private final ColorStateList j0() {
        return new ColorStateList(new int[][]{new int[]{16842913}, new int[0]}, new int[]{androidx.core.content.b.getColor(requireContext(), R$color.white_100), androidx.core.content.b.getColor(requireContext(), R$color.white_80)});
    }

    private final TextView k0(int i11, boolean z10) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        TnTextView tnTextView = new TnTextView(requireContext);
        tnTextView.setText(i11);
        tnTextView.setIncludeFontPadding(false);
        tnTextView.setGravity(17);
        tnTextView.setTextColor(j0());
        A0(tnTextView, z10);
        return tnTextView;
    }

    private final void l0(boolean z10) {
        long j11;
        HashMap g11;
        hj.b logViewConfig;
        if (this.f58038e > 0) {
            j11 = SystemClock.elapsedRealtime() - this.f58038e;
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
        this.f58038e = 0;
    }

    private final void m0(UserInfo userInfo) {
        RecyclerView.Adapter adapter;
        String str;
        UserInfo i11;
        ViewPager2 viewPager2;
        n nVar = (n) getMViewBinding();
        h hVar = null;
        if (nVar == null || (viewPager2 = nVar.f63463g) == null) {
            adapter = null;
        } else {
            adapter = viewPager2.getAdapter();
        }
        if (adapter instanceof h) {
            hVar = (h) adapter;
        }
        if (hVar != null) {
            ILoginApi loginApi = getLoginApi();
            if (loginApi == null || (i11 = loginApi.i()) == null || (str = i11.getUserId()) == null) {
                str = userInfo.getUserId();
            }
            hVar.i(str);
        }
    }

    private final boolean o0() {
        String str;
        UserInfo i11;
        n nVar = (n) getMViewBinding();
        if (nVar == null) {
            return false;
        }
        ILoginApi loginApi = getLoginApi();
        if (loginApi == null || (i11 = loginApi.i()) == null) {
            str = null;
        } else {
            str = i11.getUserId();
        }
        h hVar = new h(this, str);
        nVar.f63463g.setAdapter(hVar);
        nVar.f63463g.setOffscreenPageLimit(3);
        TabLayoutMediator tabLayoutMediator = new TabLayoutMediator(nVar.f63460d, nVar.f63463g, new d(this, hVar));
        tabLayoutMediator.attach();
        this.f58035b = tabLayoutMediator;
        nVar.f63460d.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new b(this));
        nVar.f63463g.setCurrentItem(0, false);
        return true;
    }

    /* access modifiers changed from: private */
    public static final void p0(MyActivityFragment myActivityFragment, h hVar, TabLayout.Tab tab, int i11) {
        boolean z10;
        Intrinsics.h(tab, "tab");
        int k11 = hVar.k(i11);
        if (i11 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        tab.setCustomView((View) myActivityFragment.k0(k11, z10));
    }

    private final void q0() {
        AppCompatImageView appCompatImageView;
        n nVar = (n) getMViewBinding();
        if (nVar != null && (appCompatImageView = nVar.f63458b) != null) {
            c.c(appCompatImageView, 0, new wo.c(this), 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit r0(MyActivityFragment myActivityFragment, View view) {
        Intrinsics.h(view, "it");
        FragmentActivity activity = myActivityFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final ILoginApi s0() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final void t0(MyActivityFragment myActivityFragment, ActivityResult activityResult) {
        Intrinsics.h(activityResult, "it");
        myActivityFragment.v0();
    }

    /* access modifiers changed from: private */
    public static final void u0(MyActivityFragment myActivityFragment, UserInfo userInfo) {
        if (myActivityFragment.x0() != null) {
            myActivityFragment.m0(userInfo);
        }
    }

    private final void v0() {
        this.f58037d = false;
        ILoginApi loginApi = getLoginApi();
        if (loginApi == null || !loginApi.a()) {
            this.f58036c = null;
            n nVar = (n) getMViewBinding();
            if (nVar != null) {
                nVar.f63463g.post(new e(this, nVar));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void w0(MyActivityFragment myActivityFragment, n nVar) {
        if (myActivityFragment.x0() != null && nVar.f63463g.getCurrentItem() != 0) {
            nVar.f63463g.setCurrentItem(0, false);
        }
    }

    private final FragmentActivity x0() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return null;
        }
        return activity;
    }

    private final void y0() {
        HashMap g11;
        this.f58038e = SystemClock.elapsedRealtime();
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
            String str = (String) g11.remove("load_duration");
        }
    }

    /* access modifiers changed from: private */
    public final void z0(TabLayout.Tab tab, boolean z10) {
        KeyEvent.Callback callback;
        TextView textView = null;
        if (tab != null) {
            callback = tab.getCustomView();
        } else {
            callback = null;
        }
        if (callback instanceof TextView) {
            textView = (TextView) callback;
        }
        if (textView != null) {
            A0(textView, z10);
            textView.setSelected(z10);
        }
    }

    public void initView(View view, Bundle bundle) {
        ConstraintLayout b11;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        n nVar = (n) getMViewBinding();
        if (!(nVar == null || (b11 = nVar.getRoot()) == null)) {
            c.e(b11);
        }
        ILoginApi loginApi = getLoginApi();
        if (loginApi != null) {
            loginApi.g(this);
        }
        y0();
        q0();
        l0(o0());
    }

    /* renamed from: n0 */
    public n getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        n c11 = n.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public hj.b newLogViewConfig() {
        return new hj.b("/profile/my_activity", false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroyView() {
        ViewPager2 viewPager2;
        ILoginApi loginApi = getLoginApi();
        if (loginApi != null) {
            loginApi.p(this);
        }
        this.f58036c = null;
        this.f58037d = false;
        TabLayoutMediator tabLayoutMediator = this.f58035b;
        if (tabLayoutMediator != null) {
            tabLayoutMediator.detach();
        }
        this.f58035b = null;
        n nVar = (n) getMViewBinding();
        if (!(nVar == null || (viewPager2 = nVar.f63463g) == null)) {
            viewPager2.setAdapter((RecyclerView.Adapter) null);
        }
        super.onDestroyView();
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        this.f58036c = null;
        this.f58037d = false;
        n nVar = (n) getMViewBinding();
        if (nVar != null) {
            nVar.f63463g.post(new f(this, userInfo));
        }
    }

    public void onLogout() {
        a.C0800a.b(this);
    }

    public void onResume() {
        super.onResume();
        ILoginApi loginApi = getLoginApi();
        if (loginApi == null || !loginApi.a()) {
            this.f58037d = false;
        }
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        a.C0800a.c(this, userInfo);
    }

    public void lazyLoadData() {
    }
}
