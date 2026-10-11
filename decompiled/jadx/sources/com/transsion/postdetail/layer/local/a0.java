package com.transsion.postdetail.layer.local;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Html;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.SecondariesSeekBar;
import com.tn.lib.view.v;
import com.tn.lib.widget.toast.core.h;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.strategy.b;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.l;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.baseui.widget.f;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.layer.BaseLayer;
import com.transsion.postdetail.layer.SystemTimeManager;
import com.transsion.postdetail.layer.listener.LayerFlag;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import com.transsion.postdetail.util.LocalFloatManager;
import com.transsion.postdetail.util.u;
import com.transsion.postdetail.viewmodel.LocalVideoDetailViewModel;
import com.transsion.push.api.IPushProvider;
import com.transsion.subtitle.VideoSubtitleControl;
import com.transsion.usercenter.setting.labelsfeedback.model.FbTvData;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.videofloat.bean.FloatPlayType;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.util.LocalVideoNotExistUtil;
import ej.f;
import eo.n;
import hj.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ko.l0;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import lg.a;
import nh.m;
import org.mvel2.ast.ASTNode;
import ox.e;
import vo.d;

/* compiled from: source */
public abstract class a0 extends BaseLayer implements vo.d, com.transsion.player.orplayer.f, l.a, b.a {
    private boolean A;
    private View B;
    private View C;
    private float D;
    /* access modifiers changed from: private */
    public long E;
    private final Lazy F;
    private final Lazy G;
    private DownloadBean H;
    private String I;
    private String J;
    private String K;
    private boolean L;
    private vo.c M;
    private boolean N;
    private boolean O;
    private boolean P;
    private int Q;
    private int R;
    private int S;
    private int T;
    private final Lazy U;
    /* access modifiers changed from: private */
    public final Runnable V;
    private String[] W;

    /* renamed from: X  reason: collision with root package name */
    private int f57842X;
    private final Runnable Y;
    private final Runnable Z;

    /* renamed from: a0  reason: collision with root package name */
    private long f57843a0;

    /* renamed from: j  reason: collision with root package name */
    private final String f57844j = getClass().getSimpleName();
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public final Fragment f57845k;

    /* renamed from: l  reason: collision with root package name */
    private long f57846l;

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f57847m;

    /* renamed from: n  reason: collision with root package name */
    private final Lazy f57848n;

    /* renamed from: o  reason: collision with root package name */
    private final Lazy f57849o;

    /* renamed from: p  reason: collision with root package name */
    private int f57850p;

    /* renamed from: q  reason: collision with root package name */
    private int f57851q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public boolean f57852r;

    /* renamed from: s  reason: collision with root package name */
    private SystemTimeManager f57853s;

    /* renamed from: t  reason: collision with root package name */
    private vo.b f57854t;

    /* renamed from: u  reason: collision with root package name */
    private VideoSubtitleControl f57855u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public n f57856v;

    /* renamed from: w  reason: collision with root package name */
    private j1 f57857w;

    /* renamed from: x  reason: collision with root package name */
    private String f57858x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f57859y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f57860z;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f57861a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.transsion.postdetail.layer.local.LocalUiType[] r0 = com.transsion.postdetail.layer.local.LocalUiType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.postdetail.layer.local.LocalUiType r1 = com.transsion.postdetail.layer.local.LocalUiType.MIDDLE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.postdetail.layer.local.LocalUiType r1 = com.transsion.postdetail.layer.local.LocalUiType.LAND     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.postdetail.layer.local.LocalUiType r1 = com.transsion.postdetail.layer.local.LocalUiType.PORTRAIT     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f57861a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.layer.local.a0.a.<clinit>():void");
        }
    }

    /* compiled from: source */
    public static final class b implements f.a {

        /* renamed from: a  reason: collision with root package name */
        private long f57862a;

        /* renamed from: b  reason: collision with root package name */
        private float f57863b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f57864c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f57865d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f57866e;

        /* renamed from: f  reason: collision with root package name */
        private long f57867f;

        /* renamed from: g  reason: collision with root package name */
        private float f57868g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ a0 f57869h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ boolean f57870i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ int f57871j;

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ int f57872k;

        b(a0 a0Var, boolean z10, int i11, int i12) {
            this.f57869h = a0Var;
            this.f57870i = z10;
            this.f57871j = i11;
            this.f57872k = i12;
        }

        public void a() {
            Group Z2 = this.f57869h.Z2();
            if (Z2 == null || Z2.getVisibility() != 8) {
                this.f57869h.v1(true);
            } else {
                a0.B2(this.f57869h, false, 1, (Object) null);
            }
        }

        public void b(float f11, float f12) {
            float f13;
            long j11;
            long j12 = 0;
            if (!this.f57864c) {
                SecondariesSeekBar q22 = this.f57869h.q2();
                if (q22 != null) {
                    j11 = q22.getProgress();
                } else {
                    j11 = 0;
                }
                this.f57867f = j11;
                this.f57869h.A2(false);
            }
            this.f57869h.f57852r = true;
            this.f57864c = true;
            this.f57869h.X0().removeCallbacks(this.f57869h.V);
            if (this.f57870i) {
                f13 = f11 - f12;
            } else {
                f13 = f12 - f11;
            }
            float f14 = (float) 10000;
            long j13 = (long) (((float) this.f57867f) + ((f13 * f14) / ((float) (this.f57871j * 4))));
            if (j13 >= 0) {
                if (j13 > 10000) {
                    j12 = 10000;
                } else {
                    j12 = j13;
                }
            }
            SecondariesSeekBar q23 = this.f57869h.q2();
            if (q23 != null) {
                q23.setProgress(j12);
            }
            this.f57863b = (((float) j12) * 1.0f) / f14;
            long n12 = (long) (((float) this.f57869h.n1()) * this.f57863b);
            this.f57862a = n12;
            this.f57869h.E = n12;
            this.f57869h.c3(true, this.f57862a);
        }

        public void c(float f11, float f12) {
            n nVar = null;
            if (!this.f57866e) {
                n u02 = this.f57869h.f57856v;
                if (u02 == null) {
                    Intrinsics.z("volumeControl");
                    u02 = null;
                }
                u02.f(false);
                n u03 = this.f57869h.f57856v;
                if (u03 == null) {
                    Intrinsics.z("volumeControl");
                    u03 = null;
                }
                this.f57868g = u03.b();
                this.f57866e = true;
            }
            float f13 = ((f11 - f12) * ((float) 2)) / ((float) this.f57872k);
            n u04 = this.f57869h.f57856v;
            if (u04 == null) {
                Intrinsics.z("volumeControl");
            } else {
                nVar = u04;
            }
            nVar.a(this.f57868g, f13);
        }

        public void d(float f11, float f12) {
            n nVar = null;
            if (!this.f57865d) {
                n u02 = this.f57869h.f57856v;
                if (u02 == null) {
                    Intrinsics.z("volumeControl");
                    u02 = null;
                }
                u02.f(false);
                this.f57865d = true;
            }
            n u03 = this.f57869h.f57856v;
            if (u03 == null) {
                Intrinsics.z("volumeControl");
            } else {
                nVar = u03;
            }
            nVar.d(f11, f12, this.f57872k);
        }

        public void e() {
            LocalVideoDetailFragment localVideoDetailFragment;
            g s02;
            if (this.f57864c) {
                g s03 = this.f57869h.H();
                if (s03 != null) {
                    s03.seekTo(this.f57862a);
                }
                g s04 = this.f57869h.H();
                if (!(s04 == null || s04.isPlaying() || (s02 = this.f57869h.H()) == null)) {
                    s02.play();
                }
                Fragment q02 = this.f57869h.f57845k;
                if (q02 instanceof LocalVideoDetailFragment) {
                    localVideoDetailFragment = (LocalVideoDetailFragment) q02;
                } else {
                    localVideoDetailFragment = null;
                }
                if (localVideoDetailFragment != null) {
                    localVideoDetailFragment.z3(this.f57862a, this.f57863b);
                }
                this.f57869h.c3(false, 0);
                this.f57869h.v1(false);
            }
            this.f57869h.f57852r = false;
            this.f57864c = false;
            this.f57865d = false;
            this.f57866e = false;
            this.f57869h.M0();
        }

        public void onDoubleTap(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            View b12 = this.f57869h.b1();
            if (b12 == null || !b12.isSelected()) {
                this.f57869h.d2(motionEvent, true);
            }
        }

        public void onLongPress(MotionEvent motionEvent) {
            Intrinsics.h(motionEvent, "e");
            View b12 = this.f57869h.b1();
            if (b12 == null || !b12.isSelected()) {
                this.f57869h.L2();
            }
        }
    }

    /* compiled from: source */
    public static final class c implements v {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a0 f57873a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f57874b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f57875c;

        c(a0 a0Var, Ref.LongRef longRef, Ref.FloatRef floatRef) {
            this.f57873a = a0Var;
            this.f57874b = longRef;
            this.f57875c = floatRef;
        }

        public void a(SecondariesSeekBar secondariesSeekBar) {
            LocalVideoDetailFragment localVideoDetailFragment;
            g s02;
            Intrinsics.h(secondariesSeekBar, "seekBar");
            a.C0299a aVar = lg.a.f27369a;
            String m12 = this.f57873a.m1();
            Intrinsics.g(m12, "<get-TAG>(...)");
            long j11 = this.f57874b.element;
            a.C0299a.f(aVar, m12, "onStopTrackingTouch targetProgress:" + j11 + " ", false, 4, (Object) null);
            this.f57873a.f57852r = false;
            g s03 = this.f57873a.H();
            if (s03 != null) {
                s03.seekTo(this.f57874b.element);
            }
            g s04 = this.f57873a.H();
            if (!(s04 == null || s04.isPlaying() || (s02 = this.f57873a.H()) == null)) {
                s02.play();
            }
            Fragment q02 = this.f57873a.f57845k;
            if (q02 instanceof LocalVideoDetailFragment) {
                localVideoDetailFragment = (LocalVideoDetailFragment) q02;
            } else {
                localVideoDetailFragment = null;
            }
            if (localVideoDetailFragment != null) {
                localVideoDetailFragment.z3(this.f57874b.element, this.f57875c.element);
            }
            this.f57873a.E = secondariesSeekBar.getProgress();
            this.f57873a.c3(false, 0);
            this.f57873a.v1(false);
        }

        public void b(SecondariesSeekBar secondariesSeekBar, long j11, boolean z10) {
            View g12;
            Intrinsics.h(secondariesSeekBar, "seekBar");
            if (z10) {
                View g13 = this.f57873a.g1();
                if (!(g13 == null || !jg.c.i(g13) || (g12 = this.f57873a.g1()) == null)) {
                    jg.c.g(g12);
                }
                this.f57873a.f57852r = z10;
                this.f57873a.X0().removeCallbacks(this.f57873a.V);
                float f11 = ((float) j11) / ((float) 10000);
                if (this.f57873a.n1() > 0) {
                    this.f57874b.element = (long) (((float) this.f57873a.n1()) * f11);
                } else {
                    this.f57875c.element = f11;
                }
                this.f57873a.E = this.f57874b.element;
                this.f57873a.c3(true, this.f57874b.element);
            }
        }

        public void c(SecondariesSeekBar secondariesSeekBar) {
            Intrinsics.h(secondariesSeekBar, "seekBar");
            a.C0299a aVar = lg.a.f27369a;
            String m12 = this.f57873a.m1();
            Intrinsics.g(m12, "<get-TAG>(...)");
            a.C0299a.f(aVar, m12, "onStartTrackingTouch ", false, 4, (Object) null);
        }
    }

    /* compiled from: source */
    public static final class d implements SystemTimeManager.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a0 f57876a;

        d(a0 a0Var) {
            this.f57876a = a0Var;
        }

        /* access modifiers changed from: private */
        public static final void c(a0 a0Var) {
            a0Var.d3();
        }

        public long a() {
            FragmentActivity activity = this.f57876a.f57845k.getActivity();
            if (activity == null) {
                return 30000;
            }
            activity.runOnUiThread(new b0(this.f57876a));
            return 30000;
        }
    }

    /* compiled from: source */
    static final class e implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f57877a;

        e(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f57877a = function1;
        }

        public final Function a() {
            return this.f57877a;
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
            this.f57877a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class f implements sx.a {
        f() {
        }

        public boolean a(px.a aVar) {
            return LocalFloatManager.f59030b.l(aVar);
        }

        public void b(px.a aVar) {
            LocalFloatManager.f59030b.j(aVar);
        }

        public void c(px.a aVar) {
            LocalFloatManager localFloatManager = LocalFloatManager.f59030b;
            localFloatManager.i();
            localFloatManager.m(aVar);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a0(Fragment fragment) {
        super(fragment);
        Intrinsics.h(fragment, "fragment");
        this.f57845k = fragment;
        this.f57847m = LazyKt.b(new y());
        this.f57848n = LazyKt.b(new z());
        this.f57849o = LazyKt.b(new b());
        this.f57858x = "";
        this.F = LazyKt.b(new c(fragment));
        this.G = LazyKt.b(new d());
        this.I = "";
        this.J = "";
        this.K = "";
        this.Q = 1;
        this.R = 8;
        this.S = 1;
        this.T = 1;
        this.U = LazyKt.b(new e(fragment, this));
        this.V = new f(this);
        this.W = new String[]{".", "..", "..."};
        this.Y = new g(this);
        this.Z = new h(this);
    }

    private final void A1() {
        View A0 = A0();
        if (A0 != null) {
            A0.setOnClickListener(new a(this));
        }
        ImageView f22 = f2();
        if (f22 != null) {
            f22.setOnClickListener(new l(this));
        }
        View p22 = p2();
        if (p22 != null) {
            p22.setOnClickListener(new s(this));
        }
        ImageView O0 = O0();
        if (O0 != null) {
            O0.setOnClickListener(new t(this));
        }
        View i22 = i2();
        if (i22 != null) {
            i22.setOnClickListener(new u(this));
        }
        View P1 = P1();
        if (P1 != null) {
            P1.setOnClickListener(new v(this));
        }
        View j12 = j1();
        if (j12 != null) {
            j12.setOnClickListener(new w(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void B1(a0 a0Var, View view) {
        Navigator K2 = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_PLAY").K("subject_id", a0Var.K);
        DownloadBean downloadBean = a0Var.H;
        if (downloadBean != null && downloadBean.getType() == 3) {
            K2.I("TV_DATA", new FbTvData(a0Var.K, downloadBean.getSe(), downloadBean.getEp()));
        }
        Navigator.x(K2, a0Var.f57845k.getContext(), (bg.c) null, 2, (Object) null);
    }

    public static /* synthetic */ void B2(a0 a0Var, boolean z10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                z10 = true;
            }
            a0Var.A2(z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showBottomController");
    }

    /* access modifiers changed from: private */
    public static final void C1(a0 a0Var, View view) {
        i.f61672a.p("local_video_detail", a0Var.h1());
        a0Var.j2();
    }

    private final void C2(int i11) {
        g H2;
        View view;
        if (this.B == null) {
            ViewStub m32 = m3();
            if (m32 != null) {
                view = m32.inflate();
            } else {
                view = null;
            }
            this.B = view;
        }
        View view2 = this.C;
        if (view2 != null) {
            jg.c.g(view2);
        }
        if (a3() == LocalUiType.MIDDLE) {
            u2(false);
        }
        if (isVisible() && (H2 = H()) != null) {
            H2.pause();
        }
        View view3 = this.B;
        if (view3 != null) {
            jg.c.k(view3);
        }
        View view4 = this.B;
        if (view4 != null) {
            view4.setTag(Integer.valueOf(i11));
        }
        View view5 = this.B;
        if (view5 != null) {
            ((TextView) view5.findViewById(R$id.tv_fail_left_btn)).setOnClickListener(new j(this));
            ((TextView) view5.findViewById(R$id.tv_fail_right_btn)).setOnClickListener(new k(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void D1(a0 a0Var, View view) {
        a0Var.e(FloatActionType.ICON);
    }

    /* access modifiers changed from: private */
    public static final void D2(a0 a0Var, View view) {
        a0Var.c2();
    }

    /* access modifiers changed from: private */
    public static final void E1(a0 a0Var, View view) {
        a0Var.Y1();
    }

    /* access modifiers changed from: private */
    public static final void E2(a0 a0Var, View view) {
        LocalVideoDetailFragment localVideoDetailFragment;
        lg.a.f27369a.x("long_video_play", "video error，reload~~ from errorLayout click", true);
        Fragment fragment = a0Var.f57845k;
        if (fragment instanceof LocalVideoDetailFragment) {
            localVideoDetailFragment = (LocalVideoDetailFragment) fragment;
        } else {
            localVideoDetailFragment = null;
        }
        if (localVideoDetailFragment != null) {
            localVideoDetailFragment.r3(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void F1(a0 a0Var, View view) {
        a0Var.V1();
    }

    /* access modifiers changed from: private */
    public static final void F2(a0 a0Var) {
        a0Var.f57858x = "";
        a0Var.C2(0);
        a0Var.f57859y = true;
        a0Var.v1(true);
        Group Z2 = a0Var.Z2();
        if (Z2 != null) {
            Z2.setVisibility(0);
        }
        a0Var.w1(true);
    }

    /* access modifiers changed from: private */
    public static final void G1(a0 a0Var, View view) {
        String str;
        String str2;
        Fragment fragment = a0Var.f57845k;
        Intrinsics.f(fragment, "null cannot be cast to non-null type com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment");
        bo.c cVar = bo.c.f50378a;
        hj.b logViewConfig = ((LocalVideoDetailFragment) fragment).getLogViewConfig();
        if (logViewConfig != null) {
            str = logViewConfig.f();
        } else {
            str = null;
        }
        String str3 = a0Var.K;
        DownloadBean downloadBean = a0Var.H;
        if (downloadBean != null) {
            str2 = downloadBean.getOps();
        } else {
            str2 = null;
        }
        cVar.a(str, str3, str2, false);
        e2(a0Var, (MotionEvent) null, false, 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit G2(a0 a0Var, boolean z10) {
        if (z10) {
            vo.b bVar = a0Var.f57854t;
            if (bVar != null) {
                bVar.c(a0Var.H);
            }
            FragmentActivity activity = a0Var.f57845k.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void H1(a0 a0Var, View view) {
        a0Var.Y1();
    }

    private final void H2() {
        View view;
        vo.b bVar;
        View view2 = this.B;
        if (view2 == null || view2.getVisibility() != 0) {
            if (a3() == LocalUiType.MIDDLE) {
                v1(true);
            } else {
                A2(false);
            }
            u2(false);
            j1 j1Var = this.f57857w;
            if (j1Var != null) {
                j1Var.d();
            }
            if (isVisible() && (bVar = this.f57854t) != null) {
                bVar.d(this.H);
            }
            if (this.C == null) {
                ViewStub n32 = n3();
                if (n32 != null) {
                    view = n32.inflate();
                } else {
                    view = null;
                }
                this.C = view;
            }
            View view3 = this.C;
            if (view3 != null) {
                jg.c.k(view3);
            }
            View view4 = this.C;
            if (view4 != null) {
                Z1();
                ((TextView) view4.findViewById(R$id.tv_replay)).setOnClickListener(new r(this));
            }
        }
    }

    private final void I1() {
        this.f57857w = new j1(X2(), Y2());
    }

    /* access modifiers changed from: private */
    public static final void I2(a0 a0Var, View view) {
        a0Var.i3();
    }

    private final void J0() {
        ViewGroup D0;
        int i11;
        boolean u12 = u1();
        View i22 = i2();
        if (i22 != null) {
            if (u12) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            i22.setVisibility(i11);
        }
        if (u12 && (D0 = D0()) != null && D0.getVisibility() == 0) {
            i.f61672a.D("local_video_detail", h1());
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("vis = ");
        sb2.append(u12);
    }

    private final void J1() {
        Ref.LongRef longRef = new Ref.LongRef();
        Ref.FloatRef floatRef = new Ref.FloatRef();
        SecondariesSeekBar q22 = q2();
        if (q22 != null) {
            q22.setMax(10000);
        }
        SecondariesSeekBar q23 = q2();
        if (q23 != null) {
            q23.setOnSeekBarChangeListener(new c(this, longRef, floatRef));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit K1(a0 a0Var, List list) {
        if (list == null || list.isEmpty()) {
            return Unit.f74408a;
        }
        a.C0299a aVar = lg.a.f27369a;
        String str = a0Var.f57844j;
        Intrinsics.g(str, "TAG");
        int size = list.size();
        LocalUiType a32 = a0Var.a3();
        a.C0299a.f(aVar, str, "2--fragment, on get series from local, size = " + size + ", uiType = " + a32, false, 4, (Object) null);
        a0Var.J0();
        return Unit.f74408a;
    }

    private final void K2() {
        M2();
        a1().post(this.Y);
    }

    /* access modifiers changed from: private */
    public static final com.transsnet.downloader.manager.g L0() {
        return p.f71502a.a(Utils.a());
    }

    private final void L1() {
        this.f57853s = new SystemTimeManager(new d(this));
    }

    private final void M2() {
        a1().removeCallbacks(this.Y);
    }

    /* access modifiers changed from: private */
    public static final Handler N0() {
        Looper myLooper = Looper.myLooper();
        Intrinsics.e(myLooper);
        return new Handler(myLooper);
    }

    private final boolean N1() {
        Fragment fragment = this.f57845k;
        Intrinsics.f(fragment, "null cannot be cast to non-null type com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment");
        return ((LocalVideoDetailFragment) fragment).W2();
    }

    /* access modifiers changed from: private */
    public static final com.transsion.baseui.widget.f P0(Fragment fragment, a0 a0Var) {
        return new com.transsion.baseui.widget.f(fragment.requireContext(), a0Var.Q0());
    }

    private final void Q1() {
        a1().postDelayed(this.Y, 1000);
    }

    private final Intent R0() {
        Intent intent = new Intent();
        intent.putExtra("path", "/video/detail");
        intent.putExtra("id", this.K);
        return intent;
    }

    /* access modifiers changed from: private */
    public static final Handler R1() {
        Looper myLooper = Looper.myLooper();
        Intrinsics.e(myLooper);
        return new Handler(myLooper);
    }

    /* access modifiers changed from: private */
    public static final void S1(a0 a0Var) {
        int i11 = a0Var.f57842X;
        boolean z10 = false;
        if (i11 >= 2) {
            a0Var.f57842X = 0;
        } else {
            a0Var.f57842X = i11 + 1;
        }
        TextView H0 = a0Var.H0();
        if (H0 != null) {
            String string = Utils.a().getString(R$string.play_loading);
            String str = a0Var.W[a0Var.f57842X];
            H0.setText(string + str);
        }
        if (a0Var.H != null) {
            com.transsnet.downloader.manager.g T0 = a0Var.T0();
            DownloadBean downloadBean = a0Var.H;
            Intrinsics.e(downloadBean);
            z10 = T0.A(downloadBean);
        }
        String str2 = "";
        if (a0Var.f57858x.length() > 0 && !z10) {
            a0Var.f57858x = str2;
        }
        TextView G0 = a0Var.G0();
        if (G0 != null) {
            String str3 = a0Var.f57858x;
            if (str3.length() != 0) {
                str2 = str3;
            }
            G0.setText(str2);
        }
        a0Var.Q1();
    }

    private final Handler U0() {
        return (Handler) this.f57849o.getValue();
    }

    /* access modifiers changed from: private */
    public static final void U1(a0 a0Var) {
        try {
            Result.Companion companion = Result.Companion;
            g H2 = a0Var.H();
            if (H2 != null && H2.isPlaying()) {
                a.C0299a.f(lg.a.f27369a, "VideoFloat-pip", "onAdClick resume auto pip", false, 4, (Object) null);
                a0Var.b3(true);
            }
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    private final px.a V0() {
        DownloadBean downloadBean = this.H;
        px.a aVar = null;
        if (downloadBean == null) {
            return null;
        }
        if (!(I() == null || H() == null)) {
            a.C0299a aVar2 = lg.a.f27369a;
            aVar2.c("VideoFloat", "local--showFloat, name:" + downloadBean.getTotalTitleName(), true);
            ArrayList arrayList = new ArrayList();
            if (!downloadBean.isSeries()) {
                aVar2.c("VideoFloat", "local--showFloat, 电影", true);
                arrayList.add(downloadBean);
            } else {
                List list = (List) o1().i().f();
                if (list == null) {
                    list = new ArrayList();
                }
                Iterator it = list.iterator();
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i12 = -1;
                        break;
                    } else if (Intrinsics.c(((DownloadBean) it.next()).getResourceId(), downloadBean.getResourceId())) {
                        break;
                    } else {
                        i12++;
                    }
                }
                lg.a.f27369a.c("VideoFloat", "local--showFloat, 电视剧:" + i12, true);
                if (i12 >= 0) {
                    arrayList.addAll(list);
                } else {
                    Collection collection = list;
                    int size = collection.size();
                    int i13 = 0;
                    while (i11 < size && ((DownloadBean) list.get(i11)).getEp() < downloadBean.getEp()) {
                        i13 = i11 + 1;
                        i11 = i13;
                    }
                    arrayList.addAll(collection);
                    if (list.size() <= i13) {
                        arrayList.add(downloadBean);
                    } else {
                        arrayList.add(i13, downloadBean);
                    }
                }
            }
            LocalFloatManager.f59030b.p(arrayList);
            ORPlayerView I2 = I();
            Intrinsics.e(I2);
            g H2 = H();
            Intrinsics.e(H2);
            ViewGroup U2 = U2();
            Intrinsics.e(U2);
            FloatPlayType floatPlayType = FloatPlayType.LOCAL;
            String subjectId = downloadBean.getSubjectId();
            if (subjectId == null) {
                subjectId = "";
            }
            aVar = new px.a(I2, H2, U2, floatPlayType, subjectId, downloadBean.getSe(), downloadBean.getEp(), "", "local_video_detail");
            aVar.G(downloadBean.getResourceId());
            aVar.J(Integer.valueOf(downloadBean.getSubjectType()));
            aVar.C(u.b(aVar.b()));
            aVar.A(downloadBean.getOps());
            aVar.E(downloadBean.getPostId());
            aVar.B(downloadBean.getPageFrom());
        }
        return aVar;
    }

    /* access modifiers changed from: private */
    public final Handler X0() {
        return (Handler) this.f57847m.getValue();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x0023: MOVE  (r8v2 java.util.Collection) = (r7v6 java.util.List)
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    private final void X1(long r7) {
        /*
            r6 = this;
            long r0 = r6.f57846l
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0063
            long r0 = r0 - r7
            r7 = 5000(0x1388, double:2.4703E-320)
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 < 0) goto L_0x0010
            goto L_0x0063
        L_0x0010:
            com.transsion.postdetail.viewmodel.LocalVideoDetailViewModel r7 = r6.o1()
            androidx.lifecycle.b0 r7 = r7.i()
            java.lang.Object r7 = r7.f()
            java.util.List r7 = (java.util.List) r7
            boolean r8 = r6.L
            if (r8 == 0) goto L_0x0063
            r8 = r7
            java.util.Collection r8 = (java.util.Collection) r8
            if (r8 == 0) goto L_0x0063
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L_0x002e
            goto L_0x0063
        L_0x002e:
            boolean r0 = r6.N
            if (r0 == 0) goto L_0x0033
            return
        L_0x0033:
            r0 = 1
            r6.N = r0
            int r8 = r8.size()
            r1 = 0
            r2 = r1
        L_0x003c:
            if (r1 >= r8) goto L_0x0063
            java.lang.Object r3 = r7.get(r1)
            com.transsion.baselib.db.download.DownloadBean r3 = (com.transsion.baselib.db.download.DownloadBean) r3
            java.lang.String r4 = r3.getResourceId()
            com.transsion.baselib.db.download.DownloadBean r5 = r6.H
            if (r5 == 0) goto L_0x0051
            java.lang.String r5 = r5.getResourceId()
            goto L_0x0052
        L_0x0051:
            r5 = 0
        L_0x0052:
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r5)
            if (r4 == 0) goto L_0x005a
            r2 = r0
            goto L_0x0060
        L_0x005a:
            if (r2 == 0) goto L_0x0060
            r6.l2(r3)
            goto L_0x0063
        L_0x0060:
            int r1 = r1 + 1
            goto L_0x003c
        L_0x0063:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.layer.local.a0.X1(long):void");
    }

    private final Intent Z0() {
        String str;
        String str2;
        String str3;
        boolean z10 = false;
        IPushProvider iPushProvider = (IPushProvider) TheRouter.d(IPushProvider.class, new Object[0]);
        DownloadBean downloadBean = this.H;
        if (downloadBean != null) {
            z10 = downloadBean.isCompleted();
        }
        StringBuilder sb2 = new StringBuilder("oneroom://com.community.oneroom?type=");
        sb2.append("/video/detail");
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("extra_resource_id");
        sb2.append(UrlUtils.EQUAL_MARK);
        DownloadBean downloadBean2 = this.H;
        if (downloadBean2 != null) {
            str = downloadBean2.getResourceId();
        } else {
            str = null;
        }
        sb2.append(str);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("extra_local_path");
        sb2.append(UrlUtils.EQUAL_MARK);
        DownloadBean downloadBean3 = this.H;
        if (downloadBean3 != null) {
            str2 = downloadBean3.getPath();
        } else {
            str2 = null;
        }
        sb2.append(str2);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("extra_url");
        sb2.append(UrlUtils.EQUAL_MARK);
        DownloadBean downloadBean4 = this.H;
        if (downloadBean4 != null) {
            str3 = downloadBean4.getUrl();
        } else {
            str3 = null;
        }
        sb2.append(str3);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("extra_page_from");
        sb2.append(UrlUtils.EQUAL_MARK);
        sb2.append("media_notification");
        sb2.append("&channel=media_notification");
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("extra_completed");
        sb2.append(UrlUtils.EQUAL_MARK);
        sb2.append(z10);
        if (iPushProvider == null) {
            return null;
        }
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        Intent a12 = iPushProvider.a(a11);
        if (a12 == null) {
            return null;
        }
        a12.addFlags(603979776);
        a12.setData(Uri.parse(sb2.toString()));
        return a12;
    }

    private final Handler a1() {
        return (Handler) this.f57848n.getValue();
    }

    private final MediaItem c1() {
        String str;
        String str2;
        String str3;
        DownloadBean downloadBean = this.H;
        String str4 = null;
        if (downloadBean != null) {
            str = downloadBean.getTotalTitleName();
        } else {
            str = null;
        }
        DownloadBean downloadBean2 = this.H;
        if (downloadBean2 != null) {
            str2 = downloadBean2.getSubjectId();
        } else {
            str2 = null;
        }
        DownloadBean downloadBean3 = this.H;
        if (downloadBean3 != null) {
            str3 = downloadBean3.getCover();
        } else {
            str3 = null;
        }
        DownloadBean downloadBean4 = this.H;
        if (downloadBean4 != null) {
            str4 = downloadBean4.getResourceId();
        }
        String str5 = str4;
        PendingIntent d12 = d1();
        Intent R0 = R0();
        DownloadBean downloadBean5 = this.H;
        boolean z10 = false;
        if (downloadBean5 != null && downloadBean5.getType() == 6) {
            z10 = true;
        }
        return new MediaItem(str, "", str3, (Long) null, (Long) null, (String) null, d12, R0, str2, str5, Boolean.valueOf(z10), (String) null, (Boolean) null, (String) null, 14392, (DefaultConstructorMarker) null);
    }

    private final void c2() {
        Utils.a().startActivity(new Intent("android.settings.WIFI_SETTINGS").setFlags(ASTNode.DEOP));
    }

    /* access modifiers changed from: private */
    public final void c3(boolean z10, long j11) {
        String str;
        int i11 = 0;
        this.A = z10;
        View view = this.B;
        if (view != null && view.getVisibility() == 0) {
            return;
        }
        if (z10) {
            TextView I0 = I0();
            if (I0 != null) {
                I0.setVisibility(0);
            }
            TextView I02 = I0();
            if (I02 != null) {
                FragmentActivity activity = this.f57845k.getActivity();
                if (activity != null) {
                    str = activity.getString(R$string.post_progress_tx_style, new Object[]{com.transsion.postdetail.util.n.d(j11), com.transsion.postdetail.util.n.d(this.f57846l)});
                } else {
                    str = null;
                }
                I02.setText(Html.fromHtml(str));
            }
            VideoSubtitleControl videoSubtitleControl = this.f57855u;
            if (videoSubtitleControl != null) {
                videoSubtitleControl.s0(j11);
            }
            View F0 = F0();
            if (F0 != null) {
                F0.setVisibility(8);
                return;
            }
            return;
        }
        VideoSubtitleControl videoSubtitleControl2 = this.f57855u;
        if (videoSubtitleControl2 != null) {
            videoSubtitleControl2.U();
        }
        TextView I03 = I0();
        if (I03 != null) {
            I03.setVisibility(8);
        }
        View F02 = F0();
        if (F02 != null) {
            if (!this.f57860z) {
                i11 = 8;
            }
            F02.setVisibility(i11);
        }
    }

    private final PendingIntent d1() {
        return PendingIntent.getActivity(Utils.a(), 0, Z0(), f1());
    }

    /* access modifiers changed from: private */
    public final void d3() {
        TextView h22 = h2();
        if (h22 != null) {
            h22.setText(u.d());
        }
    }

    public static /* synthetic */ void e2(a0 a0Var, MotionEvent motionEvent, boolean z10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                motionEvent = null;
            }
            if ((i11 & 2) != 0) {
                z10 = false;
            }
            a0Var.d2(motionEvent, z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pause");
    }

    private final void e3(long j11) {
        SecondariesSeekBar q22;
        VideoSubtitleControl videoSubtitleControl = this.f57855u;
        if (videoSubtitleControl != null) {
            videoSubtitleControl.s0(j11);
        }
        if (this.f57846l <= 0) {
            g H2 = H();
            if (H2 != null) {
                this.f57846l = H2.getDuration();
            } else {
                return;
            }
        }
        if (!this.f57852r) {
            long j12 = this.f57846l;
            if (j12 > 0) {
                long j13 = (long) ((int) ((((float) j11) / ((float) j12)) * ((float) 10000)));
                if (j13 >= this.E && (q22 = q2()) != null) {
                    q22.setProgress(j13);
                }
            }
        }
        f3(j11, this.f57846l);
    }

    private final int f1() {
        if (Build.VERSION.SDK_INT >= 31) {
            return 67108864;
        }
        return ASTNode.NOJIT;
    }

    private final void f3(long j11, long j12) {
        TextView h32 = h3();
        if (h32 == null) {
            String str = com.transsion.postdetail.util.n.d(j11) + "/" + com.transsion.postdetail.util.n.d(j12);
            TextView k32 = k3();
            if (k32 != null) {
                k32.setText(str);
                return;
            }
            return;
        }
        h32.setText(com.transsion.postdetail.util.n.d(this.f57846l));
        TextView k33 = k3();
        if (k33 != null) {
            k33.setText(com.transsion.postdetail.util.n.d(j11));
        }
    }

    private final void g3() {
        String str;
        int i11;
        Integer num;
        String subjectName;
        boolean z10;
        DownloadBean downloadBean;
        String subjectName2;
        String str2;
        DownloadBean downloadBean2 = this.H;
        boolean z11 = false;
        String str3 = null;
        if (downloadBean2 == null || !downloadBean2.isSeries() || (downloadBean = this.H) == null || (subjectName2 = downloadBean.getSubjectName()) == null || subjectName2.length() <= 0) {
            DownloadBean downloadBean3 = this.H;
            if (downloadBean3 != null) {
                i11 = downloadBean3.getResolution();
            } else {
                i11 = 0;
            }
            if (i11 > 0) {
                DownloadBean downloadBean4 = this.H;
                if (!(downloadBean4 == null || (subjectName = downloadBean4.getSubjectName()) == null)) {
                    if (subjectName.length() > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        z11 = true;
                    }
                }
                if (z11) {
                    DownloadBean downloadBean5 = this.H;
                    if (downloadBean5 != null) {
                        num = Integer.valueOf(downloadBean5.getResolution());
                    } else {
                        num = null;
                    }
                    DownloadBean downloadBean6 = this.H;
                    if (downloadBean6 != null) {
                        str3 = downloadBean6.getSubjectName();
                    }
                    str = num + "P " + str3;
                }
            }
            DownloadBean downloadBean7 = this.H;
            if (downloadBean7 == null || (str = downloadBean7.getName()) == null) {
                str = "";
            }
        } else {
            DownloadBean downloadBean8 = this.H;
            if (downloadBean8 != null) {
                str2 = downloadBean8.getSubjectName();
            } else {
                str2 = null;
            }
            DownloadBean downloadBean9 = this.H;
            if (downloadBean9 != null) {
                str3 = DownloadBean.getEpTitleName$default(downloadBean9, false, 1, (Object) null);
            }
            str = str2 + " " + str3;
        }
        updateTitle(str);
    }

    private final Map h1() {
        String str;
        Pair pair = new Pair("module_name", "play_next");
        Pair pair2 = new Pair("subject_id", this.K);
        DownloadBean downloadBean = this.H;
        if (downloadBean != null) {
            str = downloadBean.getOps();
        } else {
            str = null;
        }
        return MapsKt.l(pair, pair2, new Pair("ops", str), new Pair("resource_id", this.J));
    }

    private final boolean j2() {
        String str;
        if (this.O) {
            return true;
        }
        List list = (List) o1().i().f();
        if (list != null && this.L) {
            Collection collection = list;
            if (!collection.isEmpty()) {
                int size = collection.size();
                boolean z10 = false;
                for (int i11 = 0; i11 < size; i11++) {
                    DownloadBean downloadBean = (DownloadBean) list.get(i11);
                    String resourceId = downloadBean.getResourceId();
                    DownloadBean downloadBean2 = this.H;
                    if (downloadBean2 != null) {
                        str = downloadBean2.getResourceId();
                    } else {
                        str = null;
                    }
                    if (Intrinsics.c(resourceId, str)) {
                        z10 = true;
                    } else if (z10 && downloadBean.getCanPlay()) {
                        if (downloadBean.isCompleted() && !downloadBean.isFileExist()) {
                            return false;
                        }
                        r2(downloadBean, false);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private final void l2(DownloadBean downloadBean) {
        String str;
        a.C0299a aVar = lg.a.f27369a;
        String str2 = this.f57844j;
        Intrinsics.g(str2, "TAG");
        String name = downloadBean.getName();
        int epse = downloadBean.getEpse();
        int status = downloadBean.getStatus();
        a.C0299a.f(aVar, str2, "onPlayProgress next tips name = " + name + ", epse = " + epse + ", status = " + status + " ", false, 4, (Object) null);
        if (downloadBean.getCanPlay()) {
            DownloadBean downloadBean2 = this.H;
            if (!(downloadBean2 == null || downloadBean2.getStatus() != 5 || downloadBean.getStatus() == 5)) {
                T0().k(downloadBean);
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
            String string = Utils.a().getString(R$string.series_next_play_tips);
            Intrinsics.g(string, "getString(...)");
            String subjectName = downloadBean.getSubjectName();
            if (subjectName == null) {
                subjectName = "";
            }
            if (downloadBean.getEp() > 0) {
                str = com.transsion.baseui.util.n.b(downloadBean.getEp(), downloadBean.getSe(), true);
            } else {
                str = com.transsion.baseui.util.n.c(downloadBean.getEpse(), true);
            }
            String format = String.format(string, Arrays.copyOf(new Object[]{subjectName, str}, 2));
            Intrinsics.g(format, "format(...)");
            i(format, 3000);
        }
    }

    /* access modifiers changed from: private */
    public static final LocalVideoDetailViewModel l3(Fragment fragment) {
        FragmentActivity requireActivity = fragment.requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        return (LocalVideoDetailViewModel) new v0((y0) requireActivity, (v0.c) new v0.d()).a(LocalVideoDetailViewModel.class);
    }

    private final void m2(ORPlayerView oRPlayerView) {
        ViewParent parent = oRPlayerView.getParent();
        if (parent instanceof FrameLayout) {
            ((FrameLayout) parent).removeView(oRPlayerView);
        }
    }

    /* access modifiers changed from: private */
    public static final void o2(a0 a0Var) {
        a0Var.x1();
    }

    /* access modifiers changed from: private */
    public static final Handler t1() {
        Looper myLooper = Looper.myLooper();
        Intrinsics.e(myLooper);
        return new Handler(myLooper);
    }

    private final boolean u1() {
        String str;
        List list = (List) o1().i().f();
        if (list != null && this.L) {
            Collection collection = list;
            if (!collection.isEmpty()) {
                int size = collection.size();
                boolean z10 = false;
                for (int i11 = 0; i11 < size; i11++) {
                    DownloadBean downloadBean = (DownloadBean) list.get(i11);
                    String resourceId = downloadBean.getResourceId();
                    DownloadBean downloadBean2 = this.H;
                    if (downloadBean2 != null) {
                        str = downloadBean2.getResourceId();
                    } else {
                        str = null;
                    }
                    if (Intrinsics.c(resourceId, str)) {
                        z10 = true;
                    } else if (z10 && downloadBean.getCanPlay()) {
                        if (!downloadBean.isCompleted() || downloadBean.isFileExist()) {
                            return true;
                        }
                        return false;
                    }
                }
            }
        }
        return false;
    }

    private final void w1(boolean z10) {
        if (z10) {
            SimpleSubtitleView S2 = S2();
            if (S2 != null) {
                jg.c.h(S2);
            }
            FrameLayout j32 = j3();
            if (j32 != null) {
                jg.c.g(j32);
            }
            J2(false);
            return;
        }
        FrameLayout j33 = j3();
        if (j33 != null) {
            jg.c.k(j33);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit w2(a0 a0Var, boolean z10) {
        int i11;
        int i12;
        ProgressBar P2 = a0Var.P2();
        int i13 = 8;
        if (P2 != null) {
            if (z10) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            P2.setVisibility(i12);
        }
        ImageView O2 = a0Var.O2();
        if (O2 != null) {
            if (!z10) {
                i13 = 0;
            }
            O2.setVisibility(i13);
        }
        TextView Q2 = a0Var.Q2();
        if (Q2 != null) {
            Application a11 = Utils.a();
            if (z10) {
                i11 = R$string.play_loading;
            } else {
                i11 = R$string.turn_on_short;
            }
            Q2.setText(a11.getString(i11));
        }
        return Unit.f74408a;
    }

    private final void x1() {
        Group Z2;
        ViewGroup D0;
        if (!C0() && (D0 = D0()) != null) {
            D0.setVisibility(8);
        }
        if (!this.f57859y && (Z2 = Z2()) != null) {
            Z2.setVisibility(8);
        }
        View A0 = A0();
        if (A0 != null) {
            A0.setVisibility(8);
        }
        ViewGroup E0 = E0();
        if (E0 != null) {
            E0.setVisibility(8);
        }
        ViewGroup g22 = g2();
        if (g22 != null) {
            g22.setVisibility(8);
        }
        View r12 = r1();
        if (r12 != null) {
            r12.setVisibility(8);
        }
        View q12 = q1();
        if (q12 != null) {
            q12.setVisibility(8);
        }
        View b12 = b1();
        if (b12 != null) {
            b12.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit x2(a0 a0Var, View view, boolean z10) {
        Intrinsics.h(view, "switchView");
        a0Var.b2(view, z10);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit y1(a0 a0Var, Subject subject) {
        a0Var.B0(subject);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit y2(a0 a0Var, View view) {
        Intrinsics.h(view, "settingView");
        a0Var.a2(view);
        return Unit.f74408a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x003e, code lost:
        if (r3 != 3) goto L_0x004a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void z1() {
        /*
            r6 = this;
            eo.n$a r0 = eo.n.f61270a
            androidx.fragment.app.Fragment r1 = r6.f57845k
            android.content.Context r1 = r1.requireContext()
            java.lang.String r2 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)
            androidx.constraintlayout.widget.ConstraintLayout r2 = r6.n2()
            eo.n r0 = r0.a(r1, r2)
            r6.f57856v = r0
            if (r0 != 0) goto L_0x001f
            java.lang.String r0 = "volumeControl"
            kotlin.jvm.internal.Intrinsics.z(r0)
            r0 = 0
        L_0x001f:
            r0.g()
            boolean r0 = jg.c.f()
            int r1 = com.blankj.utilcode.util.y.c()
            int r2 = com.blankj.utilcode.util.y.e()
            com.transsion.postdetail.layer.local.LocalUiType r3 = r6.a3()
            int[] r4 = com.transsion.postdetail.layer.local.a0.a.f57861a
            int r3 = r3.ordinal()
            r3 = r4[r3]
            r4 = 1
            if (r3 == r4) goto L_0x0045
            r4 = 3
            if (r3 == r4) goto L_0x0041
            goto L_0x004a
        L_0x0041:
            r5 = r2
            r2 = r1
            r1 = r5
            goto L_0x004a
        L_0x0045:
            int r1 = r2 * 9
            int r1 = r1 / 16
            goto L_0x0041
        L_0x004a:
            com.transsion.baseui.widget.f r3 = r6.W0()
            com.transsion.postdetail.layer.local.a0$b r4 = new com.transsion.postdetail.layer.local.a0$b
            r4.<init>(r6, r0, r1, r2)
            r3.s(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.layer.local.a0.z1():void");
    }

    public void A(VideoSubtitleControl videoSubtitleControl) {
        Intrinsics.h(videoSubtitleControl, "control");
        this.f57855u = videoSubtitleControl;
        videoSubtitleControl.b0(u.c(a3()), R2(), V2(), T2(), N2(), true);
        videoSubtitleControl.k0(new n(this));
        videoSubtitleControl.F(u.c(a3()), new o(this), new p(this));
    }

    public abstract View A0();

    public void A2(boolean z10) {
        View findViewById;
        boolean z11;
        if (!this.f57859y && !this.P && com.blankj.utilcode.util.c.l()) {
            View b12 = b1();
            int i11 = 8;
            if (b12 != null) {
                if (b12.isSelected()) {
                    if (b12.getVisibility() == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        i11 = 0;
                    }
                    b12.setVisibility(i11);
                    return;
                }
                b12.setVisibility(0);
            }
            X0().removeCallbacks(this.V);
            if (z10) {
                v1(false);
            }
            ViewGroup D0 = D0();
            if (D0 != null) {
                D0.setVisibility(0);
            }
            Group Z2 = Z2();
            if (Z2 != null) {
                Z2.setVisibility(0);
            }
            ViewGroup g22 = g2();
            if (g22 != null) {
                g22.setVisibility(0);
            }
            View r12 = r1();
            if (r12 != null) {
                r12.setVisibility(0);
            }
            View A0 = A0();
            if (A0 != null) {
                A0.setVisibility(0);
            }
            View q12 = q1();
            if (q12 != null) {
                q12.setVisibility(0);
            }
            ViewGroup E0 = E0();
            if (E0 != null) {
                E0.setVisibility(0);
            }
            ConstraintLayout n22 = n2();
            if (n22 != null && (findViewById = n22.findViewById(16908299)) != null) {
                findViewById.setVisibility(8);
            }
        }
    }

    public void B(int i11) {
        d.a.n(this, i11);
    }

    public void C(vo.c cVar) {
        Intrinsics.h(cVar, NotificationCompat.CATEGORY_EVENT);
        this.M = cVar;
    }

    public abstract boolean C0();

    public void D(vo.b bVar) {
        Intrinsics.h(bVar, NotificationCompat.CATEGORY_EVENT);
        this.f57854t = bVar;
    }

    public abstract ViewGroup D0();

    public void E(DownloadBean downloadBean) {
        d.a.c(this, downloadBean);
    }

    public abstract ViewGroup E0();

    public abstract View F0();

    public abstract TextView G0();

    public abstract TextView H0();

    public abstract TextView I0();

    /* access modifiers changed from: protected */
    public void J2(boolean z10) {
        View F0;
        if (this.f57860z != z10) {
            this.f57860z = z10;
            if (z10) {
                if (!this.A && (F0 = F0()) != null) {
                    F0.setVisibility(0);
                }
                K2();
                return;
            }
            M2();
            View F02 = F0();
            if (F02 != null) {
                F02.setVisibility(8);
            }
        }
    }

    /* access modifiers changed from: protected */
    public final void K0() {
        if (!j2()) {
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f57844j;
            Intrinsics.g(str, "TAG");
            a.C0299a.f(aVar, str, "onCompletion, showReplay", false, 4, (Object) null);
            H2();
        }
    }

    public final void L2() {
        String str;
        g H2 = H();
        if (H2 == null || H2.isPlaying()) {
            this.f57843a0 = SystemClock.elapsedRealtime();
            this.D = com.transsion.baselib.helper.d.f52517a.d();
            g H3 = H();
            if (H3 != null) {
                H3.setSpeed(this.D * 2.0f);
            }
            x1();
            v1(true);
            View k22 = k2();
            if (k22 != null) {
                jg.c.k(k22);
            }
            String str2 = this.K;
            DownloadBean downloadBean = this.H;
            if (downloadBean != null) {
                str = downloadBean.getOps();
            } else {
                str = null;
            }
            ak.p.a("local_video_detail", str2, str, Float.valueOf(this.D));
        }
    }

    public void M(g gVar, ORPlayerView oRPlayerView) {
        Intrinsics.h(gVar, "orPlayer");
        Intrinsics.h(oRPlayerView, "orPlayerView");
        super.M(gVar, oRPlayerView);
        n nVar = this.f57856v;
        if (nVar == null) {
            Intrinsics.z("volumeControl");
            nVar = null;
        }
        nVar.e(gVar);
    }

    public final void M0() {
        String str;
        if (this.D > 0.0f) {
            g H2 = H();
            if (H2 != null) {
                H2.setSpeed(this.D);
            }
            View k22 = k2();
            if (k22 != null) {
                jg.c.g(k22);
            }
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.f57843a0;
            String str2 = this.K;
            DownloadBean downloadBean = this.H;
            if (downloadBean != null) {
                str = downloadBean.getOps();
            } else {
                str = null;
            }
            ak.p.b("local_video_detail", elapsedRealtime, str2, str, Float.valueOf(this.D));
            this.D = 0.0f;
        }
    }

    public boolean M1() {
        return false;
    }

    public abstract ViewGroup N2();

    public abstract ImageView O0();

    /* access modifiers changed from: protected */
    public final boolean O1() {
        Function0 p11;
        DownloadBean downloadBean = this.H;
        if ((downloadBean == null || !downloadBean.isMusic()) && (p11 = l0.f2391a.p()) != null && ((Boolean) p11.invoke()).booleanValue()) {
            return true;
        }
        return false;
    }

    public abstract ImageView O2();

    public abstract View P1();

    public abstract ProgressBar P2();

    public abstract View Q0();

    public abstract TextView Q2();

    public abstract TextView R2();

    /* access modifiers changed from: protected */
    public final DownloadBean S0() {
        return this.H;
    }

    public abstract SimpleSubtitleView S2();

    /* access modifiers changed from: protected */
    public final com.transsnet.downloader.manager.g T0() {
        return (com.transsnet.downloader.manager.g) this.G.getValue();
    }

    /* access modifiers changed from: protected */
    public final void T1(boolean z10) {
        ConstraintLayout n22;
        int i11;
        ConstraintLayout n23 = n2();
        if (n23 != null) {
            if (z10) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            n23.setVisibility(i11);
        }
        if (z10 && (n22 = n2()) != null) {
            n22.setFocusableInTouchMode(true);
            n22.requestFocus();
        }
    }

    public abstract SimpleSubtitleView T2();

    public abstract ViewGroup U2();

    public abstract void V1();

    public abstract SimpleSubtitleView V2();

    /* access modifiers changed from: protected */
    public final com.transsion.baseui.widget.f W0() {
        return (com.transsion.baseui.widget.f) this.U.getValue();
    }

    public abstract TextView W2();

    public abstract TextView X2();

    /* access modifiers changed from: protected */
    public final int Y0() {
        return this.f57851q;
    }

    public void Y1() {
        LocalUiType localUiType;
        FragmentActivity activity;
        int i11;
        g H2;
        View view;
        g H3 = H();
        if (H3 != null && !H3.isPlaying() && (H2 = H()) != null && !H2.isComplete() && !N1()) {
            g H4 = H();
            if (H4 != null) {
                H4.play();
            }
            View view2 = this.C;
            if (!(view2 == null || !jg.c.i(view2) || (view = this.C) == null)) {
                jg.c.g(view);
            }
        }
        g H5 = H();
        if (H5 != null) {
            H5.setScaleMode(com.transsion.baselib.helper.d.f52517a.c());
        }
        int i12 = this.f57850p;
        if (i12 <= 0 || (i11 = this.f57851q) <= 0 || i11 <= i12) {
            localUiType = LocalUiType.LAND;
        } else {
            localUiType = LocalUiType.PORTRAIT;
        }
        if (localUiType == LocalUiType.LAND && (activity = this.f57845k.getActivity()) != null) {
            activity.setRequestedOrientation(6);
        }
        ox.c.f76208a.a();
        F(LayerFlag.LOCAL_UI_CHANGED, localUiType);
    }

    public abstract TextView Y2();

    public abstract Group Z2();

    public void a(LocalUiType localUiType) {
        vo.b bVar;
        Intrinsics.h(localUiType, "uiType");
        if (isVisible() && (bVar = this.f57854t) != null) {
            bVar.a(localUiType);
        }
    }

    public void a2(View view) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
    }

    public abstract LocalUiType a3();

    public void b(boolean z10, boolean z11) {
        if (z10) {
            A2(z11);
        } else {
            v1(z11);
        }
    }

    public View b1() {
        return d.a.a(this);
    }

    public void b2(View view, boolean z10) {
        int i11;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        A2(true);
        Application a11 = Utils.a();
        if (z10) {
            i11 = com.transsion.subtitle.R$string.subtitle_turn_on_toast;
        } else {
            i11 = com.transsion.subtitle.R$string.subtitle_turn_off_toast;
        }
        String string = a11.getString(i11);
        Intrinsics.g(string, "getString(...)");
        d.a.l(this, string, 0, 2, (Object) null);
    }

    public void b3(boolean z10) {
        ViewParent viewParent;
        try {
            Result.Companion companion = Result.Companion;
            FragmentActivity activity = this.f57845k.getActivity();
            if (activity != null && !activity.isDestroyed()) {
                if (!activity.isFinishing()) {
                    if (com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("k_pip_enable", true)) {
                        ox.e b11 = ox.e.f76209a.b();
                        ORPlayerView I2 = I();
                        ViewGroup viewGroup = null;
                        if (I2 != null) {
                            viewParent = I2.getParent();
                        } else {
                            viewParent = null;
                        }
                        if (viewParent instanceof ViewGroup) {
                            viewGroup = (ViewGroup) viewParent;
                        }
                        Result.m1constructorimpl(b11.a(activity, false, z10, viewGroup));
                    }
                }
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public void c() {
        DownloadBean downloadBean = this.H;
        if (downloadBean != null) {
            downloadBean.setPlaying(false);
        }
        SystemTimeManager systemTimeManager = this.f57853s;
        if (systemTimeManager != null) {
            systemTimeManager.c();
        }
        X0().removeCallbacksAndMessages((Object) null);
        a1().removeCallbacksAndMessages((Object) null);
        U0().removeCallbacksAndMessages((Object) null);
        com.transsion.ad.strategy.b.f51585a.m(this);
        l.f1671a.u(this);
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, mo.d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public void d() {
        d.a.i(this);
    }

    /* access modifiers changed from: protected */
    public final void d2(MotionEvent motionEvent, boolean z10) {
        int i11;
        boolean z11;
        boolean z12;
        boolean z13;
        LocalVideoDetailFragment localVideoDetailFragment;
        com.transsion.baseui.util.c cVar = com.transsion.baseui.util.c.f52699a;
        ImageView f22 = f2();
        if (f22 != null) {
            i11 = f22.getId();
        } else {
            i11 = 9527;
        }
        if (!cVar.a(i11, 500)) {
            View view = this.B;
            if (view == null || view.getVisibility() != 0) {
                g H2 = H();
                if (H2 == null || !H2.isComplete()) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (!z11) {
                    g H3 = H();
                    if (H3 == null || !H3.isPlaying()) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (z12) {
                        s1(motionEvent, z10);
                        return;
                    }
                    P(false);
                    u2(true);
                    ox.c.f76208a.a();
                    g H4 = H();
                    if (H4 != null) {
                        H4.play();
                    }
                } else if (!M1()) {
                    i3();
                }
            } else {
                View view2 = this.B;
                if (view2 != null) {
                    z13 = Intrinsics.c(view2.getTag(), 1);
                } else {
                    z13 = false;
                }
                if (z13) {
                    lg.a.f27369a.x("long_video_play", "video error，reload~~ from errorLayout", true);
                    Fragment fragment = this.f57845k;
                    if (fragment instanceof LocalVideoDetailFragment) {
                        localVideoDetailFragment = (LocalVideoDetailFragment) fragment;
                    } else {
                        localVideoDetailFragment = null;
                    }
                    if (localVideoDetailFragment != null) {
                        LocalVideoDetailFragment.s3(localVideoDetailFragment, false, 1, (Object) null);
                    }
                } else if (!m.f34545a.e()) {
                    h.f33286a.k(com.transsion.baseui.R$string.base_network_fail);
                }
            }
        }
    }

    public boolean e(FloatActionType floatActionType) {
        FragmentActivity activity;
        boolean z10;
        boolean z11;
        Intrinsics.h(floatActionType, "actionType");
        DownloadBean downloadBean = this.H;
        boolean z12 = false;
        if ((downloadBean == null || !downloadBean.isMusic()) && (activity = this.f57845k.getActivity()) != null && !activity.isDestroyed() && !activity.isFinishing()) {
            FloatActionType floatActionType2 = FloatActionType.ICON;
            if (floatActionType == floatActionType2 || com.transsion.baselib.report.launch.b.f1681a.b().getBoolean("k_pip_enable", true)) {
                px.a V0 = V0();
                if (V0 != null) {
                    if (floatActionType == floatActionType2 || V0.f().isPlaying()) {
                        e.a aVar = ox.e.f76209a;
                        if (aVar.b().c()) {
                            v1(true);
                            a.C0299a.f(lg.a.f27369a, "VideoFloat-pip", "local 当前可用画中画，使用画中画播放", false, 4, (Object) null);
                            ox.e b11 = aVar.b();
                            if (a3() == LocalUiType.LAND) {
                                z12 = true;
                            }
                            b11.k(activity, V0, floatActionType, z12);
                            return true;
                        }
                        ox.b c11 = ox.b.f76203a.c();
                        if (floatActionType == floatActionType2) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (a3() == LocalUiType.LAND) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        c11.g(activity, V0, z10, z11, new i(this), new f());
                    } else {
                        lg.a.f27369a.c("VideoFloat-pip", "local 视频暂停，无需触发画中画", true);
                        return false;
                    }
                }
            } else {
                lg.a.f27369a.c("VideoFloat", "local 设置页pip开关被关闭了", true);
                return false;
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public final String e1() {
        return this.I;
    }

    public void f(boolean z10, String str) {
        d.a.h(this, z10, str);
    }

    public abstract ImageView f2();

    public void g() {
        J2(false);
        C2(1);
        this.f57858x = "";
        this.f57859y = true;
        v1(true);
        Group Z2 = Z2();
        if (Z2 != null) {
            Z2.setVisibility(0);
        }
        w1(true);
    }

    /* access modifiers changed from: protected */
    public final View g1() {
        return this.C;
    }

    public abstract ViewGroup g2();

    public void h(String str, String str2) {
        Intrinsics.h(str, "subjectId");
        Intrinsics.h(str2, "resourceId");
        this.K = str;
        this.L = true;
        FragmentActivity activity = this.f57845k.getActivity();
        if (activity != null) {
            o1().i().j(activity, new e(new m(this)));
        }
    }

    public abstract TextView h2();

    public abstract TextView h3();

    public void i(String str, long j11) {
        Intrinsics.h(str, "content");
        j1 j1Var = this.f57857w;
        if (j1Var != null) {
            j1Var.h(str, j11);
        }
    }

    /* access modifiers changed from: protected */
    public final String i1() {
        return this.J;
    }

    public abstract View i2();

    public void i3() {
        vo.b bVar = this.f57854t;
        if (bVar != null) {
            bVar.b(this.H);
        }
        View view = this.C;
        if (view != null) {
            jg.c.g(view);
        }
        this.E = 0;
        g H2 = H();
        if (H2 != null) {
            H2.seekTo(0);
        }
        g H3 = H();
        if (H3 != null) {
            H3.play();
        }
    }

    public void initPlayer() {
        g H2;
        f.a.b(this);
        View view = this.C;
        if (view != null) {
            jg.c.g(view);
        }
        if (this.f57846l <= 0 && (H2 = H()) != null) {
            long duration = H2.getDuration();
            this.f57846l = duration;
            if (duration > 0) {
                f3(0, duration);
            }
        }
    }

    public boolean isVisible() {
        ConstraintLayout n22 = n2();
        if (n22 == null || n22.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public void j(boolean z10) {
        d.a.k(this, z10);
    }

    public abstract View j1();

    public abstract FrameLayout j3();

    public void k(DownloadBean downloadBean, String str, boolean z10) {
        long j11;
        String str2;
        int i11;
        long j12;
        Long duration;
        Long duration2;
        Intrinsics.h(str, "pageFrom");
        this.H = downloadBean;
        o1().e().q(downloadBean);
        this.I = str;
        if (downloadBean == null || (duration2 = downloadBean.getDuration()) == null) {
            j11 = 0;
        } else {
            j11 = duration2.longValue();
        }
        if (j11 > 30000) {
            if (downloadBean == null || (duration = downloadBean.getDuration()) == null) {
                j12 = 0;
            } else {
                j12 = duration.longValue();
            }
            f3(0, j12);
        }
        View P1 = P1();
        if (P1 != null) {
            if (O1()) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            P1.setVisibility(i11);
        }
        if (downloadBean != null) {
            downloadBean.setPlaying(true);
        }
        a.C0299a aVar = lg.a.f27369a;
        String str3 = this.f57844j;
        Intrinsics.g(str3, "TAG");
        Integer num = null;
        if (downloadBean != null) {
            str2 = downloadBean.getName();
        } else {
            str2 = null;
        }
        if (downloadBean != null) {
            num = Integer.valueOf(downloadBean.getEpse());
        }
        a.C0299a.f(aVar, str3, "updateInfo,name = " + str2 + ", epse = " + num, false, 4, (Object) null);
        g3();
    }

    /* access modifiers changed from: protected */
    public final String k1() {
        return this.K;
    }

    public abstract View k2();

    public abstract TextView k3();

    public void l(Map map) {
        Intrinsics.h(map, NotificationCompat.CATEGORY_PROGRESS);
        SecondariesSeekBar q22 = q2();
        if (q22 != null) {
            q22.setSecondariesProgress(map);
        }
    }

    /* access modifiers changed from: protected */
    public final SystemTimeManager l1() {
        return this.f57853s;
    }

    public void m(LocalUiType localUiType) {
        d.a.f(this, localUiType);
    }

    /* access modifiers changed from: protected */
    public final String m1() {
        return this.f57844j;
    }

    public abstract ViewStub m3();

    public void n() {
        g H2;
        if (!ox.c.f76208a.c(H()) && (H2 = H()) != null) {
            H2.pause();
        }
    }

    /* access modifiers changed from: protected */
    public final long n1() {
        return this.f57846l;
    }

    public abstract ConstraintLayout n2();

    public abstract ViewStub n3();

    public void o(float f11) {
        d.a.o(this, f11);
        VideoSubtitleControl videoSubtitleControl = this.f57855u;
        if (videoSubtitleControl != null) {
            videoSubtitleControl.t0(f11);
        }
    }

    /* access modifiers changed from: protected */
    public final LocalVideoDetailViewModel o1() {
        return (LocalVideoDetailViewModel) this.F.getValue();
    }

    public void onAdClick(AdPlans adPlans) {
        a.C0299a.f(lg.a.f27369a, "VideoFloat-pip", "onAdClick stop auto pip", false, 4, (Object) null);
        b3(false);
        ConstraintLayout n22 = n2();
        if (n22 != null) {
            n22.postDelayed(new q(this), 3000);
        }
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e eVar) {
        f.a.c(this, eVar);
    }

    public void onBufferedPosition(long j11, ao.e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onCompletion(ao.e eVar) {
        f.a.e(this, eVar);
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f57844j;
        Intrinsics.g(str, "TAG");
        LocalUiType a32 = a3();
        a.C0299a.f(aVar, str, "onCompletion, uiType = " + a32, false, 4, (Object) null);
        if (M1()) {
            u2(false);
        } else {
            K0();
        }
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onIsPlayingChanged(boolean z10) {
        f.a.h(this, z10);
    }

    public void onLoadingBegin(ao.e eVar) {
        this.f57859y = false;
        J2(true);
        View view = this.B;
        if (view != null) {
            jg.c.g(view);
        }
        w1(false);
    }

    public void onLoadingEnd(ao.e eVar) {
        J2(false);
        U0().removeCallbacksAndMessages((Object) null);
        this.f57859y = false;
        View view = this.B;
        if (view != null) {
            jg.c.g(view);
        }
        w1(false);
    }

    public void onLoadingProgress(int i11, float f11, ao.e eVar) {
        f.a.m(this, i11, f11, eVar);
    }

    public void onLoopingStart() {
        f.a.o(this);
    }

    public void onMediaItemTransition(String str) {
        f.a.p(this, str);
    }

    public void onPlayError(PlayError playError, ao.e eVar) {
        Intrinsics.h(playError, "errorInfo");
        this.E = 0;
        Integer errorCode = playError.getErrorCode();
        if (errorCode != null && errorCode.intValue() == 537067524) {
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f57844j;
            Intrinsics.g(str, "TAG");
            a.C0299a.f(aVar, str, "--onPlayError，net time out ,", false, 4, (Object) null);
            if (m.f34545a.e()) {
                g();
            } else {
                U0().postDelayed(this.Z, 500);
            }
        }
    }

    public void onPlayerRelease(ao.e eVar) {
        f.a.t(this, eVar);
    }

    public void onPlayerReset() {
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f57844j;
        Intrinsics.g(str, "TAG");
        a.C0299a.f(aVar, str, "onPlayerReset", false, 4, (Object) null);
        this.f57859y = false;
        this.f57846l = 0;
        this.E = 0;
    }

    public void onPrepare(ao.e eVar) {
        f.a.w(this, eVar);
        this.E = 0;
    }

    public void onProgress(long j11, ao.e eVar) {
        boolean z10;
        e3(j11);
        if (a3() == LocalUiType.MIDDLE) {
            ImageView f22 = f2();
            if (f22 != null) {
                z10 = Intrinsics.c(f22.getTag(), Boolean.FALSE);
            } else {
                z10 = false;
            }
            if (z10) {
                u2(true);
            }
        }
        if (this.f57860z) {
            J2(false);
        }
        X1(j11);
        VideoSubtitleControl videoSubtitleControl = this.f57855u;
        if (videoSubtitleControl != null) {
            videoSubtitleControl.S(j11);
        }
    }

    public void onRenderFirstFrame() {
        boolean z10;
        f.a.A(this);
        if (a3() == LocalUiType.MIDDLE) {
            ImageView f22 = f2();
            if (f22 != null) {
                z10 = Intrinsics.c(f22.getTag(), Boolean.FALSE);
            } else {
                z10 = false;
            }
            if (z10) {
                u2(true);
            }
        }
    }

    public void onSetDataSource() {
        f.a.B(this);
    }

    public void onTracksAudioBitrateChange(int i11) {
        f.a.C(this, i11);
    }

    public void onTracksChange(mo.c cVar) {
        f.a.D(this, cVar);
    }

    public void onTracksVideoBitrateChange(int i11) {
        f.a.E(this, i11);
    }

    public void onVideoPause(ao.e eVar) {
        b3(false);
        u2(false);
        if (!N1()) {
            B2(this, false, 1, (Object) null);
        }
        VideoSubtitleControl videoSubtitleControl = this.f57855u;
        if (videoSubtitleControl != null) {
            videoSubtitleControl.R();
        }
    }

    public void onVideoSizeChanged(int i11, int i12) {
        f.a.H(this, i11, i12);
        if ((i11 > 0 && this.f57850p != i11) || (i12 > 0 && this.f57851q != i12)) {
            this.f57851q = i12;
            this.f57850p = i11;
        }
    }

    public void onVideoStart(ao.e eVar) {
        b3(true);
        u2(true);
        v1(false);
        VideoSubtitleControl videoSubtitleControl = this.f57855u;
        if (videoSubtitleControl != null) {
            videoSubtitleControl.T();
        }
        J2(false);
        this.O = false;
        View view = this.C;
        if (view != null) {
            jg.c.g(view);
        }
        J0();
    }

    public void onViewPause() {
        d.a.g(this);
    }

    public void onViewResume() {
        g H2;
        if (!J() && m.f34545a.e() && !ox.c.f76208a.d() && !N1() && (H2 = H()) != null) {
            H2.play();
        }
    }

    public void p(String str, String str2, String str3, boolean z10, boolean z11) {
        Intrinsics.h(str, "resourceId");
        Intrinsics.h(str2, "subjectId");
        Intrinsics.h(str3, "postId");
        this.J = str;
        this.K = str2;
        O(str3);
        FragmentActivity activity = this.f57845k.getActivity();
        if (activity != null) {
            o1().g().j(activity, new e(new x(this)));
        }
    }

    /* access modifiers changed from: protected */
    public final int p1() {
        return this.f57850p;
    }

    public abstract View p2();

    public void q(int i11, int i12) {
        this.f57851q = i12;
        this.f57850p = i11;
    }

    public abstract View q1();

    public abstract SecondariesSeekBar q2();

    public void r(View view, LocalUiType localUiType) {
        Intrinsics.h(view, "rootView");
        Intrinsics.h(localUiType, "uiType");
        this.L = false;
        this.N = false;
        T1(false);
        l.f1671a.g(this);
        View F0 = F0();
        if (F0 != null) {
            F0.setVisibility(8);
        }
        A1();
        J1();
        L1();
        I1();
        z1();
        com.transsion.ad.strategy.b.f51585a.c(this);
    }

    public abstract View r1();

    /* access modifiers changed from: protected */
    public final void r2(DownloadBean downloadBean, boolean z10) {
        String str;
        Intrinsics.h(downloadBean, "nextVideoBean");
        if (!z10 || !downloadBean.isCompleted() || downloadBean.isFileExist()) {
            View view = this.C;
            if (view != null) {
                jg.c.g(view);
            }
            DownloadBean downloadBean2 = this.H;
            boolean z11 = false;
            if (downloadBean2 != null) {
                downloadBean2.setPlaying(false);
            }
            o1().f().q(this.H);
            this.O = true;
            SecondariesSeekBar q22 = q2();
            if (q22 != null) {
                q22.setProgress(0);
            }
            e3(0);
            if (isVisible()) {
                vo.c cVar = this.M;
                if (cVar != null) {
                    cVar.a(downloadBean, !z10);
                }
                g H2 = H();
                if (H2 != null) {
                    H2.clearScreen();
                }
                g H3 = H();
                if (H3 != null) {
                    H3.stop();
                }
                g H4 = H();
                if (H4 != null) {
                    H4.reset();
                }
            }
            this.N = false;
            s();
            String postId = downloadBean.getPostId();
            if (postId == null) {
                postId = "";
            }
            O(postId);
            String subjectId = downloadBean.getSubjectId();
            if (subjectId == null) {
                subjectId = "";
            }
            this.K = subjectId;
            this.H = downloadBean;
            downloadBean.setPlaying(true);
            l(new LinkedHashMap());
            if (downloadBean.getStatus() != 5) {
                z11 = true;
            }
            String str2 = null;
            f.a.j(this, (ao.e) null, 1, (Object) null);
            if (isVisible()) {
                com.transsnet.downloader.util.i.f71911a.d("1");
                if (z11) {
                    vo.c cVar2 = this.M;
                    if (cVar2 != null) {
                        cVar2.b(downloadBean);
                        return;
                    }
                    return;
                }
                lg.a.f27369a.c("long_video_play", "series playerSetDataSource, subjectId = " + downloadBean.getSubjectId() + ",resourceId = " + downloadBean.getResourceId() + ", path = " + downloadBean.getPath(), true);
                g H5 = H();
                if (H5 != null) {
                    H5.clearScreen();
                }
                g H6 = H();
                if (H6 != null) {
                    DownloadBean downloadBean3 = this.H;
                    if (downloadBean3 != null) {
                        str2 = downloadBean3.getResourceId();
                    }
                    String str3 = str2;
                    String path = downloadBean.getPath();
                    if (path == null) {
                        str = "";
                    } else {
                        str = path;
                    }
                    ao.e eVar = new ao.e(str3, str, 0, (PlayMimeType) null, c1(), 12, (DefaultConstructorMarker) null);
                    MusicFloatManager.a aVar = MusicFloatManager.f52649h;
                    aVar.b().C(eVar.e());
                    aVar.b().B(eVar.i());
                    H6.setDataSource(eVar);
                }
                g H7 = H();
                if (H7 != null) {
                    H7.prepare();
                    return;
                }
                return;
            }
            return;
        }
        FragmentActivity activity = this.f57845k.getActivity();
        if (activity != null) {
            LocalVideoNotExistUtil.f71876a.v(activity, downloadBean, -1);
        }
    }

    public void s() {
        j1 j1Var = this.f57857w;
        if (j1Var != null) {
            j1Var.d();
        }
    }

    public void s1(MotionEvent motionEvent, boolean z10) {
        LocalVideoDetailFragment localVideoDetailFragment;
        this.P = false;
        P(true);
        u2(false);
        g H2 = H();
        if (H2 != null) {
            H2.pause();
        }
        Fragment fragment = this.f57845k;
        if (fragment instanceof LocalVideoDetailFragment) {
            localVideoDetailFragment = (LocalVideoDetailFragment) fragment;
        } else {
            localVideoDetailFragment = null;
        }
        if (localVideoDetailFragment != null) {
            localVideoDetailFragment.d3();
        }
        J2(false);
    }

    public final void s2(String str) {
        ImageView imageView;
        FrameLayout j32 = j3();
        if (j32 == null || (imageView = (ImageView) j32.findViewById(R$id.id_local_video_cover)) == null) {
            imageView = new ImageView(this.f57845k.requireContext());
            FrameLayout j33 = j3();
            if (j33 != null) {
                j33.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
            }
        }
        K(imageView);
        ImageView G2 = G();
        if (G2 != null) {
            int f11 = com.transsion.core.utils.e.f();
            f.a aVar = ej.f.f61182a;
            if (str == null) {
                str = "";
            }
            ej.a.a(G2).load(f.a.e(aVar, str, f11, false, false, 12, (Object) null)).into(G2);
        }
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }

    public void t(boolean z10) {
        FragmentActivity activity;
        px.a V0;
        d.a.d(this, z10);
        if (z10 && (activity = this.f57845k.getActivity()) != null && !activity.isDestroyed() && !activity.isFinishing() && (V0 = V0()) != null && Build.VERSION.SDK_INT >= 31) {
            a.C0299a.f(lg.a.f27369a, "VideoFloat-pip", "onPictureInPictureModeChanged local--- updateData", false, 4, (Object) null);
            ox.e.f76209a.b().h(activity, V0);
        }
    }

    /* access modifiers changed from: protected */
    public final void t2(int i11) {
        this.f57851q = i11;
    }

    public void u(String str, String str2) {
        d.a.j(this, str, str2);
    }

    public void u2(boolean z10) {
        W1(z10);
        ImageView f22 = f2();
        if (f22 != null) {
            f22.setTag(Boolean.valueOf(z10));
        }
        if (z10) {
            ImageView f23 = f2();
            if (f23 != null) {
                f23.setImageResource(R$mipmap.icon_player_pause);
                return;
            }
            return;
        }
        ImageView f24 = f2();
        if (f24 != null) {
            f24.setImageResource(R$mipmap.icon_player_play);
        }
    }

    public void updateTitle(String str) {
        Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
        TextView W2 = W2();
        if (W2 != null) {
            W2.setText(str);
        }
    }

    public void v(boolean z10) {
        g H2;
        if (z10) {
            w1(false);
            this.f57859y = false;
            View view = this.B;
            if (view != null && view.getVisibility() == 0 && !J() && (H2 = H()) != null) {
                H2.play();
            }
            View view2 = this.B;
            if (view2 != null) {
                jg.c.g(view2);
                return;
            }
            return;
        }
        U0().postDelayed(this.Z, 1000);
    }

    /* access modifiers changed from: protected */
    public final void v1(boolean z10) {
        if (!com.blankj.utilcode.util.c.l()) {
            return;
        }
        if (z10) {
            x1();
            return;
        }
        g H2 = H();
        if (H2 != null && H2.isPlaying()) {
            X0().removeCallbacks(this.V);
            X0().postDelayed(this.V, 3000);
        }
    }

    /* access modifiers changed from: protected */
    public final void v2(String str) {
        Intrinsics.h(str, "<set-?>");
        this.K = str;
    }

    public void w(PostSubjectItem postSubjectItem) {
        d.a.m(this, postSubjectItem);
    }

    public void x(String str) {
        Intrinsics.h(str, "speed");
        this.f57858x = str;
    }

    public void y(View view, boolean z10) {
        d.a.b(this, view, z10);
    }

    public void z() {
        String str;
        String playingUrl;
        d.a.e(this);
        if (ox.c.f76208a.c(H())) {
            return;
        }
        if (com.transsion.videofloat.manager.a0.f70040a.c(H())) {
            a.C0299a aVar = lg.a.f27369a;
            String str2 = this.f57844j;
            Intrinsics.g(str2, "TAG");
            aVar.c(str2, "local 播放器在缓存中，这里不能release", true);
            return;
        }
        g H2 = H();
        if (H2 != null) {
            DownloadBean downloadBean = this.H;
            if (downloadBean == null || (playingUrl = downloadBean.getPlayingUrl()) == null) {
                str = null;
            } else {
                str = Integer.valueOf(playingUrl.hashCode()).toString();
            }
            H2.release(str);
        }
    }

    /* access modifiers changed from: protected */
    public final void z0() {
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f57844j;
        Intrinsics.g(str, "TAG");
        int i11 = this.f57850p;
        int i12 = this.f57851q;
        a.C0299a.f(aVar, str, "addLandSurface 宽:" + i11 + ",高:" + i12, false, 4, (Object) null);
        ORPlayerView I2 = I();
        if (I2 != null) {
            m2(I2);
        }
        FrameLayout j32 = j3();
        if (j32 != null) {
            j32.addView(I(), 0, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    /* access modifiers changed from: protected */
    public final void z2(int i11) {
        this.f57850p = i11;
    }

    public void Z1() {
    }

    /* access modifiers changed from: protected */
    public void B0(Subject subject) {
    }

    public void W1(boolean z10) {
    }

    public void onBackgroundStatusChange(boolean z10) {
    }
}
