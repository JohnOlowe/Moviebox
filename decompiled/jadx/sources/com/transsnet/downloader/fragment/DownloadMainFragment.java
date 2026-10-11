package com.transsnet.downloader.fragment;

import ak.g;
import ak.n;
import ak.o;
import ak.x;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.v;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.gyf.immersionbar.ImmersionBar;
import com.mbridge.msdk.MBridgeConstans;
import com.noober.background.view.BLTextView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.ad.view.ScrollDetectFrameLayout;
import com.transsion.baselib.helper.f;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.wrapperad.view.BiddingFloatingIrregularAnimationView;
import com.transsion.wrapperad.view.DownloadTopIrregularView;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.activity.DownloadPanelActivity;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.lottery.LotteryTipView;
import com.transsnet.downloader.ugc.fragment.UGCDownloadManagerFragment;
import com.transsnet.downloader.util.k;
import com.transsnet.downloader.viewmodel.LocalFileViewModel;
import com.transsnet.downloader.viewmodel.a0;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import f.h;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import lg.a;
import py.w;
import zm.e;

@SourceDebugExtension
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 E2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001*B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0005J!\u0010 \u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0005J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0005R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002XD¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00102\u001a\u00020-8\u0002XD¢\u0006\u0006\n\u0004\b1\u0010/R\u001b\u00108\u001a\u0002038BX\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0016\u0010:\u001a\u00020-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010/R.\u0010@\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020- =*\n\u0012\u0004\u0012\u00020-\u0018\u00010<0<0;8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadMainFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lpy/w;", "Lzm/e;", "<init>", "()V", "", "A0", "x0", "w0", "", "t0", "()Z", "v0", "i0", "l0", "m0", "u0", "z0", "Landroid/view/LayoutInflater;", "inflater", "o0", "(Landroid/view/LayoutInflater;)Lpy/w;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "initData", "onMemberStateChange", "onResume", "hidden", "onHiddenChanged", "(Z)V", "onDestroy", "logResume", "logPause", "Landroidx/fragment/app/Fragment;", "a", "Landroidx/fragment/app/Fragment;", "contentFragment", "", "b", "Ljava/lang/String;", "TAG", "c", "FRAGMENT_TAG", "Lcom/transsnet/downloader/viewmodel/LocalFileViewModel;", "d", "Lkotlin/Lazy;", "n0", "()Lcom/transsnet/downloader/viewmodel/LocalFileViewModel;", "mLocalFileViewModel", "e", "speedUpTipTraceId", "Landroidx/activity/result/b;", "", "kotlin.jvm.PlatformType", "f", "Landroidx/activity/result/b;", "requestMultiplePermission", "", "g", "J", "resumeTimeStamp", "h", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadMainFragment extends BaseFragment<w> implements e {

    /* renamed from: h  reason: collision with root package name */
    public static final a f70884h = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private Fragment f70885a;

    /* renamed from: b  reason: collision with root package name */
    private final String f70886b = "DownloadMain";

    /* renamed from: c  reason: collision with root package name */
    private final String f70887c = "DownloadPanel";

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f70888d = FragmentViewModelLazyKt.a(this, Reflection.b(LocalFileViewModel.class), new DownloadMainFragment$special$$inlined$activityViewModels$default$1(this), new DownloadMainFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: e  reason: collision with root package name */
    private String f70889e = "";

    /* renamed from: f  reason: collision with root package name */
    private final androidx.activity.result.b f70890f;

    /* renamed from: g  reason: collision with root package name */
    private long f70891g;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DownloadMainFragment a(int i11) {
            DownloadMainFragment downloadMainFragment = new DownloadMainFragment();
            downloadMainFragment.setArguments(d.b(TuplesKt.a("extra_page_index", Integer.valueOf(i11))));
            return downloadMainFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class c implements ScrollDetectFrameLayout.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadMainFragment f70893a;

        c(DownloadMainFragment downloadMainFragment) {
            this.f70893a = downloadMainFragment;
        }

        public void a() {
            BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView;
            w wVar = (w) this.f70893a.getMViewBinding();
            if (wVar != null && (biddingFloatingIrregularAnimationView = wVar.f76666b) != null) {
                biddingFloatingIrregularAnimationView.changeState(false);
            }
        }

        public void b() {
            BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView;
            w wVar = (w) this.f70893a.getMViewBinding();
            if (wVar != null && (biddingFloatingIrregularAnimationView = wVar.f76666b) != null) {
                biddingFloatingIrregularAnimationView.changeState(true);
            }
        }

        public void c(float f11, float f12, ScrollDetectFrameLayout.ScrollDirection scrollDirection) {
            DownloadTopIrregularView downloadTopIrregularView;
            Intrinsics.h(scrollDirection, "direction");
            w wVar = (w) this.f70893a.getMViewBinding();
            if (wVar != null && (downloadTopIrregularView = wVar.f76673i) != null) {
                downloadTopIrregularView.onScroll(f11, f12, scrollDirection);
            }
        }
    }

    public DownloadMainFragment() {
        androidx.activity.result.b registerForActivityResult = registerForActivityResult(new h(), new f0(this));
        Intrinsics.g(registerForActivityResult, "registerForActivityResult(...)");
        this.f70890f = registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public final void A0() {
        boolean z10;
        BLTextView bLTextView;
        boolean z11;
        boolean t02 = t0();
        int i11 = 0;
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            z10 = iMemberApi.f();
        } else {
            z10 = false;
        }
        w wVar = (w) getMViewBinding();
        if (!(wVar == null || (bLTextView = wVar.f76672h) == null)) {
            if (t02 || !z10) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (!z11) {
                i11 = 8;
            }
            bLTextView.setVisibility(i11);
        }
        if (!t02 && z10) {
            x0();
        }
    }

    private final void i0() {
        ScrollDetectFrameLayout b11;
        w wVar = (w) getMViewBinding();
        if (wVar != null && (b11 = wVar.getRoot()) != null) {
            b11.post(new e0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void j0(DownloadMainFragment downloadMainFragment) {
        FragmentActivity activity = downloadMainFragment.getActivity();
        if (activity != null && !activity.isDestroyed() && !activity.isFinishing()) {
            com.transsnet.downloader.util.d.f71896a.e(activity, DownloadPageType.DOWNLOAD.getPageName(), new k0(downloadMainFragment));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit k0(DownloadMainFragment downloadMainFragment) {
        downloadMainFragment.l0();
        return Unit.f74408a;
    }

    private final void l0() {
        if (a0.f72043a.a()) {
            Context context = getContext();
            if (context != null) {
                bf.c.f36111a.c(context);
            }
            m0();
        } else if (k.f71919a.a()) {
            try {
                Result.Companion companion = Result.Companion;
                this.f70890f.a(com.transsion.baselib.helper.e.f52519a.a());
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    private final void m0() {
        a.C0299a.f(lg.a.f27369a, this.f70886b, "getOutsidePlayHistoricalList", false, 4, (Object) null);
        if (isAdded()) {
            LocalFileViewModel.k(n0(), false, 1, (Object) null);
        }
    }

    private final LocalFileViewModel n0() {
        return (LocalFileViewModel) this.f70888d.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit p0(DownloadMainFragment downloadMainFragment, n nVar) {
        boolean z10;
        GradientTextView gradientTextView;
        LotteryTipView lotteryTipView;
        DownloadTopIrregularView downloadTopIrregularView;
        BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView;
        Intrinsics.h(nVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        String a11 = nVar.a();
        int i11 = 0;
        if (a11 == null || a11.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            w wVar = (w) downloadMainFragment.getMViewBinding();
            if (!(wVar == null || (biddingFloatingIrregularAnimationView = wVar.f76666b) == null)) {
                jg.c.g(biddingFloatingIrregularAnimationView);
            }
            w wVar2 = (w) downloadMainFragment.getMViewBinding();
            if (!(wVar2 == null || (downloadTopIrregularView = wVar2.f76673i) == null)) {
                jg.c.g(downloadTopIrregularView);
            }
            w wVar3 = (w) downloadMainFragment.getMViewBinding();
            if (!(wVar3 == null || (lotteryTipView = wVar3.f76671g) == null)) {
                jg.c.g(lotteryTipView);
            }
        } else {
            downloadMainFragment.u0();
        }
        downloadMainFragment.v0();
        w wVar4 = (w) downloadMainFragment.getMViewBinding();
        if (!(wVar4 == null || (gradientTextView = wVar4.f76675k) == null)) {
            if (o.f50104a.i()) {
                i11 = 8;
            }
            gradientTextView.setVisibility(i11);
        }
        downloadMainFragment.A0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void q0(DownloadMainFragment downloadMainFragment, View view) {
        Navigator.x(TheRouter.c("/download/transfer"), downloadMainFragment.getContext(), (bg.c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void r0(DownloadMainFragment downloadMainFragment, View view) {
        downloadMainFragment.w0();
        Context context = downloadMainFragment.getContext();
        if (context != null) {
            IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
            if (iPremiumApi != null) {
                IPremiumApi.a.b(iPremiumApi, context, new b(downloadMainFragment), (Function0) null, "downloadpage", downloadMainFragment.f70889e, "downloads/vip_icon", "", 4, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(DownloadMainFragment downloadMainFragment, View view) {
        FragmentActivity activity = downloadMainFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final boolean t0() {
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi != null) {
            return iPremiumApi.u();
        }
        return false;
    }

    private final void u0() {
        LotteryTipView lotteryTipView;
        DownloadTopIrregularView downloadTopIrregularView;
        BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView;
        if (!o.f50104a.g()) {
            w wVar = (w) getMViewBinding();
            if (!(wVar == null || (biddingFloatingIrregularAnimationView = wVar.f76666b) == null)) {
                biddingFloatingIrregularAnimationView.loadAd();
            }
            w wVar2 = (w) getMViewBinding();
            if (!(wVar2 == null || (downloadTopIrregularView = wVar2.f76673i) == null)) {
                downloadTopIrregularView.loadAd();
            }
            w wVar3 = (w) getMViewBinding();
            if (wVar3 != null && (lotteryTipView = wVar3.f76671g) != null) {
                lotteryTipView.onFragmentResume();
            }
        }
    }

    private final void v0() {
        boolean z10;
        Fragment fragment;
        int i11 = 0;
        if (g.f50097a.b() || o.f50104a.i()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && (this.f70885a instanceof UGCDownloadManagerFragment)) {
            return;
        }
        if (z10 || !(this.f70885a instanceof FileManagerFragment)) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            androidx.fragment.app.w p11 = childFragmentManager.p();
            Intrinsics.g(p11, "beginTransaction()");
            Bundle arguments = getArguments();
            if (arguments != null) {
                i11 = arguments.getInt("extra_page_index", 0);
            }
            if (z10) {
                fragment = new UGCDownloadManagerFragment();
            } else {
                fragment = FileManagerFragment.f2184t.a(i11);
            }
            this.f70885a = fragment;
            if (fragment != null) {
                p11.s(R$id.fl_container, fragment);
            }
            p11.j();
        }
    }

    private final void w0() {
        f.f52521a.f("downloadpage", "downloads/vip_icon", this.f70889e, "", 2);
    }

    private final void x0() {
        String b11 = ti.n.f63665a.b();
        this.f70889e = b11;
        f.f52521a.h("downloadpage", "downloads/vip_icon", b11, "", 2);
    }

    /* access modifiers changed from: private */
    public static final void y0(DownloadMainFragment downloadMainFragment, Map map) {
        Intrinsics.h(map, "result");
        if (com.transsion.baselib.helper.e.f52519a.c(downloadMainFragment.requireContext())) {
            downloadMainFragment.m0();
        }
        Context context = downloadMainFragment.getContext();
        if (context != null) {
            bf.c.f36111a.c(context);
        }
    }

    private final void z0() {
        DownloadTopIrregularView downloadTopIrregularView;
        ConstraintLayout constraintLayout;
        ScrollDetectFrameLayout scrollDetectFrameLayout;
        w wVar = (w) getMViewBinding();
        if (!(wVar == null || (scrollDetectFrameLayout = wVar.f76668d) == null)) {
            scrollDetectFrameLayout.setOnScrollListener(new c(this));
        }
        w wVar2 = (w) getMViewBinding();
        if (wVar2 != null && (downloadTopIrregularView = wVar2.f76673i) != null) {
            w wVar3 = (w) getMViewBinding();
            if (wVar3 != null) {
                constraintLayout = wVar3.f76667c;
            } else {
                constraintLayout = null;
            }
            downloadTopIrregularView.setViewGroup(constraintLayout, v.a(this));
        }
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initData(view, bundle);
        g0 g0Var = new g0(this);
        String name = n.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, g0Var);
    }

    public void initView(View view, Bundle bundle) {
        w wVar;
        AppCompatImageView appCompatImageView;
        BLTextView bLTextView;
        GradientTextView gradientTextView;
        GradientTextView gradientTextView2;
        int i11;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        w wVar2 = (w) getMViewBinding();
        if (!(wVar2 == null || (gradientTextView2 = wVar2.f76675k) == null)) {
            if (!o.f50104a.i()) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            gradientTextView2.setVisibility(i11);
        }
        w wVar3 = (w) getMViewBinding();
        if (!(wVar3 == null || (gradientTextView = wVar3.f76675k) == null)) {
            gradientTextView.setOnClickListener(new h0(this));
        }
        w wVar4 = (w) getMViewBinding();
        if (!(wVar4 == null || (bLTextView = wVar4.f76672h) == null)) {
            bLTextView.setOnClickListener(new i0(this));
        }
        A0();
        if (!(!(getActivity() instanceof DownloadPanelActivity) || (wVar = (w) getMViewBinding()) == null || (appCompatImageView = wVar.f76670f) == null)) {
            jg.c.k(appCompatImageView);
            appCompatImageView.setOnClickListener(new j0(this));
        }
        z0();
    }

    public void lazyLoadData() {
        i0();
    }

    public void logPause() {
        super.logPause();
        if (this.f70891g != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.f70891g;
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.r(aVar, "Report", new String[]{"Subscription fb log duration:" + elapsedRealtime}, false, 4, (Object) null);
            com.transsion.baselib.report.e.f1667a.n("Subscription", Long.valueOf(elapsedRealtime), getContext());
        }
    }

    public void logResume() {
        super.logResume();
        this.f70891g = SystemClock.elapsedRealtime();
    }

    /* renamed from: o0 */
    public w getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        w c11 = w.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ImmersionBar.with((Fragment) this).statusBarDarkFont(!x.f50116a.a()).init();
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.E(this);
        }
        v0();
    }

    public void onDestroy() {
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.t(this);
        }
        super.onDestroy();
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (!z10) {
            u0();
            A0();
        }
    }

    public void onMemberStateChange() {
        A0();
    }

    public void onResume() {
        super.onResume();
        u0();
        A0();
    }

    /* compiled from: source */
    public static final class b implements zm.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadMainFragment f70892a;

        b(DownloadMainFragment downloadMainFragment) {
            this.f70892a = downloadMainFragment;
        }

        public void b() {
            this.f70892a.A0();
        }

        public void a(Integer num, String str) {
        }
    }
}
