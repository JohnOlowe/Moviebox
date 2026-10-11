package com.transsion.postdetail.layer.local;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.viewpager2.widget.ViewPager2;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.d;
import com.blankj.utilcode.util.y;
import com.tn.lib.view.SecondariesSeekBar;
import com.tn.lib.widget.R$mipmap;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.R$string;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.ScaleMode;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.ui.fragment.LocalVideoMiddleSeriesListFragment;
import com.transsion.postdetail.ui.view.LocalVideoMiddleHeaderView;
import com.transsion.postdetail.viewmodel.LocalVideoDetailViewModel;
import com.transsion.publish.view.PublishStateView;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.wrapperad.view.cardpage.NativeCardPageView;
import com.transsnet.downloader.manager.DownloadEsHelper;
import jg.c;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import net.lucode.hackware.magicindicator.MagicIndicator;
import nh.m;
import so.a0;
import so.b0;
import tn.e;

/* compiled from: source */
public final class LocalVideoMiddleLayer extends a0 {

    /* renamed from: k0  reason: collision with root package name */
    public static final a f57830k0 = new a((DefaultConstructorMarker) null);

    /* renamed from: b0  reason: collision with root package name */
    private final Fragment f57831b0;
    /* access modifiers changed from: private */

    /* renamed from: c0  reason: collision with root package name */
    public b0 f57832c0;

    /* renamed from: d0  reason: collision with root package name */
    private w0 f57833d0;

    /* renamed from: e0  reason: collision with root package name */
    private long f57834e0;

    /* renamed from: f0  reason: collision with root package name */
    private LocalVideoMiddleSeriesListFragment f57835f0;

    /* renamed from: g0  reason: collision with root package name */
    private e f57836g0;

    /* renamed from: h0  reason: collision with root package name */
    private boolean f57837h0;

    /* renamed from: i0  reason: collision with root package name */
    private boolean f57838i0;
    /* access modifiers changed from: private */

    /* renamed from: j0  reason: collision with root package name */
    public LocalBackAdHelper f57839j0;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LocalVideoMiddleLayer f57840a;

        b(LocalVideoMiddleLayer localVideoMiddleLayer) {
            this.f57840a = localVideoMiddleLayer;
        }

        public /* synthetic */ void onCreate(u uVar) {
            androidx.lifecycle.e.a(this, uVar);
        }

        public void onDestroy(u uVar) {
            LocalVideoMiddleHeaderView localVideoMiddleHeaderView;
            Intrinsics.h(uVar, "owner");
            androidx.lifecycle.e.b(this, uVar);
            LocalBackAdHelper w32 = this.f57840a.f57839j0;
            if (w32 != null) {
                w32.o();
            }
            b0 x32 = this.f57840a.f57832c0;
            if (x32 != null && (localVideoMiddleHeaderView = x32.f63284v) != null) {
                localVideoMiddleHeaderView.destroy();
            }
        }

        public /* synthetic */ void onPause(u uVar) {
            androidx.lifecycle.e.c(this, uVar);
        }

        public /* synthetic */ void onResume(u uVar) {
            androidx.lifecycle.e.d(this, uVar);
        }

        public /* synthetic */ void onStart(u uVar) {
            androidx.lifecycle.e.e(this, uVar);
        }

        public /* synthetic */ void onStop(u uVar) {
            androidx.lifecycle.e.f(this, uVar);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LocalVideoMiddleLayer(Fragment fragment) {
        super(fragment);
        Intrinsics.h(fragment, "fragment");
        this.f57831b0 = fragment;
    }

    private final w0 A3() {
        b0 b0Var;
        ViewStub viewStub;
        View inflate;
        if (!(this.f57833d0 != null || (b0Var = this.f57832c0) == null || (viewStub = b0Var.U) == null || (inflate = viewStub.inflate()) == null)) {
            a0 a11 = a0.a(inflate);
            Intrinsics.g(a11, "bind(...)");
            this.f57833d0 = new w0(a11);
        }
        return this.f57833d0;
    }

    private final LocalBackAdHelper B3() {
        LocalBackAdHelper localBackAdHelper = this.f57839j0;
        if (localBackAdHelper != null) {
            return localBackAdHelper;
        }
        LocalBackAdHelper localBackAdHelper2 = new LocalBackAdHelper("LocalVideoBackInterstitialV2Scene", v.a(this.f57831b0), new b1(this), new c1(this), false, 16, (DefaultConstructorMarker) null);
        this.f57839j0 = localBackAdHelper2;
        return localBackAdHelper2;
    }

    /* access modifiers changed from: private */
    public static final Activity C3(LocalVideoMiddleLayer localVideoMiddleLayer) {
        FragmentActivity activity = localVideoMiddleLayer.f57831b0.getActivity();
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return null;
        }
        return activity;
    }

    /* access modifiers changed from: private */
    public static final Unit D3(LocalVideoMiddleLayer localVideoMiddleLayer) {
        ConstraintLayout b11;
        b0 b0Var = localVideoMiddleLayer.f57832c0;
        if (!(b0Var == null || (b11 = b0Var.getRoot()) == null)) {
            b11.postDelayed(new d1(localVideoMiddleLayer), 200);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void E3(LocalVideoMiddleLayer localVideoMiddleLayer) {
        J3(localVideoMiddleLayer, false, 1, (Object) null);
    }

    private final void F3() {
        TextView textView;
        b0 b0Var = this.f57832c0;
        if (b0Var != null && (textView = b0Var.f63287y) != null) {
            textView.setOnClickListener(new x0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void G3(LocalVideoMiddleLayer localVideoMiddleLayer, View view) {
        if (view.isSelected()) {
            view.setSelected(false);
            localVideoMiddleLayer.M3(false);
            DownloadBean S0 = localVideoMiddleLayer.S0();
            if (S0 != null) {
                localVideoMiddleLayer.T0().G(S0);
            }
        } else if (!m.f34545a.e()) {
            h.f33286a.k(R$string.base_network_fail);
        } else {
            view.setSelected(true);
            localVideoMiddleLayer.M3(true);
            DownloadBean S02 = localVideoMiddleLayer.S0();
            if (S02 != null) {
                localVideoMiddleLayer.T0().k(S02);
            }
        }
    }

    private final void H3() {
        Fragment k02 = this.f57831b0.getChildFragmentManager().k0("LocalVideoMiddleSeriesList");
        if (k02 instanceof LocalVideoMiddleSeriesListFragment) {
            ((LocalVideoMiddleSeriesListFragment) k02).n0(true);
        }
    }

    private final void I3(boolean z10) {
        LocalVideoMiddleHeaderView localVideoMiddleHeaderView;
        FragmentActivity activity;
        try {
            Result.Companion companion = Result.Companion;
            this.f57831b0.getLifecycle().a(new b(this));
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (!z10) {
            b0 b0Var = this.f57832c0;
            if (b0Var != null && (localVideoMiddleHeaderView = b0Var.f63284v) != null) {
                localVideoMiddleHeaderView.destroy();
            }
        } else if (!e(FloatActionType.BACK) && (activity = this.f57831b0.getActivity()) != null) {
            activity.finish();
        }
    }

    static /* synthetic */ void J3(LocalVideoMiddleLayer localVideoMiddleLayer, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        localVideoMiddleLayer.I3(z10);
    }

    private final void K3() {
        String str;
        LocalBackAdHelper B3 = B3();
        DownloadBean S0 = S0();
        if (S0 != null) {
            str = S0.getGenre();
        } else {
            str = null;
        }
        B3.q(str);
    }

    private final void L3(DownloadBean downloadBean) {
        if (downloadBean != null) {
            DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
            String resourceId = downloadBean.getResourceId();
            if (resourceId == null) {
                resourceId = downloadBean.getUrl();
            }
            DownloadBean q11 = a11.q(resourceId);
            if (q11 != null) {
                downloadBean = q11;
            }
            r2(downloadBean, true);
        }
    }

    private final void M3(boolean z10) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        if (z10) {
            b0 b0Var = this.f57832c0;
            if (!(b0Var == null || (textView4 = b0Var.f63288z) == null)) {
                textView4.setText(this.f57831b0.getString(com.transsion.postdetail.R$string.download_playing_downloading_tips));
            }
            b0 b0Var2 = this.f57832c0;
            if (b0Var2 != null && (textView3 = b0Var2.f63287y) != null) {
                textView3.setText(this.f57831b0.getString(com.transsion.postdetail.R$string.download_playing_pause));
                return;
            }
            return;
        }
        b0 b0Var3 = this.f57832c0;
        if (!(b0Var3 == null || (textView2 = b0Var3.f63288z) == null)) {
            textView2.setText(this.f57831b0.getString(com.transsion.postdetail.R$string.download_playing_pause_tips));
        }
        b0 b0Var4 = this.f57832c0;
        if (b0Var4 != null && (textView = b0Var4.f63287y) != null) {
            textView.setText(this.f57831b0.getString(com.transsion.postdetail.R$string.download_playing_resume));
        }
    }

    private final void N3() {
        b0 b0Var;
        PublishStateView publishStateView;
        String str;
        String str2;
        String str3;
        DownloadBean S0 = S0();
        if (S0 != null && (b0Var = this.f57832c0) != null && (publishStateView = b0Var.f63275m) != null) {
            String groupId = S0.getGroupId();
            if (groupId == null) {
                str = "";
            } else {
                str = groupId;
            }
            String cover = S0.getCover();
            if (cover == null) {
                str2 = "";
            } else {
                str2 = cover;
            }
            String name = S0.getName();
            if (name == null) {
                str3 = "";
            } else {
                str3 = name;
            }
            PublishStateView.publishSource$default(publishStateView, 4, (String) null, (String) null, (String) null, (String) null, str, str3, str2, true, 30, (Object) null);
        }
    }

    private final void O3(String str) {
        ConstraintLayout b11;
        int k11 = com.transsion.ad.scene.a.f51559a.k("LocalVideoBackInterstitialV2Scene");
        if (System.currentTimeMillis() - com.transsion.baselib.report.launch.b.f1681a.b().getLong("show_LocalVideoBackInterstitialV2Scene_timestamp", 0) < ((long) (k11 * 60000))) {
            ii.b.d(ii.b.f61994a, "LocalVideoBackInterstitialV2Scene", false, 2, (Object) null);
            b0 b0Var = this.f57832c0;
            if (b0Var != null && (b11 = b0Var.getRoot()) != null) {
                b11.postDelayed(new a1(this), 200);
                return;
            }
            return;
        }
        R3();
    }

    /* access modifiers changed from: private */
    public static final void P3(LocalVideoMiddleLayer localVideoMiddleLayer) {
        J3(localVideoMiddleLayer, false, 1, (Object) null);
    }

    private final void Q3(boolean z10) {
        FrameLayout frameLayout;
        int i11;
        b0 b0Var = this.f57832c0;
        if (b0Var != null && (frameLayout = b0Var.f63266d) != null) {
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            frameLayout.setVisibility(i11);
        }
    }

    private final void R3() {
        String str;
        LocalBackAdHelper B3 = B3();
        DownloadBean S0 = S0();
        if (S0 != null) {
            str = S0.getGenre();
        } else {
            str = null;
        }
        B3.r(str);
    }

    private final void S3() {
        LocalVideoMiddleSeriesListFragment a11 = LocalVideoMiddleSeriesListFragment.f58429i.a();
        a11.r0(S0(), e1());
        a11.s0(new e1(this));
        a11.t0(this.f57831b0, R$id.fl_series_list_container);
        this.f57835f0 = a11;
    }

    /* access modifiers changed from: private */
    public static final Unit T3(LocalVideoMiddleLayer localVideoMiddleLayer, DownloadBean downloadBean, int i11) {
        Intrinsics.h(downloadBean, "bean");
        localVideoMiddleLayer.L3(downloadBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit U3(LocalVideoMiddleLayer localVideoMiddleLayer, DownloadBean downloadBean) {
        localVideoMiddleLayer.L3(downloadBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit V3(LocalVideoMiddleLayer localVideoMiddleLayer) {
        localVideoMiddleLayer.S3();
        return Unit.f74408a;
    }

    private final void y3(boolean z10, boolean z11) {
        long j11;
        w0 A3;
        if (z11 && (A3 = A3()) != null) {
            A3.d(z10);
        }
        if (z10) {
            j11 = RangesKt.j(this.f57834e0 + ((long) 10000), n1());
        } else {
            j11 = RangesKt.g(this.f57834e0 - ((long) 10000), 0);
        }
        this.f57834e0 = j11;
        g H = H();
        if (H != null) {
            H.seekTo(j11);
        }
    }

    static /* synthetic */ void z3(LocalVideoMiddleLayer localVideoMiddleLayer, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        localVideoMiddleLayer.y3(z10, z11);
    }

    public View A0() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.L;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public void B0(Subject subject) {
        Boolean bool;
        MagicIndicator magicIndicator;
        boolean z10;
        boolean z11;
        String str;
        super.B0(subject);
        if (!this.f57837h0) {
            this.f57837h0 = true;
            ViewPager2 viewPager2 = null;
            if (subject != null) {
                t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new LocalVideoMiddleLayer$bindMovieDetail$1(this, subject, (Continuation<? super LocalVideoMiddleLayer$bindMovieDetail$1>) null), 3, (Object) null);
                String ops = subject.getOps();
                if (ops == null || ops.length() == 0) {
                    DownloadBean S0 = S0();
                    if (S0 != null) {
                        str = S0.getOps();
                    } else {
                        str = null;
                    }
                    subject.setOps(str);
                }
            }
            if (subject == null) {
                subject = xn.a.a(S0());
            }
            a.C0299a aVar = lg.a.f27369a;
            String m12 = m1();
            Intrinsics.g(m12, "<get-TAG>(...)");
            DownloadBean S02 = S0();
            if (S02 != null) {
                bool = Boolean.valueOf(S02.isInnerSubjectRes());
            } else {
                bool = null;
            }
            a.C0299a.f(aVar, m12, "bindMovieDetail, isInnerVideo:" + bool, false, 4, (Object) null);
            Fragment fragment = this.f57831b0;
            b0 b0Var = this.f57832c0;
            if (b0Var != null) {
                magicIndicator = b0Var.f63280r;
            } else {
                magicIndicator = null;
            }
            if (b0Var != null) {
                viewPager2 = b0Var.f63283u;
            }
            ViewPager2 viewPager22 = viewPager2;
            DownloadBean S03 = S0();
            if (S03 != null) {
                z10 = S03.isInnerSubjectRes();
            } else {
                z10 = true;
            }
            this.f57836g0 = new e(fragment, subject, magicIndicator, viewPager22, "local_video_detail", true, !z10, (Function1) null, 128, (DefaultConstructorMarker) null);
            Fragment fragment2 = this.f57831b0;
            int i11 = R$id.subjectDetailLayout;
            DownloadBean S04 = S0();
            if (S04 != null) {
                z11 = S04.isInnerSubjectRes();
            } else {
                z11 = true;
            }
            new tn.g(fragment2, i11, subject, "local_video_detail", "download_subject", true, !z11);
            Q3(false);
        }
    }

    public boolean C0() {
        return false;
    }

    public ViewGroup D0() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.J;
        }
        return null;
    }

    public void E(DownloadBean downloadBean) {
        b0 b0Var;
        TextView textView;
        TextView textView2;
        String str;
        String str2;
        b0 b0Var2;
        FrameLayout frameLayout;
        Intrinsics.h(downloadBean, "bean");
        super.E(downloadBean);
        int status = downloadBean.getStatus();
        String str3 = null;
        if (status == 1 || status == 2 || status == 3) {
            if (!this.f57838i0) {
                DownloadBean S0 = S0();
                if (S0 != null) {
                    str = S0.getSubjectId();
                } else {
                    str = null;
                }
                if (Intrinsics.c(str, downloadBean.getSubjectId())) {
                    a.C0299a aVar = lg.a.f27369a;
                    String m12 = m1();
                    Intrinsics.g(m12, "<get-TAG>(...)");
                    a.C0299a.v(aVar, m12, "onDownloadCallback, refresh  epse = " + downloadBean.getEpse(), false, 4, (Object) null);
                    this.f57838i0 = true;
                    o1().h(S0());
                }
            }
            String resourceId = downloadBean.getResourceId();
            DownloadBean S02 = S0();
            if (S02 != null) {
                str3 = S02.getResourceId();
            }
            if (Intrinsics.c(resourceId, str3) && (b0Var = this.f57832c0) != null && (textView = b0Var.f63287y) != null && !textView.isSelected()) {
                b0 b0Var3 = this.f57832c0;
                if (!(b0Var3 == null || (textView2 = b0Var3.f63287y) == null)) {
                    textView2.setSelected(true);
                }
                M3(true);
            }
        } else if (status == 5) {
            a.C0299a aVar2 = lg.a.f27369a;
            String m13 = m1();
            Intrinsics.g(m13, "<get-TAG>(...)");
            String resourceId2 = downloadBean.getResourceId();
            DownloadBean S03 = S0();
            if (S03 != null) {
                str2 = S03.getResourceId();
            } else {
                str2 = null;
            }
            a.C0299a.v(aVar2, m13, "onDownloadCallback, success  resourceId = " + resourceId2 + ", cur resourceId = " + str2, false, 4, (Object) null);
            String resourceId3 = downloadBean.getResourceId();
            DownloadBean S04 = S0();
            if (S04 != null) {
                str3 = S04.getResourceId();
            }
            if (Intrinsics.c(resourceId3, str3) && (b0Var2 = this.f57832c0) != null && (frameLayout = b0Var2.f63267e) != null) {
                c.g(frameLayout);
            }
        }
    }

    public ViewGroup E0() {
        return null;
    }

    public View F0() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.Q;
        }
        return null;
    }

    public TextView G0() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.D;
        }
        return null;
    }

    public TextView H0() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.B;
        }
        return null;
    }

    public TextView I0() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.K;
        }
        return null;
    }

    public ViewGroup N2() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.f63269g;
        }
        return null;
    }

    public ImageView O0() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.f63273k;
        }
        return null;
    }

    public ImageView O2() {
        return null;
    }

    public View P1() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.f63274l;
        }
        return null;
    }

    public ProgressBar P2() {
        return null;
    }

    public View Q0() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.G;
        }
        return null;
    }

    public TextView Q2() {
        return null;
    }

    public TextView R2() {
        return null;
    }

    public SimpleSubtitleView S2() {
        return null;
    }

    public SimpleSubtitleView T2() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.H;
        }
        return null;
    }

    public ViewGroup U2() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.f63271i;
        }
        return null;
    }

    public void V1() {
        O3("onBackClick");
    }

    public SimpleSubtitleView V2() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.I;
        }
        return null;
    }

    public TextView W2() {
        return null;
    }

    public TextView X2() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.E;
        }
        return null;
    }

    public TextView Y2() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.F;
        }
        return null;
    }

    public Group Z2() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.M;
        }
        return null;
    }

    public void a(LocalUiType localUiType) {
        Window window;
        boolean z10;
        Intrinsics.h(localUiType, "uiType");
        boolean z11 = false;
        j(false);
        e eVar = this.f57836g0;
        if (eVar != null) {
            if (localUiType != LocalUiType.MIDDLE) {
                z10 = true;
            } else {
                z10 = false;
            }
            eVar.x(z10);
        }
        LocalUiType localUiType2 = LocalUiType.MIDDLE;
        if (localUiType == localUiType2) {
            a.C0299a aVar = lg.a.f27369a;
            String m12 = m1();
            Intrinsics.g(m12, "<get-TAG>(...)");
            a.C0299a.f(aVar, m12, "onLocalUiChanged 2 middle", false, 4, (Object) null);
            g H = H();
            if (H != null) {
                H.setScaleMode(ScaleMode.SCALE_ASPECT_FIT);
            }
            FragmentActivity activity = this.f57831b0.getActivity();
            if (!(activity == null || (window = activity.getWindow()) == null)) {
                WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
                Intrinsics.g(insetsController, "getInsetsController(...)");
                insetsController.show(WindowInsetsCompat.Type.navigationBars());
            }
            z0();
        }
        lg.a.f27369a.c("long_video_play", "middle, onLocalUiChanged uiType = " + localUiType, true);
        if (localUiType == localUiType2) {
            z11 = true;
        }
        T1(z11);
        super.a(localUiType);
    }

    public LocalUiType a3() {
        return LocalUiType.MIDDLE;
    }

    public void c() {
        super.c();
        I3(false);
        this.f57832c0 = null;
    }

    public void f(boolean z10, String str) {
        Intrinsics.h(str, "requestKey");
    }

    public ImageView f2() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.N;
        }
        return null;
    }

    public ViewGroup g2() {
        return null;
    }

    public void h(String str, String str2) {
        Intrinsics.h(str, "subjectId");
        Intrinsics.h(str2, "resourceId");
        super.h(str, str2);
        a.C0299a aVar = lg.a.f27369a;
        String m12 = m1();
        Intrinsics.g(m12, "<get-TAG>(...)");
        a.C0299a.v(aVar, m12, "initSeries", false, 4, (Object) null);
        o1().h(S0());
    }

    public TextView h2() {
        return null;
    }

    public TextView h3() {
        return null;
    }

    public View i2() {
        return null;
    }

    public boolean isVisible() {
        ConstraintLayout constraintLayout;
        b0 b0Var = this.f57832c0;
        if (b0Var == null || (constraintLayout = b0Var.f63281s) == null || constraintLayout.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public void j(boolean z10) {
        View view;
        int i11;
        b0 b0Var = this.f57832c0;
        if (b0Var != null && (view = b0Var.T) != null) {
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            view.setVisibility(i11);
        }
    }

    public View j1() {
        return null;
    }

    public FrameLayout j3() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.S;
        }
        return null;
    }

    public void k(DownloadBean downloadBean, String str, boolean z10) {
        String str2;
        b0 b0Var;
        LocalVideoMiddleHeaderView localVideoMiddleHeaderView;
        LocalVideoMiddleHeaderView localVideoMiddleHeaderView2;
        String path;
        FrameLayout frameLayout;
        TextView textView;
        FrameLayout frameLayout2;
        Intrinsics.h(str, "pageFrom");
        super.k(downloadBean, str, z10);
        if ((downloadBean == null || downloadBean.getStatus() != 5) && downloadBean != null && downloadBean.isInnerRes()) {
            b0 b0Var2 = this.f57832c0;
            if (!(b0Var2 == null || (frameLayout2 = b0Var2.f63267e) == null)) {
                c.k(frameLayout2);
            }
            boolean A = T0().A(downloadBean);
            b0 b0Var3 = this.f57832c0;
            if (!(b0Var3 == null || (textView = b0Var3.f63287y) == null)) {
                textView.setSelected(A);
            }
            M3(A);
        } else {
            b0 b0Var4 = this.f57832c0;
            if (!(b0Var4 == null || (frameLayout = b0Var4.f63267e) == null)) {
                c.g(frameLayout);
            }
        }
        NativeCardPageView nativeCardPageView = null;
        if (downloadBean != null && downloadBean.getType() == 6 && (path = downloadBean.getPath()) != null && StringsKt.c0(path, ".mp3", false, 2, (Object) null)) {
            s2(downloadBean.getCover());
        }
        N3();
        b0 b0Var5 = this.f57832c0;
        if (!(b0Var5 == null || (localVideoMiddleHeaderView2 = b0Var5.f63284v) == null)) {
            localVideoMiddleHeaderView2.updateDownloadBean(downloadBean);
        }
        LocalVideoDetailViewModel o12 = o1();
        if (downloadBean != null) {
            str2 = downloadBean.getSubjectId();
        } else {
            str2 = null;
        }
        o12.d(str2);
        if (z10 && (b0Var = this.f57832c0) != null && (localVideoMiddleHeaderView = b0Var.f63284v) != null) {
            if (b0Var != null) {
                nativeCardPageView = b0Var.f63282t;
            }
            localVideoMiddleHeaderView.init(downloadBean, nativeCardPageView, v.a(this.f57831b0));
            localVideoMiddleHeaderView.setItemClickCallback(new y0(this));
            localVideoMiddleHeaderView.setAllListClickCallback(new z0(this));
        }
    }

    public View k2() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.C;
        }
        return null;
    }

    public TextView k3() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.R;
        }
        return null;
    }

    public void m(LocalUiType localUiType) {
        Intrinsics.h(localUiType, "newConfig");
        super.m(localUiType);
        if (localUiType == LocalUiType.LAND) {
            Y1();
        }
    }

    public ViewStub m3() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.V;
        }
        return null;
    }

    public ConstraintLayout n2() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.f63281s;
        }
        return null;
    }

    public ViewStub n3() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.W;
        }
        return null;
    }

    public void onBackPressed() {
        a.C0299a aVar = lg.a.f27369a;
        String m12 = m1();
        Intrinsics.g(m12, "<get-TAG>(...)");
        a.C0299a.f(aVar, m12, "middle onBackPressed", false, 4, (Object) null);
        LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment = this.f57835f0;
        if (localVideoMiddleSeriesListFragment == null || localVideoMiddleSeriesListFragment.m0()) {
            O3("onBackPressed");
            return;
        }
        LocalVideoMiddleSeriesListFragment localVideoMiddleSeriesListFragment2 = this.f57835f0;
        if (localVideoMiddleSeriesListFragment2 != null) {
            LocalVideoMiddleSeriesListFragment.o0(localVideoMiddleSeriesListFragment2, false, 1, (Object) null);
        }
    }

    public void onProgress(long j11, ao.e eVar) {
        super.onProgress(j11, eVar);
        if (isVisible()) {
            this.f57834e0 = j11;
            i0.f57930v.a().t(j11, n1());
        }
    }

    public View p2() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.O;
        }
        return null;
    }

    public View q1() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.f63277o;
        }
        return null;
    }

    public SecondariesSeekBar q2() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.P;
        }
        return null;
    }

    public void r(View view, LocalUiType localUiType) {
        ViewGroup.LayoutParams layoutParams;
        PublishStateView publishStateView;
        View view2;
        Intrinsics.h(view, "rootView");
        Intrinsics.h(localUiType, "uiType");
        if (localUiType == LocalUiType.MIDDLE) {
            this.f57832c0 = b0.a(view);
            super.r(view, localUiType);
            b0 b0Var = this.f57832c0;
            if (b0Var == null || (view2 = b0Var.f63272j) == null) {
                layoutParams = null;
            } else {
                layoutParams = view2.getLayoutParams();
            }
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ConstraintLayout.b) layoutParams).topMargin = d.c();
            Q3(true);
            F3();
            H3();
            K3();
            b0 b0Var2 = this.f57832c0;
            if (!(b0Var2 == null || (publishStateView = b0Var2.f63275m) == null)) {
                publishStateView.setImageResource(R$mipmap.libui_ic_base_whit_publish);
            }
            b3(false);
        }
    }

    public View r1() {
        b0 b0Var = this.f57832c0;
        if (b0Var != null) {
            return b0Var.f63276n;
        }
        return null;
    }

    public void s1(MotionEvent motionEvent, boolean z10) {
        View view;
        b0 b0Var = this.f57832c0;
        if (!(b0Var == null || (view = b0Var.T) == null)) {
            c.g(view);
        }
        if (!z10 || motionEvent == null) {
            super.s1(motionEvent, false);
            return;
        }
        int e11 = y.e() / 3;
        int rawX = (int) motionEvent.getRawX();
        if (rawX >= 0 && rawX <= e11) {
            z3(this, false, false, 2, (Object) null);
        } else if (rawX > e11 * 2) {
            z3(this, true, false, 2, (Object) null);
        } else {
            super.s1(motionEvent, false);
        }
    }

    public void u(String str, String str2) {
        LocalVideoMiddleHeaderView localVideoMiddleHeaderView;
        DownloadBean downloadBean;
        Intrinsics.h(str, "subjectId");
        Intrinsics.h(str2, "resourceId");
        b0 b0Var = this.f57832c0;
        if (b0Var != null && (localVideoMiddleHeaderView = b0Var.f63284v) != null && (downloadBean = localVideoMiddleHeaderView.getDownloadBean(str2)) != null) {
            r2(downloadBean, true);
        }
    }

    public void v(boolean z10) {
        super.v(z10);
    }
}
