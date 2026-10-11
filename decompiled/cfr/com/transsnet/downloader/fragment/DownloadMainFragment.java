/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import ak.g;
import ak.o;
import ak.x;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.a;
import androidx.activity.result.b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.gyf.immersionbar.ImmersionBar;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.ad.view.ScrollDetectFrameLayout;
import com.transsion.ad.view.ScrollDetectFrameLayout$a;
import com.transsion.baselib.helper.f;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.IPremiumApi$a;
import com.transsion.wrapperad.view.BiddingFloatingIrregularAnimationView;
import com.transsion.wrapperad.view.DownloadTopIrregularView;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.activity.DownloadPanelActivity;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.fragment.DownloadMainFragment$a;
import com.transsnet.downloader.fragment.DownloadMainFragment$b;
import com.transsnet.downloader.fragment.DownloadMainFragment$c;
import com.transsnet.downloader.fragment.DownloadMainFragment$special$$inlined$activityViewModels$default$1;
import com.transsnet.downloader.fragment.DownloadMainFragment$special$$inlined$activityViewModels$default$2;
import com.transsnet.downloader.fragment.FileManagerFragment;
import com.transsnet.downloader.fragment.e0;
import com.transsnet.downloader.fragment.f0;
import com.transsnet.downloader.fragment.g0;
import com.transsnet.downloader.fragment.h0;
import com.transsnet.downloader.fragment.i0;
import com.transsnet.downloader.fragment.j0;
import com.transsnet.downloader.fragment.k0;
import com.transsnet.downloader.lottery.LotteryTipView;
import com.transsnet.downloader.ugc.fragment.UGCDownloadManagerFragment;
import com.transsnet.downloader.util.d;
import com.transsnet.downloader.util.k;
import com.transsnet.downloader.viewmodel.LocalFileViewModel;
import com.transsnet.downloader.viewmodel.a0;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import f.h;
import java.util.Map;
import jg.c;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a$a;
import py.w;
import ti.n;
import zm.e;

public final class DownloadMainFragment
extends BaseFragment
implements e {
    public static final DownloadMainFragment$a h;
    private Fragment a;
    private final String b;
    private final String c;
    private final Lazy d;
    private String e;
    private final b f;
    private long g;

    static {
        DownloadMainFragment$a downloadMainFragment$a;
        h = downloadMainFragment$a = new DownloadMainFragment$a(null);
    }

    public DownloadMainFragment() {
        this.b = "DownloadMain";
        this.c = "DownloadPanel";
        Object object = Reflection.b(LocalFileViewModel.class);
        Object object2 = new DownloadMainFragment$special$$inlined$activityViewModels$default$1(this);
        DownloadMainFragment$special$$inlined$activityViewModels$default$2 downloadMainFragment$special$$inlined$activityViewModels$default$2 = new DownloadMainFragment$special$$inlined$activityViewModels$default$2(this);
        this.d = object = FragmentViewModelLazyKt.a(this, (KClass)object, (Function0)object2, downloadMainFragment$special$$inlined$activityViewModels$default$2);
        this.e = "";
        object = new h();
        object2 = new f0(this);
        object = this.registerForActivityResult((f.a)object, (a)object2);
        Intrinsics.g(object, "registerForActivityResult(...)");
        this.f = object;
    }

    private final void A0() {
        boolean bl;
        boolean bl2 = this.t0();
        int n8 = 0;
        Object object = new Object[0];
        IMemberApi iMemberApi = (IMemberApi)TheRouter.d(IMemberApi.class, (Object[])object);
        if (iMemberApi != null) {
            bl = iMemberApi.f();
        } else {
            bl = false;
            iMemberApi = null;
        }
        object = (w)this.getMViewBinding();
        if (object != null && (object = ((w)object).h) != null) {
            boolean bl3 = !bl2 && bl;
            if (!bl3) {
                n8 = 8;
            }
            ((View)object).setVisibility(n8);
        }
        if (!bl2 && bl) {
            this.x0();
        }
    }

    public static /* synthetic */ void a0(DownloadMainFragment downloadMainFragment, Map map2) {
        DownloadMainFragment.y0(downloadMainFragment, map2);
    }

    public static /* synthetic */ void b0(DownloadMainFragment downloadMainFragment, View view) {
        DownloadMainFragment.s0(downloadMainFragment, view);
    }

    public static /* synthetic */ Unit c0(DownloadMainFragment downloadMainFragment, ak.n n8) {
        return DownloadMainFragment.p0(downloadMainFragment, n8);
    }

    public static /* synthetic */ Unit d0(DownloadMainFragment downloadMainFragment) {
        return DownloadMainFragment.k0(downloadMainFragment);
    }

    public static /* synthetic */ void e0(DownloadMainFragment downloadMainFragment, View view) {
        DownloadMainFragment.r0(downloadMainFragment, view);
    }

    public static /* synthetic */ void f0(DownloadMainFragment downloadMainFragment) {
        DownloadMainFragment.j0(downloadMainFragment);
    }

    public static /* synthetic */ void g0(DownloadMainFragment downloadMainFragment, View view) {
        DownloadMainFragment.q0(downloadMainFragment, view);
    }

    public static final /* synthetic */ void h0(DownloadMainFragment downloadMainFragment) {
        downloadMainFragment.A0();
    }

    private final void i0() {
        Object object = (w)this.getMViewBinding();
        if (object != null && (object = ((w)object).b()) != null) {
            e0 e02 = new e0(this);
            ((View)object).post(e02);
        }
    }

    private static final void j0(DownloadMainFragment downloadMainFragment) {
        boolean bl;
        FragmentActivity fragmentActivity = downloadMainFragment.getActivity();
        if (fragmentActivity != null && !(bl = fragmentActivity.isDestroyed()) && !(bl = fragmentActivity.isFinishing())) {
            d d9 = com.transsnet.downloader.util.d.a;
            String string2 = DownloadPageType.DOWNLOAD.getPageName();
            k0 k02 = new k0(downloadMainFragment);
            d9.e(fragmentActivity, string2, k02);
        }
    }

    private static final Unit k0(DownloadMainFragment downloadMainFragment) {
        downloadMainFragment.l0();
        return Unit.a;
    }

    private final void l0() {
        Object object = a0.a;
        boolean bl = ((a0)object).a();
        if (bl) {
            object = this.getContext();
            if (object != null) {
                bf.c c9 = bf.c.a;
                c9.c((Context)object);
            }
            this.m0();
            return;
        }
        object = k.a;
        bl = ((k)object).a();
        if (bl) {
            object = Result.Companion;
            object = this.f;
            String[] stringArray = com.transsion.baselib.helper.e.a;
            stringArray = stringArray.a();
            ((b)object).a(stringArray);
            object = Unit.a;
            try {
                Result.constructor-impl(object);
            }
            catch (Throwable throwable) {
                stringArray = Result.Companion;
                Object object2 = ResultKt.a(throwable);
                Result.constructor-impl(object2);
            }
        }
    }

    private final void m0() {
        Object object = lg.a.a;
        String string2 = this.b;
        int n8 = 4;
        String string3 = "getOutsidePlayHistoricalList";
        a$a.f((a$a)object, string2, string3, false, n8, null);
        boolean bl = this.isAdded();
        if (bl) {
            object = this.n0();
            int n9 = 1;
            string3 = null;
            LocalFileViewModel.k((LocalFileViewModel)object, false, n9, null);
        }
    }

    private final LocalFileViewModel n0() {
        return (LocalFileViewModel)this.d.getValue();
    }

    private static final Unit p0(DownloadMainFragment downloadMainFragment, ak.n object) {
        int n8;
        Intrinsics.h(object, "value");
        object = ((ak.n)object).a();
        int n9 = 0;
        if (object != null && (n8 = object.length()) != 0) {
            n8 = 0;
            object = null;
        } else {
            n8 = 1;
        }
        if (n8 == 0) {
            object = (w)downloadMainFragment.getMViewBinding();
            if (object != null && (object = ((w)object).b) != null) {
                jg.c.g((View)object);
            }
            if ((object = (w)downloadMainFragment.getMViewBinding()) != null && (object = ((w)object).i) != null) {
                jg.c.g((View)object);
            }
            if ((object = (w)downloadMainFragment.getMViewBinding()) != null && (object = ((w)object).g) != null) {
                jg.c.g((View)object);
            }
        } else {
            downloadMainFragment.u0();
        }
        downloadMainFragment.v0();
        object = (w)downloadMainFragment.getMViewBinding();
        if (object != null && (object = ((w)object).k) != null) {
            o o8 = o.a;
            boolean bl = o8.i();
            if (bl) {
                n9 = 8;
            }
            ((View)object).setVisibility(n9);
        }
        downloadMainFragment.A0();
        return Unit.a;
    }

    private static final void q0(DownloadMainFragment object, View object2) {
        object2 = TheRouter.c("/download/transfer");
        object = ((Fragment)object).getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    private static final void r0(DownloadMainFragment downloadMainFragment, View object) {
        downloadMainFragment.w0();
        Context context = downloadMainFragment.getContext();
        if (context != null) {
            object = new Object[]{};
            Object object2 = object = TheRouter.d(IPremiumApi.class, object);
            object2 = (IPremiumApi)object;
            if (object2 != null) {
                DownloadMainFragment$b downloadMainFragment$b = new DownloadMainFragment$b(downloadMainFragment);
                String string2 = downloadMainFragment.e;
                int n8 = 4;
                String string3 = "downloadpage";
                String string4 = "downloads/vip_icon";
                String string5 = "";
                IPremiumApi$a.b((IPremiumApi)object2, context, downloadMainFragment$b, null, string3, string2, string4, string5, n8, null);
            }
        }
    }

    private static final void s0(DownloadMainFragment y02, View view) {
        if ((y02 = ((Fragment)y02).getActivity()) != null) {
            ((Activity)((Object)y02)).finish();
        }
    }

    private final boolean t0() {
        boolean bl = false;
        Object object = new Object[]{};
        Class<IPremiumApi> clazz = IPremiumApi.class;
        if ((object = (IPremiumApi)TheRouter.d(clazz, (Object[])object)) != null) {
            bl = object.u();
        }
        return bl;
    }

    private final void u0() {
        Object object = o.a;
        boolean bl = ((o)object).g();
        if (bl) {
            return;
        }
        object = (w)this.getMViewBinding();
        if (object != null && (object = ((w)object).b) != null) {
            ((BiddingFloatingIrregularAnimationView)object).loadAd();
        }
        if ((object = (w)this.getMViewBinding()) != null && (object = ((w)object).i) != null) {
            ((DownloadTopIrregularView)object).loadAd();
        }
        if ((object = (w)this.getMViewBinding()) != null && (object = ((w)object).g) != null) {
            ((LotteryTipView)object).onFragmentResume();
        }
    }

    private final void v0() {
        Object object;
        boolean bl;
        Object object2 = ak.g.a;
        boolean bl2 = ((g)object2).b();
        int n8 = 0;
        if (!bl2 && !(bl2 = ((o)(object2 = o.a)).i())) {
            bl2 = false;
            object2 = null;
        } else {
            bl2 = true;
        }
        if (bl2 && (bl = (object = this.a) instanceof UGCDownloadManagerFragment) || !bl2 && (bl = (object = this.a) instanceof FileManagerFragment)) {
            return;
        }
        object = this.getChildFragmentManager();
        Intrinsics.g(object, "getChildFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        Bundle bundle = this.getArguments();
        if (bundle != null) {
            String string2 = "extra_page_index";
            n8 = bundle.getInt(string2, 0);
        }
        object2 = bl2 ? new UGCDownloadManagerFragment() : FileManagerFragment.t.a(n8);
        this.a = object2;
        if (object2 != null) {
            n8 = R$id.fl_container;
            ((androidx.fragment.app.w)object).s(n8, (Fragment)object2);
        }
        ((androidx.fragment.app.w)object).j();
    }

    private final void w0() {
        f f9 = com.transsion.baselib.helper.f.a;
        String string2 = this.e;
        f9.f("downloadpage", "downloads/vip_icon", string2, "", 2);
    }

    private final void x0() {
        String string2;
        this.e = string2 = n.a.b();
        com.transsion.baselib.helper.f.a.h("downloadpage", "downloads/vip_icon", string2, "", 2);
    }

    private static final void y0(DownloadMainFragment object, Map object2) {
        Intrinsics.h(object2, "result");
        object2 = com.transsion.baselib.helper.e.a;
        Context context = ((Fragment)object).requireContext();
        boolean bl = ((com.transsion.baselib.helper.e)object2).c(context);
        if (bl) {
            ((DownloadMainFragment)object).m0();
        }
        if ((object = ((Fragment)object).getContext()) != null) {
            object2 = bf.c.a;
            ((bf.c)object2).c((Context)object);
        }
    }

    private final void z0() {
        Object object;
        Object object2 = (w)this.getMViewBinding();
        if (object2 != null && (object2 = ((w)object2).d) != null) {
            object = new DownloadMainFragment$c(this);
            ((ScrollDetectFrameLayout)object2).setOnScrollListener((ScrollDetectFrameLayout$a)object);
        }
        if ((object2 = (w)this.getMViewBinding()) != null && (object2 = ((w)object2).i) != null) {
            object = (w)this.getMViewBinding();
            object = object != null ? ((w)object).c : null;
            LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
            ((DownloadTopIrregularView)object2).setViewGroup((ViewGroup)object, lifecycleCoroutineScope);
        }
    }

    public void initData(View object, Bundle bundle) {
        Intrinsics.h(object, "view");
        super.initData((View)object, bundle);
        g0 g02 = new g0(this);
        Object object2 = object = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object2 = (FlowEventBus)object;
        String string2 = ak.n.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        ((FlowEventBus)object2).observeEvent(this, string2, lifecycle$State, a22, false, g02);
    }

    /*
     * WARNING - void declaration
     */
    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (w)this.getMViewBinding();
        if (object != null && (object = ((w)object).k) != null) {
            void var3_6;
            object2 = o.a;
            boolean n8 = ((o)object2).i();
            if (!n8) {
                boolean bl = false;
                object2 = null;
            } else {
                int n9 = 8;
            }
            ((View)object).setVisibility((int)var3_6);
        }
        if ((object = (w)this.getMViewBinding()) != null && (object = ((w)object).k) != null) {
            object2 = new h0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = (w)this.getMViewBinding()) != null && (object = ((w)object).h) != null) {
            object2 = new i0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        this.A0();
        object = this.getActivity();
        boolean bl = object instanceof DownloadPanelActivity;
        if (bl && (object = (w)this.getMViewBinding()) != null && (object = ((w)object).f) != null) {
            jg.c.k((View)object);
            object2 = new j0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        this.z0();
    }

    public void lazyLoadData() {
        this.i0();
    }

    public void logPause() {
        super.logPause();
        long l8 = this.g;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 != false) {
            l8 = SystemClock.elapsedRealtime();
            l9 = this.g;
            Object object = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("Subscription fb log duration:");
            charSequence.append(l8 -= l9);
            charSequence = charSequence.toString();
            String[] stringArray = new String[]{charSequence};
            int n8 = 4;
            a$a.r((a$a)object, "Report", stringArray, false, n8, null);
            object = com.transsion.baselib.report.e.a;
            Long l11 = l8;
            Context context = this.getContext();
            charSequence = "Subscription";
            ((com.transsion.baselib.report.e)object).n((String)charSequence, l11, context);
        }
    }

    public void logResume() {
        long l8;
        super.logResume();
        this.g = l8 = SystemClock.elapsedRealtime();
    }

    public w o0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = w.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = ImmersionBar.with(this);
        boolean bl = x.a.a() ^ true;
        ((ImmersionBar)object).statusBarDarkFont(bl).init();
        object = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        object = (IMemberApi)TheRouter.d(clazz, (Object[])object);
        if (object != null) {
            object.E(this);
        }
        this.v0();
    }

    public void onDestroy() {
        Object object = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        if ((object = (IMemberApi)TheRouter.d(clazz, (Object[])object)) != null) {
            object.t(this);
        }
        super.onDestroy();
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        if (!bl) {
            this.u0();
            this.A0();
        }
    }

    public void onMemberStateChange() {
        this.A0();
    }

    public void onResume() {
        super.onResume();
        this.u0();
        this.A0();
    }
}

