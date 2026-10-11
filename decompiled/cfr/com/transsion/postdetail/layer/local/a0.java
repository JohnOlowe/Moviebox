/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import android.app.Activity;
import android.app.Application;
import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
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
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.v0$c;
import androidx.lifecycle.v0$d;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.RequestBuilder;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.SecondariesSeekBar;
import com.tn.lib.widget.toast.core.h;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.strategy.b$a;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.l$a;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.baseui.music.MusicFloatManager$a;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.enum.ScaleMode;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.layer.BaseLayer;
import com.transsion.postdetail.layer.SystemTimeManager;
import com.transsion.postdetail.layer.listener.LayerFlag;
import com.transsion.postdetail.layer.local.LocalUiType;
import com.transsion.postdetail.layer.local.a;
import com.transsion.postdetail.layer.local.a0$a;
import com.transsion.postdetail.layer.local.a0$b;
import com.transsion.postdetail.layer.local.a0$c;
import com.transsion.postdetail.layer.local.a0$d;
import com.transsion.postdetail.layer.local.a0$e;
import com.transsion.postdetail.layer.local.a0$f;
import com.transsion.postdetail.layer.local.b;
import com.transsion.postdetail.layer.local.c;
import com.transsion.postdetail.layer.local.d;
import com.transsion.postdetail.layer.local.e;
import com.transsion.postdetail.layer.local.f;
import com.transsion.postdetail.layer.local.i;
import com.transsion.postdetail.layer.local.j;
import com.transsion.postdetail.layer.local.j1;
import com.transsion.postdetail.layer.local.k;
import com.transsion.postdetail.layer.local.l;
import com.transsion.postdetail.layer.local.m;
import com.transsion.postdetail.layer.local.n;
import com.transsion.postdetail.layer.local.o;
import com.transsion.postdetail.layer.local.p;
import com.transsion.postdetail.layer.local.q;
import com.transsion.postdetail.layer.local.r;
import com.transsion.postdetail.layer.local.s;
import com.transsion.postdetail.layer.local.t;
import com.transsion.postdetail.layer.local.u;
import com.transsion.postdetail.layer.local.v;
import com.transsion.postdetail.layer.local.w;
import com.transsion.postdetail.layer.local.x;
import com.transsion.postdetail.layer.local.y;
import com.transsion.postdetail.layer.local.z;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import com.transsion.postdetail.util.LocalFloatManager;
import com.transsion.postdetail.viewmodel.LocalVideoDetailViewModel;
import com.transsion.push.api.IPushProvider;
import com.transsion.subtitle.VideoSubtitleControl;
import com.transsion.subtitle.helper.LocalVideoUiType;
import com.transsion.usercenter.setting.labelsfeedback.model.FbTvData;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.videofloat.bean.FloatPlayType;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.util.LocalVideoNotExistUtil;
import ej.f$a;
import eo.n$a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ko.l0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.StringCompanionObject;
import lg.a$a;
import ox.e$a;
import vo.d$a;

public abstract class a0
extends BaseLayer
implements vo.d,
com.transsion.player.orplayer.f,
l$a,
b$a {
    private boolean A;
    private View B;
    private View C;
    private float D;
    private long E;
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
    private final Runnable V;
    private String[] W;
    private int X;
    private final Runnable Y;
    private final Runnable Z;
    private long a0;
    private final String j;
    private final Fragment k;
    private long l;
    private final Lazy m;
    private final Lazy n;
    private final Lazy o;
    private int p;
    private int q;
    private boolean r;
    private SystemTimeManager s;
    private vo.b t;
    private VideoSubtitleControl u;
    private eo.n v;
    private j1 w;
    private String x;
    private boolean y;
    private boolean z;

    public a0(Fragment object) {
        int n8;
        Intrinsics.h(object, "fragment");
        super((Fragment)object);
        Object object2 = this.getClass().getSimpleName();
        this.j = object2;
        this.k = object;
        object2 = new y();
        this.m = object2 = LazyKt.b((Function0)object2);
        object2 = new z();
        this.n = object2 = LazyKt.b((Function0)object2);
        object2 = new b();
        this.o = object2 = LazyKt.b((Function0)object2);
        this.x = object2 = "";
        Object object3 = new c((Fragment)object);
        this.F = object3 = LazyKt.b((Function0)object3);
        object3 = new d();
        this.G = object3 = LazyKt.b((Function0)object3);
        this.I = object2;
        this.J = object2;
        this.K = object2;
        this.Q = n8 = 1;
        this.R = 8;
        this.S = n8;
        this.T = n8;
        object2 = new e((Fragment)object, this);
        object = LazyKt.b((Function0)object2);
        this.U = object;
        object = new f(this);
        this.V = object;
        object = new String[]{".", "..", "..."};
        this.W = object;
        super(this);
        this.Y = object;
        super(this);
        this.Z = object;
    }

    private final void A1() {
        View.OnClickListener onClickListener;
        View view = this.A0();
        if (view != null) {
            onClickListener = new a(this);
            view.setOnClickListener(onClickListener);
        }
        if ((view = this.f2()) != null) {
            onClickListener = new l(this);
            view.setOnClickListener(onClickListener);
        }
        if ((view = this.p2()) != null) {
            onClickListener = new s(this);
            view.setOnClickListener(onClickListener);
        }
        if ((view = this.O0()) != null) {
            onClickListener = new t(this);
            view.setOnClickListener(onClickListener);
        }
        if ((view = this.i2()) != null) {
            onClickListener = new u(this);
            view.setOnClickListener(onClickListener);
        }
        if ((view = this.P1()) != null) {
            onClickListener = new v(this);
            view.setOnClickListener(onClickListener);
        }
        if ((view = this.j1()) != null) {
            onClickListener = new w(this);
            view.setOnClickListener(onClickListener);
        }
    }

    private static final void B1(a0 object, View object2) {
        int n8;
        int n9;
        object2 = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_PLAY");
        Object object3 = ((a0)object).K;
        Object object4 = "subject_id";
        object2 = ((Navigator)object2).K((String)object4, (String)object3);
        object3 = ((a0)object).H;
        if (object3 != null && (n9 = ((DownloadBean)object3).getType()) == (n8 = 3)) {
            String string2 = ((a0)object).K;
            int n10 = ((DownloadBean)object3).getSe();
            int n11 = ((DownloadBean)object3).getEp();
            object4 = new FbTvData(string2, n10, n11);
            object3 = "TV_DATA";
            ((Navigator)object2).I((String)object3, (Parcelable)object4);
        }
        object = ((a0)object).k.getContext();
        Navigator.x((Navigator)object2, (Context)object, null, 2, null);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ void B2(a0 object, boolean bl, int n8, Object object2) {
        void var3_4;
        if (var3_4 == null) {
            int n9;
            int n10 = 1;
            if ((var2_3 &= n10) != 0) {
                n9 = n10;
            }
            ((a0)object).A2(n9 != 0);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showBottomController");
        throw object;
    }

    private static final void C1(a0 a02, View object) {
        object = hj.i.a;
        Map map2 = a02.h1();
        ((hj.i)object).p("local_video_detail", map2);
        a02.j2();
    }

    private final void C2(int n8) {
        Object object;
        Object object2;
        int n9;
        Object object3 = this.B;
        if (object3 == null) {
            object3 = this.m3();
            if (object3 != null) {
                object3 = ((ViewStub)object3).inflate();
            } else {
                n9 = 0;
                object3 = null;
            }
            this.B = object3;
        }
        if ((object3 = this.C) != null) {
            jg.c.g((View)object3);
        }
        if ((object3 = this.a3()) == (object2 = LocalUiType.MIDDLE)) {
            n9 = 0;
            object3 = null;
            this.u2(false);
        }
        if ((n9 = this.isVisible()) != 0 && (object3 = this.H()) != null) {
            object3.pause();
        }
        if ((object3 = this.B) != null) {
            jg.c.k((View)object3);
        }
        if ((object3 = this.B) != null) {
            object = n8;
            ((View)object3).setTag(object);
        }
        if ((object = this.B) != null) {
            n9 = R$id.tv_fail_left_btn;
            object3 = (TextView)((View)object).findViewById(n9);
            object2 = new j(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
            n9 = R$id.tv_fail_right_btn;
            object = (TextView)((View)object).findViewById(n9);
            object3 = new k(this);
            ((View)object).setOnClickListener((View.OnClickListener)object3);
        }
    }

    private static final void D1(a0 a02, View object) {
        object = FloatActionType.ICON;
        a02.e((FloatActionType)((Object)object));
    }

    private static final void D2(a0 a02, View view) {
        a02.c2();
    }

    private static final void E1(a0 a02, View view) {
        a02.Y1();
    }

    private static final void E2(a0 object, View object2) {
        object2 = lg.a.a;
        String string2 = "long_video_play";
        String string3 = "video error\uff0creload~~ from errorLayout click";
        boolean bl = true;
        ((a$a)object2).x(string2, string3, bl);
        object = ((a0)object).k;
        boolean bl2 = object instanceof LocalVideoDetailFragment;
        object = bl2 ? (LocalVideoDetailFragment)object : null;
        if (object != null) {
            ((LocalVideoDetailFragment)object).r3(bl);
        }
    }

    private static final void F1(a0 a02, View view) {
        a02.V1();
    }

    private static final void F2(a0 a02) {
        boolean bl;
        a02.x = "";
        a02.C2(0);
        a02.y = bl = true;
        a02.v1(bl);
        Group group = a02.Z2();
        if (group != null) {
            ((View)group).setVisibility(0);
        }
        a02.w1(bl);
    }

    private static final void G1(a0 a02, View object) {
        object = a02.k;
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment");
        object = (LocalVideoDetailFragment)object;
        bo.c c9 = bo.c.a;
        object = ((PageStatusFragment)object).getLogViewConfig();
        object = object != null ? ((hj.b)object).f() : null;
        String string2 = a02.K;
        Object object2 = a02.H;
        object2 = object2 != null ? ((DownloadBean)object2).getOps() : null;
        c9.a((String)object, string2, (String)object2, false);
        com.transsion.postdetail.layer.local.a0.e2(a02, null, false, 3, null);
    }

    private static final Unit G2(a0 object, boolean bl) {
        if (bl) {
            vo.b b9 = ((a0)object).t;
            if (b9 != null) {
                DownloadBean downloadBean = ((a0)object).H;
                b9.c(downloadBean);
            }
            if ((object = ((a0)object).k.getActivity()) != null) {
                ((Activity)object).finish();
            }
        }
        return Unit.a;
    }

    private static final void H1(a0 a02, View view) {
        a02.Y1();
    }

    private final void H2() {
        Object object;
        boolean bl;
        Object object2 = this.B;
        if (object2 != null && !(bl = object2.getVisibility())) {
            return;
        }
        object2 = this.a3();
        if (object2 == (object = LocalUiType.MIDDLE)) {
            bl = true;
            this.v1(bl);
        } else {
            this.A2(false);
        }
        this.u2(false);
        object2 = this.w;
        if (object2 != null) {
            ((j1)object2).d();
        }
        if ((bl = this.isVisible()) && (object2 = this.t) != null) {
            object = this.H;
            object2.d((DownloadBean)object);
        }
        if ((object2 = this.C) == null) {
            object2 = this.n3();
            if (object2 != null) {
                object2 = ((ViewStub)object2).inflate();
            } else {
                bl = false;
                object2 = null;
            }
            this.C = object2;
        }
        if ((object2 = this.C) != null) {
            jg.c.k(object2);
        }
        if ((object2 = this.C) != null) {
            this.Z1();
            int n8 = R$id.tv_replay;
            object2 = (TextView)object2.findViewById(n8);
            object = new r(this);
            object2.setOnClickListener((View.OnClickListener)object);
        }
    }

    private final void I1() {
        j1 j12;
        TextView textView = this.X2();
        TextView textView2 = this.Y2();
        this.w = j12 = new j1(textView, textView2);
    }

    private static final void I2(a0 a02, View view) {
        a02.i3();
    }

    private final void J0() {
        int n8;
        String string2;
        boolean bl = this.u1();
        Object object = this.i2();
        if (object != null) {
            int n9;
            if (bl) {
                n9 = 0;
                string2 = null;
            } else {
                n9 = 8;
            }
            ((View)object).setVisibility(n9);
        }
        if (bl && (object = this.D0()) != null && (n8 = ((View)object).getVisibility()) == 0) {
            object = hj.i.a;
            string2 = "local_video_detail";
            Map map2 = this.h1();
            ((hj.i)object).D(string2, map2);
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("vis = ");
        ((StringBuilder)object).append(bl);
    }

    private final void J1() {
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        SecondariesSeekBar secondariesSeekBar = this.q2();
        if (secondariesSeekBar != null) {
            long l8 = 10000L;
            secondariesSeekBar.setMax(l8);
        }
        if ((secondariesSeekBar = this.q2()) != null) {
            a0$c a0$c = new a0$c(this, ref$LongRef, ref$FloatRef);
            secondariesSeekBar.setOnSeekBarChangeListener(a0$c);
        }
    }

    private static final Unit K1(a0 a02, List list2) {
        boolean bl;
        if (list2 != null && !(bl = list2.isEmpty())) {
            a$a a$a = lg.a.a;
            String string2 = a02.j;
            Intrinsics.g(string2, "TAG");
            int n8 = list2.size();
            LocalUiType localUiType = a02.a3();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("2--fragment, on get series from local, size = ");
            charSequence.append(n8);
            charSequence.append(", uiType = ");
            charSequence.append((Object)localUiType);
            charSequence = charSequence.toString();
            a$a.f(a$a, string2, (String)charSequence, false, 4, null);
            a02.J0();
            return Unit.a;
        }
        return Unit.a;
    }

    private final void K2() {
        this.M2();
        Handler handler = this.a1();
        Runnable runnable2 = this.Y;
        handler.post(runnable2);
    }

    private static final com.transsnet.downloader.manager.g L0() {
        p$a p$a = com.transsnet.downloader.manager.p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private final void L1() {
        SystemTimeManager systemTimeManager;
        a0$d a0$d = new a0$d(this);
        this.s = systemTimeManager = new SystemTimeManager(a0$d);
    }

    private final void M2() {
        Handler handler = this.a1();
        Runnable runnable2 = this.Y;
        handler.removeCallbacks(runnable2);
    }

    private static final Handler N0() {
        Looper looper = Looper.myLooper();
        Intrinsics.e(looper);
        Handler handler = new Handler(looper);
        return handler;
    }

    private final boolean N1() {
        Fragment fragment = this.k;
        Intrinsics.f(fragment, "null cannot be cast to non-null type com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment");
        return ((LocalVideoDetailFragment)fragment).W2();
    }

    private static final com.transsion.baseui.widget.f P0(Fragment object, a0 object2) {
        object = ((Fragment)object).requireContext();
        object2 = ((a0)object2).Q0();
        com.transsion.baseui.widget.f f9 = new com.transsion.baseui.widget.f((Context)object, (View)object2);
        return f9;
    }

    public static /* synthetic */ com.transsion.baseui.widget.f Q(Fragment fragment, a0 a02) {
        return com.transsion.postdetail.layer.local.a0.P0(fragment, a02);
    }

    private final void Q1() {
        Handler handler = this.a1();
        Runnable runnable2 = this.Y;
        handler.postDelayed(runnable2, 1000L);
    }

    public static /* synthetic */ Handler R() {
        return com.transsion.postdetail.layer.local.a0.R1();
    }

    private final Intent R0() {
        Intent intent = new Intent();
        intent.putExtra("path", "/video/detail");
        String string2 = this.K;
        intent.putExtra("id", string2);
        return intent;
    }

    private static final Handler R1() {
        Looper looper = Looper.myLooper();
        Intrinsics.e(looper);
        Handler handler = new Handler(looper);
        return handler;
    }

    public static /* synthetic */ void S(a0 a02, View view) {
        com.transsion.postdetail.layer.local.a0.I2(a02, view);
    }

    private static final void S1(a0 a02) {
        int n8;
        Object object;
        int n9 = a02.X;
        int n10 = 2;
        boolean bl = false;
        String string2 = null;
        a02.X = n9 >= n10 ? 0 : ++n9;
        Object object2 = a02.H0();
        if (object2 != null) {
            object = Utils.a();
            n8 = R$string.play_loading;
            object = ((Context)object).getString(n8);
            Object object3 = a02.W;
            int n11 = a02.X;
            object3 = object3[n11];
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append((String)object3);
            object = stringBuilder.toString();
            ((TextView)object2).setText((CharSequence)object);
        }
        if ((object2 = a02.H) != null) {
            object2 = a02.T0();
            object = a02.H;
            Intrinsics.e(object);
            bl = object2.A((DownloadBean)object);
        }
        object2 = a02.x;
        n9 = object2.length();
        object = "";
        if (n9 > 0 && !bl) {
            a02.x = object;
        }
        if ((object2 = a02.G0()) != null) {
            string2 = a02.x;
            n8 = string2.length();
            if (n8 != 0) {
                object = string2;
            }
            ((TextView)object2).setText((CharSequence)object);
        }
        a02.Q1();
    }

    public static /* synthetic */ void T(a0 a02, View view) {
        com.transsion.postdetail.layer.local.a0.E1(a02, view);
    }

    public static /* synthetic */ Unit U(a0 a02, View view) {
        return com.transsion.postdetail.layer.local.a0.y2(a02, view);
    }

    private final Handler U0() {
        return (Handler)this.o.getValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void U1(a0 object) {
        Throwable throwable2;
        block3: {
            block2: {
                try {
                    boolean bl;
                    boolean bl2;
                    Object object2 = Result.Companion;
                    object2 = ((BaseLayer)object).H();
                    if (object2 == null || (bl2 = object2.isPlaying()) != (bl = true)) break block2;
                    a$a a$a = lg.a.a;
                    String string2 = "VideoFloat-pip";
                    String string3 = "onAdClick resume auto pip";
                    int n8 = 4;
                    a$a.f(a$a, string2, string3, false, n8, null);
                    ((a0)object).b3(bl);
                }
                catch (Throwable throwable2) {
                    break block3;
                }
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
    }

    public static /* synthetic */ void V(a0 a02) {
        com.transsion.postdetail.layer.local.a0.S1(a02);
    }

    private final px.a V0() {
        Object object = this.H;
        int n8 = 0;
        Object object2 = null;
        if (object == null) {
            return null;
        }
        Object object3 = this.I();
        if (object3 != null && (object3 = this.H()) != null) {
            Object object4;
            Object object5;
            ViewGroup viewGroup;
            Object object6;
            object2 = lg.a.a;
            object3 = ((DownloadBean)object).getTotalTitleName();
            Object object7 = new StringBuilder();
            Object object8 = "local--showFloat, name:";
            ((StringBuilder)object7).append((String)object8);
            ((StringBuilder)object7).append((String)object3);
            object3 = ((StringBuilder)object7).toString();
            object7 = "VideoFloat";
            int n9 = 1;
            ((a$a)object2).c((String)object7, (String)object3, n9 != 0);
            object3 = new ArrayList();
            boolean n10 = ((DownloadBean)object).isSeries();
            if (!n10) {
                object6 = "local--showFloat, \u7535\u5f71";
                ((a$a)object2).c((String)object7, (String)object6, n9 != 0);
                object3.add(object);
            } else {
                String string2;
                int n11;
                int n12;
                int n13;
                block13: {
                    object2 = (List)this.o1().i().f();
                    if (object2 == null) {
                        object2 = new ArrayList();
                    }
                    object6 = object2.iterator();
                    n13 = 0;
                    viewGroup = null;
                    n12 = 0;
                    object5 = null;
                    while ((n11 = object6.hasNext()) != 0) {
                        object4 = ((DownloadBean)object6.next()).getResourceId();
                        n11 = Intrinsics.c(object4, string2 = ((DownloadBean)object).getResourceId());
                        if (n11 == 0) {
                            ++n12;
                            continue;
                        }
                        break block13;
                    }
                    n12 = -1;
                }
                object6 = lg.a.a;
                object4 = new StringBuilder();
                string2 = "local--showFloat, \u7535\u89c6\u5267:";
                ((StringBuilder)object4).append(string2);
                ((StringBuilder)object4).append(n12);
                object4 = ((StringBuilder)object4).toString();
                ((a$a)object6).c((String)object7, (String)object4, n9 != 0);
                if (n12 >= 0) {
                    object2 = (Collection)object2;
                    object3.addAll(object2);
                } else {
                    int n14;
                    object7 = object2;
                    object7 = (Collection)object2;
                    n9 = object7.size();
                    boolean bl = false;
                    object6 = null;
                    while (n13 < n9 && (n12 = ((DownloadBean)(object5 = (DownloadBean)object2.get(n13))).getEp()) < (n11 = ((DownloadBean)object).getEp())) {
                        n13 = n14 = n13 + 1;
                    }
                    object3.addAll(object7);
                    n8 = object2.size();
                    if (n8 <= n14) {
                        object3.add(object);
                    } else {
                        object3.add(n14, object);
                    }
                }
            }
            LocalFloatManager.b.p((List)object3);
            object8 = this.I();
            Intrinsics.e(object8);
            object6 = this.H();
            Intrinsics.e(object6);
            viewGroup = this.U2();
            Intrinsics.e(viewGroup);
            object5 = FloatPlayType.LOCAL;
            object3 = ((DownloadBean)object).getSubjectId();
            if (object3 == null) {
                object3 = "";
            }
            object4 = object3;
            int n15 = ((DownloadBean)object).getSe();
            int n16 = ((DownloadBean)object).getEp();
            String string3 = "";
            String string4 = "local_video_detail";
            object7 = object2;
            object2 = new px.a((ORPlayerView)object8, (g)object6, viewGroup, (FloatPlayType)((Object)object5), (String)object3, n15, n16, string3, string4);
            object3 = ((DownloadBean)object).getResourceId();
            ((px.a)object2).G((String)object3);
            int n17 = ((DownloadBean)object).getSubjectType();
            object3 = n17;
            ((px.a)object2).J((Integer)object3);
            object3 = com.transsion.postdetail.util.u.b(((px.a)object2).b());
            ((px.a)object2).C((String)object3);
            object3 = ((DownloadBean)object).getOps();
            ((px.a)object2).A((String)object3);
            object3 = ((DownloadBean)object).getPostId();
            ((px.a)object2).E((String)object3);
            object = ((DownloadBean)object).getPageFrom();
            ((px.a)object2).B((String)object);
        }
        return object2;
    }

    public static /* synthetic */ Unit W(a0 a02, View view, boolean bl) {
        return com.transsion.postdetail.layer.local.a0.x2(a02, view, bl);
    }

    public static /* synthetic */ void X(a0 a02) {
        com.transsion.postdetail.layer.local.a0.F2(a02);
    }

    private final Handler X0() {
        return (Handler)this.m.getValue();
    }

    private final void X1(long l8) {
        long l9;
        long l10;
        long l11 = this.l;
        long l12 = 0L;
        long l13 = l11 - l12;
        long l14 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
        if (l14 > 0 && (l10 = (l9 = (l11 -= l8) - (l8 = 5000L)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) < 0) {
            List list2 = (List)this.o1().i().f();
            int n8 = this.L;
            if (n8 != 0) {
                int n9;
                Collection collection = list2;
                collection = list2;
                if (collection != null && (n9 = collection.isEmpty()) == 0) {
                    n9 = this.N;
                    if (n9 != 0) {
                        return;
                    }
                    n9 = 1;
                    this.N = n9;
                    n8 = collection.size();
                    l14 = 0;
                    for (int i8 = 0; i8 < n8; ++i8) {
                        Object object;
                        DownloadBean downloadBean = (DownloadBean)list2.get(i8);
                        String string2 = downloadBean.getResourceId();
                        boolean bl = Intrinsics.c(string2, object = (object = this.H) != null ? ((DownloadBean)object).getResourceId() : null);
                        if (bl) {
                            l14 = n9;
                            continue;
                        }
                        if (l14 == false) continue;
                        this.l2(downloadBean);
                        break;
                    }
                }
            }
        }
    }

    public static /* synthetic */ LocalVideoDetailViewModel Y(Fragment fragment) {
        return com.transsion.postdetail.layer.local.a0.l3(fragment);
    }

    public static /* synthetic */ Handler Z() {
        return com.transsion.postdetail.layer.local.a0.N0();
    }

    private final Intent Z0() {
        boolean bl = false;
        Object object = null;
        Object object2 = new Object[]{};
        object2 = (IPushProvider)TheRouter.d(IPushProvider.class, (Object[])object2);
        Object object3 = this.H;
        if (object3 != null) {
            bl = ((DownloadBean)object3).isCompleted();
        }
        object3 = new StringBuilder("oneroom://com.community.oneroom?type=");
        ((StringBuilder)object3).append("/video/detail");
        String string2 = "&";
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append("extra_resource_id");
        String string3 = "=";
        ((StringBuilder)object3).append(string3);
        Object object4 = this.H;
        Object object5 = null;
        object4 = object4 != null ? ((DownloadBean)object4).getResourceId() : null;
        ((StringBuilder)object3).append((String)object4);
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append("extra_local_path");
        ((StringBuilder)object3).append(string3);
        object4 = this.H;
        object4 = object4 != null ? ((DownloadBean)object4).getPath() : null;
        ((StringBuilder)object3).append((String)object4);
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append("extra_url");
        ((StringBuilder)object3).append(string3);
        object4 = this.H;
        object4 = object4 != null ? ((DownloadBean)object4).getUrl() : null;
        ((StringBuilder)object3).append((String)object4);
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append("extra_page_from");
        ((StringBuilder)object3).append(string3);
        ((StringBuilder)object3).append("media_notification");
        object4 = "&channel=media_notification";
        ((StringBuilder)object3).append((String)object4);
        ((StringBuilder)object3).append(string2);
        string2 = "extra_completed";
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append(string3);
        ((StringBuilder)object3).append(bl);
        if (object2 != null) {
            object = Utils.a();
            string2 = "getApp(...)";
            Intrinsics.g(object, string2);
            object = object2.a((Context)object);
            if (object != null) {
                int n8 = 0x24000000;
                ((Intent)object).addFlags(n8);
                object2 = Uri.parse(((StringBuilder)object3).toString());
                ((Intent)object).setData((Uri)object2);
                object5 = object;
            }
        }
        return object5;
    }

    public static /* synthetic */ void a0(a0 a02) {
        com.transsion.postdetail.layer.local.a0.U1(a02);
    }

    private final Handler a1() {
        return (Handler)this.n.getValue();
    }

    public static /* synthetic */ Handler b0() {
        return com.transsion.postdetail.layer.local.a0.t1();
    }

    public static /* synthetic */ void c0(a0 a02, View view) {
        com.transsion.postdetail.layer.local.a0.G1(a02, view);
    }

    private final MediaItem c1() {
        int n8;
        int n9;
        a0 a02 = this;
        Object object = this.H;
        boolean bl = false;
        String string2 = null;
        Object object2 = object != null ? (object = ((DownloadBean)object).getTotalTitleName()) : null;
        object = a02.H;
        Object object3 = object != null ? (object = ((DownloadBean)object).getSubjectId()) : null;
        object = a02.H;
        Object object4 = object != null ? (object = ((DownloadBean)object).getCover()) : null;
        object = a02.H;
        if (object != null) {
            string2 = ((DownloadBean)object).getResourceId();
        }
        String string3 = string2;
        PendingIntent pendingIntent = this.d1();
        Intent intent = this.R0();
        object = a02.H;
        bl = false;
        string2 = null;
        if (object != null && (n9 = ((DownloadBean)object).getType()) == (n8 = 6)) {
            bl = true;
        }
        Boolean bl2 = bl;
        object = new MediaItem((String)object2, "", (String)object4, null, null, null, pendingIntent, intent, (String)object3, string3, bl2, null, null, null, 14392, null);
        return object;
    }

    private final void c2() {
        Application application = Utils.a();
        Intent intent = new Intent("android.settings.WIFI_SETTINGS");
        intent = intent.setFlags(0x10000000);
        ((Context)application).startActivity(intent);
    }

    private final void c3(boolean bl, long l8) {
        int n8;
        int n9 = 0;
        CharSequence charSequence = null;
        this.A = bl;
        View view = this.B;
        if (view != null && (n8 = view.getVisibility()) == 0) {
            return;
        }
        n8 = 8;
        if (bl) {
            Object object = this.I0();
            if (object != null) {
                ((View)object).setVisibility(0);
            }
            if ((object = this.I0()) != null) {
                FragmentActivity fragmentActivity = this.k.getActivity();
                if (fragmentActivity != null) {
                    int n10 = R$string.post_progress_tx_style;
                    String string2 = com.transsion.postdetail.util.n.d(l8);
                    long l9 = this.l;
                    String string3 = com.transsion.postdetail.util.n.d(l9);
                    int n11 = 2;
                    Object[] objectArray = new Object[n11];
                    objectArray[0] = string2;
                    n9 = 1;
                    objectArray[n9] = string3;
                    charSequence = fragmentActivity.getString(n10, objectArray);
                } else {
                    n9 = 0;
                    charSequence = null;
                }
                charSequence = Html.fromHtml(charSequence);
                ((TextView)object).setText(charSequence);
            }
            if ((object = this.u) != null) {
                ((VideoSubtitleControl)object).s0(l8);
            }
            if ((object = this.F0()) != null) {
                ((View)object).setVisibility(n8);
            }
        } else {
            Object object = this.u;
            if (object != null) {
                ((VideoSubtitleControl)object).U();
            }
            if ((object = this.I0()) != null) {
                ((View)object).setVisibility(n8);
            }
            if ((object = this.F0()) != null) {
                boolean bl2 = this.z;
                if (!bl2) {
                    n9 = n8;
                }
                ((View)object).setVisibility(n9);
            }
        }
    }

    public static /* synthetic */ com.transsnet.downloader.manager.g d0() {
        return com.transsion.postdetail.layer.local.a0.L0();
    }

    private final PendingIntent d1() {
        Application application = Utils.a();
        Intent intent = this.Z0();
        int n8 = this.f1();
        return PendingIntent.getActivity(application, 0, intent, n8);
    }

    private final void d3() {
        TextView textView = this.h2();
        if (textView != null) {
            String string2 = com.transsion.postdetail.util.u.d();
            textView.setText(string2);
        }
    }

    public static /* synthetic */ void e0(a0 a02, View view) {
        com.transsion.postdetail.layer.local.a0.H1(a02, view);
    }

    public static /* synthetic */ void e2(a0 object, MotionEvent motionEvent, boolean bl, int n8, Object object2) {
        if (object2 == null) {
            int n9 = n8 & 1;
            if (n9 != 0) {
                motionEvent = null;
            }
            if ((n8 &= 2) != 0) {
                bl = false;
            }
            ((a0)object).d2(motionEvent, bl);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pause");
        throw object;
    }

    private final void e3(long l8) {
        long l9;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        Object object = this.u;
        if (object != null) {
            ((VideoSubtitleControl)object).s0(l8);
        }
        if ((l14 = (l13 = (l12 = this.l) - (l11 = 0L)) == 0L ? 0 : (l13 < 0L ? -1 : 1)) <= 0) {
            object = this.H();
            if (object != null) {
                this.l = l12 = object.getDuration();
            } else {
                return;
            }
        }
        if ((l14 = (long)this.r) == false && (l10 = (l9 = (l12 = this.l) - l11) == 0L ? 0 : (l9 < 0L ? -1 : 1)) > 0) {
            SecondariesSeekBar secondariesSeekBar;
            float f9 = l8;
            float f10 = l12;
            f9 /= f10;
            f10 = 10000L;
            l14 = (int)(f9 *= f10);
            l12 = l14;
            l11 = this.E;
            long l15 = l12 - l11;
            l10 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
            if (l10 >= 0 && (secondariesSeekBar = this.q2()) != null) {
                secondariesSeekBar.setProgress(l12);
            }
        }
        l12 = this.l;
        this.f3(l8, l12);
    }

    public static /* synthetic */ void f0(a0 a02) {
        com.transsion.postdetail.layer.local.a0.o2(a02);
    }

    private final int f1() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        n8 = n8 >= n9 ? 0x4000000 : 0x8000000;
        return n8;
    }

    private final void f3(long l8, long l9) {
        TextView textView = this.h3();
        if (textView == null) {
            String string2 = com.transsion.postdetail.util.n.d(l8);
            Object object = com.transsion.postdetail.util.n.d(l9);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append("/");
            stringBuilder.append((String)object);
            string2 = stringBuilder.toString();
            object = this.k3();
            if (object != null) {
                ((TextView)object).setText(string2);
            }
        } else {
            l9 = this.l;
            Object object = com.transsion.postdetail.util.n.d(l9);
            textView.setText((CharSequence)object);
            object = this.k3();
            if (object != null) {
                String string3 = com.transsion.postdetail.util.n.d(l8);
                ((TextView)object).setText(string3);
            }
        }
    }

    public static /* synthetic */ Unit g0(a0 a02, List list2) {
        return com.transsion.postdetail.layer.local.a0.K1(a02, list2);
    }

    /*
     * Unable to fully structure code
     */
    private final void g3() {
        block16: {
            block15: {
                var1_1 = this.H;
                var2_2 = 0;
                var3_3 = null;
                var4_4 = null;
                var5_5 = 1;
                if (var1_1 == null || (var6_6 = var1_1.isSeries()) != var5_5 || (var1_1 = this.H) == null || (var1_1 = var1_1.getSubjectName()) == null || (var6_6 = var1_1.length()) <= 0) break block15;
                var1_1 = this.H;
                if (var1_1 != null) {
                    var1_1 = var1_1.getSubjectName();
                } else {
                    var6_6 = 0;
                    var1_1 = null;
                }
                var7_7 = this.H;
                if (var7_7 != null) {
                    var4_4 = DownloadBean.getEpTitleName$default(var7_7, false, var5_5, null);
                }
                var3_3 = new StringBuilder();
                var3_3.append((String)var1_1);
                var3_3.append(" ");
                var3_3.append(var4_4);
                var1_1 = var3_3.toString();
                break block16;
            }
            var1_1 = this.H;
            if (var1_1 != null) {
                var6_6 = var1_1.getResolution();
            } else {
                var6_6 = 0;
                var1_1 = null;
            }
            if (var6_6 <= 0) ** GOTO lbl-1000
            var1_1 = this.H;
            if (var1_1 != null && (var1_1 = var1_1.getSubjectName()) != null) {
                var6_6 = var1_1.length();
                if (var6_6 > 0) {
                    var6_6 = var5_5;
                } else {
                    var6_6 = 0;
                    var1_1 = null;
                }
                if (var6_6 == var5_5) {
                    var2_2 = var5_5;
                }
            }
            if (var2_2 != 0) {
                var1_1 = this.H;
                if (var1_1 != null) {
                    var6_6 = var1_1.getResolution();
                    var1_1 = var6_6;
                } else {
                    var6_6 = 0;
                    var1_1 = null;
                }
                var3_3 = this.H;
                if (var3_3 != null) {
                    var4_4 = var3_3.getSubjectName();
                }
                var3_3 = new StringBuilder();
                var3_3.append(var1_1);
                var3_3.append("P ");
                var3_3.append(var4_4);
                var1_1 = var3_3.toString();
            } else if ((var1_1 = this.H) == null || (var1_1 = var1_1.getName()) == null) {
                var1_1 = "";
            }
        }
        this.updateTitle((String)var1_1);
    }

    public static /* synthetic */ void h0(a0 a02, View view) {
        com.transsion.postdetail.layer.local.a0.B1(a02, view);
    }

    private final Map h1() {
        Pair pair = new Pair("module_name", "play_next");
        Object object = this.K;
        Pair pair2 = new Pair("subject_id", object);
        object = this.H;
        object = object != null ? ((DownloadBean)object).getOps() : null;
        Pair pair3 = new Pair("ops", object);
        String string2 = this.J;
        object = new Pair("resource_id", string2);
        Pair[] pairArray = new Pair[]{pair, pair2, pair3, object};
        return MapsKt.l(pairArray);
    }

    public static /* synthetic */ Unit i0(a0 a02, boolean bl) {
        return com.transsion.postdetail.layer.local.a0.G2(a02, bl);
    }

    public static /* synthetic */ void j0(a0 a02, View view) {
        com.transsion.postdetail.layer.local.a0.C1(a02, view);
    }

    private final boolean j2() {
        boolean bl = this.O;
        boolean bl2 = true;
        if (bl) {
            return bl2;
        }
        List list2 = (List)this.o1().i().f();
        if (list2 == null) {
            return false;
        }
        int n8 = this.L;
        if (n8 != 0) {
            Collection collection = list2;
            collection = list2;
            int n9 = collection.isEmpty();
            if (n9 == 0) {
                n8 = collection.size();
                boolean bl3 = false;
                for (n9 = 0; n9 < n8; ++n9) {
                    Object object;
                    DownloadBean downloadBean = (DownloadBean)list2.get(n9);
                    String string2 = downloadBean.getResourceId();
                    boolean bl4 = Intrinsics.c(string2, object = (object = this.H) != null ? ((DownloadBean)object).getResourceId() : null);
                    if (bl4) {
                        bl3 = bl2;
                        continue;
                    }
                    if (!bl3 || !(bl4 = downloadBean.getCanPlay())) continue;
                    bl = downloadBean.isCompleted();
                    if (bl && !(bl = downloadBean.isFileExist())) {
                        return false;
                    }
                    this.r2(downloadBean, false);
                    return bl2;
                }
            }
        }
        return false;
    }

    public static /* synthetic */ Unit k0(a0 a02, Subject subject) {
        return com.transsion.postdetail.layer.local.a0.y1(a02, subject);
    }

    public static /* synthetic */ void l0(a0 a02, View view) {
        com.transsion.postdetail.layer.local.a0.D2(a02, view);
    }

    private final void l2(DownloadBean object) {
        int n8;
        int n9;
        int n10 = 2;
        int n11 = 1;
        Object object2 = lg.a.a;
        String string2 = this.j;
        Intrinsics.g(string2, "TAG");
        Object[] objectArray = object.getName();
        int n12 = object.getEpse();
        int n13 = object.getStatus();
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "onPlayProgress next tips name = ";
        stringBuilder.append(string3);
        stringBuilder.append((String)objectArray);
        stringBuilder.append(", epse = ");
        stringBuilder.append(n12);
        stringBuilder.append(", status = ");
        stringBuilder.append(n13);
        stringBuilder.append(" ");
        objectArray = stringBuilder.toString();
        n13 = 4;
        stringBuilder = null;
        n12 = 0;
        a$a.f((a$a)object2, string2, (String)objectArray, false, n13, null);
        int n14 = object.getCanPlay();
        if (n14 == 0) {
            return;
        }
        object2 = this.H;
        if (object2 != null && (n14 = ((DownloadBean)object2).getStatus()) == (n9 = 5) && (n14 = object.getStatus()) != n9) {
            object2 = this.T0();
            object2.k((DownloadBean)object);
        }
        object2 = StringCompanionObject.a;
        object2 = Utils.a();
        n9 = R$string.series_next_play_tips;
        object2 = ((Context)object2).getString(n9);
        Intrinsics.g(object2, "getString(...)");
        string2 = object.getSubjectName();
        if (string2 == null) {
            string2 = "";
        }
        if ((n8 = object.getEp()) > 0) {
            n8 = object.getEp();
            int n15 = object.getSe();
            object = com.transsion.baseui.util.n.b(n8, n15, n11 != 0);
        } else {
            int n16 = object.getEpse();
            object = com.transsion.baseui.util.n.c(n16, n11 != 0);
        }
        objectArray = new Object[n10];
        objectArray[0] = string2;
        objectArray[n11] = object;
        object = Arrays.copyOf(objectArray, n10);
        object = String.format((String)object2, object);
        Intrinsics.g(object, "format(...)");
        this.i((String)object, 3000L);
    }

    private static final LocalVideoDetailViewModel l3(Fragment y02) {
        y02 = y02.requireActivity();
        Intrinsics.g(y02, "requireActivity(...)");
        v0$d v0$d = new v0$d();
        v0 v02 = new v0(y02, (v0$c)v0$d);
        return (LocalVideoDetailViewModel)v02.a(LocalVideoDetailViewModel.class);
    }

    public static /* synthetic */ void m0(a0 a02, View view) {
        com.transsion.postdetail.layer.local.a0.E2(a02, view);
    }

    private final void m2(ORPlayerView oRPlayerView) {
        ViewParent viewParent = oRPlayerView.getParent();
        boolean bl = viewParent instanceof FrameLayout;
        if (bl) {
            viewParent = (FrameLayout)viewParent;
            ((ViewGroup)viewParent).removeView(oRPlayerView);
        }
    }

    public static /* synthetic */ void n0(a0 a02, View view) {
        com.transsion.postdetail.layer.local.a0.D1(a02, view);
    }

    public static /* synthetic */ void o0(a0 a02, View view) {
        com.transsion.postdetail.layer.local.a0.F1(a02, view);
    }

    private static final void o2(a0 a02) {
        a02.x1();
    }

    public static /* synthetic */ Unit p0(a0 a02, boolean bl) {
        return com.transsion.postdetail.layer.local.a0.w2(a02, bl);
    }

    public static final /* synthetic */ Fragment q0(a0 a02) {
        return a02.k;
    }

    public static final /* synthetic */ Handler r0(a0 a02) {
        return a02.X0();
    }

    public static final /* synthetic */ g s0(a0 a02) {
        return a02.H();
    }

    public static final /* synthetic */ Runnable t0(a0 a02) {
        return a02.V;
    }

    private static final Handler t1() {
        Looper looper = Looper.myLooper();
        Intrinsics.e(looper);
        Handler handler = new Handler(looper);
        return handler;
    }

    public static final /* synthetic */ eo.n u0(a0 a02) {
        return a02.v;
    }

    private final boolean u1() {
        List list2 = (List)this.o1().i().f();
        boolean bl = false;
        if (list2 == null) {
            return false;
        }
        int n8 = this.L;
        if (n8 != 0) {
            Collection collection = list2;
            collection = list2;
            int n9 = collection.isEmpty();
            if (n9 == 0) {
                n8 = collection.size();
                boolean bl2 = false;
                for (n9 = 0; n9 < n8; ++n9) {
                    boolean bl3;
                    DownloadBean downloadBean = (DownloadBean)list2.get(n9);
                    String string2 = downloadBean.getResourceId();
                    Object object = this.H;
                    if (object != null) {
                        object = ((DownloadBean)object).getResourceId();
                    } else {
                        bl3 = false;
                        object = null;
                    }
                    boolean bl4 = Intrinsics.c(string2, object);
                    bl3 = true;
                    if (bl4) {
                        bl2 = bl3;
                        continue;
                    }
                    if (!bl2 || !(bl4 = downloadBean.getCanPlay())) continue;
                    boolean bl5 = downloadBean.isCompleted();
                    if (!bl5 || (bl5 = downloadBean.isFileExist())) {
                        bl = bl3;
                    }
                    return bl;
                }
            }
        }
        return false;
    }

    public static final /* synthetic */ void v0(a0 a02, long l8) {
        a02.E = l8;
    }

    public static final /* synthetic */ void w0(a0 a02, boolean bl) {
        a02.r = bl;
    }

    private final void w1(boolean bl) {
        if (bl) {
            View view = this.S2();
            if (view != null) {
                jg.c.h(view);
            }
            if ((view = this.j3()) != null) {
                jg.c.g(view);
            }
            bl = false;
            view = null;
            this.J2(false);
        } else {
            FrameLayout frameLayout = this.j3();
            if (frameLayout != null) {
                jg.c.k(frameLayout);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit w2(a0 object, boolean bl) {
        Object object2 = ((a0)object).P2();
        int n8 = 8;
        if (object2 != null) {
            int n9 = bl ? 0 : n8;
            ((View)object2).setVisibility(n9);
        }
        if ((object2 = ((a0)object).O2()) != null) {
            if (!bl) {
                n8 = 0;
            }
            ((View)object2).setVisibility(n8);
        }
        if ((object = ((a0)object).Q2()) != null) {
            void var1_4;
            object2 = Utils.a();
            if (bl) {
                int n10 = R$string.play_loading;
            } else {
                int n11 = R$string.turn_on_short;
            }
            String string2 = ((Context)object2).getString((int)var1_4);
            ((TextView)object).setText(string2);
        }
        return Unit.a;
    }

    public static final /* synthetic */ void x0(a0 a02, boolean bl, long l8) {
        a02.c3(bl, l8);
    }

    private final void x1() {
        View view;
        boolean bl = this.C0();
        int n8 = 8;
        if (!bl && (view = this.D0()) != null) {
            view.setVisibility(n8);
        }
        if (!(bl = this.y) && (view = this.Z2()) != null) {
            view.setVisibility(n8);
        }
        if ((view = this.A0()) != null) {
            view.setVisibility(n8);
        }
        if ((view = this.E0()) != null) {
            view.setVisibility(n8);
        }
        if ((view = this.g2()) != null) {
            view.setVisibility(n8);
        }
        if ((view = this.r1()) != null) {
            view.setVisibility(n8);
        }
        if ((view = this.q1()) != null) {
            view.setVisibility(n8);
        }
        if ((view = this.b1()) != null) {
            view.setVisibility(n8);
        }
    }

    private static final Unit x2(a0 a02, View view, boolean bl) {
        Intrinsics.h(view, "switchView");
        a02.b2(view, bl);
        return Unit.a;
    }

    public static final /* synthetic */ void y0(a0 a02) {
        a02.d3();
    }

    private static final Unit y1(a0 a02, Subject subject) {
        a02.B0(subject);
        return Unit.a;
    }

    private static final Unit y2(a0 a02, View view) {
        Intrinsics.h(view, "settingView");
        a02.a2(view);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void z1() {
        Object object;
        int n8;
        int n9;
        boolean bl;
        block3: {
            block2: {
                block1: {
                    Object object2 = eo.n.a;
                    Context context = this.k.requireContext();
                    Intrinsics.g(context, "requireContext(...)");
                    ConstraintLayout constraintLayout = this.n2();
                    this.v = object2 = ((n$a)object2).a(context, constraintLayout);
                    if (object2 == null) {
                        Intrinsics.z("volumeControl");
                        bl = false;
                        object2 = null;
                    }
                    object2.g();
                    bl = jg.c.f();
                    n9 = com.blankj.utilcode.util.y.c();
                    n8 = com.blankj.utilcode.util.y.e();
                    object = this.a3();
                    int[] nArray = a0$a.a;
                    int n10 = ((Enum)object).ordinal();
                    n10 = nArray[n10];
                    int n11 = 1;
                    if (n10 == n11) break block1;
                    n11 = 3;
                    if (n10 == n11) break block2;
                    break block3;
                }
                n9 = n8 * 9 / 16;
            }
            int n12 = n8;
            n8 = n9;
            n9 = n12;
        }
        object = this.W0();
        a0$b a0$b = new a0$b(this, bl, n9, n8);
        ((com.transsion.baseui.widget.f)object).s(a0$b);
    }

    public void A(VideoSubtitleControl videoSubtitleControl) {
        Intrinsics.h(videoSubtitleControl, "control");
        this.u = videoSubtitleControl;
        Object object = com.transsion.postdetail.util.u.c(this.a3());
        TextView textView = this.R2();
        SimpleSubtitleView simpleSubtitleView = this.V2();
        SimpleSubtitleView simpleSubtitleView2 = this.T2();
        ViewGroup viewGroup = this.N2();
        Object object2 = videoSubtitleControl;
        videoSubtitleControl.b0((LocalVideoUiType)((Object)object), textView, simpleSubtitleView, simpleSubtitleView2, viewGroup, true);
        Object object3 = new n(this);
        videoSubtitleControl.k0((Function1)object3);
        object3 = com.transsion.postdetail.util.u.c(this.a3());
        object2 = new o(this);
        object = new p(this);
        videoSubtitleControl.F((LocalVideoUiType)((Object)object3), (Function2)object2, (Function1)object);
    }

    public abstract View A0();

    /*
     * WARNING - void declaration
     */
    public void A2(boolean bl) {
        int n8 = this.y;
        if (n8 == 0 && (n8 = this.P) == 0 && (n8 = com.blankj.utilcode.util.c.l()) != 0) {
            View view;
            Object object = this.b1();
            int n9 = 8;
            if (object != null) {
                boolean bl2 = ((View)object).isSelected();
                if (bl2) {
                    void var1_5;
                    int n10 = ((View)object).getVisibility();
                    if (n10 == 0) {
                        boolean bl3 = true;
                    } else {
                        boolean bl4 = false;
                        Object var6_10 = null;
                    }
                    if (var1_5 == false) {
                        n9 = 0;
                    }
                    ((View)object).setVisibility(n9);
                    return;
                }
                ((View)object).setVisibility(0);
            }
            object = this.X0();
            Runnable runnable2 = this.V;
            ((Handler)object).removeCallbacks(runnable2);
            if (bl) {
                this.v1(false);
            }
            if ((view = this.D0()) != null) {
                view.setVisibility(0);
            }
            if ((view = this.Z2()) != null) {
                view.setVisibility(0);
            }
            if ((view = this.g2()) != null) {
                view.setVisibility(0);
            }
            if ((view = this.r1()) != null) {
                view.setVisibility(0);
            }
            if ((view = this.A0()) != null) {
                view.setVisibility(0);
            }
            if ((view = this.q1()) != null) {
                view.setVisibility(0);
            }
            if ((view = this.E0()) != null) {
                view.setVisibility(0);
            }
            if ((view = this.n2()) != null && (view = view.findViewById(n8 = 16908299)) != null) {
                view.setVisibility(n9);
            }
        }
    }

    public void B(int n8) {
        d$a.n(this, n8);
    }

    protected void B0(Subject subject) {
    }

    public void C(vo.c c9) {
        Intrinsics.h(c9, "event");
        this.M = c9;
    }

    public abstract boolean C0();

    public void D(vo.b b9) {
        Intrinsics.h(b9, "event");
        this.t = b9;
    }

    public abstract ViewGroup D0();

    public void E(DownloadBean downloadBean) {
        d$a.c(this, downloadBean);
    }

    public abstract ViewGroup E0();

    public abstract View F0();

    public abstract TextView G0();

    public abstract TextView H0();

    public abstract TextView I0();

    protected void J2(boolean n8) {
        int n9 = this.z;
        if (n9 == n8) {
            return;
        }
        this.z = n8;
        if (n8) {
            View view;
            n8 = this.A;
            if (!n8 && (view = this.F0()) != null) {
                n9 = 0;
                view.setVisibility(0);
            }
            this.K2();
        } else {
            this.M2();
            View view = this.F0();
            if (view != null) {
                n9 = 8;
                view.setVisibility(n9);
            }
        }
    }

    protected final void K0() {
        boolean bl = this.j2();
        if (bl) {
            return;
        }
        a$a a$a = lg.a.a;
        String string2 = this.j;
        Intrinsics.g(string2, "TAG");
        a$a.f(a$a, string2, "onCompletion, showReplay", false, 4, null);
        this.H2();
    }

    public final void L2() {
        float f9;
        float f10;
        long l8;
        boolean bl;
        Object object = this.H();
        if (object != null && !(bl = object.isPlaying())) {
            return;
        }
        this.a0 = l8 = SystemClock.elapsedRealtime();
        this.D = f10 = com.transsion.baselib.helper.d.a.d();
        object = this.H();
        if (object != null) {
            f9 = this.D;
            float f11 = 2.0f;
            object.setSpeed(f9 *= f11);
        }
        this.x1();
        bl = true;
        f10 = Float.MIN_VALUE;
        this.v1(bl);
        object = this.k2();
        if (object != null) {
            jg.c.k((View)object);
        }
        object = this.K;
        Object object2 = this.H;
        if (object2 != null) {
            object2 = ((DownloadBean)object2).getOps();
        } else {
            f9 = 0.0f;
            object2 = null;
        }
        Float f12 = Float.valueOf(this.D);
        ak.p.a("local_video_detail", (String)object, (String)object2, f12);
    }

    public void M(g g9, ORPlayerView object) {
        Intrinsics.h(g9, "orPlayer");
        String string2 = "orPlayerView";
        Intrinsics.h(object, string2);
        super.M(g9, (ORPlayerView)object);
        object = this.v;
        if (object == null) {
            Intrinsics.z("volumeControl");
            object = null;
        }
        object.e(g9);
    }

    public final void M0() {
        float f9 = this.D;
        float f10 = f9 - 0.0f;
        float f11 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
        if (f11 > 0) {
            Object object = this.H();
            if (object != null) {
                float f12 = this.D;
                object.setSpeed(f12);
            }
            if ((object = this.k2()) != null) {
                jg.c.g((View)object);
            }
            long l8 = SystemClock.elapsedRealtime();
            long l9 = this.a0;
            long l10 = l8 - l9;
            String string2 = this.K;
            object = this.H;
            if (object != null) {
                object = ((DownloadBean)object).getOps();
            } else {
                f11 = 0.0f;
                f9 = 0.0f;
                object = null;
            }
            f9 = this.D;
            Float f13 = Float.valueOf(f9);
            String string3 = "local_video_detail";
            ak.p.b(string3, l10, string2, (String)object, f13);
            this.D = 0.0f;
        }
    }

    public boolean M1() {
        return false;
    }

    public abstract ViewGroup N2();

    public abstract ImageView O0();

    protected final boolean O1() {
        boolean bl;
        Object object = this.H;
        boolean bl2 = true;
        if (object != null && (bl = ((DownloadBean)object).isMusic()) == bl2 || (object = l0.a.p()) == null || (bl = ((Boolean)(object = (Boolean)object.invoke())).booleanValue()) != bl2) {
            bl2 = false;
        }
        return bl2;
    }

    public abstract ImageView O2();

    public abstract View P1();

    public abstract ProgressBar P2();

    public abstract View Q0();

    public abstract TextView Q2();

    public abstract TextView R2();

    protected final DownloadBean S0() {
        return this.H;
    }

    public abstract SimpleSubtitleView S2();

    protected final com.transsnet.downloader.manager.g T0() {
        return (com.transsnet.downloader.manager.g)this.G.getValue();
    }

    protected final void T1(boolean bl) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2 = this.n2();
        if (constraintLayout2 != null) {
            int n8 = bl ? 0 : 8;
            constraintLayout2.setVisibility(n8);
        }
        if (bl && (constraintLayout = this.n2()) != null) {
            boolean bl2 = true;
            constraintLayout.setFocusableInTouchMode(bl2);
            constraintLayout.requestFocus();
        }
    }

    public abstract SimpleSubtitleView T2();

    public abstract ViewGroup U2();

    public abstract void V1();

    public abstract SimpleSubtitleView V2();

    protected final com.transsion.baseui.widget.f W0() {
        return (com.transsion.baseui.widget.f)this.U.getValue();
    }

    public void W1(boolean bl) {
    }

    public abstract TextView W2();

    public abstract TextView X2();

    protected final int Y0() {
        return this.q;
    }

    public void Y1() {
        int n8;
        Object object;
        int n9;
        int n10 = 1;
        Object object2 = this.H();
        if (object2 != null && (n9 = object2.isPlaying()) == 0 && (object2 = this.H()) != null && (n9 = (int)(object2.isComplete() ? 1 : 0)) == 0 && (n9 = (int)(this.N1() ? 1 : 0)) == 0) {
            object2 = this.H();
            if (object2 != null) {
                object2.play();
            }
            if ((object2 = this.C) != null && (n9 = (int)(jg.c.i((View)object2) ? 1 : 0)) == n10 && (object2 = this.C) != null) {
                jg.c.g((View)object2);
            }
        }
        if ((object2 = this.H()) != null) {
            object = com.transsion.baselib.helper.d.a.c();
            object2.setScaleMode((ScaleMode)((Object)object));
        }
        object2 = (n9 = this.p) > 0 && (n8 = this.q) > 0 && n8 > n9 ? LocalUiType.PORTRAIT : LocalUiType.LAND;
        object = LocalUiType.LAND;
        if (object2 == object && (object = this.k.getActivity()) != null) {
            int n11 = 6;
            ((Activity)object).setRequestedOrientation(n11);
        }
        ox.c.a.a();
        object = LayerFlag.LOCAL_UI_CHANGED;
        Object[] objectArray = new Object[n10];
        objectArray[0] = object2;
        this.F((LayerFlag)((Object)object), objectArray);
    }

    public abstract TextView Y2();

    public void Z1() {
    }

    public abstract Group Z2();

    public void a(LocalUiType localUiType) {
        Object object = "uiType";
        Intrinsics.h((Object)localUiType, (String)object);
        boolean bl = this.isVisible();
        if (bl && (object = this.t) != null) {
            object.a(localUiType);
        }
    }

    public void a2(View view) {
        Intrinsics.h(view, "view");
    }

    public abstract LocalUiType a3();

    public void b(boolean bl, boolean bl2) {
        if (bl) {
            this.A2(bl2);
        } else {
            this.v1(bl2);
        }
    }

    public View b1() {
        return d$a.a(this);
    }

    /*
     * WARNING - void declaration
     */
    public void b2(View object, boolean bl) {
        void var2_5;
        Object object2 = "view";
        Intrinsics.h(object, (String)object2);
        boolean bl2 = true;
        this.A2(bl2);
        object = Utils.a();
        if (bl) {
            int n8 = com.transsion.subtitle.R$string.subtitle_turn_on_toast;
        } else {
            int n9 = com.transsion.subtitle.R$string.subtitle_turn_off_toast;
        }
        String string2 = ((Context)object).getString((int)var2_5);
        Intrinsics.g(string2, "getString(...)");
        object2 = this;
        d$a.l(this, string2, 0L, 2, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b3(boolean bl) {
        Throwable throwable2;
        Object object;
        block6: {
            Object object2;
            Object object3;
            Object object4;
            block5: {
                try {
                    boolean bl2;
                    object = Result.Companion;
                    object = this.k;
                    object = ((Fragment)object).getActivity();
                    if (object == null) return;
                    boolean bl3 = ((Activity)object).isDestroyed();
                    if (bl3) return;
                    bl3 = ((Activity)object).isFinishing();
                    if (bl3) {
                        return;
                    }
                    object4 = com.transsion.baselib.report.launch.b.a;
                    bl3 = ((MMKV)(object4 = ((com.transsion.baselib.report.launch.b)object4).b())).getBoolean((String)(object3 = "k_pip_enable"), bl2 = true);
                    if (!bl3) {
                        return;
                    }
                    object4 = ox.e.a;
                    object4 = ((e$a)object4).b();
                    object3 = this.I();
                    bl2 = false;
                    object2 = null;
                }
                catch (Throwable throwable2) {}
                boolean bl4 = (object3 = object3 != null ? ((View)object3).getParent() : null) instanceof ViewGroup;
                if (!bl4) break block5;
                object2 = object3;
                object2 = (ViewGroup)object3;
                break block6;
            }
            object3 = null;
            PictureInPictureParams pictureInPictureParams = object4.a((FragmentActivity)object, false, bl, (ViewGroup)object2);
            Result.constructor-impl(pictureInPictureParams);
            return;
        }
        object = Result.Companion;
        Object object5 = ResultKt.a(throwable2);
        Result.constructor-impl(object5);
    }

    public void c() {
        Object object = this.H;
        if (object != null) {
            ((DownloadBean)object).setPlaying(false);
        }
        if ((object = this.s) != null) {
            ((SystemTimeManager)object).c();
        }
        this.X0().removeCallbacksAndMessages(null);
        this.a1().removeCallbacksAndMessages(null);
        this.U0().removeCallbacksAndMessages(null);
        com.transsion.ad.strategy.b.a.m(this);
        com.transsion.baselib.report.l.a.u(this);
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, mo.d d9) {
        com.transsion.player.orplayer.f$a.a(this, bl, n8, n9, d9);
    }

    public void d() {
        d$a.i(this);
    }

    /*
     * WARNING - void declaration
     */
    protected final void d2(MotionEvent object, boolean bl) {
        void var8_19;
        int n8;
        void var8_15;
        int n9;
        int n10;
        long l8;
        Object object2 = com.transsion.baseui.util.c.a;
        ImageView imageView = this.f2();
        int n11 = imageView != null ? imageView.getId() : 9527;
        boolean bl2 = ((com.transsion.baseui.util.c)object2).a(n11, l8 = 500L);
        if (bl2) {
            return;
        }
        object2 = this.B;
        n11 = 0;
        imageView = null;
        int n12 = 1;
        if (object2 != null && (n10 = ((View)object2).getVisibility()) == 0) {
            boolean bl3;
            Object object3;
            object = this.B;
            if (object != null) {
                object = ((View)object).getTag();
                object3 = n12;
                bl3 = Intrinsics.c(object, object3);
            } else {
                bl3 = false;
                object = null;
            }
            if (bl3) {
                object = lg.a.a;
                object3 = "long_video_play";
                ((a$a)object).x((String)object3, "video error\uff0creload~~ from errorLayout", n12 != 0);
                object = this.k;
                boolean bl4 = object instanceof LocalVideoDetailFragment;
                boolean bl5 = false;
                object2 = null;
                if (bl4) {
                    object = (LocalVideoDetailFragment)object;
                } else {
                    bl3 = false;
                    object = null;
                }
                if (object != null) {
                    LocalVideoDetailFragment.s3((LocalVideoDetailFragment)object, false, n12, null);
                }
            } else {
                object = nh.m.a;
                bl3 = ((nh.m)object).e();
                if (!bl3) {
                    object = h.a;
                    int n13 = com.transsion.baseui.R$string.base_network_fail;
                    ((h)object).k(n13);
                }
            }
            return;
        }
        object2 = this.H();
        if (object2 != null && (n9 = object2.isComplete()) == n12) {
            int n14 = n12;
        } else {
            boolean bl6 = false;
            object2 = null;
        }
        if (var8_15 != false) {
            boolean bl7 = this.M1();
            if (bl7) {
                return;
            }
            this.i3();
            return;
        }
        object2 = this.H();
        if (object2 != null && (n8 = object2.isPlaying()) == n12) {
            int n15 = n12;
        } else {
            boolean bl8 = false;
            object2 = null;
        }
        if (var8_19 != false) {
            this.s1((MotionEvent)object, bl);
        } else {
            this.P(false);
            this.u2(n12 != 0);
            ox.c.a.a();
            object = this.H();
            if (object != null) {
                object.play();
            }
        }
    }

    public boolean e(FloatActionType enum_) {
        boolean bl;
        Intrinsics.h(enum_, "actionType");
        Object object = this.H;
        boolean bl2 = false;
        boolean bl3 = true;
        if (object != null && (bl = ((DownloadBean)object).isMusic()) == bl3) {
            return false;
        }
        object = this.k;
        FragmentActivity fragmentActivity = ((Fragment)object).getActivity();
        if (fragmentActivity != null && !(bl = fragmentActivity.isDestroyed()) && !(bl = fragmentActivity.isFinishing())) {
            Object object2;
            Object object3;
            boolean bl4;
            object = FloatActionType.ICON;
            if (enum_ != object && !(bl4 = ((MMKV)(object3 = com.transsion.baselib.report.launch.b.a.b())).getBoolean((String)(object2 = "k_pip_enable"), bl3))) {
                lg.a.a.c("VideoFloat", "local \u8bbe\u7f6e\u9875pip\u5f00\u5173\u88ab\u5173\u95ed\u4e86", bl3);
                return false;
            }
            object2 = this.V0();
            if (object2 != null) {
                boolean bl5;
                if (enum_ != object && !(bl4 = (object3 = ((px.a)object2).f()).isPlaying())) {
                    lg.a.a.c("VideoFloat-pip", "local \u89c6\u9891\u6682\u505c\uff0c\u65e0\u9700\u89e6\u53d1\u753b\u4e2d\u753b", bl3);
                    return false;
                }
                object3 = ox.e.a;
                Object object4 = ((e$a)object3).b();
                boolean bl6 = object4.c();
                if (bl6) {
                    this.v1(bl3);
                    a$a a$a = lg.a.a;
                    int n8 = 4;
                    String string2 = "VideoFloat-pip";
                    String string3 = "local \u5f53\u524d\u53ef\u7528\u753b\u4e2d\u753b\uff0c\u4f7f\u7528\u753b\u4e2d\u753b\u64ad\u653e";
                    a$a.f(a$a, string2, string3, false, n8, null);
                    object = ((e$a)object3).b();
                    object3 = this.a3();
                    object4 = LocalUiType.LAND;
                    if (object3 == object4) {
                        bl2 = bl3;
                    }
                    object.k(fragmentActivity, (px.a)object2, (FloatActionType)enum_, bl2);
                    return bl3;
                }
                object3 = ox.b.a.c();
                if (enum_ == object) {
                    bl6 = bl3;
                } else {
                    bl6 = false;
                    object4 = null;
                }
                enum_ = this.a3();
                object = LocalUiType.LAND;
                if (enum_ == object) {
                    bl5 = bl3;
                } else {
                    bl5 = false;
                    Object var12_13 = null;
                }
                i i8 = new i(this);
                a0$f a0$f = new a0$f();
                object3.g(fragmentActivity, (px.a)object2, bl6, bl5, i8, a0$f);
            }
        }
        return false;
    }

    protected final String e1() {
        return this.I;
    }

    public void f(boolean bl, String string2) {
        d$a.h(this, bl, string2);
    }

    public abstract ImageView f2();

    public void g() {
        this.J2(false);
        boolean bl = true;
        this.C2(bl ? 1 : 0);
        this.x = "";
        this.y = bl;
        this.v1(bl);
        Group group = this.Z2();
        if (group != null) {
            ((View)group).setVisibility(0);
        }
        this.w1(bl);
    }

    protected final View g1() {
        return this.C;
    }

    public abstract ViewGroup g2();

    public void h(String object, String object2) {
        boolean bl;
        Intrinsics.h(object, "subjectId");
        Object object3 = "resourceId";
        Intrinsics.h(object2, (String)object3);
        this.K = object;
        this.L = bl = true;
        object = this.k.getActivity();
        if (object != null) {
            object2 = this.o1().i();
            object3 = new m(this);
            a0$e a0$e = new a0$e((Function1)object3);
            ((LiveData)object2).j((androidx.lifecycle.u)object, a0$e);
        }
    }

    public abstract TextView h2();

    public abstract TextView h3();

    public void i(String string2, long l8) {
        Intrinsics.h(string2, "content");
        j1 j12 = this.w;
        if (j12 != null) {
            j12.h(string2, l8);
        }
    }

    protected final String i1() {
        return this.J;
    }

    public abstract View i2();

    public void i3() {
        long l8;
        Object object = this.t;
        if (object != null) {
            DownloadBean downloadBean = this.H;
            object.b(downloadBean);
        }
        if ((object = this.C) != null) {
            jg.c.g((View)object);
        }
        this.E = l8 = 0L;
        g g9 = this.H();
        if (g9 != null) {
            g9.seekTo(l8);
        }
        if ((object = this.H()) != null) {
            object.play();
        }
    }

    public void initPlayer() {
        long l8;
        long l9;
        long l10;
        long l11;
        com.transsion.player.orplayer.f$a.b(this);
        Object object = this.C;
        if (object != null) {
            jg.c.g((View)object);
        }
        if ((l11 = (l10 = (l9 = this.l) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) <= 0 && (object = this.H()) != null) {
            this.l = l9 = object.getDuration();
            long l12 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
            if (l12 > 0) {
                this.f3(l8, l9);
            }
        }
    }

    public boolean isVisible() {
        int n8;
        ConstraintLayout constraintLayout = this.n2();
        boolean bl = false;
        if (constraintLayout != null && (n8 = constraintLayout.getVisibility()) == 0) {
            bl = true;
        }
        return bl;
    }

    public void j(boolean bl) {
        d$a.k(this, bl);
    }

    public abstract View j1();

    public abstract FrameLayout j3();

    /*
     * WARNING - void declaration
     */
    public void k(DownloadBean object, String object2, boolean bl) {
        boolean bl2;
        Object object3;
        Intrinsics.h(object2, "pageFrom");
        this.H = object;
        Object object4 = this.o1().e();
        ((b0)object4).q(object);
        this.I = object2;
        long l8 = 0L;
        long l9 = object != null && (object3 = ((DownloadBean)object).getDuration()) != null ? (Long)object3 : l8;
        long l10 = 30000L;
        long l11 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
        if (l11 > 0) {
            l9 = object != null && (object3 = ((DownloadBean)object).getDuration()) != null ? (Long)object3 : l8;
            this.f3(l8, l9);
        }
        if ((object2 = this.P1()) != null) {
            void var3_7;
            boolean bl3 = this.O1();
            if (bl3) {
                boolean bl4 = false;
                object4 = null;
            } else {
                int n8 = 8;
            }
            ((View)object2).setVisibility((int)var3_7);
        }
        if (object != null) {
            bl2 = true;
            ((DownloadBean)object).setPlaying(bl2);
        }
        object3 = lg.a.a;
        String string2 = this.j;
        Intrinsics.g(string2, "TAG");
        bl2 = false;
        object2 = null;
        if (object != null) {
            object4 = ((DownloadBean)object).getName();
        } else {
            boolean bl5 = false;
            object4 = null;
        }
        if (object != null) {
            int n9 = ((DownloadBean)object).getEpse();
            object2 = n9;
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("updateInfo,name = ");
        ((StringBuilder)object).append((String)object4);
        ((StringBuilder)object).append(", epse = ");
        ((StringBuilder)object).append(object2);
        String string3 = ((StringBuilder)object).toString();
        a$a.f((a$a)object3, string2, string3, false, 4, null);
        this.g3();
    }

    protected final String k1() {
        return this.K;
    }

    public abstract View k2();

    public abstract TextView k3();

    public void l(Map map2) {
        Intrinsics.h(map2, "progress");
        SecondariesSeekBar secondariesSeekBar = this.q2();
        if (secondariesSeekBar != null) {
            secondariesSeekBar.setSecondariesProgress(map2);
        }
    }

    protected final SystemTimeManager l1() {
        return this.s;
    }

    public void m(LocalUiType localUiType) {
        d$a.f(this, localUiType);
    }

    protected final String m1() {
        return this.j;
    }

    public abstract ViewStub m3();

    public void n() {
        Object object = ox.c.a;
        g g9 = this.H();
        boolean bl = ((ox.c)object).c(g9);
        if (!bl && (object = this.H()) != null) {
            object.pause();
        }
    }

    protected final long n1() {
        return this.l;
    }

    public abstract ConstraintLayout n2();

    public abstract ViewStub n3();

    public void o(float f9) {
        d$a.o(this, f9);
        VideoSubtitleControl videoSubtitleControl = this.u;
        if (videoSubtitleControl != null) {
            videoSubtitleControl.t0(f9);
        }
    }

    protected final LocalVideoDetailViewModel o1() {
        return (LocalVideoDetailViewModel)this.F.getValue();
    }

    public void onAdClick(AdPlans object) {
        Object object2 = lg.a.a;
        int n8 = 4;
        String string2 = "VideoFloat-pip";
        String string3 = "onAdClick stop auto pip";
        a$a.f((a$a)object2, string2, string3, false, n8, null);
        this.b3(false);
        object = this.n2();
        if (object != null) {
            object2 = new q(this);
            long l8 = 3000L;
            ((View)object).postDelayed((Runnable)object2, l8);
        }
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e e9) {
        com.transsion.player.orplayer.f$a.c(this, e9);
    }

    public void onBackgroundStatusChange(boolean bl) {
    }

    public void onBufferedPosition(long l8, ao.e e9) {
        com.transsion.player.orplayer.f$a.d(this, l8, e9);
    }

    public void onCompletion(ao.e object) {
        com.transsion.player.orplayer.f$a.e(this, object);
        a$a a$a = lg.a.a;
        String string2 = this.j;
        Intrinsics.g(string2, "TAG");
        object = this.a3();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onCompletion, uiType = ");
        charSequence.append(object);
        charSequence = charSequence.toString();
        int n8 = 4;
        a$a.f(a$a, string2, (String)charSequence, false, n8, null);
        boolean bl = this.M1();
        if (bl) {
            this.u2(false);
            return;
        }
        this.K0();
    }

    public void onFocusChange(boolean bl) {
        com.transsion.player.orplayer.f$a.g(this, bl);
    }

    public void onIsPlayingChanged(boolean bl) {
        com.transsion.player.orplayer.f$a.h(this, bl);
    }

    public void onLoadingBegin(ao.e e9) {
        this.y = false;
        boolean bl = true;
        this.J2(bl);
        View view = this.B;
        if (view != null) {
            jg.c.g(view);
        }
        this.w1(false);
    }

    public void onLoadingEnd(ao.e e9) {
        this.J2(false);
        this.U0().removeCallbacksAndMessages(null);
        this.y = false;
        View view = this.B;
        if (view != null) {
            jg.c.g(view);
        }
        this.w1(false);
    }

    public void onLoadingProgress(int n8, float f9, ao.e e9) {
        com.transsion.player.orplayer.f$a.m(this, n8, f9, e9);
    }

    public void onLoopingStart() {
        com.transsion.player.orplayer.f$a.o(this);
    }

    public void onMediaItemTransition(String string2) {
        com.transsion.player.orplayer.f$a.p(this, string2);
    }

    public void onPlayError(PlayError object, ao.e object2) {
        int n8;
        int n9;
        long l8;
        object2 = "errorInfo";
        Intrinsics.h(object, (String)object2);
        this.E = l8 = 0L;
        object = ((PlayError)object).getErrorCode();
        if (object != null && (n9 = ((Integer)object).intValue()) == (n8 = 537067524)) {
            a$a a$a = lg.a.a;
            String string2 = this.j;
            Intrinsics.g(string2, "TAG");
            int n10 = 4;
            String string3 = "--onPlayError\uff0cnet time out ,";
            a$a.f(a$a, string2, string3, false, n10, null);
            object = nh.m.a;
            n9 = ((nh.m)object).e() ? 1 : 0;
            if (n9 != 0) {
                this.g();
            } else {
                object = this.U0();
                object2 = this.Z;
                l8 = 500L;
                ((Handler)object).postDelayed((Runnable)object2, l8);
            }
        }
    }

    public void onPlayerRelease(ao.e e9) {
        com.transsion.player.orplayer.f$a.t(this, e9);
    }

    public void onPlayerReset() {
        long l8;
        a$a a$a = lg.a.a;
        String string2 = this.j;
        Intrinsics.g(string2, "TAG");
        a$a.f(a$a, string2, "onPlayerReset", false, 4, null);
        this.y = false;
        this.l = l8 = 0L;
        this.E = l8;
    }

    public void onPrepare(ao.e e9) {
        com.transsion.player.orplayer.f$a.w(this, e9);
        this.E = 0L;
    }

    public void onProgress(long l8, ao.e object) {
        boolean bl;
        this.e3(l8);
        object = this.a3();
        Object object2 = LocalUiType.MIDDLE;
        if (object == object2) {
            object = this.f2();
            if (object != null) {
                object = ((View)object).getTag();
                object2 = Boolean.FALSE;
                bl = Intrinsics.c(object, object2);
            } else {
                bl = false;
                object = null;
            }
            if (bl) {
                bl = true;
                this.u2(bl);
            }
        }
        if (bl = this.z) {
            this.J2(false);
        }
        this.X1(l8);
        object = this.u;
        if (object != null) {
            ((VideoSubtitleControl)object).S(l8);
        }
    }

    public void onRenderFirstFrame() {
        com.transsion.player.orplayer.f$a.A(this);
        Object object = this.a3();
        Object object2 = LocalUiType.MIDDLE;
        if (object == object2) {
            boolean bl;
            object = this.f2();
            if (object != null) {
                object = ((View)object).getTag();
                object2 = Boolean.FALSE;
                bl = Intrinsics.c(object, object2);
            } else {
                bl = false;
                object = null;
            }
            if (bl) {
                bl = true;
                this.u2(bl);
            }
        }
    }

    public void onSetDataSource() {
        com.transsion.player.orplayer.f$a.B(this);
    }

    public void onTracksAudioBitrateChange(int n8) {
        com.transsion.player.orplayer.f$a.C(this, n8);
    }

    public void onTracksChange(mo.c c9) {
        com.transsion.player.orplayer.f$a.D(this, c9);
    }

    public void onTracksVideoBitrateChange(int n8) {
        com.transsion.player.orplayer.f$a.E(this, n8);
    }

    public void onVideoPause(ao.e object) {
        object = null;
        this.b3(false);
        this.u2(false);
        boolean n8 = this.N1();
        if (!n8) {
            int n9 = 1;
            com.transsion.postdetail.layer.local.a0.B2(this, false, n9, null);
        }
        if ((object = this.u) != null) {
            ((VideoSubtitleControl)object).R();
        }
    }

    public void onVideoSizeChanged(int n8, int n9) {
        int n10;
        com.transsion.player.orplayer.f$a.H(this, n8, n9);
        if (n8 > 0 && (n10 = this.p) != n8 || n9 > 0 && (n10 = this.q) != n9) {
            this.q = n9;
            this.p = n8;
        }
    }

    public void onVideoStart(ao.e object) {
        boolean bl = true;
        this.b3(bl);
        this.u2(bl);
        bl = false;
        object = null;
        this.v1(false);
        VideoSubtitleControl videoSubtitleControl = this.u;
        if (videoSubtitleControl != null) {
            videoSubtitleControl.T();
        }
        this.J2(false);
        this.O = false;
        object = this.C;
        if (object != null) {
            jg.c.g((View)object);
        }
        this.J0();
    }

    public void onViewPause() {
        d$a.g(this);
    }

    public void onViewResume() {
        Object object;
        boolean bl = this.J();
        if (!bl && (bl = ((nh.m)(object = nh.m.a)).e()) && !(bl = ((ox.c)(object = ox.c.a)).d()) && !(bl = this.N1()) && (object = this.H()) != null) {
            object.play();
        }
    }

    public void p(String object, String object2, String object3, boolean bl, boolean bl2) {
        Intrinsics.h(object, "resourceId");
        Intrinsics.h(object2, "subjectId");
        Object object4 = "postId";
        Intrinsics.h(object3, (String)object4);
        this.J = object;
        this.K = object2;
        this.O((String)object3);
        object = this.k.getActivity();
        if (object != null) {
            object2 = this.o1().g();
            object3 = new x(this);
            object4 = new a0$e((Function1)object3);
            ((LiveData)object2).j((androidx.lifecycle.u)object, (c0)object4);
        }
    }

    protected final int p1() {
        return this.p;
    }

    public abstract View p2();

    public void q(int n8, int n9) {
        this.q = n9;
        this.p = n8;
    }

    public abstract View q1();

    public abstract SecondariesSeekBar q2();

    public void r(View view, LocalUiType localUiType) {
        String string2 = "rootView";
        Intrinsics.h(view, string2);
        Intrinsics.h((Object)localUiType, "uiType");
        this.L = false;
        this.N = false;
        this.T1(false);
        com.transsion.baselib.report.l.a.g(this);
        view = this.F0();
        if (view != null) {
            int n8 = 8;
            view.setVisibility(n8);
        }
        this.A1();
        this.J1();
        this.L1();
        this.I1();
        this.z1();
        com.transsion.ad.strategy.b.a.c(this);
    }

    public abstract View r1();

    protected final void r2(DownloadBean object, boolean n8) {
        int n9;
        Object object2;
        int n92;
        Object object3 = "nextVideoBean";
        Intrinsics.h(object, (String)object3);
        if (n8 != 0 && (n92 = ((DownloadBean)object).isCompleted()) != 0 && (n92 = ((DownloadBean)object).isFileExist()) == 0) {
            FragmentActivity fragmentActivity = this.k.getActivity();
            if (fragmentActivity != null) {
                object3 = LocalVideoNotExistUtil.a;
                int n10 = -1;
                ((LocalVideoNotExistUtil)object3).v(fragmentActivity, (DownloadBean)object, n10);
            }
            return;
        }
        object3 = this.C;
        if (object3 != null) {
            jg.c.g((View)object3);
        }
        object3 = this.H;
        boolean bl = false;
        Object object4 = null;
        if (object3 != null) {
            ((DownloadBean)object3).setPlaying(false);
        }
        object3 = this.o1().f();
        Object object5 = this.H;
        ((b0)object3).q(object5);
        n92 = 1;
        this.O = n92;
        object5 = this.q2();
        long l8 = 0L;
        if (object5 != null) {
            ((SecondariesSeekBar)object5).setProgress(l8);
        }
        this.e3(l8);
        boolean bl2 = this.isVisible();
        if (bl2) {
            object5 = this.M;
            if (object5 != null) {
                object5.a((DownloadBean)object, (n8 ^= n92) != 0);
            }
            if ((object2 = this.H()) != null) {
                object2.clearScreen();
            }
            if ((object2 = this.H()) != null) {
                object2.stop();
            }
            if ((object2 = this.H()) != null) {
                object2.reset();
            }
        }
        this.N = false;
        this.s();
        object2 = ((DownloadBean)object).getPostId();
        object5 = "";
        if (object2 == null) {
            object2 = object5;
        }
        this.O((String)object2);
        object2 = ((DownloadBean)object).getSubjectId();
        if (object2 == null) {
            object2 = object5;
        }
        this.K = object2;
        this.H = object;
        ((DownloadBean)object).setPlaying(n92 != 0);
        object2 = new LinkedHashMap();
        this.l((Map)object2);
        n8 = ((DownloadBean)object).getStatus();
        int n10 = 5;
        if (n8 != n10) {
            n9 = n92;
        }
        n8 = 0;
        object2 = null;
        com.transsion.player.orplayer.f$a.j(this, null, n92, null);
        n10 = this.isVisible() ? 1 : 0;
        if (n10 != 0) {
            Object object6 = com.transsnet.downloader.util.i.a;
            Object object7 = "1";
            ((com.transsnet.downloader.util.i)object6).d((String)object7);
            if (n9 != 0) {
                object2 = this.M;
                if (object2 != null) {
                    object2.b((DownloadBean)object);
                }
            } else {
                object4 = lg.a.a;
                object6 = ((DownloadBean)object).getSubjectId();
                object7 = ((DownloadBean)object).getResourceId();
                Object object8 = ((DownloadBean)object).getPath();
                StringBuilder stringBuilder = new StringBuilder();
                String string2 = "series playerSetDataSource, subjectId = ";
                stringBuilder.append(string2);
                stringBuilder.append((String)object6);
                stringBuilder.append(",resourceId = ");
                stringBuilder.append((String)object7);
                stringBuilder.append(", path = ");
                stringBuilder.append((String)object8);
                object6 = stringBuilder.toString();
                object7 = "long_video_play";
                ((a$a)object4).c((String)object7, (String)object6, n92 != 0);
                object3 = this.H();
                if (object3 != null) {
                    object3.clearScreen();
                }
                if ((object3 = this.H()) != null) {
                    object6 = this.H;
                    if (object6 != null) {
                        object2 = ((DownloadBean)object6).getResourceId();
                    }
                    object7 = object2;
                    object8 = (object = ((DownloadBean)object).getPath()) == null ? object5 : object;
                    MediaItem mediaItem = this.c1();
                    int n11 = 12;
                    stringBuilder = null;
                    string2 = null;
                    object6 = object4;
                    object4 = new ao.e((String)object7, (String)object8, 0, null, mediaItem, n11, null);
                    object = MusicFloatManager.h;
                    object2 = ((MusicFloatManager$a)object).b();
                    object5 = ((ao.e)object4).e();
                    ((MusicFloatManager)object2).C((String)object5);
                    object = ((MusicFloatManager$a)object).b();
                    object2 = ((ao.e)object4).i();
                    ((MusicFloatManager)object).B((MediaItem)object2);
                    object3.setDataSource((ao.e)object4);
                }
                if ((object = this.H()) != null) {
                    object.prepare();
                }
            }
        }
    }

    public void s() {
        j1 j12 = this.w;
        if (j12 != null) {
            j12.d();
        }
    }

    public void s1(MotionEvent motionEvent, boolean bl) {
        boolean bl2;
        this.P = false;
        bl = true;
        this.P(bl);
        this.u2(false);
        Object object = this.H();
        if (object != null) {
            object.pause();
        }
        if (bl2 = (object = this.k) instanceof LocalVideoDetailFragment) {
            object = (LocalVideoDetailFragment)object;
        } else {
            bl = false;
            object = null;
        }
        if (object != null) {
            ((LocalVideoDetailFragment)object).d3();
        }
        this.J2(false);
    }

    public final void s2(String object) {
        Object object2;
        int n8;
        Object object3;
        int n9;
        View view = this.j3();
        if (view == null || (view = (ImageView)view.findViewById(n9 = R$id.id_local_video_cover)) == null) {
            object3 = this.k.requireContext();
            view = new ImageView((Context)object3);
            object3 = this.j3();
            if (object3 != null) {
                n8 = -1;
                object2 = new FrameLayout.LayoutParams(n8, n8);
                ((ViewGroup)object3).addView(view, (ViewGroup.LayoutParams)object2);
            }
        }
        this.K((ImageView)view);
        view = this.G();
        if (view != null) {
            n8 = com.transsion.core.utils.e.f();
            object3 = ej.f.a;
            if (object == null) {
                object = "";
            }
            object2 = object;
            int n10 = 12;
            object = f$a.e((f$a)object3, (String)object, n8, false, false, n10, null);
            object3 = ej.a.a(view);
            object = ((ej.d)object3).q((String)object);
            ((RequestBuilder)object).into((ImageView)view);
        }
    }

    public void setOnSeekCompleteListener() {
        com.transsion.player.orplayer.f$a.K(this);
    }

    public void t(boolean bl) {
        int n8;
        int n9;
        px.a a9;
        boolean bl2;
        FragmentActivity fragmentActivity;
        d$a.d(this, bl);
        if (bl && (fragmentActivity = this.k.getActivity()) != null && !(bl2 = fragmentActivity.isDestroyed()) && !(bl2 = fragmentActivity.isFinishing()) && (a9 = this.V0()) != null && (n9 = Build.VERSION.SDK_INT) >= (n8 = 31)) {
            a$a a$a = lg.a.a;
            int n10 = 4;
            String string2 = "VideoFloat-pip";
            String string3 = "onPictureInPictureModeChanged local--- updateData";
            a$a.f(a$a, string2, string3, false, n10, null);
            ox.e e9 = ox.e.a.b();
            e9.h(fragmentActivity, a9);
        }
    }

    protected final void t2(int n8) {
        this.q = n8;
    }

    public void u(String string2, String string3) {
        d$a.j(this, string2, string3);
    }

    public void u2(boolean bl) {
        this.W1(bl);
        ImageView imageView = this.f2();
        if (imageView != null) {
            Boolean bl2 = bl;
            imageView.setTag(bl2);
        }
        if (bl) {
            ImageView imageView2 = this.f2();
            if (imageView2 != null) {
                int n8 = R$mipmap.icon_player_pause;
                imageView2.setImageResource(n8);
            }
        } else {
            ImageView imageView3 = this.f2();
            if (imageView3 != null) {
                int n9 = R$mipmap.icon_player_play;
                imageView3.setImageResource(n9);
            }
        }
    }

    public void updateTitle(String string2) {
        Intrinsics.h(string2, "title");
        TextView textView = this.W2();
        if (textView != null) {
            textView.setText(string2);
        }
    }

    public void v(boolean bl) {
        if (bl) {
            bl = false;
            this.w1(false);
            this.y = false;
            Object object = this.B;
            if (object != null && !(bl = ((View)object).getVisibility()) && !(bl = this.J()) && (object = this.H()) != null) {
                object.play();
            }
            if ((object = this.B) != null) {
                jg.c.g((View)object);
            }
        } else {
            Handler handler = this.U0();
            Runnable runnable2 = this.Z;
            long l8 = 1000L;
            handler.postDelayed(runnable2, l8);
        }
    }

    protected final void v1(boolean bl) {
        boolean bl2 = com.blankj.utilcode.util.c.l();
        if (bl2) {
            if (bl) {
                this.x1();
            } else {
                Object object = this.H();
                if (object != null && (bl = object.isPlaying()) == (bl2 = true)) {
                    object = this.X0();
                    Runnable runnable2 = this.V;
                    ((Handler)object).removeCallbacks(runnable2);
                    object = this.X0();
                    runnable2 = this.V;
                    long l8 = 3000L;
                    ((Handler)object).postDelayed(runnable2, l8);
                }
            }
        }
    }

    protected final void v2(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.K = string2;
    }

    public void w(PostSubjectItem postSubjectItem) {
        d$a.m(this, postSubjectItem);
    }

    public void x(String string2) {
        Intrinsics.h(string2, "speed");
        this.x = string2;
    }

    public void y(View view, boolean bl) {
        d$a.b(this, view, bl);
    }

    public void z() {
        d$a.e(this);
        Object object = ox.c.a;
        Object object2 = this.H();
        boolean bl = ((ox.c)object).c((g)object2);
        if (!bl) {
            object = com.transsion.videofloat.manager.a0.a;
            object2 = this.H();
            bl = ((com.transsion.videofloat.manager.a0)object).c((g)object2);
            if (bl) {
                object = lg.a.a;
                object2 = this.j;
                Intrinsics.g(object2, "TAG");
                ((a$a)object).c((String)object2, "local \u64ad\u653e\u5668\u5728\u7f13\u5b58\u4e2d\uff0c\u8fd9\u91cc\u4e0d\u80fdrelease", true);
                return;
            }
            object = this.H();
            if (object != null) {
                object2 = this.H;
                if (object2 != null && (object2 = ((DownloadBean)object2).getPlayingUrl()) != null) {
                    int n8 = ((String)object2).hashCode();
                    object2 = Integer.valueOf(n8).toString();
                } else {
                    boolean bl2 = false;
                    object2 = null;
                }
                object.release((String)object2);
            }
        }
    }

    protected final void z0() {
        Object object = lg.a.a;
        Object object2 = this.j;
        Intrinsics.g(object2, "TAG");
        int n8 = this.p;
        int n9 = this.q;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("addLandSurface \u5bbd:");
        stringBuilder.append(n8);
        stringBuilder.append(",\u9ad8:");
        stringBuilder.append(n9);
        Object object3 = stringBuilder.toString();
        int n10 = 4;
        n9 = 0;
        a$a.f((a$a)object, (String)object2, (String)object3, false, n10, null);
        object = this.I();
        if (object != null) {
            this.m2((ORPlayerView)object);
        }
        if ((object = this.j3()) != null) {
            object2 = this.I();
            n9 = -1;
            object3 = new FrameLayout.LayoutParams(n9, n9);
            n9 = 0;
            ((ViewGroup)object).addView((View)object2, 0, (ViewGroup.LayoutParams)object3);
        }
    }

    protected final void z2(int n8) {
        this.p = n8;
    }
}

