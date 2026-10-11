/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import android.app.Activity;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Html;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.Utils;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.SecondariesSeekBar;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.ps.activate.PSActivateManager;
import com.transsion.ad.strategy.b$a;
import com.transsion.base.report.athena.BrowseType;
import com.transsion.base.report.athena.ClickType;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baselib.helper.ScreenRotationHelper;
import com.transsion.baselib.report.l$a;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.baseui.music.MusicFloatManager$a;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.memberapi.MemberSource;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.player.config.RenderType;
import com.transsion.player.enum.PlayMimeType;
import com.transsion.player.enum.ScaleMode;
import com.transsion.player.longvideo.R$array;
import com.transsion.player.longvideo.R$id;
import com.transsion.player.longvideo.R$string;
import com.transsion.player.longvideo.constants.LongVodContentType;
import com.transsion.player.longvideo.constants.LongVodPageType;
import com.transsion.player.longvideo.constants.LongVodPlayerConfigType;
import com.transsion.player.longvideo.helper.LongVodSubtitleHelper;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.member.ResolutionMemberManager;
import com.transsion.player.longvideo.ui.LongVodPlayerView$a;
import com.transsion.player.longvideo.ui.LongVodPlayerView$b;
import com.transsion.player.longvideo.ui.LongVodPlayerView$c;
import com.transsion.player.longvideo.ui.LongVodPlayerView$d;
import com.transsion.player.longvideo.ui.LongVodPlayerView$e;
import com.transsion.player.longvideo.ui.LongVodPlayerView$f;
import com.transsion.player.longvideo.ui.LongVodPlayerView$g;
import com.transsion.player.longvideo.ui.LongVodPlayerView$h;
import com.transsion.player.longvideo.ui.LongVodPlayerView$i;
import com.transsion.player.longvideo.ui.LongVodPlayerView$j;
import com.transsion.player.longvideo.ui.LongVodPlayerView$k;
import com.transsion.player.longvideo.ui.LongVodPlayerView$l;
import com.transsion.player.longvideo.ui.LongVodPlayerView$m;
import com.transsion.player.longvideo.ui.LongVodPlayerView$onSaveHistory$1;
import com.transsion.player.longvideo.ui.LongVodPlayerView$saveUGCVideoHistory$1;
import com.transsion.player.longvideo.ui.LongVodPlayerView$screenHelper$2$1;
import com.transsion.player.longvideo.ui.LongVodPlayerView$screenHelper$2$2;
import com.transsion.player.longvideo.ui.LongVodPlayerView$setDataSource$2;
import com.transsion.player.longvideo.ui.LongVodPlayerView$setPlayerDataSourceAdPrepare$1;
import com.transsion.player.longvideo.ui.LongVodPlayerView$showResolutionIntercept$1;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.player.longvideo.ui.a0;
import com.transsion.player.longvideo.ui.b;
import com.transsion.player.longvideo.ui.b0;
import com.transsion.player.longvideo.ui.c;
import com.transsion.player.longvideo.ui.c0;
import com.transsion.player.longvideo.ui.d;
import com.transsion.player.longvideo.ui.d0;
import com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog;
import com.transsion.player.longvideo.ui.dialog.LongVodTvProDialog;
import com.transsion.player.longvideo.ui.dialog.PlayerSettingDialog;
import com.transsion.player.longvideo.ui.dialog.a;
import com.transsion.player.longvideo.ui.e;
import com.transsion.player.longvideo.ui.e0;
import com.transsion.player.longvideo.ui.f;
import com.transsion.player.longvideo.ui.f0;
import com.transsion.player.longvideo.ui.g;
import com.transsion.player.longvideo.ui.g0;
import com.transsion.player.longvideo.ui.h;
import com.transsion.player.longvideo.ui.h0;
import com.transsion.player.longvideo.ui.i;
import com.transsion.player.longvideo.ui.i0;
import com.transsion.player.longvideo.ui.j;
import com.transsion.player.longvideo.ui.j0;
import com.transsion.player.longvideo.ui.k;
import com.transsion.player.longvideo.ui.k0;
import com.transsion.player.longvideo.ui.l;
import com.transsion.player.longvideo.ui.l0;
import com.transsion.player.longvideo.ui.m;
import com.transsion.player.longvideo.ui.m0;
import com.transsion.player.longvideo.ui.n;
import com.transsion.player.longvideo.ui.n0;
import com.transsion.player.longvideo.ui.o;
import com.transsion.player.longvideo.ui.o0;
import com.transsion.player.longvideo.ui.p;
import com.transsion.player.longvideo.ui.p0;
import com.transsion.player.longvideo.ui.q;
import com.transsion.player.longvideo.ui.q0;
import com.transsion.player.longvideo.ui.r;
import com.transsion.player.longvideo.ui.r0;
import com.transsion.player.longvideo.ui.s;
import com.transsion.player.longvideo.ui.s0;
import com.transsion.player.longvideo.ui.t;
import com.transsion.player.longvideo.ui.t0;
import com.transsion.player.longvideo.ui.u;
import com.transsion.player.longvideo.ui.v;
import com.transsion.player.longvideo.ui.w;
import com.transsion.player.longvideo.ui.x;
import com.transsion.player.longvideo.ui.y;
import com.transsion.player.longvideo.ui.z;
import com.transsion.player.longvideo.view.LongVodTvProPanelView;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.layer.local.LocalUiType;
import com.transsion.postdetail.layer.local.j1;
import com.transsion.postdetail.layer.local.q1;
import com.transsion.postdetail.layer.local.q1$a;
import com.transsion.postdetail.ui.view.ImmScaleView;
import com.transsion.postdetail.ui.view.ImmScaleView$a;
import com.transsion.postdetail.ui.view.ImmSpeedView;
import com.transsion.push.api.IPushProvider;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.videofloat.bean.FloatActionType;
import ej.f$a;
import ej.f$b;
import fo.a$b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import lg.a$a;
import ox.b$b;

public final class LongVodPlayerView
extends ConstraintLayout
implements fo.a,
l$a,
b$a {
    public static final LongVodPlayerView$a Companion;
    public static final String PK_NEW_PLAYER_UI_KEY = "pk_player_ui_key";
    public static final String TAG = "LongVodPlayerView";
    private boolean A;
    private boolean A0;
    private boolean B;
    private boolean B0;
    private boolean C;
    private PlaybackInterceptionManager C0;
    private boolean D;
    private com.transsion.player.longvideo.intercept.c D0;
    private boolean E;
    private boolean E0;
    private boolean F;
    private FrameLayout F0;
    private boolean G;
    private LongVodTvProPanelView G0;
    private boolean H;
    private LongVodTvProDialog H0;
    private boolean I;
    private final Set I0;
    private String J;
    private FrameLayout J0;
    private go.a K;
    private final Lazy K0;
    private go.c L;
    private boolean L0;
    private View M;
    private final LongVodPlayerView$c M0;
    private View N;
    private final LongVodPlayerView$k N0;
    private FrameLayout O;
    private long O0;
    private Handler P;
    private final Runnable P0;
    private com.transsion.player.longvideo.helper.i Q;
    private final LongVodPlayerView$h Q0;
    private q1 R;
    private final Runnable R0;
    private j1 S;
    private boolean S0;
    private View T;
    private final Lazy T0;
    private go.c U;
    private ORPlayerView V;
    private com.transsion.postdetail.layer.local.c0 W;
    private final ho.j a;
    private final Lazy a0;
    private final Lazy b;
    private final Lazy b0;
    private final int c;
    private a$b c0;
    private final int d;
    private LongVodSubtitleHelper d0;
    private final com.transsion.player.ui.longvideo.a e;
    private com.transsion.player.longvideo.helper.j e0;
    private ViewGroup f;
    private final com.transsion.player.longvideo.helper.w f0;
    private LongVodPageType g;
    private com.transsion.player.longvideo.helper.g g0;
    private String h;
    private com.transsion.player.longvideo.helper.u h0;
    private LongVodContentType i;
    private com.transsion.player.longvideo.helper.c i0;
    private String j;
    private boolean j0;
    private boolean k;
    private float k0;
    private boolean l;
    private final Lazy l0;
    private boolean m;
    private final Lazy m0;
    private LongVodUiType n;
    private mo.d n0;
    private LongVodUiType o;
    private mo.b o0;
    private int p;
    private boolean p0;
    private int q;
    private List q0;
    private long r;
    private boolean r0;
    private long s;
    private final Handler s0;
    private long t;
    private ao.e t0;
    private String u;
    private final Lazy u0;
    private boolean v;
    private final Lazy v0;
    private boolean w;
    private final kotlinx.coroutines.n0 w0;
    private boolean x;
    private Function1 x0;
    private boolean y;
    private List y0;
    private boolean z;
    private boolean z0;

    static {
        LongVodPlayerView$a longVodPlayerView$a;
        Companion = longVodPlayerView$a = new LongVodPlayerView$a(null);
    }

    public LongVodPlayerView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public LongVodPlayerView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public LongVodPlayerView(Context object, AttributeSet object2, int n8) {
        boolean bl;
        int n9;
        int bl2;
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object = new r0();
        this.b = object = LazyKt.b((Function0)object);
        this.c = bl2 = com.blankj.utilcode.util.y.e();
        this.d = n9 = com.blankj.utilcode.util.y.c();
        object = LongVodContentType.SUBJECT;
        this.i = object;
        object = LongVodUiType.MIDDLE;
        this.n = object;
        this.o = object;
        this.C = bl = true;
        this.F = bl;
        this.H = bl;
        Object object3 = Looper.getMainLooper();
        this.P = object2 = new Handler((Looper)object3);
        object2 = new b();
        this.a0 = object2 = LazyKt.b((Function0)object2);
        object2 = new c();
        this.b0 = object2 = LazyKt.b((Function0)object2);
        object2 = new d(this);
        this.l0 = object2 = LazyKt.b((Function0)object2);
        object2 = new e(this);
        this.m0 = object2 = LazyKt.b((Function0)object2);
        this.p0 = bl;
        object2 = new ArrayList();
        this.q0 = object2;
        object3 = Looper.getMainLooper();
        this.s0 = object2 = new Handler((Looper)object3);
        object2 = new f();
        this.u0 = object2 = LazyKt.b((Function0)object2);
        object2 = new g();
        this.v0 = object2 = LazyKt.b((Function0)object2);
        this.w0 = object2 = kotlinx.coroutines.o0.a(kotlinx.coroutines.y0.b());
        object2 = new LinkedHashSet();
        this.I0 = object2;
        a$a.f(lg.a.a, "premium_p", "LongVodPlayerView --> init()", false, 4, null);
        object2 = new PlaybackInterceptionManager();
        object3 = new h(this);
        ((PlaybackInterceptionManager)object2).R((Function0)object3);
        this.C0 = object2;
        object2 = ho.j.b(LayoutInflater.from(this.getContext()), this);
        Intrinsics.g(object2, "inflate(...)");
        this.a = object2;
        object2 = ((ho.j)object2).m;
        Intrinsics.g(object2, "orLongVodView");
        this.e = object2;
        this.f0 = object2 = new com.transsion.player.longvideo.helper.w();
        this.setClickable(bl);
        this.h0();
        object = new i(this);
        object = LazyKt.b((Function0)object);
        this.K0 = object;
        object = new LongVodPlayerView$c(this);
        this.M0 = object;
        object = new LongVodPlayerView$k(this);
        this.N0 = object;
        object = new j(this);
        this.P0 = object;
        object = new LongVodPlayerView$h(this);
        this.Q0 = object;
        object = new s0(this);
        this.R0 = object;
        object = new t0(this);
        object = LazyKt.b((Function0)object);
        this.T0 = object;
    }

    public static /* synthetic */ void A(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.q2(longVodPlayerView, view);
    }

    private final void A0() {
        float f9;
        TextView textView;
        boolean bl = this.getPkStyle();
        if (!bl) {
            textView = this.a.h.l;
            f9 = 0.0f;
            textView.setText(null);
            this.a.h.x.setText(null);
            textView = this.a.h.z;
            String string2 = "tvPlayScale";
            Intrinsics.g(textView, string2);
            jg.c.g(textView);
        }
        textView = this.a.h.A;
        f9 = com.transsion.baselib.helper.d.a.d();
        ((ImmSpeedView)textView).updateSpeed(f9, true);
    }

    private static final com.transsion.postdetail.util.o A1(LongVodPlayerView longVodPlayerView) {
        Context context = longVodPlayerView.getContext();
        Intrinsics.f(context, "null cannot be cast to non-null type android.app.Activity");
        context = (Activity)context;
        m m8 = new m(longVodPlayerView);
        com.transsion.postdetail.util.o o8 = new com.transsion.postdetail.util.o((Activity)context, m8);
        return o8;
    }

    private final void A2() {
        com.transsion.baselib.report.l.a.u(this);
        nh.m m8 = nh.m.a;
        LongVodPlayerView$h longVodPlayerView$h = this.Q0;
        m8.m(longVodPlayerView$h);
    }

    public static /* synthetic */ boolean B() {
        return LongVodPlayerView.C1();
    }

    private final void B0() {
    }

    private static final Unit B1(LongVodPlayerView object, int n8) {
        com.transsion.player.longvideo.helper.j j8;
        int n9;
        if ((n8 == 0 || n8 == (n9 = 1) || n8 == (n9 = 3)) && (j8 = object.e0) != null) {
            object = object.n;
            j8.d((LongVodUiType)((Object)object), n8);
        }
        return Unit.a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void B2(boolean var1_1) {
        block10: {
            var2_2 = this.k1();
            if (var2_2) {
                return;
            }
            try {
                var3_3 = Result.Companion;
                var3_3 = this.getContext();
            }
            catch (Throwable var6_6) {
                break block10;
            }
            var4_4 = var3_3 instanceof FragmentActivity;
            var5_5 = null;
            if (var4_4) {
                var3_3 = (FragmentActivity)var3_3;
            } else {
                var2_2 = false;
                var3_3 = null;
            }
            if (var3_3 == null) return;
            var4_4 = var3_3.isDestroyed();
            if (var4_4 != false) return;
            var4_4 = var3_3.isFinishing();
            if (var4_4) {
                return;
            }
            var7_9 = ox.e.a;
            var8_10 = var7_9.b();
            var9_11 = var8_10.c();
            if (!var9_11) {
                return;
            }
            var8_10 = com.transsion.baselib.report.launch.b.a;
            var9_11 = (var8_10 = var8_10.b()).getBoolean(var10_12 = "k_pip_enable", var11_13 = true);
            if (!var9_11) {
                return;
            }
            var7_9 = var7_9.b();
            var8_10 = this.getParent();
            var12_14 = var8_10 instanceof ViewGroup;
            if (!var12_14) ** GOTO lbl38
            var5_5 = var8_10;
            {
                var5_5 = (ViewGroup)var8_10;
lbl38:
                // 2 sources

                var9_11 = false;
                var8_10 = null;
                var6_7 = var7_9.a((FragmentActivity)var3_3, false, var1_1, (ViewGroup)var5_5);
                Result.constructor-impl(var6_7);
                return;
            }
        }
        var3_3 = Result.Companion;
        var6_8 = ResultKt.a(var6_6);
        Result.constructor-impl(var6_8);
    }

    public static /* synthetic */ void C(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.v0(longVodPlayerView, view);
    }

    private final void C0() {
        boolean bl = this.n1();
        if (!bl) {
            return;
        }
        ho.j j8 = this.a;
        com.transsion.player.longvideo.helper.c c9 = new com.transsion.player.longvideo.helper.c(j8);
        c9.a();
        this.i0 = c9;
    }

    private static final boolean C1() {
        int n8;
        Object object = sm.f.c.a();
        String string2 = PK_NEW_PLAYER_UI_KEY;
        boolean bl = false;
        int n9 = 2;
        String string3 = null;
        if ((object = sm.f.d((sm.f)object, string2, false, n9, null)) != null) {
            string3 = ((ConfigBean)object).getValue();
        }
        if (string3 == null || (n8 = string3.length()) == 0) {
            bl = true;
        }
        return bl;
    }

    private final void C2(boolean bl, long l8) {
        this.x = bl;
        boolean bl2 = this.j1();
        String string2 = "tvCenterProgress";
        if (bl2) {
            AppCompatTextView appCompatTextView = this.a.q;
            Intrinsics.g(appCompatTextView, string2);
            jg.c.g(appCompatTextView);
            return;
        }
        if (bl) {
            this.a.q.setVisibility(0);
            Object object = this.a.q;
            Object object2 = Utils.a();
            int n8 = R$string.long_vod_progress_tx_style;
            String string3 = com.transsion.postdetail.util.n.d(l8);
            long l9 = this.r;
            String string4 = com.transsion.postdetail.util.n.d(l9);
            int n9 = 2;
            Object[] objectArray = new Object[n9];
            objectArray[0] = string3;
            int n10 = 1;
            objectArray[n10] = string4;
            object2 = Html.fromHtml(((Context)object2).getString(n8, objectArray));
            ((TextView)object).setText((CharSequence)object2);
            object = this.d0;
            if (object != null) {
                ((LongVodSubtitleHelper)object).i0(l8);
            }
            this.q1(false);
            object2 = lg.a.a;
            n9 = 4;
            string2 = TAG;
            string3 = "updateSeekbar loading gone";
            string4 = null;
            a$a.f((a$a)object2, string2, string3, false, n9, null);
        } else {
            Object object = this.d0;
            if (object != null) {
                ((LongVodSubtitleHelper)object).Y();
            }
            object = this.a.q;
            Intrinsics.g(object, string2);
            jg.c.g((View)object);
            a$a a$a = lg.a.a;
            bl = this.w;
            StringBuilder stringBuilder = new StringBuilder();
            String string5 = "updateSeekbar loading ";
            stringBuilder.append(string5);
            stringBuilder.append(bl);
            String string6 = stringBuilder.toString();
            int n11 = 4;
            String string7 = TAG;
            a$a.f(a$a, string7, string6, false, n11, null);
            bl = this.w;
            this.q1(bl);
        }
    }

    public static /* synthetic */ void D(LongVodPlayerView longVodPlayerView) {
        LongVodPlayerView.s1(longVodPlayerView);
    }

    private final void D0() {
        Object object = q1.b;
        Object object2 = this.a;
        ((q1$a)object).f((ho.j)object2);
        object = this.a.i.f;
        object2 = new n(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.a.j.b;
        object2 = new v(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.a.i.e;
        object2 = new x(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.a.h.k;
        object2 = new y(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.a.j.d;
        object2 = new z(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.a.j.e;
        object2 = new a0(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.a.j.f;
        object2 = new b0(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.a.h.u;
        object2 = new c0(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.a.h.y;
        object2 = new d0(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.a.h.c.d;
        object2 = new e0(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.a.h.c.e;
        object2 = new o(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.a.h.c.c;
        object2 = new p(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.a.h.n;
        object2 = new q(this);
        ((ImmScaleView)object).setOnModelChangeListener((ImmScaleView$a)object2);
        object = this.a.h.q;
        object2 = new r(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.a.j.c;
        object2 = new s(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = this.a.h.l;
        object2 = new t(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        boolean bl = jg.c.f();
        object2 = this.e;
        LongVodPlayerView$e longVodPlayerView$e = new LongVodPlayerView$e(this, bl);
        object2.setGestureListener(longVodPlayerView$e);
        object = this.a.i.d;
        object2 = "ivFloat";
        Intrinsics.g(object, (String)object2);
        int n8 = this.l1();
        if (n8 != 0) {
            n8 = 0;
            object2 = null;
        } else {
            n8 = 8;
        }
        ((View)object).setVisibility(n8);
        object = this.a.i.d;
        object2 = new u(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    private static final void D1(LongVodPlayerView object) {
        ao.e e9 = ((LongVodPlayerView)object).t0;
        if (e9 != null) {
            ((LongVodPlayerView)object).e.reset();
            ((LongVodPlayerView)object).e.stop();
            Object object2 = ((LongVodPlayerView)object).W;
            boolean bl = true;
            if (object2 != null) {
                ((com.transsion.postdetail.layer.local.c0)object2).M(bl);
            }
            object2 = lg.a.a;
            String string2 = e9.k();
            CharSequence charSequence = new StringBuilder();
            String string3 = "playerTimeout,change 2 software decoder, path = ";
            charSequence.append(string3);
            charSequence.append(string2);
            string2 = charSequence.toString();
            charSequence = TAG;
            ((a$a)object2).c((String)charSequence, string2, bl);
            object2 = ((LongVodPlayerView)object).e;
            bl = false;
            object2.enableHardwareDecoder(false);
            object2 = ((LongVodPlayerView)object).e;
            object2.setDataSource(e9);
            object = ((LongVodPlayerView)object).e;
            object.prepare();
        }
    }

    private final void D2() {
        LongVodSubtitleHelper longVodSubtitleHelper = this.d0;
        if (longVodSubtitleHelper != null) {
            List list2 = this.y0;
            if (list2 == null) {
                Intrinsics.z("dubs");
                list2 = null;
            }
            longVodSubtitleHelper.h0(list2);
        }
    }

    public static /* synthetic */ UGCVideoDetailPlayDao E() {
        return LongVodPlayerView.z2();
    }

    private static final void E0(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.n0();
    }

    private static final long E1() {
        Object object = sm.f.c.a();
        String string2 = "sb_lv_play_timeout_dp";
        int n8 = 0;
        Long l8 = null;
        int n9 = 2;
        String string3 = null;
        if ((object = sm.f.d((sm.f)object, string2, false, n9, null)) != null) {
            string3 = ((ConfigBean)object).getValue();
        }
        long l9 = 12000L;
        if (string3 != null && (n8 = string3.length()) != 0 && (l8 = StringsKt.x(string3)) != null) {
            l9 = l8;
        }
        return l9;
    }

    private final void E2(long l8) {
        long l9;
        Object object;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        Object object2 = this.d0;
        if (object2 != null) {
            ((LongVodSubtitleHelper)object2).i0(l8);
        }
        if ((l15 = (l14 = (l13 = this.r) - (l12 = 0L)) == 0L ? 0 : (l14 < 0L ? -1 : 1)) <= 0) {
            object2 = this.e;
            this.r = l13 = object2.getDuration();
        }
        if ((l15 = (long)this.z) == false && (l11 = (l10 = (l13 = this.r) - l12) == 0L ? 0 : (l10 < 0L ? -1 : 1)) > 0) {
            float f9 = l8;
            float f10 = l13;
            f9 /= f10;
            float f11 = l13;
            l15 = (int)(f9 *= f11);
            boolean bl = this.x;
            if (!bl) {
                object = this.a.h.t;
                long l16 = l15;
                ((SecondariesSeekBar)object).setProgress(l16);
                object2 = this.a.i.n;
                ((SecondariesSeekBar)object2).setProgress(l16);
            }
        }
        if ((l15 = (l9 = (l13 = this.r) - l12) == 0L ? 0 : (l9 < 0L ? -1 : 1)) >= 0) {
            String string2 = com.transsion.postdetail.util.n.d(l8);
            l13 = this.r;
            String string3 = com.transsion.postdetail.util.n.d(l13);
            this.a.h.v.setText(string2);
            this.a.h.w.setText(string3);
            object2 = this.a.i.o;
            object = new StringBuilder();
            ((StringBuilder)object).append(string2);
            ((StringBuilder)object).append("/");
            ((StringBuilder)object).append(string3);
            string2 = ((StringBuilder)object).toString();
            ((TextView)object2).setText(string2);
        }
    }

    public static /* synthetic */ Unit F(LongVodPlayerView longVodPlayerView) {
        return LongVodPlayerView.c0(longVodPlayerView);
    }

    private static final void F0(LongVodPlayerView longVodPlayerView, View view) {
        int n8 = 1;
        LongVodPlayerView.backClick$default(longVodPlayerView, false, n8 != 0, n8, null);
    }

    private final void F1() {
        int n8;
        long l8;
        String string2;
        CharSequence charSequence;
        Object object;
        Object object2;
        long l9 = this.s;
        long l10 = 2000L;
        long l11 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
        long l12 = 0L;
        if (l11 <= 0) {
            object2 = this.K;
            l9 = object2 != null ? ((go.a)object2).k() : l12;
        }
        long l13 = this.r;
        long l14 = 5000;
        long l15 = l9 - (l14 = l13 - l14);
        l11 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
        if (l11 >= 0) {
            object = lg.a.a;
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("prepareSeekTo,\u8bb0\u5f55\u65f6\u957f\u5df2\u7ecf\u662f\u64ad\u653e\u5b8c\u6210,\u91cd\u7f6e\u64ad\u653e ");
            ((StringBuilder)charSequence).append(l9);
            object2 = ",<-> ";
            ((StringBuilder)charSequence).append((String)object2);
            ((StringBuilder)charSequence).append(l13);
            String string3 = ((StringBuilder)charSequence).toString();
            int n9 = 4;
            string2 = TAG;
            a$a.v((a$a)object, string2, string3, false, n9, null);
        } else {
            l12 = l9;
        }
        object2 = lg.a.a;
        Object object3 = this.K;
        if (object3 != null) {
            l8 = ((go.a)object3).k();
            object3 = l8;
        } else {
            n8 = 0;
            object3 = null;
        }
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("prepareSeekTo,progress:");
        ((StringBuilder)charSequence).append(l12);
        ((StringBuilder)charSequence).append(", historyProgress:");
        ((StringBuilder)charSequence).append(object3);
        object = ((StringBuilder)charSequence).toString();
        int n10 = 4;
        String string4 = TAG;
        string2 = null;
        Object object4 = object2;
        a$a.v((a$a)object2, string4, (String)object, false, n10, null);
        l8 = 1000L;
        n8 = l12 == l8 ? 0 : (l12 < l8 ? -1 : 1);
        if (n8 >= 0 && (n8 = (int)(this.k1() ? 1 : 0)) == 0) {
            object3 = new StringBuilder();
            charSequence = "prepareSeekTo,progress = ";
            ((StringBuilder)object3).append((String)charSequence);
            ((StringBuilder)object3).append(l12);
            object3 = ((StringBuilder)object3).toString();
            l11 = 1;
            object4 = TAG;
            ((a$a)object2).c((String)object4, (String)object3, (boolean)l11);
            object2 = this.e;
            object2.seekTo(l12);
            this.E2(l12);
            boolean bl = this.A;
            if (!bl && !(bl = this.E)) {
                object2 = Utils.a();
                n8 = R$string.long_vod_last_played_time;
                object2 = ((Context)object2).getString(n8);
                object3 = com.transsion.postdetail.util.n.d(l12);
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append((String)object2);
                ((StringBuilder)charSequence).append(" ");
                ((StringBuilder)charSequence).append((String)object3);
                object2 = ((StringBuilder)charSequence).toString();
                this.r2((String)object2);
            }
        }
    }

    private final void F2(go.a object) {
        int n8 = ((go.a)object).e();
        if (n8 > 0) {
            String string2 = ((go.a)object).p();
            int n9 = ((go.a)object).e();
            int n10 = ((go.a)object).l();
            Integer n11 = ((go.a)object).r();
            String string3 = ak.i.b(n9, n10, n11);
            object = ak.i.d(((go.a)object).f());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            string2 = " ";
            stringBuilder.append(string2);
            stringBuilder.append(string3);
            stringBuilder.append((String)object);
            object = stringBuilder.toString();
        } else {
            object = ((go.a)object).p();
        }
        this.a.j.j.setText((CharSequence)object);
        this.d2();
    }

    public static /* synthetic */ void G(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.L0(longVodPlayerView, view);
    }

    private static final void G0(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.I2(longVodPlayerView, null, false, 3, null);
    }

    private final void G1() {
        com.transsion.baselib.report.l.a.g(this);
        nh.m m8 = nh.m.a;
        LongVodPlayerView$h longVodPlayerView$h = this.Q0;
        m8.l(longVodPlayerView$h);
    }

    private static final VideoDetailPlayDao G2() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).D1();
    }

    public static /* synthetic */ void H(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.G0(longVodPlayerView, view);
    }

    private static final void H0(LongVodPlayerView longVodPlayerView, View object) {
        object = bo.c.a;
        String string2 = longVodPlayerView.j;
        String string3 = longVodPlayerView.u;
        Object object2 = longVodPlayerView.K;
        object2 = object2 != null ? ((go.a)object2).q() : null;
        ((bo.c)object).a(string2, string3, (String)object2, false);
        LongVodPlayerView.I2(longVodPlayerView, null, false, 3, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void H1() {
        Throwable throwable2;
        block4: {
            Object object;
            block3: {
                block2: {
                    try {
                        object = Result.Companion;
                        object = this.getOrientationEventListener();
                        if (object == null) break block2;
                        ((OrientationEventListener)object).disable();
                        object = Unit.a;
                        break block3;
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                object = null;
            }
            Result.constructor-impl(object);
            return;
        }
        Object object = ResultKt.a(throwable2);
        Result.constructor-impl(object);
    }

    private final void H2(MotionEvent object, boolean bl) {
        long l8;
        Object object2 = com.transsion.baseui.util.c.a;
        Object object3 = this.a.i.e;
        int n8 = ((View)object3).getId();
        boolean bl2 = ((com.transsion.baseui.util.c)object2).a(n8, l8 = 500L);
        if (bl2) {
            return;
        }
        object2 = lg.a.a;
        object3 = TAG;
        String string2 = "videoPause click";
        boolean bl3 = true;
        ((a$a)object2).c((String)object3, string2, bl3);
        bl2 = this.j1();
        if (bl2) {
            object = nh.m.a;
            boolean n9 = ((nh.m)object).e();
            if (!n9) {
                int bl4 = com.transsion.baseui.R$string.base_network_fail;
                ToastUtils.r(bl4);
            }
            return;
        }
        object2 = this.a.l;
        object3 = "orLongVodPlayerBg";
        Intrinsics.g(object2, (String)object3);
        jg.c.g((View)object2);
        object2 = this.h0;
        if (object2 != null) {
            ((com.transsion.player.longvideo.helper.u)object2).E();
        }
        if (bl2 = (object2 = this.e).isComplete()) {
            boolean bl5 = this.i1();
            if (bl5) {
                return;
            }
            this.J2();
            return;
        }
        object2 = this.e;
        bl2 = object2.isPlaying();
        if (bl2) {
            this.t0((MotionEvent)object, bl);
        } else {
            boolean bl4;
            object = this.i0;
            if (object == null || (bl4 = ((com.transsion.player.longvideo.helper.c)object).b()) != bl3) {
                boolean bl5 = this.m1();
                if (bl5) {
                    this.y2();
                } else {
                    object = this.e;
                    object.play();
                }
                boolean bl6 = false;
                this.y = false;
                this.setPauseViewStatus(bl3);
                object = ox.c.a;
                ((ox.c)object).a();
            }
        }
    }

    public static /* synthetic */ Unit I(LongVodPlayerView longVodPlayerView, Float f9) {
        return LongVodPlayerView.f1(longVodPlayerView, f9);
    }

    private static final void I0(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.z1();
    }

    private final void I1() {
        boolean bl;
        this.A = bl = true;
        go.a a9 = this.K;
        if (a9 != null) {
            this.K1();
            com.transsion.player.ui.longvideo.a a10 = this.e;
            a10.stop();
            this.setDataSource(a9);
        }
    }

    static /* synthetic */ void I2(LongVodPlayerView longVodPlayerView, MotionEvent motionEvent, boolean bl, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            motionEvent = null;
        }
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        longVodPlayerView.H2(motionEvent, bl);
    }

    public static /* synthetic */ int J() {
        return LongVodPlayerView.V1();
    }

    private static final void J0(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.Q1();
        LongVodPlayerView.v2(longVodPlayerView, false, 1, null);
    }

    /*
     * Unable to fully structure code
     */
    private final void J1() {
        var1_1 = this.getContext();
        Intrinsics.f(var1_1, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        var1_1 = ((FragmentActivity)var1_1).getSupportFragmentManager().y0();
        var2_2 = "getFragments(...)";
        Intrinsics.g(var1_1, (String)var2_2);
        var1_1 = var1_1.iterator();
        while (var3_4 = var1_1.hasNext()) {
            var2_2 = (Fragment)var1_1.next();
            var4_5 = var2_2 instanceof BaseDialog;
            if (!var4_5) continue;
            ** try [egrp 0[TRYBLOCK] [0 : 71->74)] { 
lbl12:
            // 1 sources

            var2_2 = (BaseDialog)var2_2;
            var2_2.dismissAllowingStateLoss();
            var2_2 = Unit.a;
            try {
                Result.constructor-impl(var2_2);
            }
lbl22:
            // 4 sources

            catch (Throwable var2_3) {
                var2_2 = ResultKt.a(var2_3);
                Result.constructor-impl(var2_2);
            }
        }
    }

    private final void J2() {
        Object object = this.W;
        if (object != null) {
            ((com.transsion.postdetail.layer.local.c0)object).p();
        }
        if ((object = this.N) != null) {
            jg.c.g((View)object);
        }
        this.e.seekTo(0L);
        this.e.play();
    }

    public static /* synthetic */ void K(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.l2(longVodPlayerView, view);
    }

    private static final void K0(LongVodPlayerView object, View object2) {
        String string2;
        Object object3;
        object2 = ((View)object).getContext();
        boolean bl = object2 instanceof AppCompatActivity;
        String string3 = null;
        object2 = bl ? (AppCompatActivity)object2 : null;
        if (object2 != null) {
            object3 = new PlayerSettingDialog();
            object2 = ((FragmentActivity)object2).getSupportFragmentManager();
            Intrinsics.g(object2, "getSupportFragmentManager(...)");
            string2 = "PlayerSettingDialog";
            ((BaseDialog)object3).show((FragmentManager)object2, string2);
        }
        object2 = new LinkedHashMap();
        object3 = ((LongVodPlayerView)object).K;
        if (object3 != null) {
            object3 = ((go.a)object3).o();
        } else {
            bl = false;
            object3 = null;
        }
        string2 = "subject_id";
        object2.put(string2, object3);
        object3 = ((LongVodPlayerView)object).K;
        if (object3 != null) {
            object3 = ((go.a)object3).q();
        } else {
            bl = false;
            object3 = null;
        }
        string2 = "subject_ops";
        object2.put(string2, object3);
        object3 = ((LongVodPlayerView)object).K;
        if (object3 != null) {
            object3 = ((go.a)object3).q();
        } else {
            bl = false;
            object3 = null;
        }
        string2 = "ops";
        object2.put(string2, object3);
        object3 = ((LongVodPlayerView)object).K;
        if (object3 != null) {
            object3 = ((go.a)object3).p();
        } else {
            bl = false;
            object3 = null;
        }
        string2 = "subject_name";
        object2.put(string2, object3);
        object3 = ((LongVodPlayerView)object).K;
        if (object3 != null) {
            object3 = ((go.a)object3).t();
        } else {
            bl = false;
            object3 = null;
        }
        string2 = "title_name";
        object2.put(string2, object3);
        object3 = ((LongVodPlayerView)object).K;
        if (object3 != null && (object3 = ((go.a)object3).r()) != null) {
            string3 = ((Integer)object3).toString();
        }
        object2.put("subject_type", string3);
        object3 = "module_name";
        string3 = "video_setting";
        object2.put(object3, string3);
        object = ((LongVodPlayerView)object).j;
        if (object != null) {
            object3 = hj.i.a;
            ((hj.i)object3).p((String)object, (Map)object2);
        }
    }

    private final void K1() {
        View view = this.M;
        if (view != null) {
            jg.c.g(view);
        }
    }

    private final void K2(ScaleMode scaleMode, String string2) {
        this.e.setScaleMode(scaleMode);
        this.a.h.z.setText(string2);
    }

    public static /* synthetic */ void L(LongVodPlayerView longVodPlayerView, ScaleMode scaleMode, String string2) {
        LongVodPlayerView.Q0(longVodPlayerView, scaleMode, string2);
    }

    private static final void L0(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.U1();
    }

    private final void L1() {
        boolean bl;
        ViewParent viewParent = this.getParent();
        if (viewParent != null && (viewParent = (bl = (viewParent = this.getParent()) instanceof ViewGroup) ? (ViewGroup)viewParent : null) != null) {
            ((ViewGroup)viewParent).removeView(this);
        }
    }

    public static /* synthetic */ void M(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.E0(longVodPlayerView, view);
    }

    private static final void M0(LongVodPlayerView object, View object2) {
        object2 = hj.i.a;
        String string2 = ((LongVodPlayerView)object).j;
        if (string2 == null) {
            string2 = "";
        }
        Map map2 = ((LongVodPlayerView)object).getReportNextMap();
        ((hj.i)object2).p(string2, map2);
        object = ((LongVodPlayerView)object).c0;
        if (object != null) {
            object.a();
        }
    }

    private final void M1() {
        j1 j12 = this.S;
        if (j12 != null) {
            j12.d();
        }
    }

    public static /* synthetic */ void N(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.J0(longVodPlayerView, view);
    }

    private static final void N0(LongVodPlayerView longVodPlayerView, View object) {
        object = bo.c.a;
        String string2 = longVodPlayerView.j;
        String string3 = longVodPlayerView.u;
        Object object2 = longVodPlayerView.K;
        object2 = object2 != null ? ((go.a)object2).q() : null;
        ((bo.c)object).a(string2, string3, (String)object2, true);
        LongVodPlayerView.I2(longVodPlayerView, null, false, 3, null);
    }

    private final void N1() {
        Object object = this.a;
        Object object2 = ((ho.j)object).h.y;
        Object object3 = "tvPlayNext";
        Intrinsics.g(object2, (String)object3);
        int n8 = ((View)object2).getVisibility();
        if (n8 == 0) {
            object = ((ho.j)object).h.b();
            object2 = "getRoot(...)";
            Intrinsics.g(object, (String)object2);
            int n9 = ((View)object).getVisibility();
            if (n9 == 0) {
                object = hj.i.a;
                object2 = this.j;
                if (object2 == null) {
                    object2 = "";
                }
                object3 = this.getReportNextMap();
                ((hj.i)object).D((String)object2, (Map)object3);
            }
        }
    }

    public static /* synthetic */ void O(TextView textView, View view) {
        LongVodPlayerView.k2(textView, view);
    }

    private static final void O0(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.O1("forward");
        longVodPlayerView.l0(true, false);
        longVodPlayerView.hideBottomController(false);
    }

    private final void O1(String object) {
        hj.i i8 = hj.i.a;
        String string2 = this.j;
        if (string2 == null) {
            string2 = "";
        }
        Pair pair = new Pair("module_name", object);
        Object object2 = this.K;
        Pair[] pairArray = null;
        object2 = object2 != null ? ((go.a)object2).o() : null;
        Object object3 = "subject_id";
        object = new Pair(object3, object2);
        object2 = this.K;
        object2 = object2 != null ? ((go.a)object2).q() : null;
        object2 = TuplesKt.a("ops", object2);
        Object object4 = this.K;
        if (object4 != null && (object4 = ((go.a)object4).j()) != null && (object4 = (go.c)CollectionsKt.k0((List)object4)) != null) {
            pairArray = ((go.c)object4).c();
        }
        object3 = new Pair("resource_id", pairArray);
        pairArray = new Pair[]{pair, object, object2, object3};
        object = MapsKt.l(pairArray);
        i8.p(string2, (Map)object);
    }

    public static /* synthetic */ void P(LongVodPlayerView longVodPlayerView) {
        LongVodPlayerView.D1(longVodPlayerView);
    }

    private static final void P0(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.O1("backward");
        longVodPlayerView.hideBottomController(false);
        longVodPlayerView.l0(false, false);
    }

    private final void P1(go.a a9, go.c c9) {
        int n8;
        String string2;
        Object object;
        LongVodPlayerView longVodPlayerView = this;
        Object object2 = a9.d();
        if (object2 != null) {
            object2 = a9.d();
        } else {
            object = object2;
            string2 = c9.h();
            String string3 = c9.c();
            String string4 = a9.p();
            Long l8 = StringsKt.x(c9.g());
            char c10 = (char)-1;
            long l9 = 0L;
            long l10 = 0L;
            long l11 = 0L;
            long l12 = 0L;
            long l13 = 0L;
            long l14 = 0L;
            long l15 = 0L;
            int n9 = -64;
            int n10 = -1;
            String string5 = "";
            String string6 = "";
            object2 = new DownloadBean(string2, string3, string4, string5, l8, string6, null, null, null, null, l9, 0, 0, 0, l10, l11, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l12, 0, 0, null, null, l13, null, null, l14, 0, l15, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n9, n10, c10, null);
            object = a9.u();
            string2 = null;
            if (object != null) {
                object = ((UGCVideo)object).getUgcVideoId();
            } else {
                n8 = 0;
                object = null;
            }
            ((DownloadBean)object2).setUgcVideoId((String)object);
            object = a9.u();
            if (object != null && (object = ((UGCVideo)object).getBelongToCollection()) != null) {
                object = ((UGCVideoBelongToCollection)object).getCollectionId();
            } else {
                n8 = 0;
                object = null;
            }
            ((DownloadBean)object2).setUgcVideoCollectionId((String)object);
            object = a9.u();
            if (object != null) {
                object = ((UGCVideo)object).getTitle();
            } else {
                n8 = 0;
                object = null;
            }
            ((DownloadBean)object2).setUgcVideoName((String)object);
            object = a9.u();
            if (object != null && (object = ((UGCVideo)object).getBelongToCollection()) != null) {
                object = ((UGCVideoBelongToCollection)object).getCollectionName();
            } else {
                n8 = 0;
                object = null;
            }
            ((DownloadBean)object2).setUgcVideoCollectionName((String)object);
            object = a9.u();
            if (object != null && (object = ((UGCVideo)object).getBelongToCollection()) != null) {
                object = ((UGCVideoBelongToCollection)object).getPosition();
            } else {
                n8 = 0;
                object = null;
            }
            ((DownloadBean)object2).setUgcVideoPosition((Integer)object);
            object = a9.u();
            if (object != null) {
                string2 = ((UGCVideo)object).getCategory();
            }
            ((DownloadBean)object2).setUgcVideoType(string2);
            object = a9.o();
            ((DownloadBean)object2).setSubjectId((String)object);
            n8 = a9.e();
            ((DownloadBean)object2).setEp(n8);
            n8 = a9.l();
            ((DownloadBean)object2).setSe(n8);
            object = a9.q();
            ((DownloadBean)object2).setOps((String)object);
            object = c9.d();
            ((DownloadBean)object2).setSubtitleIdType((String)object);
        }
        object = longVodPlayerView.W;
        if (object != null) {
            ((com.transsion.postdetail.layer.local.c0)object).a();
        }
        if ((object = longVodPlayerView.W) != null) {
            string2 = a9.h();
            ((com.transsion.postdetail.layer.local.c0)object).A((DownloadBean)object2, string2);
        }
        if ((object2 = longVodPlayerView.W) != null) {
            object = a9.u();
            ((com.transsion.postdetail.layer.local.c0)object2).Q((UGCVideo)object);
        }
        if ((object2 = a9.v()) == (object = PlayMimeType.DASH)) {
            object2 = longVodPlayerView.W;
            if (object2 != null) {
                object = "3";
                ((com.transsion.postdetail.layer.local.c0)object2).K((String)object);
            }
        } else {
            object2 = a9.v();
            if (object2 == (object = PlayMimeType.HLS)) {
                object2 = longVodPlayerView.W;
                if (object2 != null) {
                    n8 = a9.w();
                    object = n8 != 0 ? "5" : "6";
                    ((com.transsion.postdetail.layer.local.c0)object2).K((String)object);
                }
            } else {
                boolean bl = c9.j();
                if (bl) {
                    object2 = longVodPlayerView.W;
                    if (object2 != null) {
                        object = "4";
                        ((com.transsion.postdetail.layer.local.c0)object2).K((String)object);
                    }
                } else {
                    object2 = longVodPlayerView.W;
                    if (object2 != null) {
                        object = "0";
                        ((com.transsion.postdetail.layer.local.c0)object2).K((String)object);
                    }
                }
            }
        }
    }

    public static /* synthetic */ void Q(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.S0(longVodPlayerView, view);
    }

    private static final void Q0(LongVodPlayerView longVodPlayerView, ScaleMode scaleMode, String string2) {
        Intrinsics.h((Object)scaleMode, "scaleMode");
        Intrinsics.h(string2, "scaleModeName");
        longVodPlayerView.K2(scaleMode, string2);
    }

    private final void Q1() {
        hj.i i8 = hj.i.a;
        String string2 = this.j;
        if (string2 == null) {
            string2 = "";
        }
        HashMap hashMap = this.getTvProReportMap();
        ClickType clickType = ClickType.FEATURE;
        i8.q(string2, hashMap, clickType);
    }

    public static /* synthetic */ void R(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.O0(longVodPlayerView, view);
    }

    private static final void R0(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.a.h.n.performClick();
    }

    private final void R1() {
        Object object = this.a.j.b();
        Object object2 = "getRoot(...)";
        Intrinsics.g(object, (String)object2);
        int n8 = ((View)object).getVisibility();
        if (n8 == 0) {
            object = this.a.j.e;
            object2 = "tvPro";
            Intrinsics.g(object, (String)object2);
            n8 = ((View)object).getVisibility();
            if (n8 == 0) {
                object2 = this.I0;
                object = this.getTvProModuleName();
                boolean bl = object2.add(object);
                if (!bl) {
                    return;
                }
                object2 = hj.i.a;
                String string2 = this.j;
                if (string2 == null) {
                    string2 = "";
                }
                object = TuplesKt.a("module_name", object);
                Object object3 = TuplesKt.a("type", "button");
                int n9 = 2;
                Pair[] pairArray = new Pair[n9];
                pairArray[0] = object;
                n8 = 1;
                pairArray[n8] = object3;
                object = MapsKt.j(pairArray);
                object3 = BrowseType.FEATURE;
                ((hj.i)object2).E(string2, (Map)object, (BrowseType)((Object)object3));
            }
        }
    }

    public static /* synthetic */ void S(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.K0(longVodPlayerView, view);
    }

    private static final void S0(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.j0();
    }

    private final void S1() {
        Runnable runnable2;
        this.t0 = null;
        Object object = this.W;
        if (object != null) {
            runnable2 = null;
            ((com.transsion.postdetail.layer.local.c0)object).M(false);
        }
        object = this.s0;
        runnable2 = this.R0;
        ((Handler)object).removeCallbacks(runnable2);
    }

    public static /* synthetic */ Unit T(LongVodPlayerView longVodPlayerView) {
        return LongVodPlayerView.i0(longVodPlayerView);
    }

    private static final void T0(LongVodPlayerView object, View view) {
        int n8;
        Object object2;
        boolean bl = true;
        boolean bl2 = view.isSelected() ^ bl;
        view.setSelected(bl2);
        bl2 = view.isSelected();
        String string2 = "null cannot be cast to non-null type android.app.Activity";
        if (bl2) {
            object2 = ((View)object).getContext();
            Intrinsics.f(object2, string2);
            object2 = (Activity)object2;
            n8 = 11;
            ((Activity)object2).setRequestedOrientation(n8);
            ((LongVodPlayerView)object).hideBottomController(bl);
            Intrinsics.e(view);
            jg.c.k(view);
        } else {
            object2 = ((View)object).getContext();
            Intrinsics.f(object2, string2);
            object2 = (Activity)object2;
            n8 = 6;
            ((Activity)object2).setRequestedOrientation(n8);
            ((LongVodPlayerView)object).f2(bl);
        }
        object2 = hj.i.a;
        string2 = ((LongVodPlayerView)object).j;
        Object object3 = "";
        if (string2 == null) {
            string2 = object3;
        }
        Pair pair = new Pair("module_name", "lock");
        Object object4 = ((LongVodPlayerView)object).K;
        object4 = object4 != null ? ((go.a)object4).q() : null;
        Pair pair2 = new Pair("ops", object4);
        Object object5 = ((LongVodPlayerView)object).K;
        if (object5 != null && (object5 = object5.o()) != null) {
            object3 = object5;
        }
        object5 = "subject_id";
        object4 = new Pair(object5, object3);
        int n9 = view.isSelected();
        object5 = n9 != 0 ? "1" : "0";
        object3 = new Pair("type", object5);
        n9 = 4;
        object5 = new Pair[n9];
        object5[0] = pair;
        object5[bl] = pair2;
        object5[2] = object4;
        int n10 = 3;
        object5[n10] = object3;
        object3 = MapsKt.m(object5);
        ((hj.i)object2).p(string2, (Map)object3);
        object2 = ((LongVodPlayerView)object).W;
        if (object2 != null) {
            n8 = view.isSelected() ? 1 : 0;
            ((com.transsion.postdetail.layer.local.c0)object2).F(n8 != 0);
        }
        object2 = ((LongVodPlayerView)object).e;
        n8 = view.isSelected();
        object2.enableGesture(bl ^= n8);
        bl = ((LongVodPlayerView)object).getPkStyle();
        if (bl) {
            AppCompatTextView appCompatTextView = ((LongVodPlayerView)object).a.h.l;
            int n11 = view.isSelected();
            if (n11 != 0) {
                object = ((View)object).getContext();
                n11 = com.transsion.baseui.R$string.play_tap_unlock;
                object = ((Context)object).getString(n11);
            } else {
                object = ((View)object).getContext();
                n11 = com.transsion.baseui.R$string.play_tap_lock;
                object = ((Context)object).getString(n11);
            }
            appCompatTextView.setText((CharSequence)object);
        }
    }

    private final void T1() {
        boolean bl = this.F;
        if (!bl) {
            return;
        }
        a$a a$a = lg.a.a;
        String string2 = "player resetPlayer";
        boolean bl2 = true;
        a$a.c(TAG, string2, bl2);
        bl = false;
        a$a = null;
        this.A = false;
        this.p0 = bl2;
        com.transsion.player.longvideo.helper.j j8 = this.e0;
        if (j8 != null) {
            j8.c();
        }
        this.e.reset();
        this.setPauseViewStatus(false);
    }

    public static /* synthetic */ void U(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.U0(longVodPlayerView, view);
    }

    private static final void U0(LongVodPlayerView object, View object2) {
        object = ((LongVodPlayerView)object).c0;
        if (object != null) {
            object2 = FloatActionType.ICON;
            object.c((FloatActionType)((Object)object2));
        }
    }

    private final void U1() {
        LongVdPlayerConfigDialog longVdPlayerConfigDialog = new LongVdPlayerConfigDialog();
        String string2 = this.j;
        LongVodPlayerConfigType longVodPlayerConfigType = LongVodPlayerConfigType.BITRATE;
        List list2 = this.q0;
        go.a a9 = this.K;
        Object object = longVdPlayerConfigDialog;
        longVdPlayerConfigDialog.G0(string2, longVodPlayerConfigType, list2, a9, this);
        object = this.getContext();
        longVdPlayerConfigDialog.k0((Context)object, "LongVdPlayerConfigDialog");
    }

    public static /* synthetic */ Unit V(LongVodPlayerView longVodPlayerView, DubsInfo dubsInfo) {
        return LongVodPlayerView.b1(longVodPlayerView, dubsInfo);
    }

    private final void V0(go.a object, go.c c9) {
        Object object2 = c9.e();
        int n8 = object2.length();
        if (n8 == 0) {
            return;
        }
        Object object3 = lg.a.a;
        object2 = c9.e();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("initMp4Resolution, resolution = ");
        charSequence.append((String)object2);
        CharSequence charSequence2 = charSequence.toString();
        int n9 = 4;
        charSequence = TAG;
        a$a.f((a$a)object3, (String)charSequence, (String)charSequence2, false, n9, null);
        object2 = this.W;
        object3 = "P";
        if (object2 != null) {
            charSequence = c9.e();
            charSequence2 = new StringBuilder();
            ((StringBuilder)charSequence2).append((String)charSequence);
            ((StringBuilder)charSequence2).append((String)object3);
            charSequence = ((StringBuilder)charSequence2).toString();
            ((com.transsion.postdetail.layer.local.c0)object2).L((String)charSequence);
        }
        object2 = this.a.h.u;
        charSequence = c9.e();
        charSequence2 = new StringBuilder();
        ((StringBuilder)charSequence2).append((String)charSequence);
        ((StringBuilder)charSequence2).append((String)object3);
        object3 = ((StringBuilder)charSequence2).toString();
        ((TextView)object2).setText((CharSequence)object3);
        this.q0.clear();
        object2 = this.q0;
        object3 = this.f0;
        object = ((go.a)object).j();
        object = ((com.transsion.player.longvideo.helper.w)object3).e(c9, (List)object);
        object2.addAll(object);
    }

    private static final int V1() {
        return com.blankj.utilcode.util.a0.a(298.0f);
    }

    public static /* synthetic */ long W() {
        return LongVodPlayerView.E1();
    }

    private final void W0(String string2, go.a a9) {
        int n8;
        int n9;
        a$a a$a;
        int n10;
        Object object;
        com.transsion.player.orplayer.g g9;
        String[] stringArray;
        Object object2;
        Object object3;
        int n11;
        Object object4;
        Object object5;
        Object object6;
        LongVodPlayerView longVodPlayerView;
        block12: {
            block13: {
                block10: {
                    long l8;
                    int n12;
                    block11: {
                        bo.d d9;
                        longVodPlayerView = this;
                        object6 = string2;
                        object5 = this.V;
                        if (object5 != null) {
                            return;
                        }
                        object4 = d9;
                        int n13 = 130559;
                        n11 = 0;
                        int n14 = 0;
                        object3 = null;
                        object2 = null;
                        stringArray = null;
                        long l9 = 0L;
                        int n15 = 512;
                        g9 = null;
                        d9 = new bo.d(null, false, 0, 0, 0, 0, 0, 0, l9, n15, 0, false, false, false, false, false, null, n13, null);
                        object4 = com.transsion.baselib.helper.d.a;
                        float f9 = ((com.transsion.baselib.helper.d)object4).d();
                        object = ((com.transsion.baselib.helper.d)object4).c();
                        n12 = 10;
                        n10 = 0;
                        object4 = object5;
                        Object object7 = d9;
                        object5 = new bo.a(d9, null, false, false, f9, (ScaleMode)((Object)object), n12, null);
                        object7 = this.getContext();
                        Object object8 = "getContext(...)";
                        Intrinsics.g(object7, object8);
                        boolean bl = ((bo.a)object5).c();
                        object8 = bl ? RenderType.SURFACE_VIEW : RenderType.TEXTURE_VIEW;
                        longVodPlayerView.V = object4 = new ORPlayerView((Context)object7, (RenderType)((Object)object8));
                        object4 = (go.c)CollectionsKt.k0(a9.j());
                        object7 = null;
                        bl = false;
                        object8 = null;
                        n11 = 1;
                        if (object4 == null || (object4 = ((go.c)object4).h()) == null) break block10;
                        a$a = lg.a.a;
                        n14 = ak.k.k((String)object4).hashCode();
                        object2 = new StringBuilder();
                        ((StringBuilder)object2).append("initPayer, id\uff1a");
                        ((StringBuilder)object2).append(n14);
                        ((StringBuilder)object2).append(",");
                        object = ((StringBuilder)object2).toString();
                        n10 = 4;
                        n9 = 0;
                        object2 = TAG;
                        n12 = 0;
                        stringArray = null;
                        object3 = a$a;
                        a$a.f(a$a, (String)object2, (String)object, false, n10, null);
                        n14 = this.k1() ? 1 : 0;
                        if (n14 == 0) break block10;
                        MusicFloatManager$a musicFloatManager$a = MusicFloatManager.h;
                        g9 = musicFloatManager$a.b().s();
                        object3 = longVodPlayerView.J;
                        if (object3 != null) {
                            object2 = musicFloatManager$a.b().w();
                            object2.add(object3);
                        }
                        object3 = musicFloatManager$a.b().r();
                        object2 = new StringBuilder();
                        ((StringBuilder)object2).append("music  mediaSourceId:");
                        ((StringBuilder)object2).append((String)object3);
                        object = ((StringBuilder)object2).toString();
                        n10 = 4;
                        n9 = 0;
                        object2 = TAG;
                        n12 = 0;
                        stringArray = null;
                        object3 = a$a;
                        a$a.f(a$a, (String)object2, (String)object, false, n10, null);
                        object3 = musicFloatManager$a.b().r();
                        object4 = String.valueOf(ak.k.k((String)object4).hashCode());
                        n8 = Intrinsics.c(object3, object4) ? 1 : 0;
                        if (n8 == 0) break block11;
                        n10 = 4;
                        n9 = 0;
                        object2 = TAG;
                        object = "music \u662f\u540c\u4e00\u4e2a\u97f3\u4e50";
                        n12 = 0;
                        stringArray = null;
                        object3 = a$a;
                        a$a.f(a$a, (String)object2, (String)object, false, n10, null);
                        n8 = 0;
                        object4 = null;
                        break block12;
                    }
                    n10 = 4;
                    n9 = 0;
                    object2 = TAG;
                    object = "music \u662f\u4e0d\u540c\u7684\u97f3\u4e50";
                    n12 = 0;
                    stringArray = null;
                    object3 = a$a;
                    a$a.f(a$a, (String)object2, (String)object, false, n10, null);
                    if (g9 != null) {
                        g9.stop();
                    }
                    if (g9 != null) {
                        g9.reset();
                    }
                    longVodPlayerView.s = l8 = 0L;
                    break block13;
                }
                g9 = null;
            }
            n8 = n11;
        }
        object3 = com.transsion.videofloat.manager.a0.a;
        object2 = object6 == null ? "" : object6;
        object3 = ((com.transsion.videofloat.manager.a0)object3).b((String)object2);
        if (object3 == null && n8 != 0) {
            n8 = n11;
        } else {
            n8 = 0;
            object4 = null;
        }
        longVodPlayerView.F = n8;
        object2 = lg.a.a;
        object = new StringBuilder();
        stringArray = "initPayer, tag:";
        ((StringBuilder)object).append((String)stringArray);
        ((StringBuilder)object).append((String)object6);
        ((StringBuilder)object).append(", isNewPlayer:");
        ((StringBuilder)object).append(n8 != 0);
        object6 = ((StringBuilder)object).toString();
        object4 = TAG;
        ((a$a)object2).c((String)object4, (String)object6, n11 != 0);
        object6 = "orLongVodPlayerBg";
        if (g9 != null) {
            n9 = 4;
            a$a = null;
            object = TAG;
            stringArray = "initPayer, \u97f3\u4e50\u64ad\u653e\u5668\u590d\u7528";
            n10 = 0;
            a$a.f((a$a)object2, (String)object, (String)stringArray, false, n9, null);
            object4 = longVodPlayerView.e;
            object3 = longVodPlayerView.V;
            Intrinsics.e(object3);
            object4.setExistPlayer((bo.a)object5, g9, (ORPlayerView)object3);
            object5 = longVodPlayerView.a.l;
            Intrinsics.g(object5, (String)object6);
            jg.c.g((View)object5);
            object6 = longVodPlayerView.e;
            object6.play();
        } else if (object3 != null) {
            stringArray = new String[]{"initPayer, float\u64ad\u653e\u5668\u590d\u7528"};
            n9 = 4;
            a$a = null;
            object = TAG;
            n10 = 0;
            a$a.r((a$a)object2, (String)object, stringArray, false, n9, null);
            object4 = longVodPlayerView.a.l;
            Intrinsics.g(object4, (String)object6);
            jg.c.g((View)object4);
            longVodPlayerView.k = n11;
            object6 = longVodPlayerView.e;
            object4 = longVodPlayerView.V;
            Intrinsics.e(object4);
            object6.setExistPlayer((bo.a)object5, (com.transsion.player.orplayer.g)object3, (ORPlayerView)object4);
        } else {
            object6 = longVodPlayerView.e;
            object4 = longVodPlayerView.V;
            Intrinsics.e(object4);
            object6.initLongVodPlayer((bo.a)object5, (ORPlayerView)object4);
        }
        b$b.a(ox.b.a.c(), false, n11, null);
        object6 = longVodPlayerView.e;
        object5 = longVodPlayerView.N0;
        object6.addPlayerListener((com.transsion.player.orplayer.f)object5);
    }

    private static final void W1(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.x0();
    }

    public static /* synthetic */ void X(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.R0(longVodPlayerView, view);
    }

    private final void X0() {
        SecondariesSeekBar secondariesSeekBar = this.a.h.t;
        Intrinsics.g(secondariesSeekBar, "seekBarLand");
        this.Y0(secondariesSeekBar);
        secondariesSeekBar = this.a.i.n;
        Intrinsics.g(secondariesSeekBar, "seekBarMiddle");
        this.Y0(secondariesSeekBar);
    }

    private final FragmentActivity X1() {
        Context context = this.getContext();
        boolean bl = context instanceof FragmentActivity;
        Context context2 = null;
        context = bl ? (FragmentActivity)context : null;
        if (context != null && !(bl = ((Activity)context).isDestroyed()) && !(bl = ((Activity)context).isFinishing())) {
            context2 = context;
        }
        return context2;
    }

    public static /* synthetic */ ScreenRotationHelper Y(LongVodPlayerView longVodPlayerView) {
        return LongVodPlayerView.Z1(longVodPlayerView);
    }

    private final void Y0(SecondariesSeekBar secondariesSeekBar) {
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        LongVodPlayerView$f longVodPlayerView$f = new LongVodPlayerView$f(this, ref$LongRef);
        secondariesSeekBar.setOnSeekBarChangeListener(longVodPlayerView$f);
    }

    private final void Y1() {
        kotlinx.coroutines.n0 n02 = this.w0;
        LongVodPlayerView$saveUGCVideoHistory$1 longVodPlayerView$saveUGCVideoHistory$1 = new LongVodPlayerView$saveUGCVideoHistory$1(this, null);
        kotlinx.coroutines.i.d(n02, null, null, longVodPlayerView$saveUGCVideoHistory$1, 3, null);
    }

    public static /* synthetic */ com.transsion.postdetail.ui.dialog.o Z(LongVodPlayerView longVodPlayerView) {
        return LongVodPlayerView.x2(longVodPlayerView);
    }

    private final void Z0() {
        Object object;
        int n8;
        int n9;
        Object object2 = this.K;
        int n10 = 1;
        if (object2 != null && (n9 = ((go.a)object2).w()) == n10) {
            return;
        }
        this.o0 = object2 = this.e.getCurrentVideoFormat();
        if (object2 != null && (n8 = ((mo.b)object2).c()) > 0) {
            object = this.f0;
            n9 = ((mo.b)object2).c();
            object2 = String.valueOf(n9);
            ((com.transsion.player.longvideo.helper.w)object).f((String)object2);
        }
        Object object3 = lg.a.a;
        object2 = this.o0;
        object = new StringBuilder();
        ((StringBuilder)object).append("onPrepareInitBitrate, curVideoFormat = ");
        ((StringBuilder)object).append(object2);
        CharSequence charSequence = ((StringBuilder)object).toString();
        int n11 = 4;
        String string2 = null;
        Object object4 = TAG;
        int n12 = 0;
        Object object5 = null;
        a$a.f((a$a)object3, (String)object4, (String)charSequence, false, n11, null);
        object2 = this.o0;
        n8 = 0;
        object = null;
        if (object2 != null && (n9 = (int)((object2 = (Collection)this.q0).isEmpty() ? 1 : 0)) == 0) {
            Object object6;
            int n13;
            int n14;
            object2 = this.n0;
            object3 = "P";
            if (object2 != null) {
                object2 = ((mo.d)object2).b();
                n14 = ((mo.b[])object2).length;
                charSequence = null;
                for (n13 = 0; n13 < n14; ++n13) {
                    object5 = object2[n13];
                    object6 = this.o0;
                    if (object6 != null) {
                        object6 = ((mo.b)object6).d();
                    } else {
                        n11 = 0;
                        object6 = null;
                    }
                    string2 = ((mo.b)object5).d();
                    n11 = Intrinsics.c(object6, string2) ? 1 : 0;
                    if (n11 == 0) continue;
                    object2 = this.a.h.u;
                    n14 = ((mo.b)object5).c();
                    charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append(n14);
                    ((StringBuilder)charSequence).append((String)object3);
                    object4 = ((StringBuilder)charSequence).toString();
                    ((TextView)object2).setText((CharSequence)object4);
                    object2 = this.W;
                    if (object2 == null) break;
                    n14 = ((mo.b)object5).c();
                    charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append(n14);
                    ((StringBuilder)charSequence).append((String)object3);
                    object4 = ((StringBuilder)charSequence).toString();
                    ((com.transsion.postdetail.layer.local.c0)object2).L((String)object4);
                    break;
                }
            }
            object2 = ((Iterable)this.q0).iterator();
            while ((n14 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object4 = (go.b)object2.next();
                charSequence = ((go.b)object4).d();
                object5 = this.o0;
                Intrinsics.e(object5);
                n12 = ((mo.b)object5).c();
                object6 = new StringBuilder();
                ((StringBuilder)object6).append(n12);
                ((StringBuilder)object6).append((String)object3);
                object5 = ((StringBuilder)object6).toString();
                n13 = Intrinsics.c(charSequence, object5) ? 1 : 0;
                if (n13 == 0) continue;
                ((go.b)object4).f(n10 != 0);
            }
        }
        object2 = ok.c.a;
        String string3 = this.getClassTag();
        object3 = this.o0;
        if (object3 != null) {
            n8 = ((mo.b)object3).c();
            object = n8;
        }
        object3 = new StringBuilder();
        ((StringBuilder)object3).append(string3);
        ((StringBuilder)object3).append(" --> initStreamResolution() --> \u6d41\u5a92\u4f53\u5f00\u59cb\u64ad\u653e --> curVideoFormat.height = ");
        ((StringBuilder)object3).append(object);
        string3 = ((StringBuilder)object3).toString();
        ((ok.c)object2).a(string3);
    }

    private static final ScreenRotationHelper Z1(LongVodPlayerView longVodPlayerView) {
        Context context = longVodPlayerView.getContext();
        Intrinsics.g(context, "getContext(...)");
        LongVodPlayerView$screenHelper$2$1 longVodPlayerView$screenHelper$2$1 = new LongVodPlayerView$screenHelper$2$1(longVodPlayerView);
        LongVodPlayerView$screenHelper$2$2 longVodPlayerView$screenHelper$2$2 = new LongVodPlayerView$screenHelper$2$2(longVodPlayerView);
        ScreenRotationHelper screenRotationHelper = new ScreenRotationHelper(context, longVodPlayerView$screenHelper$2$1, longVodPlayerView$screenHelper$2$2);
        return screenRotationHelper;
    }

    public static /* synthetic */ void a0(LongVodPlayerView longVodPlayerView) {
        LongVodPlayerView.b2(longVodPlayerView);
    }

    private final void a1(ViewGroup view) {
        LongVodSubtitleHelper longVodSubtitleHelper;
        float f9;
        boolean bl = this.n1();
        if (!bl) {
            view = this.a.h.h;
            Intrinsics.g(view, "groupControlPk");
            jg.c.g(view);
            return;
        }
        ho.j j8 = this.a;
        String string2 = this.j;
        Object object = this.y0;
        if (object == null) {
            Intrinsics.z("dubs");
            f9 = 0.0f;
            object = null;
        }
        List list2 = object;
        LongVodPlayerView$g longVodPlayerView$g = new LongVodPlayerView$g(this);
        m0 m02 = new m0(this);
        object = longVodSubtitleHelper;
        longVodSubtitleHelper = new LongVodSubtitleHelper(j8, string2, list2, longVodPlayerView$g, m02, false, 32, null);
        f9 = com.transsion.baselib.helper.d.a.d();
        longVodSubtitleHelper.j0(f9);
        longVodSubtitleHelper.f0((ViewGroup)view);
        this.d0 = longVodSubtitleHelper;
    }

    private final void a2(boolean bl, LongVodUiType longVodUiType) {
        float f9;
        int n8;
        Object object;
        Object object2;
        Object object3 = LongVodUiType.LAND;
        int n9 = 8;
        int n10 = 0;
        Object object4 = null;
        if (longVodUiType == object3) {
            object3 = this.a.j.f;
            ((View)object3).setVisibility(0);
        } else {
            object3 = this.a.j.f;
            ((View)object3).setVisibility(n9);
        }
        int n11 = this.k1();
        if (n11 != 0) {
            object3 = this.a.j.f;
            ((View)object3).setVisibility(n9);
        }
        this.c1();
        object3 = this.g0;
        if (object3 != null) {
            ((com.transsion.player.longvideo.helper.g)object3).h(longVodUiType);
        }
        if ((object3 = this.d0) != null) {
            ((LongVodSubtitleHelper)object3).W(longVodUiType);
        }
        if ((object3 = this.i0) != null) {
            ((com.transsion.player.longvideo.helper.c)object3).c(longVodUiType);
        }
        this.d2();
        object3 = this.W;
        if (object3 != null) {
            object2 = LongVodUiType.MIDDLE;
            object2 = longVodUiType == object2 ? LocalUiType.MIDDLE : LocalUiType.LAND;
            ((com.transsion.postdetail.layer.local.c0)object3).l((LocalUiType)((Object)object2));
        }
        object3 = this.a.g.getLayoutParams();
        object2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
        Intrinsics.f(object3, (String)object2);
        object3 = (ConstraintLayout$b)object3;
        Object object5 = this.getOrientationEventListener();
        String string2 = "null cannot be cast to non-null type android.app.Activity";
        if (object5 != null) {
            object = this.getContext();
            Intrinsics.f(object, string2);
            object = (Activity)object;
            n8 = ((com.transsion.postdetail.util.o)object5).b((Activity)object);
            int n12 = ((com.transsion.postdetail.util.o)object5).a();
            if (n12 != n8) {
                ((com.transsion.postdetail.util.o)object5).c(n8);
            }
        }
        object5 = this.a.q.getLayoutParams();
        Intrinsics.f(object5, (String)object2);
        object5 = (ConstraintLayout$b)object5;
        int n13 = -1;
        if (bl) {
            ((ConstraintLayout$b)object3).l = 0;
            ((ConstraintLayout$b)object3).I = object = "0";
            ((ConstraintLayout$b)object5).i = n13;
            f9 = 1.12E-43f;
            ((ViewGroup.MarginLayoutParams)object5).bottomMargin = n11 = dk.a.b(80);
        } else {
            ((ConstraintLayout$b)object3).I = object = "h,16:9";
            ((ConstraintLayout$b)object3).l = n13;
            ((ConstraintLayout$b)object5).i = n11 = this.a.g.getId();
            ((ViewGroup.MarginLayoutParams)object5).bottomMargin = 0;
            object3 = this.a.h.l;
            ((View)object3).setSelected(false);
        }
        object3 = this.a.h.b();
        object5 = "getRoot(...)";
        Intrinsics.g(object3, (String)object5);
        if (bl) {
            n8 = 0;
            object = null;
        } else {
            n8 = n9;
        }
        ((View)object3).setVisibility(n8);
        object3 = this.a.i.b();
        Intrinsics.g(object3, (String)object5);
        if (bl) {
            n10 = n9;
        }
        ((View)object3).setVisibility(n10);
        f9 = this.getRotation();
        object4 = new StringBuilder();
        ((StringBuilder)object4).append("screenUIChange  fullScreen:");
        ((StringBuilder)object4).append(bl);
        object5 = "  rotation:";
        ((StringBuilder)object4).append((String)object5);
        ((StringBuilder)object4).append(f9);
        object3 = ((StringBuilder)object4).toString();
        object4 = TAG;
        Log.e((String)object4, (String)object3);
        if (bl) {
            object3 = this.f;
            if (object3 == null) {
                object3 = this.getParent();
                n10 = object3 instanceof ViewGroup;
                if (n10 != 0) {
                    object3 = (ViewGroup)object3;
                } else {
                    n11 = 0;
                    f9 = 0.0f;
                    object3 = null;
                }
                this.f = object3;
            }
            if ((object3 = this.O) != null) {
                Intrinsics.e(object3);
            } else {
                object3 = this.getContext();
                Intrinsics.f(object3, string2);
                object3 = (Activity)object3;
                n10 = 0x1020002;
                object3 = (ViewGroup)((Activity)object3).findViewById(n10);
            }
            this.L1();
            object4 = new FrameLayout.LayoutParams(n13, n13);
            ((ViewGroup)object3).addView((View)this, (ViewGroup.LayoutParams)object4);
        } else {
            object3 = this.f;
            if (object3 != null) {
                this.L1();
                ((ViewGroup)object3).addView(this);
            }
        }
        n11 = this.n2() ? 1 : 0;
        if (n11 != 0 && (object3 = this.h0) != null) {
            ((com.transsion.player.longvideo.helper.u)object3).C(bl);
        }
        Object object6 = this.a.d;
        ((View)object6).setVisibility(n9);
        bl = this.E0;
        object3 = this.C0;
        if (object3 != null) {
            ho.j j8 = this.a;
            ((PlaybackInterceptionManager)object3).M(longVodUiType, j8);
        }
        if (bl) {
            object6 = new q0(this);
            this.post((Runnable)object6);
        }
    }

    public static final /* synthetic */ void access$autoScreenRotation(LongVodPlayerView longVodPlayerView, boolean bl) {
        longVodPlayerView.d0(bl);
    }

    public static final /* synthetic */ void access$bottomControllerVisibility(LongVodPlayerView longVodPlayerView, boolean bl, boolean bl2) {
        longVodPlayerView.e0(bl, bl2);
    }

    public static final /* synthetic */ void access$endLongPress(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.k0();
    }

    public static final /* synthetic */ void access$fullScreenClick(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.n0();
    }

    public static final /* synthetic */ com.transsion.player.longvideo.helper.c access$getAdHelper$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.i0;
    }

    public static final /* synthetic */ LongVodPlayerView$c access$getBandwidthRedundancyListener$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.M0;
    }

    public static final /* synthetic */ String access$getClassTag(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.getClassTag();
    }

    public static final /* synthetic */ a access$getConfigViewModel(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.getConfigViewModel();
    }

    public static final /* synthetic */ go.a access$getCurBean$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.K;
    }

    public static final /* synthetic */ go.c access$getCurPlayStream$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.L;
    }

    public static final /* synthetic */ LongVodUiType access$getCurUiType$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.n;
    }

    public static final /* synthetic */ Handler access$getHandler$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.P;
    }

    public static final /* synthetic */ com.transsion.player.longvideo.helper.u access$getMobileDataHelper$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.h0;
    }

    public static final /* synthetic */ String access$getPageName$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.j;
    }

    public static final /* synthetic */ LongVodPageType access$getPageType$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.g;
    }

    public static final /* synthetic */ long access$getPlayProgress$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.s;
    }

    public static final /* synthetic */ Handler access$getPlayTimeoutHandler$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.s0;
    }

    public static final /* synthetic */ Runnable access$getPlayTimeoutRunnable$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.R0;
    }

    public static final /* synthetic */ long access$getPlayTimeoutStream(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.getPlayTimeoutStream();
    }

    public static final /* synthetic */ PlaybackInterceptionManager access$getPlaybackInterceptionManager$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.C0;
    }

    public static final /* synthetic */ a$b access$getPlayerCallback$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.c0;
    }

    public static final /* synthetic */ com.transsion.player.ui.longvideo.a access$getPlayerControl$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.e;
    }

    public static final /* synthetic */ View access$getReplayLayout$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.N;
    }

    public static final /* synthetic */ com.transsion.player.longvideo.helper.w access$getResolutionHelper$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.f0;
    }

    public static final /* synthetic */ List access$getResolutionList$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.q0;
    }

    public static final /* synthetic */ Runnable access$getRunnable$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.P0;
    }

    public static final /* synthetic */ int access$getScreenHeight$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.d;
    }

    public static final /* synthetic */ int access$getScreenWidth$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.c;
    }

    public static final /* synthetic */ com.transsion.player.longvideo.helper.j access$getSpaceHelper$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.e0;
    }

    public static final /* synthetic */ String access$getSubSelectId$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.u;
    }

    public static final /* synthetic */ LongVodSubtitleHelper access$getSubtitleHelper$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.d0;
    }

    public static final /* synthetic */ long access$getTotalDuration$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.r;
    }

    public static final /* synthetic */ UGCVideoDetailPlayDao access$getUgcVideoDetailPlayDao(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.getUgcVideoDetailPlayDao();
    }

    public static final /* synthetic */ VideoDetailPlayDao access$getVideoDetailPlayDao(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.getVideoDetailPlayDao();
    }

    public static final /* synthetic */ com.transsion.postdetail.layer.local.c0 access$getVideoDot$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.W;
    }

    public static final /* synthetic */ ho.j access$getViewBinding$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.a;
    }

    public static final /* synthetic */ void access$handleMobileDataPause(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.r0();
    }

    public static final /* synthetic */ void access$hideCoverBg(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.w0();
    }

    public static final /* synthetic */ void access$initMp4Resolution(LongVodPlayerView longVodPlayerView, go.a a9, go.c c9) {
        longVodPlayerView.V0(a9, c9);
    }

    public static final /* synthetic */ void access$initStreamResolution(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.Z0();
    }

    public static final /* synthetic */ boolean access$isAdShowing$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.z0;
    }

    public static final /* synthetic */ boolean access$isCloseAutoRotation(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.h1();
    }

    public static final /* synthetic */ boolean access$isErrorShown(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.j1();
    }

    public static final /* synthetic */ boolean access$isFirstSetTracks$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.p0;
    }

    public static final /* synthetic */ boolean access$isMobilePaused$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.B;
    }

    public static final /* synthetic */ boolean access$isMultipleResChangeResolution$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.E;
    }

    public static final /* synthetic */ boolean access$isMusic(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.k1();
    }

    public static final /* synthetic */ boolean access$isNewPlayer$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.F;
    }

    public static final /* synthetic */ boolean access$isPageResumed$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.C;
    }

    public static final /* synthetic */ boolean access$isPrepared$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.I;
    }

    public static final /* synthetic */ boolean access$isPreparedInterceptPlay$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.L0;
    }

    public static final /* synthetic */ boolean access$isPressedPause$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.y;
    }

    public static final /* synthetic */ boolean access$isRewardInterceptShowing$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.B0;
    }

    public static final /* synthetic */ boolean access$isRewardUnlock$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.A0;
    }

    public static final /* synthetic */ boolean access$isUGCAutoPauseShow(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.m1();
    }

    public static final /* synthetic */ boolean access$isUGCPauseShowing$p(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.m;
    }

    public static final /* synthetic */ void access$keepScreenOn(LongVodPlayerView longVodPlayerView, boolean bl) {
        longVodPlayerView.o1(bl);
    }

    public static final /* synthetic */ void access$longPressSpeed(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.r1();
    }

    public static final /* synthetic */ void access$onPrepare2PlayVideo(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.t1();
    }

    public static final /* synthetic */ void access$onSingleTapClick(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.x1();
    }

    public static final /* synthetic */ void access$removeError(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.K1();
    }

    public static final /* synthetic */ void access$reportSetData(LongVodPlayerView longVodPlayerView, go.a a9, go.c c9) {
        longVodPlayerView.P1(a9, c9);
    }

    public static final /* synthetic */ void access$resetPlayTimeout(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.S1();
    }

    public static final /* synthetic */ void access$setCurPlayStream$p(LongVodPlayerView longVodPlayerView, go.c c9) {
        longVodPlayerView.L = c9;
    }

    public static final /* synthetic */ void access$setDashVideoTracksGroup$p(LongVodPlayerView longVodPlayerView, mo.d d9) {
        longVodPlayerView.n0 = d9;
    }

    public static final /* synthetic */ void access$setFirstSetTracks$p(LongVodPlayerView longVodPlayerView, boolean bl) {
        longVodPlayerView.p0 = bl;
    }

    public static final /* synthetic */ void access$setFormUserSeek$p(LongVodPlayerView longVodPlayerView, boolean bl) {
        longVodPlayerView.z = bl;
    }

    public static final /* synthetic */ void access$setMobilePaused$p(LongVodPlayerView longVodPlayerView, boolean bl) {
        longVodPlayerView.B = bl;
    }

    public static final /* synthetic */ void access$setMultipleResChangeResolution$p(LongVodPlayerView longVodPlayerView, boolean bl) {
        longVodPlayerView.E = bl;
    }

    public static final /* synthetic */ void access$setNewPlayer$p(LongVodPlayerView longVodPlayerView, boolean bl) {
        longVodPlayerView.F = bl;
    }

    public static final /* synthetic */ void access$setPauseViewStatus(LongVodPlayerView longVodPlayerView, boolean bl) {
        longVodPlayerView.setPauseViewStatus(bl);
    }

    public static final /* synthetic */ void access$setPlayProgress$p(LongVodPlayerView longVodPlayerView, long l8) {
        longVodPlayerView.s = l8;
    }

    public static final /* synthetic */ void access$setPlayerDataSourceAdPrepare(LongVodPlayerView longVodPlayerView, go.c c9) {
        longVodPlayerView.setPlayerDataSourceAdPrepare(c9);
    }

    public static final /* synthetic */ void access$setPrepared$p(LongVodPlayerView longVodPlayerView, boolean bl) {
        longVodPlayerView.I = bl;
    }

    public static final /* synthetic */ void access$setPreparedInterceptPlay$p(LongVodPlayerView longVodPlayerView, boolean bl) {
        longVodPlayerView.L0 = bl;
    }

    public static final /* synthetic */ void access$setPressSeekProgress$p(LongVodPlayerView longVodPlayerView, long l8) {
        longVodPlayerView.t = l8;
    }

    public static final /* synthetic */ void access$setPressedPause$p(LongVodPlayerView longVodPlayerView, boolean bl) {
        longVodPlayerView.y = bl;
    }

    public static final /* synthetic */ void access$setRewardUnlock$p(LongVodPlayerView longVodPlayerView, boolean bl) {
        longVodPlayerView.A0 = bl;
    }

    public static final /* synthetic */ void access$setShowToolbarAlways$p(LongVodPlayerView longVodPlayerView, boolean bl) {
        longVodPlayerView.v = bl;
    }

    public static final /* synthetic */ void access$setSubSelectId$p(LongVodPlayerView longVodPlayerView, String string2) {
        longVodPlayerView.u = string2;
    }

    public static final /* synthetic */ void access$setTotalDuration$p(LongVodPlayerView longVodPlayerView, long l8) {
        longVodPlayerView.r = l8;
    }

    public static final /* synthetic */ void access$setUGCPauseShowing$p(LongVodPlayerView longVodPlayerView, boolean bl) {
        longVodPlayerView.m = bl;
    }

    public static final /* synthetic */ void access$setVideoDurationForAd(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.e2();
    }

    public static final /* synthetic */ void access$setVideoHeight$p(LongVodPlayerView longVodPlayerView, int n8) {
        longVodPlayerView.p = n8;
    }

    public static final /* synthetic */ void access$setVideoWidth$p(LongVodPlayerView longVodPlayerView, int n8) {
        longVodPlayerView.q = n8;
    }

    public static final /* synthetic */ void access$showBottomController(LongVodPlayerView longVodPlayerView, boolean bl) {
        longVodPlayerView.f2(bl);
    }

    public static final /* synthetic */ void access$showCoverBg(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.h2();
    }

    public static final /* synthetic */ void access$showError(LongVodPlayerView longVodPlayerView, boolean bl) {
        longVodPlayerView.i2(bl);
    }

    public static final /* synthetic */ boolean access$showMobileDataTips(LongVodPlayerView longVodPlayerView) {
        return longVodPlayerView.n2();
    }

    public static final /* synthetic */ void access$showToast(LongVodPlayerView longVodPlayerView, String string2) {
        longVodPlayerView.r2(string2);
    }

    public static final /* synthetic */ void access$showVideoLoading(LongVodPlayerView longVodPlayerView, boolean bl) {
        longVodPlayerView.w2(bl);
    }

    public static final /* synthetic */ void access$ugcPause2Play(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.y2();
    }

    public static final /* synthetic */ void access$updatePipParams(LongVodPlayerView longVodPlayerView, boolean bl) {
        longVodPlayerView.B2(bl);
    }

    public static final /* synthetic */ void access$updateSeekbar(LongVodPlayerView longVodPlayerView, boolean bl, long l8) {
        longVodPlayerView.C2(bl, l8);
    }

    public static final /* synthetic */ void access$updateTime(LongVodPlayerView longVodPlayerView, long l8) {
        longVodPlayerView.E2(l8);
    }

    public static final /* synthetic */ void access$videoPauseOrPlayClick(LongVodPlayerView longVodPlayerView, MotionEvent motionEvent, boolean bl) {
        longVodPlayerView.H2(motionEvent, bl);
    }

    private final void b0(FragmentActivity object, FrameLayout object2) {
        LongVodTvProPanelView longVodTvProPanelView;
        this.f0();
        Context context = ((View)object2).getContext();
        Intrinsics.g(context, "getContext(...)");
        Object object3 = longVodTvProPanelView;
        longVodTvProPanelView = new LongVodTvProPanelView(context, null, 0, 6, null);
        ((ViewGroup)object2).removeAllViews();
        int n8 = -1;
        object3 = new FrameLayout.LayoutParams(n8, n8);
        ((ViewGroup)object2).addView((View)longVodTvProPanelView, (ViewGroup.LayoutParams)object3);
        jg.c.k((View)object2);
        this.F0 = object2;
        this.G0 = longVodTvProPanelView;
        object = ((FragmentActivity)object).getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        object2 = this.j;
        object3 = new j0(this);
        longVodTvProPanelView.bind((FragmentManager)object, (String)object2, (Function0)object3);
    }

    private static final Unit b1(LongVodPlayerView object, DubsInfo dubsInfo) {
        String string2 = "it";
        Intrinsics.h(dubsInfo, string2);
        object = ((LongVodPlayerView)object).x0;
        if (object != null) {
            object.invoke(dubsInfo);
        }
        return Unit.a;
    }

    private static final void b2(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.u2(true);
    }

    public static /* synthetic */ void backClick$default(LongVodPlayerView longVodPlayerView, boolean bl, boolean bl2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = true;
        }
        if ((n8 &= 2) != 0) {
            bl2 = false;
        }
        longVodPlayerView.backClick(bl, bl2);
    }

    private static final Unit c0(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.y0();
        return Unit.a;
    }

    private final void c1() {
        int n8;
        Object object = this.T;
        if (object == null) {
            return;
        }
        Intrinsics.e(object);
        object = ((View)object).getLayoutParams();
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        object = (ConstraintLayout$b)object;
        Object object2 = this.n;
        LongVodUiType longVodUiType = LongVodUiType.LAND;
        int n9 = 0;
        if (object2 == longVodUiType) {
            float f9 = 72.0f;
            n8 = com.blankj.utilcode.util.a0.a(f9);
        } else {
            n8 = 0;
            object2 = null;
            float f10 = 0.0f;
        }
        ((ViewGroup.MarginLayoutParams)object).bottomMargin = n8;
        object2 = this.n;
        if (object2 == longVodUiType && (object2 = this.e0) != null) {
            n9 = ((com.transsion.player.longvideo.helper.j)object2).a();
        }
        ((ViewGroup.MarginLayoutParams)object).setMarginStart(n9);
        object2 = this.T;
        Intrinsics.e(object2);
        ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
    }

    private final void c2() {
        Object object = this.d0;
        if (object != null) {
            Object object2 = this.W;
            if (object2 != null && (object2 = ((com.transsion.postdetail.layer.local.c0)object2).e()) != null) {
                object2.clear();
            }
            if ((object2 = this.W) != null && (object2 = ((com.transsion.postdetail.layer.local.c0)object2).e()) != null) {
                object = ((LongVodSubtitleHelper)object).M();
                object2.putAll(object);
            }
        }
    }

    private final void d0(boolean bl) {
        Object object = this.n;
        Object object2 = this.o;
        boolean bl2 = this.C;
        Object object3 = new StringBuilder();
        object3.append("\u65cb\u8f6cto\u7ad6\u5c4f: ");
        object3.append(bl);
        String string2 = "\uff0ccurUiType\uff1a";
        object3.append(string2);
        object3.append(object);
        object3.append("\uff0ccurUiRation: ");
        object3.append(object2);
        object3.append(", resume:");
        object3.append(bl2);
        object = this.a.h.l;
        boolean bl3 = ((View)object).isSelected();
        if (bl3) {
            return;
        }
        object = bl ? LongVodUiType.MIDDLE : LongVodUiType.LAND;
        boolean bl4 = this.C;
        if (bl4 && (object2 = this.o) != object && object != (object2 = this.n)) {
            this.o = object;
            object2 = hj.i.a;
            object3 = LongVodUiType.LAND;
            object = object == object3 ? "land" : "port";
            object3 = "orientation";
            Object object4 = new Pair(object3, object);
            object = MapsKt.f((Pair)object4);
            object4 = "auto_screen";
            ((hj.i)object2).t((String)object4, (Map)object);
            if (bl) {
                this.J1();
                int n8 = 2;
                bl3 = false;
                object = null;
                bl4 = false;
                object2 = null;
                LongVodPlayerView.backClick$default(this, false, false, n8, null);
            } else {
                this.n0();
            }
            return;
        }
        this.o = object;
    }

    private final void d1() {
        Object object = this.a.h.b();
        Intrinsics.g(object, "getRoot(...)");
        jg.c.g((View)object);
        object = this.i;
        Object object2 = LongVodContentType.SUBJECT;
        if (object != object2) {
            object = this.a.j.c;
            object2 = "tvDownloadView";
            Intrinsics.g(object, (String)object2);
            jg.c.k((View)object);
        }
        object2 = this.a;
        object = new com.transsion.player.longvideo.helper.j((ho.j)object2);
        this.e0 = object;
        object = this.getConfigViewModel().b();
        object2 = this.getContext();
        Object object3 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity";
        Intrinsics.f(object2, (String)object3);
        object2 = (FragmentActivity)object2;
        Object object4 = new f0(this);
        LongVodPlayerView$l longVodPlayerView$l = new LongVodPlayerView$l((Function1)object4);
        ((LiveData)object).j((androidx.lifecycle.u)object2, longVodPlayerView$l);
        object = this.getSpeedViewModel().b();
        object2 = this.getContext();
        Intrinsics.f(object2, (String)object3);
        object2 = (FragmentActivity)object2;
        object3 = new g0(this);
        object4 = new LongVodPlayerView$l((Function1)object3);
        ((LiveData)object).j((androidx.lifecycle.u)object2, (androidx.lifecycle.c0)object4);
        object = new i0(this);
        this.post((Runnable)object);
        boolean bl = this.n1();
        if (bl || (bl = this.k1())) {
            this.W = object = new com.transsion.postdetail.layer.local.c0();
            bl = this.k1();
            if (bl && (object = this.W) != null) {
                object2 = "music_play";
                ((com.transsion.postdetail.layer.local.c0)object).E((String)object2);
            }
        }
        if ((object = this.W) != null) {
            ((com.transsion.postdetail.layer.local.c0)object).g();
        }
        if ((object = this.W) != null) {
            object2 = this.e;
            ((com.transsion.postdetail.layer.local.c0)object).I((com.transsion.player.orplayer.g)object2);
        }
        if (bl = this.k1()) {
            object = this.a.j.f;
            int n8 = 8;
            ((View)object).setVisibility(n8);
        }
    }

    private final void d2() {
        boolean bl;
        boolean bl2;
        Object object = this.a.j.j;
        Intrinsics.g(object, "vdTitle");
        Object object2 = this.n;
        LongVodUiType longVodUiType = LongVodUiType.MIDDLE;
        int n8 = 0;
        if (object2 != longVodUiType) {
            bl2 = true;
        } else {
            bl2 = false;
            object2 = null;
        }
        if (!bl2) {
            n8 = 8;
        }
        object.setVisibility(n8);
        object = this.n;
        object2 = "ivBack";
        if (object == longVodUiType && !(bl = this.B0)) {
            object = this.a.j.b;
            Intrinsics.g(object, (String)object2);
            jg.c.h(object);
        } else {
            object = this.a.j.b;
            Intrinsics.g(object, (String)object2);
            jg.c.k(object);
        }
    }

    private final void e0(boolean bl, boolean bl2) {
        if (bl) {
            this.f2(bl2);
        } else {
            this.hideBottomController(bl2);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit e1(LongVodPlayerView object, go.b b9) {
        LongVodPlayerConfigType longVodPlayerConfigType = b9.c();
        int[] nArray = LongVodPlayerView$b.a;
        int n8 = longVodPlayerConfigType.ordinal();
        int n9 = 1;
        if ((n8 = nArray[n8]) == n9) {
            Intrinsics.e(b9);
            super.u1(b9);
            return Unit.a;
        }
        n9 = 2;
        if (n8 == n9) {
            Intrinsics.e(b9);
            super.y1(b9);
            return Unit.a;
        }
        object = new NoWhenBranchMatchedException();
        throw object;
    }

    private final void e2() {
        Object object;
        long l8 = this.r;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 == false && (object = this.U) != null && (object = ((go.c)object).a()) != null) {
            Long.parseLong((String)object);
        }
    }

    private final void f0() {
        ViewGroup viewGroup = this.G0;
        if (viewGroup != null) {
            ((LongVodTvProPanelView)viewGroup).destroyWebFragment();
        }
        if ((viewGroup = this.F0) != null) {
            LongVodTvProPanelView longVodTvProPanelView = this.G0;
            viewGroup.removeView(longVodTvProPanelView);
        }
        if ((viewGroup = this.F0) != null) {
            jg.c.g(viewGroup);
        }
        this.G0 = null;
        this.F0 = null;
    }

    private static final Unit f1(LongVodPlayerView longVodPlayerView, Float f9) {
        Intrinsics.e(f9);
        float f10 = f9.floatValue();
        longVodPlayerView.setSpeed(f10);
        return Unit.a;
    }

    /*
     * WARNING - void declaration
     */
    private final void f2(boolean bl) {
        boolean bl2 = this.v;
        if (bl2) {
            return;
        }
        boolean bl3 = com.blankj.utilcode.util.c.l();
        if (bl3) {
            void var2_12;
            boolean bl4;
            Object object;
            Object object2 = this.a.h.l;
            boolean bl5 = ((View)object2).isSelected();
            boolean bl6 = true;
            int n8 = 8;
            String string2 = "ivLock";
            if (bl5) {
                AppCompatTextView appCompatTextView = this.a.h.l;
                Intrinsics.g(appCompatTextView, string2);
                object2 = this.a.h.l;
                Intrinsics.g(object2, string2);
                int n9 = ((View)object2).getVisibility();
                if (n9 != 0) {
                    bl6 = false;
                }
                if (!bl6) {
                    n8 = 0;
                }
                appCompatTextView.setVisibility(n8);
                return;
            }
            object2 = this.a.h.l;
            Intrinsics.g(object2, string2);
            ((View)object2).setVisibility(0);
            if (bl) {
                this.hideBottomController(false);
            } else {
                object = this.P;
                object2 = this.P0;
                ((Handler)object).removeCallbacks((Runnable)object2);
            }
            object = this.a.h.d;
            Intrinsics.g(object, "clBottomControl");
            ((View)object).setVisibility(0);
            object = this.a.h.c.b();
            object2 = "getRoot(...)";
            Intrinsics.g(object, (String)object2);
            ((View)object).setVisibility(0);
            boolean bl7 = this.getPkStyle();
            if (bl7 && (bl4 = this.n1())) {
                object = this.a.h.h;
                string2 = "groupControlPk";
                Intrinsics.g(object, string2);
                ((View)object).setVisibility(0);
            }
            object = this.a.j.b();
            Intrinsics.g(object, (String)object2);
            ((View)object).setVisibility(0);
            object = this.c0;
            if (object != null) {
                object.g(bl6);
            }
            object = this.a.h.p;
            Intrinsics.g(object, "landGradientTop");
            ((View)object).setVisibility(0);
            object = this.a.h.o;
            Intrinsics.g(object, "landGradientBottom");
            ((View)object).setVisibility(0);
            object = this.a.h.y;
            object2 = "tvPlayNext";
            Intrinsics.g(object, (String)object2);
            boolean bl8 = this.D;
            if (bl8) {
                boolean bl9 = false;
                object2 = null;
            } else {
                int n10 = n8;
            }
            ((View)object).setVisibility((int)var2_12);
            object = this.a.i.k;
            Intrinsics.g(object, "middleGradientTop");
            ((View)object).setVisibility(0);
            object = this.a.i.i;
            Intrinsics.g(object, "llMiddleBottomController");
            ((View)object).setVisibility(0);
            object = this.a.i.j;
            object2 = "middleGradientBottom";
            Intrinsics.g(object, (String)object2);
            ((View)object).setVisibility(0);
            this.R1();
            this.N1();
            int n11 = 16908299;
            object = this.findViewById(n11);
            if (object != null) {
                ((View)object).setVisibility(n8);
            }
        }
    }

    private static final a g0(LongVodPlayerView object) {
        object = ((View)object).getContext();
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        object = (FragmentActivity)object;
        v0 v02 = new v0((y0)object);
        return (a)v02.a(a.class);
    }

    private static final void g1(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.G1();
    }

    static /* synthetic */ void g2(LongVodPlayerView longVodPlayerView, boolean bl, int n8, Object object) {
        int n9;
        int n10 = 1;
        if ((var2_3 &= n10) != 0) {
            n9 = n10;
        }
        longVodPlayerView.f2(n9 != 0);
    }

    private final String getClassTag() {
        String string2 = LongVodPlayerView.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final a getConfigViewModel() {
        return (a)this.l0.getValue();
    }

    private final com.transsion.player.longvideo.helper.i getLocalVideoLandForwardViewControl() {
        Object object = this.Q;
        if (object == null && (object = this.a.h.F.inflate()) != null) {
            com.transsion.player.longvideo.helper.i i8;
            object = ho.c.a((View)object);
            String string2 = "bind(...)";
            Intrinsics.g(object, string2);
            this.Q = i8 = new com.transsion.player.longvideo.helper.i((ho.c)object);
        }
        return this.Q;
    }

    private final q1 getLocalVideoMiddleForwardViewControl() {
        Object object = this.R;
        if (object == null && (object = this.a.i.q.inflate()) != null) {
            q1 q12;
            object = ho.c.a((View)object);
            String string2 = "bind(...)";
            Intrinsics.g(object, string2);
            this.R = q12 = new q1((ho.c)object);
        }
        return this.R;
    }

    private final com.transsion.postdetail.util.o getOrientationEventListener() {
        return (com.transsion.postdetail.util.o)this.T0.getValue();
    }

    private final int getPendingIntentFlag() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        n8 = n8 >= n9 ? 0x4000000 : 0x8000000;
        return n8;
    }

    private final boolean getPkStyle() {
        return (Boolean)this.v0.getValue();
    }

    private final long getPlayTimeoutStream() {
        return ((Number)this.u0.getValue()).longValue();
    }

    private final Map getReportNextMap() {
        Pair pair = new Pair("module_name", "play_next");
        Object object = this.K;
        Pair[] pairArray = null;
        object = object != null ? ((go.a)object).o() : null;
        String string2 = "subject_id";
        Pair pair2 = new Pair(string2, object);
        object = this.K;
        if (object != null) {
            pairArray = ((go.a)object).q();
        }
        object = TuplesKt.a("ops", pairArray);
        pairArray = new Pair[]{pair, pair2, object};
        return MapsKt.l(pairArray);
    }

    private final int getResolutionPanelTargetWidth() {
        return ((Number)this.b.getValue()).intValue();
    }

    private final ScreenRotationHelper getScreenHelper() {
        return (ScreenRotationHelper)this.K0.getValue();
    }

    private final com.transsion.postdetail.ui.dialog.o getSpeedViewModel() {
        return (com.transsion.postdetail.ui.dialog.o)this.m0.getValue();
    }

    private final int getTvProDialogMaxHeight() {
        int n8;
        View view = this.J0;
        if (view != null) {
            n8 = view.getHeight();
        } else {
            n8 = 0;
            view = null;
        }
        if (n8 > 0) {
            return n8;
        }
        view = this.getRootView();
        if (view == null) {
            return 0;
        }
        int n9 = 2;
        int[] nArray = new int[n9];
        int[] nArray2 = new int[n9];
        view.getLocationOnScreen(nArray);
        this.getLocationOnScreen(nArray2);
        int n10 = 1;
        n9 = nArray2[n10];
        int n11 = nArray[n10];
        n9 -= n11;
        n11 = this.getHeight();
        return RangesKt.f(view.getHeight() - (n9 += n11), 0);
    }

    private final String getTvProModuleName() {
        Object object = this.n;
        LongVodUiType longVodUiType = LongVodUiType.LAND;
        object = object == longVodUiType ? "tv_pro" : "tv_pro_dialog";
        return object;
    }

    private final HashMap getTvProReportMap() {
        Object object = this.getTvProModuleName();
        Pair pair = TuplesKt.a("module_name", object);
        object = TuplesKt.a("type", "button");
        Pair[] pairArray = new Pair[]{pair, object};
        return MapsKt.j(pairArray);
    }

    private final UGCVideoDetailPlayDao getUgcVideoDetailPlayDao() {
        return (UGCVideoDetailPlayDao)this.b0.getValue();
    }

    private final VideoDetailPlayDao getVideoDetailPlayDao() {
        return (VideoDetailPlayDao)this.a0.getValue();
    }

    public static /* synthetic */ Unit h(LongVodPlayerView longVodPlayerView) {
        return LongVodPlayerView.p1(longVodPlayerView);
    }

    private final void h0() {
        Object object = new com.transsion.player.longvideo.helper.g();
        Object object2 = this.j;
        Object object3 = this.a;
        ((com.transsion.player.longvideo.helper.g)object).c((String)object2, (ho.j)object3);
        this.g0 = object;
        object2 = this.a;
        object3 = new n0(this);
        this.h0 = object = new com.transsion.player.longvideo.helper.u((ho.j)object2, (Function0)object3);
    }

    private final boolean h1() {
        ox.e e9 = ox.e.a.b();
        boolean bl = e9.j();
        if (!bl && !(bl = this.m1())) {
            bl = false;
            e9 = null;
        } else {
            bl = true;
        }
        return bl;
    }

    private final void h2() {
        Object object = this.K;
        if (object != null) {
            Object object2 = ((go.a)object).c();
            int n8 = object2.length();
            if (!n8) {
                return;
            }
            object2 = (go.c)CollectionsKt.k0(((go.a)object).j());
            if (object2 != null) {
                n8 = ((go.c)object2).i() ? 1 : 0;
            } else {
                n8 = 0;
                object2 = null;
            }
            Object object3 = lg.a.a;
            Object object4 = new StringBuilder();
            object4.append("showCoverBg, isMp3:");
            object4.append(n8 != 0);
            object4 = object4.toString();
            boolean bl = true;
            String string2 = TAG;
            object3.c(string2, (String)object4, bl);
            object3 = this.g;
            object4 = LongVodPageType.TRAILER;
            String string3 = "orLongVodIvBg";
            if (object3 != object4 && !n8) {
                object = this.a.k;
                Intrinsics.g(object, string3);
                jg.c.g((View)object);
            } else {
                object2 = this.a.k;
                Intrinsics.g(object2, string3);
                jg.c.k((View)object2);
                object2 = ej.f.a;
                object3 = this.getContext();
                object4 = "getContext(...)";
                Intrinsics.g(object3, (String)object4);
                object2 = ((f$a)object2).m((Context)object3);
                object3 = ((go.a)object).c();
                object2 = ((f$b)object2).g((String)object3);
                object = ((go.a)object).s();
                object = ((f$b)object2).l((String)object);
                object2 = this.a.k;
                Intrinsics.g(object2, string3);
                ((f$b)object).d((ImageView)object2);
            }
        }
    }

    public static /* synthetic */ void i(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.m2(longVodPlayerView, view);
    }

    private static final Unit i0(LongVodPlayerView longVodPlayerView) {
        Object object = longVodPlayerView.getContext();
        String string2 = "getContext(...)";
        Intrinsics.g(object, string2);
        boolean bl = com.transsion.baseui.util.b.a((Context)object);
        if (!bl) {
            object = longVodPlayerView.getScreenHelper();
            ((ScreenRotationHelper)object).h();
        }
        longVodPlayerView.z0();
        LongVodPlayerView.I2(longVodPlayerView, null, false, 3, null);
        return Unit.a;
    }

    private final boolean i1() {
        boolean bl;
        Object object = this.n;
        LongVodUiType longVodUiType = LongVodUiType.LAND;
        if (object == longVodUiType && !(bl = ((View)(object = this.a.h.e)).getVisibility())) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        this.j0 = bl;
        return bl;
    }

    /*
     * WARNING - void declaration
     */
    private final void i2(boolean bl) {
        Object object;
        Object object2;
        int n8;
        Object object3 = this.M;
        if (object3 == null) {
            object3 = this.a.v.inflate();
            this.M = object3;
            if (object3 != null) {
                View.OnClickListener onClickListener;
                int n9;
                n8 = R$id.tv_fail_left_btn;
                object2 = (TextView)((View)object3).findViewById(n8);
                Intrinsics.e(object2);
                if (bl) {
                    n9 = 0;
                    onClickListener = null;
                } else {
                    n9 = 8;
                }
                ((View)object2).setVisibility(n9);
                onClickListener = new com.transsion.player.longvideo.ui.a((TextView)object2);
                ((View)object2).setOnClickListener(onClickListener);
                n8 = R$id.tv_fail_right_btn;
                object2 = (TextView)((View)object3).findViewById(n8);
                onClickListener = new l(this);
                ((View)object2).setOnClickListener(onClickListener);
                n8 = R$id.iv_fail_back;
                object3 = (ImageView)((View)object3).findViewById(n8);
                object2 = new w(this);
                ((View)object3).setOnClickListener((View.OnClickListener)object2);
            }
        }
        if ((object3 = this.M) != null && (object3 = (TextView)((View)object3).findViewById(n8 = R$id.tv_fail_title)) != null) {
            void var1_4;
            object2 = Utils.a();
            if (bl) {
                int n10 = R$string.long_vod_load_failed;
            } else {
                int n11 = com.tn.lib.widget.R$string.error_load_failed;
            }
            object = ((Context)object2).getString((int)var1_4);
            ((TextView)object3).setText((CharSequence)object);
        }
        this.w2(false);
        object = this.N;
        if (object != null) {
            jg.c.g(object);
        }
        if ((object = this.n) == (object3 = LongVodUiType.MIDDLE)) {
            this.setPauseViewStatus(false);
        }
        this.e.pause();
        object = this.M;
        if (object != null) {
            jg.c.k(object);
        }
    }

    public static /* synthetic */ Unit j(LongVodPlayerView longVodPlayerView, int n8) {
        return LongVodPlayerView.B1(longVodPlayerView, n8);
    }

    private final void j0() {
        Navigator navigator = TheRouter.c("/download/ugc_my_downloads");
        Context context = this.getContext();
        Navigator.x(navigator, context, null, 2, null);
    }

    private final boolean j1() {
        boolean bl;
        View view = this.M;
        if (view != null && view != null && !(bl = view.getVisibility())) {
            bl = true;
        } else {
            bl = false;
            view = null;
        }
        return bl;
    }

    static /* synthetic */ void j2(LongVodPlayerView longVodPlayerView, boolean bl, int n8, Object object) {
        int n9;
        int n10 = 1;
        if ((var2_3 &= n10) != 0) {
            n9 = n10;
        }
        longVodPlayerView.i2(n9 != 0);
    }

    public static /* synthetic */ void k(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.P0(longVodPlayerView, view);
    }

    private final void k0() {
        float f9 = this.k0;
        float f10 = f9 - 0.0f;
        float f11 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
        if (f11 > 0) {
            f11 = 0.0f;
            this.o2(false);
            f9 = this.k0;
            this.setSpeed(f9);
            String string2 = this.j;
            long l8 = SystemClock.elapsedRealtime();
            long l9 = this.O0;
            l8 -= l9;
            Object object = this.K;
            float f12 = 0.0f;
            Object object2 = null;
            if (object != null) {
                object = ((go.a)object).o();
            } else {
                f11 = 0.0f;
                object = null;
                f9 = 0.0f;
            }
            go.a a9 = this.K;
            if (a9 != null) {
                object2 = a9.q();
            }
            a9 = object2;
            f12 = this.k0;
            Float f13 = Float.valueOf(f12);
            object2 = object;
            ak.p.b(string2, l8, (String)object, (String)((Object)a9), f13);
            this.k0 = 0.0f;
        }
    }

    private final boolean k1() {
        boolean bl;
        LongVodPageType longVodPageType = this.g;
        LongVodPageType longVodPageType2 = LongVodPageType.MUSIC;
        if (longVodPageType == longVodPageType2) {
            bl = true;
        } else {
            bl = false;
            longVodPageType = null;
        }
        return bl;
    }

    private static final void k2(TextView object, View view) {
        object = Result.Companion;
        NetworkUtils.v();
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            Object object2 = ResultKt.a(throwable);
            Result.constructor-impl(object2);
        }
    }

    public static /* synthetic */ void l(LongVodPlayerView longVodPlayerView) {
        LongVodPlayerView.g1(longVodPlayerView);
    }

    private final void l0(boolean bl, boolean bl2) {
        long l8;
        Object object = this.W;
        if (object != null) {
            object.q();
        }
        if (bl2) {
            Object object2 = this.n;
            object = LongVodUiType.MIDDLE;
            if (object2 == object) {
                object2 = this.getLocalVideoMiddleForwardViewControl();
                if (object2 != null) {
                    ((q1)object2).e(bl);
                }
            } else {
                object2 = this.getLocalVideoLandForwardViewControl();
                if (object2 != null) {
                    ((com.transsion.player.longvideo.helper.i)object2).d(bl);
                }
            }
        }
        int n8 = 10000;
        if (bl) {
            long l10 = this.t;
            l8 = n8;
            l10 += l8;
            l8 = this.r;
            l8 = RangesKt.j(l10, l8);
        } else {
            long l9 = this.t;
            l8 = n8;
            l9 -= l8;
            l8 = RangesKt.g(l9, 0L);
        }
        this.t = l8;
        this.e.seekTo(l8);
    }

    private final boolean l1() {
        boolean bl = this.H;
        bl = bl && !(bl = this.k1()) && !(bl = this.r0);
        return bl;
    }

    private static final void l2(LongVodPlayerView longVodPlayerView, View object) {
        boolean bl;
        boolean bl2;
        object = longVodPlayerView.c0;
        if (object != null && (bl2 = object.b()) == (bl = true)) {
            return;
        }
        object = nh.m.a;
        bl2 = ((nh.m)object).e();
        if (bl2) {
            longVodPlayerView.I1();
        }
    }

    public static /* synthetic */ Unit m(LongVodPlayerView longVodPlayerView, go.b b9) {
        return LongVodPlayerView.e1(longVodPlayerView, b9);
    }

    static /* synthetic */ void m0(LongVodPlayerView longVodPlayerView, boolean bl, boolean bl2, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl2 = true;
        }
        longVodPlayerView.l0(bl, bl2);
    }

    /*
     * WARNING - void declaration
     */
    private final boolean m1() {
        void var3_6;
        FrameLayout frameLayout = this.a.i.b;
        String string2 = "flUGCAutoPlayGroup";
        Intrinsics.g(frameLayout, string2);
        int bl = frameLayout.getVisibility();
        if (bl == 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
            frameLayout = null;
        }
        return (boolean)var3_6;
    }

    private static final void m2(LongVodPlayerView longVodPlayerView, View view) {
        int n8 = 1;
        LongVodPlayerView.backClick$default(longVodPlayerView, false, n8 != 0, n8, null);
    }

    public static /* synthetic */ void n(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.H0(longVodPlayerView, view);
    }

    private final void n0() {
        Object object = this.e;
        boolean bl = object.isPlaying();
        if (!(bl || (bl = (object = this.e).isComplete()) || (bl = this.j1()) || (bl = this.z0) || (bl = this.B0))) {
            bl = this.m1();
            if (bl) {
                this.y2();
            }
            if ((object = this.N) != null) {
                Intrinsics.e(object);
                bl = jg.c.i((View)object);
                if (bl && (object = this.N) != null) {
                    jg.c.g((View)object);
                }
            }
        }
        ox.c.a.a();
        object = LongVodUiType.LAND;
        this.n = object;
        object = this.getContext();
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        object = (FragmentActivity)object;
        Object object2 = ImmersionBar.with((Activity)object);
        BarHide barHide = BarHide.FLAG_HIDE_BAR;
        object2.hideBar(barHide).init();
        ((Activity)object).setRequestedOrientation(6);
        this.a.u.setPadding(0, 0, 0, 0);
        object2 = this.n;
        this.a2(true, (LongVodUiType)((Object)object2));
    }

    private final boolean n1() {
        boolean bl;
        LongVodPageType longVodPageType = this.g;
        LongVodPageType longVodPageType2 = LongVodPageType.STREAM;
        if (longVodPageType != longVodPageType2 && longVodPageType != (longVodPageType2 = LongVodPageType.LOCAL_VIDEO)) {
            bl = false;
            longVodPageType = null;
        } else {
            bl = true;
        }
        return bl;
    }

    private final boolean n2() {
        LongVodContentType longVodContentType;
        Object object;
        Object object2 = nh.m.a;
        Application application = Utils.a();
        String string2 = "getApp(...)";
        Intrinsics.g(application, string2);
        boolean bl = ((nh.m)object2).h(application);
        application = null;
        boolean bl2 = true;
        if (bl && (object2 = this.L) != null && (bl = ((go.c)object2).j()) == bl2 && (object2 = this.h0) != null && (bl = ((com.transsion.player.longvideo.helper.u)object2).v()) == bl2) {
            bl = bl2;
        } else {
            bl = false;
            object2 = null;
        }
        if (bl && (object = this.i) == (longVodContentType = LongVodContentType.UGC_VIDEO_ONLINE)) {
            object2 = com.transsion.baselib.report.launch.b.a.b();
            object = "k_UGC_VIDEO_AUTO_PLAY";
            bl = ((MMKV)object2).getBoolean((String)object, false) ^ bl2;
        }
        return bl;
    }

    public static /* synthetic */ void o(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.M0(longVodPlayerView, view);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final Intent o0(go.c object, String object2) {
        object = new Intent();
        object2 = this.i;
        int[] nArray = LongVodPlayerView$b.b;
        int n9 = ((Enum)object2).ordinal();
        n9 = nArray[n9];
        int n10 = 1;
        String string2 = "isMusicLikedFragment";
        String string3 = "id";
        String string4 = "path";
        String string5 = null;
        if (n9 != n10) {
            int n11 = 2;
            if (n9 != n11) {
                int n12 = 3;
                if (n9 != n12) {
                    object = new NoWhenBranchMatchedException();
                    throw object;
                }
                ((Intent)object).putExtra(string4, "/ugc_video/detail");
                object2 = this.K;
                if (object2 != null && (object2 = ((go.a)object2).u()) != null) {
                    object2 = ((UGCVideo)object2).getUgcVideoId();
                } else {
                    boolean bl = false;
                    object2 = null;
                }
                ((Intent)object).putExtra(string3, (String)object2);
                object2 = this.K;
                if (object2 != null && (object2 = ((go.a)object2).u()) != null && (object2 = ((UGCVideo)object2).getBelongToCollection()) != null) {
                    string5 = ((UGCVideoBelongToCollection)object2).getCollectionId();
                }
                object2 = "collection_id";
                ((Intent)object).putExtra((String)object2, string5);
                boolean bl = this.S0;
                ((Intent)object).putExtra(string2, bl);
                return object;
            }
            ((Intent)object).putExtra(string4, "/ugc_video/local_detail");
            object2 = this.K;
            if (object2 != null && (object2 = ((go.a)object2).d()) != null) {
                object2 = ((DownloadBean)object2).getResourceId();
            } else {
                boolean bl = false;
                object2 = null;
            }
            String string6 = "resource_id";
            ((Intent)object).putExtra(string6, (String)object2);
            object2 = this.K;
            if (object2 != null && (object2 = ((go.a)object2).d()) != null) {
                string5 = ((DownloadBean)object2).getUgcVideoId();
            }
            ((Intent)object).putExtra(string3, string5);
            boolean bl = this.S0;
            ((Intent)object).putExtra(string2, bl);
            return object;
        }
        ((Intent)object).putExtra(string4, "/playvideo/music_detail");
        object2 = this.K;
        if (object2 != null) {
            string5 = ((go.a)object2).o();
        }
        ((Intent)object).putExtra(string3, string5);
        boolean bl = this.S0;
        ((Intent)object).putExtra(string2, bl);
        return object;
    }

    private final void o1(boolean bl) {
        this.a.getRoot().setKeepScreenOn(bl);
    }

    private final void o2(boolean bl) {
        String string2 = "tvPressSpeed";
        if (!bl) {
            AppCompatTextView appCompatTextView = this.a.r;
            Intrinsics.g(appCompatTextView, string2);
            int n8 = 8;
            appCompatTextView.setVisibility(n8);
        } else {
            bl = true;
            this.hideBottomController(bl);
            this.x0();
            AppCompatTextView appCompatTextView = this.a.r;
            Intrinsics.g(appCompatTextView, string2);
            boolean bl2 = false;
            string2 = null;
            appCompatTextView.setVisibility(0);
        }
    }

    public static /* synthetic */ void p(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.F0(longVodPlayerView, view);
    }

    private final MediaItem p0(go.c c9) {
        boolean bl;
        Object object;
        Object object2;
        Object object3;
        LongVodPlayerView longVodPlayerView = this;
        Object object4 = this.g;
        Object object5 = LongVodPageType.MUSIC;
        Object object6 = null;
        if (object4 != object5) {
            return null;
        }
        object4 = this.K;
        if (object4 != null) {
            object4 = ((go.a)object4).t();
            object3 = object4;
        } else {
            object3 = null;
        }
        object4 = longVodPlayerView.K;
        if (object4 != null) {
            object4 = ((go.a)object4).o();
            object2 = object4;
        } else {
            object2 = null;
        }
        object4 = longVodPlayerView.K;
        if (object4 != null) {
            object4 = ((go.a)object4).c();
            object = object4;
        } else {
            object = null;
        }
        PendingIntent pendingIntent = this.q0(c9);
        Object object7 = c9;
        Intent intent = longVodPlayerView.o0(c9, "media_music_float_notification");
        object4 = MusicFloatManager.h.b();
        object7 = longVodPlayerView.K;
        object7 = object7 != null ? ((go.a)object7).o() : null;
        String string2 = ((MusicFloatManager)object4).t((String)object7);
        object4 = longVodPlayerView.g;
        if (object4 == object5) {
            bl = true;
        } else {
            bl = false;
            object4 = null;
        }
        object5 = longVodPlayerView.j;
        object7 = longVodPlayerView.K;
        if (object7 != null) {
            object6 = ((go.a)object7).q();
        }
        String string3 = object6;
        object7 = object6;
        Boolean bl2 = bl;
        object6 = new MediaItem((String)object3, "", (String)object, null, null, null, pendingIntent, intent, (String)object2, string2, bl2, (String)object5, null, string3, 4152, null);
        return object6;
    }

    private static final Unit p1(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.y0();
        return Unit.a;
    }

    static /* synthetic */ void p2(LongVodPlayerView longVodPlayerView, boolean bl, int n8, Object object) {
        int n9;
        int n10 = 1;
        if ((var2_3 &= n10) != 0) {
            n9 = n10;
        }
        longVodPlayerView.o2(n9 != 0);
    }

    public static /* synthetic */ VideoDetailPlayDao q() {
        return LongVodPlayerView.G2();
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private final PendingIntent q0(go.c object) {
        int n8;
        int n9;
        Object object2 = new Object[]{};
        object2 = (IPushProvider)TheRouter.d(IPushProvider.class, (Object[])object2);
        StringBuilder stringBuilder = new StringBuilder("oneroom://com.community.oneroom?type=");
        LongVodContentType longVodContentType = this.i;
        int[] nArray = LongVodPlayerView$b.b;
        int n10 = longVodContentType.ordinal();
        n10 = nArray[n10];
        int n11 = 1;
        String string2 = "=";
        Object object3 = null;
        String string3 = "&";
        if (n10 != n11) {
            n9 = 2;
            String string4 = "&collection_id=";
            String string5 = "&id=";
            if (n10 != n9) {
                n9 = 3;
                if (n10 != n9) {
                    object = new NoWhenBranchMatchedException();
                    throw object;
                }
                stringBuilder.append("/ugc_video/detail");
                stringBuilder.append(string5);
                object = this.K;
                if (object != null && (object = ((go.a)object).u()) != null) {
                    object = ((UGCVideo)object).getUgcVideoId();
                } else {
                    n9 = 0;
                    object = null;
                }
                stringBuilder.append((String)object);
                stringBuilder.append(string4);
                object = this.K;
                if (object != null && (object = ((go.a)object).u()) != null) {
                    object = ((UGCVideo)object).getUgcVideoId();
                } else {
                    n9 = 0;
                    object = null;
                }
                stringBuilder.append((String)object);
                stringBuilder.append(string3);
                stringBuilder.append("collection_id");
                stringBuilder.append(string2);
                object = this.K;
                if (object != null && (object = ((go.a)object).u()) != null && (object = ((UGCVideo)object).getBelongToCollection()) != null) {
                    object = ((UGCVideoBelongToCollection)object).getCollectionId();
                } else {
                    n9 = 0;
                    object = null;
                }
                stringBuilder.append((String)object);
                stringBuilder.append(string3);
            } else {
                stringBuilder.append("/ugc_video/local_detail");
                stringBuilder.append("&resource_id=");
                object = this.K;
                if (object != null && (object = ((go.a)object).d()) != null) {
                    object = ((DownloadBean)object).getResourceId();
                } else {
                    n9 = 0;
                    object = null;
                }
                stringBuilder.append((String)object);
                stringBuilder.append(string5);
                object = this.K;
                if (object != null && (object = ((go.a)object).d()) != null) {
                    object = ((DownloadBean)object).getUgcVideoId();
                } else {
                    n9 = 0;
                    object = null;
                }
                stringBuilder.append((String)object);
                stringBuilder.append(string4);
                object = this.K;
                if (object != null && (object = ((go.a)object).d()) != null) {
                    object = ((DownloadBean)object).getUgcVideoCollectionId();
                } else {
                    n9 = 0;
                    object = null;
                }
                stringBuilder.append((String)object);
                stringBuilder.append(string3);
            }
        } else {
            void var4_7;
            n10 = this.k1() ? 1 : 0;
            if (n10 != 0) {
                String string6 = "/playvideo/music_detail";
            } else {
                String string7 = "/movie/detail";
            }
            stringBuilder.append((String)var4_7);
            stringBuilder.append(string3);
            String string8 = "extra_resource_id";
            stringBuilder.append(string8);
            stringBuilder.append(string2);
            object = ((go.c)object).c();
            stringBuilder.append((String)object);
            stringBuilder.append(string3);
            stringBuilder.append("subject_type");
            stringBuilder.append(string2);
            object = this.K;
            if (object != null) {
                object = ((go.a)object).r();
            } else {
                n9 = 0;
                object = null;
            }
            stringBuilder.append(object);
            stringBuilder.append(string3);
            stringBuilder.append(string3);
            stringBuilder.append("season");
            stringBuilder.append(string2);
            object = this.K;
            if (object != null) {
                n9 = ((go.a)object).l();
            } else {
                n9 = 0;
                object = null;
            }
            stringBuilder.append(n9);
            stringBuilder.append(string3);
            stringBuilder.append(string3);
            stringBuilder.append("episode");
            stringBuilder.append(string2);
            object = this.K;
            if (object != null) {
                n9 = ((go.a)object).e();
            } else {
                n9 = 0;
                object = null;
            }
            stringBuilder.append(n9);
            stringBuilder.append(string3);
            stringBuilder.append(string3);
            stringBuilder.append("id");
            stringBuilder.append(string2);
            object = this.K;
            if (object != null) {
                object = ((go.a)object).o();
            } else {
                n9 = 0;
                object = null;
            }
            stringBuilder.append((String)object);
            stringBuilder.append(string3);
            stringBuilder.append(string3);
            stringBuilder.append("ops");
            stringBuilder.append(string2);
            object = this.K;
            if (object != null) {
                object = ((go.a)object).q();
            } else {
                n9 = 0;
                object = null;
            }
            stringBuilder.append((String)object);
            stringBuilder.append(string3);
        }
        stringBuilder.append("extra_page_from");
        stringBuilder.append(string2);
        object = this.j;
        stringBuilder.append((String)object);
        stringBuilder.append(string3);
        stringBuilder.append("is_music_liked_fragment");
        stringBuilder.append(string2);
        n9 = this.S0 ? 1 : 0;
        stringBuilder.append(n9 != 0);
        stringBuilder.append(string3);
        object = "channel=media_notification&";
        stringBuilder.append((String)object);
        if (object2 != null) {
            object = Utils.a();
            String string9 = "getApp(...)";
            Intrinsics.g(object, string9);
            object = object2.a((Context)object);
            if (object != null) {
                n8 = 0x24000000;
                ((Intent)object).addFlags(n8);
                object2 = Uri.parse(stringBuilder.toString());
                ((Intent)object).setData((Uri)object2);
                object3 = object;
            }
        }
        object = Utils.a();
        n8 = this.getPendingIntentFlag();
        return PendingIntent.getActivity((Context)object, 0, object3, n8);
    }

    private final void q1(boolean bl) {
        String string2;
        int n8;
        String string3;
        int n9;
        View view = this.a.h.c.f;
        String string4 = "progressBar";
        Intrinsics.g(view, string4);
        int n10 = 8;
        if (bl) {
            n9 = 0;
            string3 = null;
        } else {
            n9 = n10;
        }
        view.setVisibility(n9);
        view = this.a.h.c.d;
        string3 = "ivCenterPause";
        Intrinsics.g(view, string3);
        if (!bl) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = n10;
        }
        view.setVisibility(n8);
        view = this.a.i.h.b();
        string2 = "getRoot(...)";
        Intrinsics.g(view, string2);
        if (bl) {
            n10 = 0;
            string4 = null;
        }
        view.setVisibility(n10);
        if (bl) {
            AppCompatImageView appCompatImageView = this.a.h.c.d;
            Intrinsics.g(appCompatImageView, string3);
            jg.c.h(appCompatImageView);
        }
    }

    private static final void q2(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.J2();
    }

    public static /* synthetic */ Unit r(LongVodPlayerView longVodPlayerView) {
        return LongVodPlayerView.t2(longVodPlayerView);
    }

    private final void r0() {
        Object object = lg.a.a;
        String string2 = "onPrepare2PlayVideo, is mobile , pause video";
        boolean bl = true;
        ((a$a)object).c(TAG, string2, bl);
        this.B = bl;
        this.s0();
        object = this.getContext();
        String string3 = "getContext(...)";
        Intrinsics.g(object, string3);
        boolean bl2 = com.transsion.baseui.util.b.a((Context)object);
        if (!bl2) {
            object = this.getScreenHelper();
            ((ScreenRotationHelper)object).l();
        }
        if ((object = this.h0) != null) {
            ((com.transsion.player.longvideo.helper.u)object).q();
        }
    }

    private final void r1() {
        Object object = this.e;
        boolean bl = object.isPlaying();
        if (bl && !(bl = ((View)(object = this.a.h.l)).isSelected())) {
            long l8;
            float f9;
            this.k0 = f9 = com.transsion.baselib.helper.d.a.d();
            Object object2 = this.e;
            float f10 = 2;
            object2.setSpeed(f9 *= f10);
            bl = false;
            f9 = 0.0f;
            int n8 = 1;
            f10 = 0.0f;
            String string2 = null;
            LongVodPlayerView.p2(this, false, n8, null);
            this.O0 = l8 = SystemClock.elapsedRealtime();
            object = this.j;
            object2 = this.K;
            if (object2 != null) {
                object2 = ((go.a)object2).o();
            } else {
                n8 = 0;
                object2 = null;
            }
            Object object3 = this.K;
            if (object3 != null) {
                string2 = ((go.a)object3).q();
            }
            float f11 = this.k0;
            object3 = Float.valueOf(f11);
            ak.p.a((String)object, (String)object2, string2, (Float)object3);
        }
    }

    private final void r2(String string2) {
        j1 j12;
        View view = this.T;
        if (view == null) {
            j1 j13;
            this.T = view = this.a.y.inflate();
            this.c1();
            view = this.T;
            Intrinsics.e(view);
            int n8 = R$id.tv_toast_1;
            view = (TextView)view.findViewById(n8);
            View view2 = this.T;
            Intrinsics.e(view2);
            int n9 = R$id.tv_toast_2;
            view2 = (TextView)view2.findViewById(n9);
            this.S = j13 = new j1((TextView)view, (TextView)view2);
        }
        if ((j12 = this.S) != null) {
            int n10 = 2;
            long l8 = 0L;
            j1.i(j12, string2, l8, n10, null);
        }
    }

    public static /* synthetic */ a s(LongVodPlayerView longVodPlayerView) {
        return LongVodPlayerView.g0(longVodPlayerView);
    }

    private final void s0() {
        boolean bl;
        this.y = bl = true;
        Object object = lg.a.a;
        Object object2 = TAG;
        Object object3 = "----handlePause, pause video";
        ((a$a)object).c((String)object2, (String)object3, bl);
        PlaybackInterceptionManager playbackInterceptionManager = null;
        this.setPauseViewStatus(false);
        object = this.e;
        object.pause();
        this.w2(false);
        bl = this.B;
        if (!bl && (playbackInterceptionManager = this.C0) != null) {
            object = this.K;
            object2 = this.a.p;
            object3 = this.n;
            playbackInterceptionManager.y((go.a)object, (PlaybackInterceptAdView)object2, (LongVodUiType)((Object)object3), null);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void s1(LongVodPlayerView object) {
        Throwable throwable2;
        block3: {
            block2: {
                try {
                    Object object2 = Result.Companion;
                    object2 = ((LongVodPlayerView)object).e;
                    boolean bl = object2.isPlaying();
                    if (!bl) break block2;
                    a$a a$a = lg.a.a;
                    String string2 = "VideoFloat-pip";
                    String string3 = "onAdClick resume auto pip";
                    int n8 = 4;
                    a$a.f(a$a, string2, string3, false, n8, null);
                    bl = true;
                    super.B2(bl);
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

    private final void s2(FragmentActivity fragmentActivity) {
        this.f0();
        LongVodTvProDialog longVodTvProDialog = this.H0;
        if (longVodTvProDialog != null) {
            longVodTvProDialog.dismissAllowingStateLoss();
        }
        longVodTvProDialog = new LongVodTvProDialog();
        Object object = this.j;
        longVodTvProDialog = longVodTvProDialog.c0((String)object);
        int n8 = this.getTvProDialogMaxHeight();
        longVodTvProDialog = longVodTvProDialog.d0(n8);
        object = new l0(this);
        longVodTvProDialog = longVodTvProDialog.b0((Function0)object);
        longVodTvProDialog.X(fragmentActivity, "LongVodTvPro");
        this.H0 = longVodTvProDialog;
    }

    private final void setPauseViewStatus(boolean bl) {
        Object object = this.a.h.k;
        Object object2 = bl;
        ((View)object).setTag(object2);
        object = this.a.i.e;
        object2 = bl;
        ((View)object).setTag(object2);
        a$a a$a = lg.a.a;
        object = new StringBuilder();
        object2 = "setPauseViewStatus playing = ";
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(bl);
        String string2 = ((StringBuilder)object).toString();
        int n8 = 4;
        String string3 = TAG;
        a$a.f(a$a, string3, string2, false, n8, null);
        if (bl) {
            AppCompatImageView appCompatImageView = this.a.h.k;
            int n9 = R$mipmap.icon_player_pause;
            appCompatImageView.setImageResource(n9);
            appCompatImageView = this.a.h.c.d;
            n9 = R$drawable.ic_player_pause;
            appCompatImageView.setImageResource(n9);
            appCompatImageView = this.a.i.e;
            n9 = R$mipmap.icon_player_pause;
            appCompatImageView.setImageResource(n9);
        } else {
            AppCompatImageView appCompatImageView = this.a.h.k;
            int n10 = R$mipmap.icon_player_play;
            appCompatImageView.setImageResource(n10);
            appCompatImageView = this.a.h.c.d;
            n10 = R$drawable.ic_player_play;
            appCompatImageView.setImageResource(n10);
            appCompatImageView = this.a.i.e;
            n10 = R$mipmap.icon_player_play;
            appCompatImageView.setImageResource(n10);
        }
    }

    private final void setPlayerDataSourceAdPrepare(go.c object) {
        int n8;
        ao.e e9;
        Object object2;
        Object object3;
        this.U = object;
        Object object4 = ((go.c)object).f();
        int n9 = object4.length();
        if (n9 > 0) {
            object4 = new LinkedHashMap();
            object3 = "cookie";
            object2 = ((go.c)object).f();
            object4.put(object3, object2);
        } else {
            n9 = 0;
            object4 = null;
        }
        int bl = ak.k.k(((go.c)object).h()).hashCode();
        object2 = String.valueOf(bl);
        String string2 = ((go.c)object).h();
        Object object5 = ((go.c)object).b();
        Object object6 = this.p0((go.c)object);
        int n10 = 4;
        Object object7 = null;
        object3 = e9;
        e9 = new ao.e((String)object2, string2, 0, (PlayMimeType)((Object)object5), (MediaItem)object6, n10, null);
        object3 = MusicFloatManager.h;
        object2 = ((MusicFloatManager$a)object3).b();
        string2 = e9.e();
        ((MusicFloatManager)object2).C(string2);
        object3 = ((MusicFloatManager$a)object3).b();
        object2 = e9.i();
        ((MusicFloatManager)object3).B((MediaItem)object2);
        e9.q((Map)object4);
        object4 = lg.a.a;
        object3 = this.K;
        if (object3 != null) {
            int n11 = ((go.a)object3).l();
            object3 = n11;
        } else {
            boolean bl2 = false;
            object3 = null;
        }
        object2 = this.K;
        if (object2 != null) {
            n8 = ((go.a)object2).e();
            object2 = n8;
        } else {
            n8 = 0;
            object2 = null;
        }
        string2 = ((go.c)object).e();
        object7 = e9.e();
        object = ((go.c)object).h();
        object5 = new StringBuilder();
        object6 = "setPlayerDataSourceAdPrepare,  se:";
        ((StringBuilder)object5).append((String)object6);
        ((StringBuilder)object5).append(object3);
        ((StringBuilder)object5).append(" ep:");
        ((StringBuilder)object5).append(object2);
        ((StringBuilder)object5).append(", resolution:");
        ((StringBuilder)object5).append(string2);
        ((StringBuilder)object5).append("\uff0cid\uff1a");
        ((StringBuilder)object5).append((String)object7);
        object3 = ",url:";
        ((StringBuilder)object5).append((String)object3);
        ((StringBuilder)object5).append((String)object);
        object = ((StringBuilder)object5).toString();
        boolean bl3 = true;
        object2 = TAG;
        ((a$a)object4).c((String)object2, (String)object, bl3);
        this.S1();
        this.t0 = e9;
        this.e.clearScreen();
        this.e.setDataSource(e9);
        object = this.getContext();
        n9 = object instanceof AppCompatActivity;
        object = n9 != 0 ? (AppCompatActivity)object : null;
        if (object != null && (object3 = androidx.lifecycle.v.a((androidx.lifecycle.u)object)) != null) {
            object7 = new LongVodPlayerView$setPlayerDataSourceAdPrepare$1(this, null);
            int n12 = 3;
            object6 = null;
            n8 = 0;
            object2 = null;
            string2 = null;
            kotlinx.coroutines.i.d((kotlinx.coroutines.n0)object3, null, null, (Function2)object7, n12, null);
        }
    }

    public static /* synthetic */ void t(LongVodPlayerView longVodPlayerView) {
        LongVodPlayerView.W1(longVodPlayerView);
    }

    private final void t0(MotionEvent motionEvent, boolean bl) {
        LongVodUiType longVodUiType = this.n;
        LongVodUiType longVodUiType2 = LongVodUiType.LAND;
        if ((longVodUiType == longVodUiType2 || longVodUiType == (longVodUiType2 = LongVodUiType.MIDDLE)) && bl && motionEvent != null) {
            int n8 = com.blankj.utilcode.util.y.e() / 3;
            float f9 = motionEvent.getRawX();
            int n9 = (int)f9;
            boolean bl2 = jg.c.f();
            longVodUiType2 = null;
            int n10 = 2;
            if (n9 >= 0 && n9 <= n8) {
                LongVodPlayerView.m0(this, bl2, false, n10, null);
            } else {
                int n11 = n8 * n10;
                if (n9 > n11) {
                    boolean bl3 = bl2 ^ true;
                    LongVodPlayerView.m0(this, bl3, false, n10, null);
                } else {
                    this.s0();
                }
            }
        } else {
            this.s0();
        }
    }

    private final void t1() {
        Object object;
        Object object2 = this.a.l;
        Object object3 = "orLongVodPlayerBg";
        Intrinsics.g(object2, (String)object3);
        jg.c.g((View)object2);
        boolean bl2 = this.u0();
        if (bl2) {
            return;
        }
        bl2 = this.A;
        if (!bl2 && !(bl2 = this.E)) {
            object2 = Utils.a();
            int bl = R$string.long_vod_analysing_from;
            object2 = ((Context)object2).getString(bl);
            object3 = ((Context)Utils.a()).getResources();
            int n8 = R$array.long_vod_analysing_array;
            object3 = object3.getStringArray(n8);
            Intrinsics.g(object3, "getStringArray(...)");
            object = Random.Default;
            object3 = ArraysKt.y0(object3, (Random)object);
            object = new StringBuilder();
            ((StringBuilder)object).append((String)object2);
            ((StringBuilder)object).append(" [");
            ((StringBuilder)object).append(object3);
            ((StringBuilder)object).append("]");
            object2 = ((StringBuilder)object).toString();
            this.r2((String)object2);
        }
        long l8 = 0L;
        this.E2(l8);
        this.F1();
        bl2 = this.C;
        boolean bl = true;
        object = TAG;
        if (!bl2) {
            lg.a.a.c((String)object, "----onPrepare2PlayVideo, pause video", bl);
            this.e.pause();
            this.w2(false);
            return;
        }
        bl2 = this.n2();
        if (bl2 && (bl2 = this.B)) {
            object2 = lg.a.a;
            String string3 = "----onPrepare2PlayVideo, showMobileDataTips pause";
            ((a$a)object2).c((String)object, string3, bl);
        } else {
            this.w0();
            object2 = lg.a.a;
            String string2 = "onPrepare2PlayVideo, play";
            ((a$a)object2).c((String)object, string2, bl);
            object2 = this.e;
            object2.play();
        }
    }

    private static final Unit t2(LongVodPlayerView longVodPlayerView) {
        longVodPlayerView.E0 = false;
        longVodPlayerView.H0 = null;
        return Unit.a;
    }

    public static /* synthetic */ com.transsion.postdetail.util.o u(LongVodPlayerView longVodPlayerView) {
        return LongVodPlayerView.A1(longVodPlayerView);
    }

    private final boolean u0() {
        Object object = this.i;
        Object object2 = LongVodContentType.UGC_VIDEO_ONLINE;
        Object object3 = "flUGCAutoPlayGroup";
        boolean bl = false;
        if (object != object2) {
            this.m = false;
            object = this.a.i.b;
            Intrinsics.g(object, (String)object3);
            jg.c.g((View)object);
            return false;
        }
        boolean bl2 = this.l;
        if (!(bl2 || (bl2 = this.k) || (bl2 = ((MMKV)(object = com.transsion.baselib.report.launch.b.a.b())).getBoolean((String)(object2 = "k_UGC_VIDEO_AUTO_PLAY"), false)) || (bl2 = ((ak.o)(object = ak.o.a)).i()))) {
            this.m = bl2 = true;
            this.f2(false);
            object2 = this.a.i.b;
            Intrinsics.g(object2, (String)object3);
            jg.c.k((View)object2);
            object2 = this.a.i.g;
            object3 = new k0(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            bl = bl2;
        } else {
            this.m = false;
            object = this.a.i.b;
            Intrinsics.g(object, (String)object3);
            jg.c.g((View)object);
        }
        return bl;
    }

    private final void u1(go.b object) {
        Object object2;
        boolean bl;
        String string2;
        int n8;
        Object object3;
        boolean bl2;
        Object object4;
        block10: {
            object4 = this.q0.iterator();
            do {
                boolean n9 = object4.hasNext();
                n8 = 0;
                string2 = null;
                if (!n9) break block10;
            } while (!(bl2 = ((go.b)(object3 = (go.b)object4.next())).e()));
            ((go.b)object3).f(false);
        }
        object4 = ((Iterable)this.q0).iterator();
        boolean bl3 = false;
        object3 = null;
        while (true) {
            String string3;
            boolean bl4;
            bl2 = object4.hasNext();
            bl = true;
            if (!bl2) break;
            bl2 = bl4 + true;
            object2 = (go.b)object4.next();
            String string4 = ((go.b)object).d();
            boolean bl5 = Intrinsics.c(string4, string3 = ((go.b)object2).d());
            if (bl5) {
                ((go.b)object2).f(bl);
                object4 = this.a.h.u;
                string2 = ((go.b)object2).d();
                ((TextView)object4).setText(string2);
                n8 = bl4 ? 1 : 0;
                break;
            }
            bl4 = bl2;
        }
        object4 = lg.a.a;
        object3 = ((go.b)object).d();
        CharSequence charSequence = new StringBuilder();
        object2 = "onResolutionChange, content = ";
        charSequence.append((String)object2);
        charSequence.append((String)object3);
        charSequence.append(", selectedIndex = ");
        charSequence.append(n8);
        object3 = charSequence.toString();
        charSequence = TAG;
        ((a$a)object4).c((String)charSequence, (String)object3, bl);
        object4 = this.K;
        if (object4 != null) {
            boolean bl6;
            object3 = this.W;
            if (object3 != null) {
                charSequence = ((go.b)object).d();
                ((com.transsion.postdetail.layer.local.c0)object3).L((String)charSequence);
            }
            if (bl6 = ((go.a)object4).w()) {
                object3 = this.f0;
                if ((object = ((com.transsion.player.longvideo.helper.w)object3).d((go.a)object4, (go.b)object)) != null) {
                    object4 = this.f0;
                    object3 = ((go.c)object).e();
                    ((com.transsion.player.longvideo.helper.w)object4).f((String)object3);
                    object4 = this.K;
                    if (object4 != null) {
                        object3 = this.e;
                        long l8 = object3.getCurrentPosition();
                        ((go.a)object4).z(l8);
                    }
                    this.E = bl;
                    this.T1();
                    this.setPlayerDataSourceAdPrepare((go.c)object);
                }
            } else {
                object = this.n0;
                if (object != null) {
                    object4 = this.e;
                    object4.changeTrackSelection((mo.d)object, n8);
                }
            }
        }
    }

    private final void u2(boolean bl) {
        Object object;
        FragmentActivity fragmentActivity = this.X1();
        if (fragmentActivity == null) {
            return;
        }
        boolean bl2 = true;
        this.hideBottomController(bl2);
        Object object2 = this.n;
        LongVodUiType longVodUiType = LongVodUiType.LAND;
        if (object2 != longVodUiType) {
            LongVodTvProDialog longVodTvProDialog;
            if (!bl && (bl = this.E0) && (longVodTvProDialog = this.H0) != null) {
                return;
            }
            this.E0 = bl2;
            this.s2(fragmentActivity);
            return;
        }
        object2 = this.C0;
        boolean bl3 = false;
        longVodUiType = null;
        if (object2 != null) {
            object = ti.n.a.b();
            String string2 = "LongVodTvPro";
            ((PlaybackInterceptionManager)object2).W(false, string2, (String)object, bl2);
        }
        object2 = this.a.c;
        object = "flLandscapePremium";
        Intrinsics.g(object2, (String)object);
        boolean bl4 = this.E0;
        if (bl4 && (bl4 = Intrinsics.c(object = this.F0, object2)) && (object = this.G0) != null) {
            bl3 = bl2;
        }
        if (!bl && bl3) {
            jg.c.k((View)object2);
            return;
        }
        this.E0 = bl2;
        LongVodTvProDialog longVodTvProDialog = this.H0;
        if (longVodTvProDialog != null) {
            longVodTvProDialog.dismissAllowingStateLoss();
        }
        this.H0 = null;
        this.b0(fragmentActivity, (FrameLayout)object2);
    }

    public static /* synthetic */ void v(LongVodPlayerView longVodPlayerView) {
        LongVodPlayerView.w1(longVodPlayerView);
    }

    private static final void v0(LongVodPlayerView longVodPlayerView, View view) {
        longVodPlayerView.y2();
    }

    private static final void v1(LongVodPlayerView longVodPlayerView, go.b b9) {
        Object object = ok.c.a;
        Object object2 = longVodPlayerView.getClassTag();
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" --> onResolutionTipFailedFromDialog() --> \u5206\u8fa8\u7387\u9762\u677f\u5f00\u901a\u4f1a\u5458\u5931\u8d25\uff0c\u7ee7\u7eed\u6fc0\u52b1\u573a\u666f --> config = ");
        ((StringBuilder)object3).append(b9);
        object2 = ((StringBuilder)object3).toString();
        ((ok.c)object).a((String)object2);
        object = longVodPlayerView.getContext();
        boolean bl = object instanceof AppCompatActivity;
        object = bl ? (AppCompatActivity)object : null;
        if (object != null) {
            longVodPlayerView.s0();
            object2 = ResolutionMemberManager.a;
            object3 = ((FragmentActivity)object).getSupportFragmentManager();
            object = "getSupportFragmentManager(...)";
            Intrinsics.g(object3, (String)object);
            MemberSource memberSource = MemberSource.SOURCE_STREAM_RESOLUTION_DIALOG;
            go.a a9 = longVodPlayerView.K;
            String string2 = longVodPlayerView.j;
            LongVodPlayerView$i longVodPlayerView$i = new LongVodPlayerView$i(longVodPlayerView, b9);
            ((ResolutionMemberManager)object2).h((FragmentManager)object3, memberSource, a9, string2, longVodPlayerView$i);
        }
    }

    static /* synthetic */ void v2(LongVodPlayerView longVodPlayerView, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        longVodPlayerView.u2(bl);
    }

    public static /* synthetic */ void w(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.I0(longVodPlayerView, view);
    }

    private final void w0() {
        boolean bl;
        Object object = this.K;
        if (object != null && (object = ((go.a)object).j()) != null && (object = (go.c)CollectionsKt.k0((List)object)) != null) {
            bl = ((go.c)object).i();
        } else {
            bl = false;
            object = null;
        }
        if (bl) {
            return;
        }
        object = this.a.k;
        Intrinsics.g(object, "orLongVodIvBg");
        jg.c.g((View)object);
    }

    private static final void w1(LongVodPlayerView longVodPlayerView) {
        Object object = ok.c.a;
        Object object2 = longVodPlayerView.getClassTag();
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" --> onResolutionTipFailedFromMemberTipView() --> \u53f3\u4e0b\u89d2\u63d0\u793a\u5f00\u901a\u4f1a\u5458\u5931\u8d25\uff0c\u7ee7\u7eed\u6fc0\u52b1\u573a\u666f");
        object2 = ((StringBuilder)object3).toString();
        ((ok.c)object).a((String)object2);
        object = longVodPlayerView.getContext();
        boolean bl = object instanceof AppCompatActivity;
        object = bl ? (AppCompatActivity)object : null;
        if (object != null) {
            longVodPlayerView.s0();
            object2 = ResolutionMemberManager.a;
            object3 = ((FragmentActivity)object).getSupportFragmentManager();
            object = "getSupportFragmentManager(...)";
            Intrinsics.g(object3, (String)object);
            MemberSource memberSource = MemberSource.SOURCE_STREAM_RESOLUTION_DIALOG;
            go.a a9 = longVodPlayerView.K;
            String string2 = longVodPlayerView.j;
            LongVodPlayerView$j longVodPlayerView$j = new LongVodPlayerView$j(longVodPlayerView);
            ((ResolutionMemberManager)object2).h((FragmentManager)object3, memberSource, a9, string2, longVodPlayerView$j);
        }
    }

    private final void w2(boolean bl) {
        boolean bl2 = this.w;
        if (bl2 == bl) {
            return;
        }
        this.w = bl;
        if (bl) {
            bl = this.x;
            if (!bl) {
                this.K1();
                bl = true;
                this.q1(bl);
                a$a a$a = lg.a.a;
                int n8 = 4;
                String string2 = TAG;
                String string3 = "showVideoLoading visible";
                a$a.f(a$a, string2, string3, false, n8, null);
            }
        } else {
            a$a a$a = lg.a.a;
            int n9 = 4;
            String string4 = TAG;
            String string5 = "showVideoLoading gone";
            a$a.f(a$a, string4, string5, false, n9, null);
            bl = false;
            this.q1(false);
        }
    }

    public static /* synthetic */ void x(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.N0(longVodPlayerView, view);
    }

    private final void x0() {
        Object object;
        boolean bl = this.v;
        String string2 = "getRoot(...)";
        int n8 = 8;
        if (!bl) {
            object = this.a.j.b();
            Intrinsics.g(object, string2);
            ((View)object).setVisibility(n8);
        }
        if ((object = this.c0) != null) {
            object.g(false);
        }
        object = this.a.h.l;
        Intrinsics.g(object, "ivLock");
        ((View)object).setVisibility(n8);
        object = this.a.h.d;
        Intrinsics.g(object, "clBottomControl");
        ((View)object).setVisibility(n8);
        object = this.a.h.c.b();
        Intrinsics.g(object, string2);
        ((View)object).setVisibility(n8);
        object = this.a.h.h;
        Intrinsics.g(object, "groupControlPk");
        ((View)object).setVisibility(n8);
        object = this.a.h.y;
        Intrinsics.g(object, "tvPlayNext");
        ((View)object).setVisibility(n8);
        object = this.a.h.p;
        Intrinsics.g(object, "landGradientTop");
        ((View)object).setVisibility(n8);
        object = this.a.h.o;
        Intrinsics.g(object, "landGradientBottom");
        ((View)object).setVisibility(n8);
        object = this.a.i.k;
        Intrinsics.g(object, "middleGradientTop");
        ((View)object).setVisibility(n8);
        object = this.a.i.j;
        Intrinsics.g(object, "middleGradientBottom");
        ((View)object).setVisibility(n8);
        object = this.a.i.i;
        Intrinsics.g(object, "llMiddleBottomController");
        ((View)object).setVisibility(n8);
    }

    private final void x1() {
        ConstraintLayout constraintLayout = this.a.j.b();
        String string2 = "getRoot(...)";
        Intrinsics.g(constraintLayout, string2);
        int n8 = constraintLayout.getVisibility();
        int n9 = 1;
        if (n8 == 0) {
            a$a a$a = lg.a.a;
            int n10 = 4;
            String string3 = TAG;
            String string4 = "onSingleTap hideBottomController ";
            a$a.f(a$a, string3, string4, false, n10, null);
            this.hideBottomController(n9 != 0);
        } else {
            a$a a$a = lg.a.a;
            int n11 = 4;
            String string5 = TAG;
            String string6 = "onSingleTap showBottomController ";
            a$a.f(a$a, string5, string6, false, n11, null);
            n8 = 0;
            constraintLayout = null;
            Object var5_6 = null;
            LongVodPlayerView.g2(this, false, n9, null);
        }
    }

    private static final com.transsion.postdetail.ui.dialog.o x2(LongVodPlayerView object) {
        object = ((View)object).getContext();
        Intrinsics.f(object, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        object = (FragmentActivity)object;
        v0 v02 = new v0((y0)object);
        return (com.transsion.postdetail.ui.dialog.o)v02.a(com.transsion.postdetail.ui.dialog.o.class);
    }

    public static /* synthetic */ void y(LongVodPlayerView longVodPlayerView, View view) {
        LongVodPlayerView.T0(longVodPlayerView, view);
    }

    private final void y0() {
        this.E0 = false;
        this.f0();
        LongVodTvProDialog longVodTvProDialog = this.H0;
        if (longVodTvProDialog != null) {
            longVodTvProDialog.dismissAllowingStateLoss();
        }
        this.H0 = null;
    }

    private final void y1(go.b object) {
        if ((object = StringsKt.t(((go.b)object).d())) != null) {
            float f9 = ((Number)object).floatValue();
            com.transsion.player.ui.longvideo.a a9 = this.e;
            a9.setSpeed(f9);
        }
    }

    private final void y2() {
        this.z0();
        this.t1();
    }

    public static /* synthetic */ void z(LongVodPlayerView longVodPlayerView, go.b b9) {
        LongVodPlayerView.v1(longVodPlayerView, b9);
    }

    private final void z0() {
        this.l = true;
        this.m = false;
        FrameLayout frameLayout = this.a.i.b;
        Intrinsics.g(frameLayout, "flUGCAutoPlayGroup");
        jg.c.g(frameLayout);
    }

    private final void z1() {
        a$b a$b = this.c0;
        if (a$b != null) {
            go.a a9 = this.K;
            a$b.f(a9);
        }
    }

    private static final UGCVideoDetailPlayDao z2() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).C1();
    }

    public final void backClick(boolean n8, boolean bl) {
        boolean bl2 = this.E0;
        if (bl2) {
            this.y0();
            return;
        }
        Enum enum_ = this.n;
        LongVodUiType longVodUiType = LongVodUiType.MIDDLE;
        int n9 = 1;
        String string2 = "null cannot be cast to non-null type android.app.Activity";
        boolean bl3 = false;
        if (enum_ != longVodUiType) {
            Object object = LongVodUiType.LAND;
            if (enum_ == object) {
                object = this.getContext();
                Intrinsics.f(object, string2);
                object = (Activity)object;
                ImmersionBar immersionBar = ImmersionBar.with((Activity)object);
                enum_ = BarHide.FLAG_SHOW_BAR;
                immersionBar = immersionBar.hideBar((BarHide)enum_);
                immersionBar.init();
                ((Activity)object).setRequestedOrientation(n9);
            }
            object = this.a.u;
            ((View)object).setPadding(0, 0, 0, 0);
            this.n = longVodUiType;
            this.a2(false, longVodUiType);
        } else if (n8) {
            Object object;
            if (bl && (object = this.D0) != null && (n8 = ((com.transsion.player.longvideo.intercept.c)object).k()) == n9) {
                return;
            }
            object = this.c0;
            if (object != null) {
                FloatActionType floatActionType = FloatActionType.BACK;
                bl3 = object.c(floatActionType);
            }
            if (!bl3) {
                object = this.getContext();
                Intrinsics.f(object, string2);
                object = (Activity)object;
                ((Activity)object).finish();
            }
        }
    }

    public long currentPosition() {
        return this.e.getCurrentPosition();
    }

    public void exitFullScreen() {
        Object object = this.n;
        LongVodUiType longVodUiType = LongVodUiType.MIDDLE;
        if (object != longVodUiType) {
            object = this.a.h.l;
            boolean n8 = ((View)object).isSelected();
            if (n8) {
                object = this.a.h.l;
                ((View)object).performClick();
            }
            int n9 = 2;
            longVodUiType = null;
            LongVodPlayerView.backClick$default(this, false, false, n9, null);
        }
    }

    public void floatBack2ExitPage(com.transsion.player.orplayer.g g9, ORPlayerView oRPlayerView) {
        Intrinsics.h(g9, "orPlayer");
        Intrinsics.h(oRPlayerView, "playerView");
    }

    public PlaybackInterceptionManager getPlaybackInterceptionManager() {
        return this.C0;
    }

    public com.transsion.player.orplayer.g getPlayer() {
        return this.e.getOrPlayer();
    }

    public ORPlayerView getPlayerView() {
        return this.V;
    }

    public go.c getPlayingStream() {
        return this.U;
    }

    public SimpleSubtitleView getSubtitleView() {
        return this.a.t;
    }

    public ViewGroup getSubtitleViewGroup() {
        return this.a.f;
    }

    public void hasNextEpisode(boolean bl) {
        this.D = bl;
        View view = this.a.h.d;
        String string2 = "clBottomControl";
        Intrinsics.g(view, string2);
        int n8 = view.getVisibility();
        if (n8 == 0) {
            view = this.a.h.y;
            string2 = "tvPlayNext";
            Intrinsics.g(view, string2);
            int n9 = this.D;
            if (n9 != 0) {
                n9 = 0;
                string2 = null;
            } else {
                n9 = 8;
            }
            view.setVisibility(n9);
            this.N1();
        }
    }

    public void hideBottomController(boolean bl) {
        boolean bl2 = com.blankj.utilcode.util.c.l();
        if (bl2) {
            if (bl) {
                this.x0();
            } else {
                Object object = this.e;
                bl = object.isPlaying();
                if (bl) {
                    object = this.P;
                    Runnable runnable2 = this.P0;
                    ((Handler)object).removeCallbacks(runnable2);
                    object = this.P;
                    runnable2 = this.P0;
                    long l8 = 3000L;
                    ((Handler)object).postDelayed(runnable2, l8);
                }
            }
        }
    }

    public void init(String object, LongVodPageType object2, String object3, FrameLayout object4, ViewGroup viewGroup, List object5, LongVodContentType longVodContentType) {
        boolean bl;
        boolean bl2;
        Intrinsics.h(object, "pageName");
        Intrinsics.h(object2, "pageType");
        Intrinsics.h(object5, "dubs");
        Intrinsics.h((Object)longVodContentType, "contentType");
        Object object6 = ko.l0.a.p();
        boolean bl3 = false;
        if (object6 != null && (bl2 = ((Boolean)(object6 = (Boolean)object6.invoke())).booleanValue()) == (bl = true)) {
            bl3 = bl;
        }
        this.H = bl3;
        this.i = longVodContentType;
        this.j = object;
        this.g = object2;
        this.O = object4;
        this.y0 = object5;
        this.h = object3;
        object3 = lg.a.a;
        object4 = new StringBuilder();
        object5 = "init,pageName:";
        ((StringBuilder)object4).append((String)object5);
        ((StringBuilder)object4).append((String)object);
        ((StringBuilder)object4).append(", pageType:");
        ((StringBuilder)object4).append(object2);
        ((StringBuilder)object4).append(" ");
        String string2 = ((StringBuilder)object4).toString();
        int n8 = 4;
        a$a.f((a$a)object3, TAG, string2, false, n8, null);
        String string3 = "premium_p";
        string2 = "LongVodPlayerView --> init(\u64ad\u653e\u5668\u521d\u59cb\u5316)";
        a$a.f((a$a)object3, string3, string2, false, n8, null);
        this.d1();
        this.A0();
        this.X0();
        this.C0();
        this.D0 = object = new com.transsion.player.longvideo.intercept.c();
        ((com.transsion.player.longvideo.intercept.c)object).j((LongVodPageType)((Object)object2));
        object = this.D0;
        if (object != null) {
            ((com.transsion.player.longvideo.intercept.c)object).i(this);
        }
        if ((object = this.D0) != null) {
            ((com.transsion.player.longvideo.intercept.c)object).g();
        }
        this.a1(viewGroup);
        this.D0();
        object = this.getOrientationEventListener();
        if (object != null) {
            ((OrientationEventListener)object).enable();
        }
        this.B0();
        com.transsion.ad.strategy.b.a.c(this);
        object = com.transsion.mbwidget.d.a;
        object2 = new LongVodPlayerView$d(this);
        ((com.transsion.mbwidget.d)object).r((com.transsion.mbwidget.guide.a)object2);
    }

    public final void initAdHelper(String string2) {
        com.transsion.player.longvideo.intercept.c c9 = this.D0;
        if (c9 != null) {
            c9.h(string2);
        }
    }

    public boolean isPressedPause() {
        return this.y;
    }

    public void onAdClick(AdPlans object) {
        a$a.f(lg.a.a, "VideoFloat-pip", "onAdClick stop auto pip", false, 4, null);
        this.B2(false);
        object = new h0(this);
        this.postDelayed((Runnable)object, 3000L);
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Object object = this.getContext();
        String string2 = "getContext(...)";
        Intrinsics.g(object, string2);
        boolean bl = com.transsion.baseui.util.b.a((Context)object);
        if (!bl) {
            object = this.getScreenHelper();
            ((ScreenRotationHelper)object).h();
        }
    }

    public boolean onBackPressed() {
        int n8 = this.E0;
        boolean bl = true;
        if (n8 != 0) {
            this.y0();
            return bl;
        }
        LongVodUiType longVodUiType = this.n;
        LongVodUiType longVodUiType2 = LongVodUiType.MIDDLE;
        if (longVodUiType != longVodUiType2) {
            n8 = 3;
            LongVodPlayerView.backClick$default(this, false, false, n8, null);
        } else {
            LongVodPlayerView.backClick$default(this, false, bl, bl ? 1 : 0, null);
            bl = false;
        }
        return bl;
    }

    public void onBackgroundStatusChange(boolean bl) {
        if (bl) {
            Object object = lg.a.a;
            String string2 = TAG;
            String string3 = "app\u9000\u81f3\u540e\u53f0 \u4e0a\u62a5\u57cb\u70b9";
            boolean bl2 = true;
            ((a$a)object).c(string2, string3, bl2);
            object = this.e;
            bl = object.isPlaying();
            if (bl) {
                object = null;
                this.C = false;
                bl = this.k1();
                if (!bl) {
                    object = this.e;
                    object.pause();
                }
                this.H1();
            }
            this.c2();
            object = this.W;
            if (object != null) {
                ((com.transsion.postdetail.layer.local.c0)object).b(bl2);
            }
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Object object = this.getContext();
        String string2 = "getContext(...)";
        Intrinsics.g(object, string2);
        boolean bl = com.transsion.baseui.util.b.a((Context)object);
        if (!bl) {
            object = this.getScreenHelper();
            ((ScreenRotationHelper)object).l();
        }
    }

    public void onHandlePause() {
        Object object = lg.a.a;
        String string2 = TAG;
        String string3 = "onHandlePause";
        boolean bl = true;
        ((a$a)object).c(string2, string3, bl);
        object = null;
        this.C = false;
        this.y = bl;
        boolean bl2 = this.k1();
        if (!bl2) {
            object = this.e;
            object.pause();
        }
        this.H1();
    }

    public void onHandlePlay() {
        a$a a$a = lg.a.a;
        String string2 = TAG;
        String string3 = "onHandlePlay";
        boolean bl = true;
        a$a.c(string2, string3, bl);
        this.C = bl;
        boolean bl2 = this.B;
        if (!bl2) {
            bl2 = false;
            a$a = null;
            int n8 = 3;
            string3 = null;
            LongVodPlayerView.I2(this, null, false, n8, null);
        }
    }

    public void onPageDestroy() {
        int n8 = 1;
        this.p0 = n8;
        this.c2();
        Object object = lg.a.a;
        String string2 = "\u9875\u9762\u5173\u95ed \u4e0a\u62a5\u57cb\u70b9";
        ((a$a)object).c(TAG, string2, n8 != 0);
        object = this.W;
        if (object != null) {
            string2 = null;
            com.transsion.postdetail.layer.local.c0.c((com.transsion.postdetail.layer.local.c0)object, false, n8, null);
        }
        Object object2 = this.e;
        object = this.N0;
        object2.removePlayerListener((com.transsion.player.orplayer.f)object);
        object2 = this.d0;
        if (object2 != null) {
            ((LongVodSubtitleHelper)object2).R();
        }
        this.A2();
        this.S1();
        com.transsion.ad.strategy.b.a.m(this);
        com.transsion.mbwidget.d.a.r(null);
        object2 = this.C0;
        if (object2 != null) {
            ((PlaybackInterceptionManager)object2).w();
        }
        this.a.h.r.destroy();
        this.y0();
        object2 = this.D0;
        if (object2 != null) {
            ((com.transsion.player.longvideo.intercept.c)object2).c();
        }
    }

    public void onPipModeChanged(boolean bl) {
        com.transsion.postdetail.layer.local.c0 c02 = this.W;
        if (c02 != null) {
            c02.D(bl);
        }
    }

    public final void onResolutionTipFailedFromDialog(go.b object) {
        boolean bl;
        Intrinsics.h(object, "config");
        Object object2 = ak.o.a;
        boolean n8 = ((ak.o)object2).g();
        if (!n8 && !(bl = ((ak.g)(object2 = ak.g.a)).b())) {
            object2 = PSActivateManager.a;
            boolean bl2 = ((PSActivateManager)object2).d();
            int n9 = 2;
            if (!bl2) {
                object = lg.a.a;
                object2 = this.getClassTag();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)object2);
                stringBuilder.append(" --> onResolutionTipFailedFromDialog() --> \u5206\u8fa8\u7387\u9762\u677f \u5f00\u901a\u4f1a\u5458\u5931\u8d25 \u540e\u7eed\u903b\u8f91 --> \u6ca1\u6709\u6fc0\u6d3b\u5e7f\u544a\uff0c\u76f4\u63a5\u8fd4\u56de");
                object2 = stringBuilder.toString();
                a$a.g((a$a)object, (String)object2, false, n9, null);
                return;
            }
            object2 = yx.a.a;
            Object object3 = MemberSource.SOURCE_STREAM_RESOLUTION_DIALOG;
            boolean bl3 = ((yx.a)object2).k((MemberSource)object3);
            if (bl3) {
                object = lg.a.a;
                object2 = this.getClassTag();
                object3 = new StringBuilder();
                ((StringBuilder)object3).append((String)object2);
                ((StringBuilder)object3).append(" --> onResolutionTipFailedFromDialog() --> \u5206\u8fa8\u7387 --> \u6ca1\u6709\u5f00\u542f\uff0c\u76f4\u63a5\u8fd4\u56de");
                object2 = ((StringBuilder)object3).toString();
                a$a.g((a$a)object, (String)object2, false, n9, null);
                return;
            }
            int n10 = 3;
            LongVodPlayerView.backClick$default(this, false, false, n10, null);
            object2 = ok.c.a;
            String string2 = "LongVdPlayerConfigDialog --> \u6a2a\u7ad6\u5c4f\u5207\u6362\u5b8c\u6210";
            ((ok.c)object2).a(string2);
            object2 = new p0(this, (go.b)object);
            long l8 = 500L;
            this.postDelayed((Runnable)object2, l8);
        }
    }

    public final void onResolutionTipFailedFromMemberTipView() {
        boolean bl;
        Object object = ak.o.a;
        boolean n8 = ((ak.o)object).g();
        if (!n8 && !(bl = ((ak.g)(object = ak.g.a)).b())) {
            object = PSActivateManager.a;
            boolean bl2 = ((PSActivateManager)object).d();
            int n9 = 2;
            if (!bl2) {
                object = lg.a.a;
                String string2 = this.getClassTag();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(" --> onResolutionTipFailedFromDialog() --> \u5206\u8fa8\u7387\u9762\u677f \u5f00\u901a\u4f1a\u5458\u5931\u8d25 \u540e\u7eed\u903b\u8f91 --> \u6ca1\u6709\u6fc0\u6d3b\u5e7f\u544a\uff0c\u76f4\u63a5\u8fd4\u56de");
                string2 = stringBuilder.toString();
                a$a.g((a$a)object, string2, false, n9, null);
                return;
            }
            object = yx.a.a;
            Object object2 = MemberSource.SOURCE_STREAM_RESOLUTION_TIP;
            boolean bl3 = ((yx.a)object).k((MemberSource)object2);
            if (bl3) {
                object = lg.a.a;
                object2 = this.getClassTag();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)object2);
                stringBuilder.append(" --> onResolutionTipFailedFromDialog() --> \u53f3\u4e0b\u89d2 --> \u6ca1\u6709\u5f00\u542f\uff0c\u76f4\u63a5\u8fd4\u56de");
                object2 = stringBuilder.toString();
                a$a.g((a$a)object, (String)object2, false, n9, null);
                return;
            }
            int n10 = 3;
            LongVodPlayerView.backClick$default(this, false, false, n10, null);
            object = ok.c.a;
            String string3 = "LongVdPlayerConfigDialog --> \u6a2a\u7ad6\u5c4f\u5207\u6362\u5b8c\u6210";
            ((ok.c)object).a(string3);
            object = new o0(this);
            long l8 = 500L;
            this.postDelayed((Runnable)object, l8);
        }
    }

    public void onSaveHistory() {
        Object object = this.g;
        Enum enum_ = LongVodPageType.TRAILER;
        if (object == enum_) {
            return;
        }
        long l8 = this.s;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 <= 0) {
            return;
        }
        object = this.K;
        enum_ = this.i;
        LongVodContentType longVodContentType = LongVodContentType.UGC_VIDEO_ONLINE;
        if (enum_ != longVodContentType && enum_ != (longVodContentType = LongVodContentType.UGC_VIDEO_LOCAL)) {
            kotlinx.coroutines.n0 n02 = this.w0;
            LongVodPlayerView$onSaveHistory$1 longVodPlayerView$onSaveHistory$1 = new LongVodPlayerView$onSaveHistory$1((go.a)object, this, null);
            kotlinx.coroutines.i.d(n02, null, null, longVodPlayerView$onSaveHistory$1, 3, null);
            return;
        }
        this.Y1();
    }

    public void onViewPause() {
        Object object = this.C0;
        if (object != null) {
            ((PlaybackInterceptionManager)object).P();
        }
        object = lg.a.a;
        String string2 = "onViewPause";
        boolean bl = true;
        String string3 = TAG;
        ((a$a)object).c(string3, string2, bl);
        object = null;
        this.C = false;
        boolean bl2 = this.k1();
        if (!bl2) {
            object = this.e;
            object.pause();
        }
        this.H1();
    }

    public void onViewResume() {
        block5: {
            Object object;
            block7: {
                block6: {
                    int n8;
                    object = this.C0;
                    if (object != null) {
                        ((PlaybackInterceptionManager)object).Q();
                    }
                    object = lg.a.a;
                    String string2 = TAG;
                    String string3 = "onViewResume";
                    boolean bl = true;
                    ((a$a)object).c(string2, string3, bl);
                    this.C = bl;
                    object = this.getOrientationEventListener();
                    if (object != null) {
                        ((OrientationEventListener)object).enable();
                    }
                    if ((n8 = this.y) != 0 || (n8 = ((nh.m)(object = nh.m.a)).e()) == 0 || (n8 = ((ox.c)(object = ox.c.a)).d()) != 0 || (n8 = this.z0) != 0 || (n8 = this.B0) != 0) break block5;
                    object = this.a.i.b;
                    string2 = "flUGCAutoPlayGroup";
                    Intrinsics.g(object, string2);
                    n8 = ((View)object).getVisibility();
                    if (n8 == 0) break block5;
                    object = this.a.n;
                    string2 = "playbackInterceptView";
                    Intrinsics.g(object, string2);
                    n8 = ((View)object).getVisibility();
                    if (n8 == 0) break block6;
                    object = this.a.p;
                    string2 = "startInterceptView";
                    Intrinsics.g(object, string2);
                    n8 = ((View)object).getVisibility();
                    if (n8 != 0) break block7;
                }
                return;
            }
            object = this.e;
            object.play();
        }
    }

    public void release() {
        int n8 = 0;
        Object object = null;
        this.I = false;
        boolean bl = this.k1();
        boolean bl2 = true;
        String string2 = TAG;
        if (!bl) {
            Object object2 = lg.a.a;
            ((a$a)object2).c(string2, "release player", bl2);
            com.transsion.videofloat.manager.a0 a02 = com.transsion.videofloat.manager.a0.a;
            com.transsion.player.orplayer.g g9 = this.getPlayer();
            boolean bl3 = a02.c(g9);
            if (bl3) {
                ((a$a)object2).c(string2, "\u64ad\u653e\u5668\u5728\u7f13\u5b58\u4e2d\uff0c\u540e\u7eed\u8981\u7528\u5230\uff0c\u4e0d\u80fdrelease", bl2);
                this.e.clearSurfaceOnly();
                return;
            }
            object2 = this.e;
            Object object3 = this.U;
            if (object3 != null) {
                object3 = ((go.c)object3).h();
            } else {
                bl2 = false;
                object3 = null;
            }
            if (object3 != null) {
                n8 = object3.hashCode();
            }
            object = String.valueOf(n8);
            object2.release((String)object);
        } else {
            object = lg.a.a;
            String string3 = "music release clearSurfaceOnly";
            ((a$a)object).c(string2, string3, bl2);
            object = this.e;
            object.clearSurfaceOnly();
        }
    }

    public void removeNoNetError() {
        this.K1();
    }

    public void replay() {
        this.J2();
    }

    public void reset() {
        boolean bl = this.F;
        if (!bl) {
            return;
        }
        a$a a$a = lg.a.a;
        String string2 = "player reset";
        boolean bl2 = true;
        a$a.c(TAG, string2, bl2);
        bl = false;
        a$a = null;
        this.A = false;
        this.I = false;
        this.p0 = bl2;
        Object object = this.d0;
        if (object != null) {
            ((LongVodSubtitleHelper)object).Z();
        }
        if ((object = this.e0) != null) {
            ((com.transsion.player.longvideo.helper.j)object).c();
        }
        this.e.reset();
        this.S1();
        this.E2(0L);
        this.setPauseViewStatus(false);
    }

    public final void setAudioSelectCallback(Function1 function1) {
        this.x0 = function1;
    }

    public void setCallback(a$b a$b) {
        Intrinsics.h(a$b, "callback");
        this.c0 = a$b;
        com.transsion.player.longvideo.helper.g g9 = this.g0;
        if (g9 != null) {
            g9.d(a$b);
        }
    }

    public void setDataSource(go.a a9) {
        LongVodPlayerView$m longVodPlayerView$m;
        Object object;
        ho.j j8;
        long l8;
        Intrinsics.h(a9, "bean");
        boolean bl = false;
        Object object2 = null;
        this.B = false;
        this.I = false;
        this.s = l8 = 0L;
        Object object3 = this.h0;
        if (object3 != null) {
            ((com.transsion.player.longvideo.helper.u)object3).E();
        }
        this.B0 = false;
        this.E2(l8);
        Object object4 = this.C0;
        if (object4 != null) {
            j8 = this.a;
            object = this.J0;
            String string2 = this.j;
            longVodPlayerView$m = new LongVodPlayerView$m(this);
            ((PlaybackInterceptionManager)object4).T(a9, j8, (FrameLayout)object, string2, longVodPlayerView$m);
        }
        Object object5 = this.h;
        this.W0((String)object5, a9);
        this.y0 = object5 = a9.a();
        this.D2();
        Object object6 = lg.a.a;
        boolean bl2 = this.F;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("setDataSource,  isNewPlayer\uff1a");
        ((StringBuilder)object3).append(bl2);
        object4 = ((StringBuilder)object3).toString();
        int n8 = 4;
        object = null;
        a$a.f((a$a)object6, TAG, (String)object4, false, n8, null);
        this.onSaveHistory();
        object5 = this.K;
        int n9 = 1;
        object3 = null;
        if (object5 != null) {
            this.c2();
            object5 = this.W;
            if (object5 != null) {
                com.transsion.postdetail.layer.local.c0.c((com.transsion.postdetail.layer.local.c0)object5, false, n9, null);
            }
            if ((object2 = this.W) != null) {
                ((com.transsion.postdetail.layer.local.c0)object2).g();
            }
        }
        this.p0 = n9;
        this.K = a9;
        object2 = this.W;
        if (object2 != null) {
            object5 = a9.i();
            ((com.transsion.postdetail.layer.local.c0)object2).J((String)object5);
        }
        if ((object2 = this.W) != null) {
            bl2 = this.S0;
            ((com.transsion.postdetail.layer.local.c0)object2).G(bl2);
        }
        this.j = object2 = a9.i();
        object5 = this.a.h.n;
        object6 = this.K;
        object4 = "";
        if (object6 == null || (object6 = ((go.a)object6).o()) == null) {
            object6 = object4;
        }
        ((ImmScaleView)object5).setPageParams((String)object2, (String)object6);
        object2 = this.a.h.A;
        object5 = this.j;
        object6 = this.K;
        if (object6 != null && (object6 = ((go.a)object6).o()) != null) {
            object4 = object6;
        }
        ((ImmSpeedView)object2).setPageParams((String)object5, (String)object4);
        object2 = this.a.h.n;
        object5 = this.K;
        if (object5 != null) {
            object5 = ((go.a)object5).q();
        } else {
            bl2 = false;
            object5 = null;
        }
        ((ImmScaleView)object2).setOps((String)object5);
        object2 = this.a.h.A;
        object5 = this.K;
        if (object5 != null) {
            object5 = ((go.a)object5).q();
        } else {
            bl2 = false;
            object5 = null;
        }
        ((ImmSpeedView)object2).setOps((String)object5);
        this.F2(a9);
        bl = this.F;
        if (bl) {
            this.h2();
        }
        if (bl2 = (object2 = this.getContext()) instanceof AppCompatActivity) {
            object2 = (AppCompatActivity)object2;
        } else {
            bl = false;
            object2 = null;
        }
        if (object2 != null && (object4 = androidx.lifecycle.v.a((androidx.lifecycle.u)object2)) != null) {
            object = new LongVodPlayerView$setDataSource$2(this, a9, null);
            int n10 = 3;
            longVodPlayerView$m = null;
            n8 = 0;
            j8 = null;
            kotlinx.coroutines.i.d((kotlinx.coroutines.n0)object4, null, null, (Function2)object, n10, null);
        }
    }

    public final void setFeedBackVisible(boolean bl) {
        AppCompatTextView appCompatTextView = this.a.j.d;
        Intrinsics.g(appCompatTextView, "tvFeedback");
        jg.c.j(appCompatTextView, bl);
        appCompatTextView = this.a.j.e;
        String string2 = "tvPro";
        Intrinsics.g(appCompatTextView, string2);
        jg.c.j(appCompatTextView, bl);
        this.R1();
        if (!bl) {
            this.y0();
        }
    }

    public void setFloatIsShow(boolean bl) {
        this.G = bl;
    }

    public void setFragmentId(String string2) {
        Intrinsics.h(string2, "fragmentId");
        this.J = string2;
    }

    public final void setMusicLikedFragment(boolean bl) {
        this.S0 = bl;
    }

    public final void setPortraitPremiumView(FrameLayout frameLayout) {
        this.J0 = frameLayout;
    }

    public void setSpeed(float f9) {
        this.e.setSpeed(f9);
        Object object = this.a.h.A;
        int n8 = 2;
        ImmSpeedView.updateSpeed$default((ImmSpeedView)object, f9, false, n8, null);
        object = this.d0;
        if (object != null) {
            ((LongVodSubtitleHelper)object).j0(f9);
        }
    }

    public void showNoNetError() {
        LongVodPlayerView.j2(this, false, 1, null);
    }

    public void showReplay() {
        boolean bl = this.j1();
        if (bl) {
            return;
        }
        Object object = this.n;
        Object object2 = LongVodUiType.MIDDLE;
        if (object == object2) {
            bl = true;
            this.hideBottomController(bl);
        } else {
            this.f2(false);
        }
        this.setPauseViewStatus(false);
        this.M1();
        object = this.N;
        if (object == null) {
            object = this.a.x.inflate();
            this.N = object;
        }
        if ((object = this.N) != null) {
            jg.c.k((View)object);
        }
        if ((object = this.N) != null) {
            object2 = this.n;
            LongVodUiType longVodUiType = LongVodUiType.LAND;
            if (object2 == longVodUiType) {
                this.j0 = false;
            }
            int n8 = R$id.tv_replay;
            object = (TextView)((View)object).findViewById(n8);
            object2 = new k(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public final void showResolutionIntercept(go.b object, String string2) {
        LifecycleCoroutineScope lifecycleCoroutineScope;
        String string3 = "config";
        Intrinsics.h(object, string3);
        Intrinsics.h(string2, "sceneId");
        object = this.getContext();
        boolean bl = object instanceof AppCompatActivity;
        object = bl ? (AppCompatActivity)object : null;
        if (object != null && (lifecycleCoroutineScope = androidx.lifecycle.v.a((androidx.lifecycle.u)object)) != null) {
            LongVodPlayerView$showResolutionIntercept$1 longVodPlayerView$showResolutionIntercept$1 = new LongVodPlayerView$showResolutionIntercept$1(this, string2, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, longVodPlayerView$showResolutionIntercept$1, n8, null);
        }
    }

    public void ugcAutoPause2PlayVideo() {
        Object object = this.a.i.b;
        String string2 = "flUGCAutoPlayGroup";
        Intrinsics.g(object, string2);
        int n8 = ((View)object).getVisibility();
        if (n8 == 0) {
            object = this.a.i.b;
            Intrinsics.g(object, string2);
            jg.c.g((View)object);
            object = this.e;
            object.play();
        }
    }

    public void updateReportId(String object, String string2, String string3) {
        com.transsion.postdetail.layer.local.c0 c02 = this.W;
        if (c02 != null) {
            c02.N((String)object);
        }
        if ((object = this.W) != null) {
            ((com.transsion.postdetail.layer.local.c0)object).P(string2);
        }
        if ((object = this.W) != null) {
            ((com.transsion.postdetail.layer.local.c0)object).O(string3);
        }
    }
}

