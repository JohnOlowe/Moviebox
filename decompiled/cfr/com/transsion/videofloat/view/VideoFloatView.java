/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.view;

import android.content.Context;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.constraintlayout.widget.Group;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.tn.lib.widget.R$color;
import com.transsion.player.config.RenderType;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import com.transsion.player.orplayer.g;
import com.transsion.player.orplayer.global.TnPlayerType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.videofloat.R$layout;
import com.transsion.videofloat.bean.FloatPlayType;
import com.transsion.videofloat.manager.VideoFloatSubtitleControl;
import com.transsion.videofloat.view.VideoFloatView$a;
import com.transsion.videofloat.view.VideoFloatView$b;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import lg.a$a;
import mo.c;
import mo.d;
import sx.a;
import tx.b;
import tx.e;
import tx.h;

public final class VideoFloatView
extends ConstraintLayout
implements f {
    private final qx.b a;
    private FloatPlayType b;
    private int c;
    private int d;
    private int e;
    private int f;
    private final WindowManager g;
    private WindowManager.LayoutParams h;
    private a i;
    private g j;
    private ORPlayerView k;
    private px.a l;
    private VideoFloatSubtitleControl m;
    private com.transsion.videofloat.manager.d n;
    private Handler o;
    private VideoFloatView$a p;
    private boolean q;
    private final rx.a r;
    private final Runnable s;

    public VideoFloatView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public VideoFloatView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public VideoFloatView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object2 = ((Context)object).getSystemService("window");
        Intrinsics.f(object2, "null cannot be cast to non-null type android.view.WindowManager");
        this.g = object2 = (WindowManager)object2;
        Object object3 = Looper.getMainLooper();
        this.o = object2 = new Handler((Looper)object3);
        object3 = new VideoFloatView$b(this);
        this.r = object2 = new rx.a((Context)object, (rx.c)object3);
        object = this.getContext();
        int n9 = R$layout.view_video_float;
        View.inflate((Context)object, n9, this);
        object = qx.b.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        this.setBackgroundColor(-16777216);
        this.u();
        this.s = object = new b(this);
    }

    private static final void A(VideoFloatView videoFloatView, View view) {
        videoFloatView.q(true);
    }

    private final void B() {
        Object object = this.n;
        if (object != null) {
            ((com.transsion.videofloat.manager.d)object).m();
        }
        this.removeFromWindow();
        com.transsion.videofloat.manager.a0.a.d();
        object = this.j;
        px.a a9 = null;
        this.j = null;
        if (object != null) {
            object.release();
        }
        if ((object = this.i) != null) {
            a9 = this.l;
            object.c(a9);
        }
    }

    private final void C() {
        Object object = this.n;
        if (object != null) {
            ((com.transsion.videofloat.manager.d)object).l();
        }
        if ((object = this.i) != null) {
            px.a a9 = this.l;
            object.b(a9);
        }
        this.removeFromWindow();
    }

    private final void D(View view) {
        boolean bl;
        g g9 = this.j;
        boolean bl2 = true;
        if (g9 != null && (bl = g9.isPlaying()) == bl2) {
            this.q = bl2;
            g9 = this.j;
            if (g9 != null) {
                g9.pause();
            }
            view.setSelected(bl2);
            this.J(false);
        } else {
            g9 = this.j;
            if (g9 != null && (bl = g9.isComplete()) == bl2 && (g9 = this.j) != null) {
                long l8 = 0L;
                g9.seekTo(l8);
            }
            if ((g9 = this.j) != null) {
                g9.play();
            }
            view.setSelected(false);
            this.setForwardStatus(false);
            this.J(bl2);
        }
    }

    private final void E() {
        Group group = this.a.c;
        String string2 = "groupControl";
        Intrinsics.g(group, string2);
        boolean bl = jg.c.i(group);
        boolean bl2 = true;
        if (bl) {
            this.r(bl2);
        } else {
            this.J(bl2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void F() {
        Throwable throwable2;
        Object object;
        block4: {
            Object object2;
            block3: {
                block2: {
                    object = new tx.a(this);
                    object2 = new VideoFloatView$a(this, (Function1)object);
                    this.p = object2;
                    object2 = new IntentFilter();
                    ((IntentFilter)object2).addAction("android.intent.action.SCREEN_OFF");
                    object = "android.intent.action.USER_PRESENT";
                    ((IntentFilter)object2).addAction((String)object);
                    try {
                        object = Result.Companion;
                        int n8 = Build.VERSION.SDK_INT;
                        int n9 = 33;
                        if (n8 < n9) break block2;
                        object = this.getContext();
                        VideoFloatView$a videoFloatView$a = this.p;
                        int n10 = 2;
                        object2 = com.bytedance.sdk.openadsdk.core.settings.a.a((Context)object, videoFloatView$a, (IntentFilter)object2, n10);
                        break block3;
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                object = this.getContext();
                VideoFloatView$a videoFloatView$a = this.p;
                object2 = ((Context)object).registerReceiver(videoFloatView$a, (IntentFilter)object2);
            }
            Result.constructor-impl(object2);
            return;
        }
        object = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
    }

    private static final Unit G(VideoFloatView object, boolean bl) {
        if (bl) {
            object = ((VideoFloatView)object).j;
            if (object != null) {
                object.pause();
            }
        } else {
            bl = ((VideoFloatView)object).q;
            if (!bl && (object = ((VideoFloatView)object).j) != null) {
                object.play();
            }
        }
        return Unit.a;
    }

    private final void H(px.a object) {
        int n8;
        Object object2 = this.b;
        FloatPlayType floatPlayType = object.i();
        if (object2 == floatPlayType) {
            return;
        }
        this.e = n8 = y.e();
        this.f = n8 = y.c();
        int n9 = this.e;
        if (n9 > n8) {
            this.e = n8;
            this.f = n9;
        }
        object2 = object.i();
        floatPlayType = FloatPlayType.SHORT_TV;
        int n10 = 0x43340000;
        float f9 = 180.0f;
        int n11 = 1123024896;
        float f10 = 120.0f;
        n8 = object2 == floatPlayType ? a0.a(f10) : a0.a(f9);
        this.c = n8;
        object2 = object.i();
        n8 = object2 == floatPlayType ? a0.a(f10) : a0.a(f9);
        this.d = n8;
        Object object3 = object.i();
        n10 = object3 == floatPlayType ? n8 * 16 / 9 : n8 * 9 / 16;
        n11 = this.e - n8;
        float f11 = 12.0f;
        int n12 = a0.a(f11);
        n11 -= n12;
        n12 = this.f - n10;
        float f12 = 64.0f;
        int n13 = a0.a(f12);
        n12 -= n13;
        n13 = com.blankj.utilcode.util.d.c();
        n12 -= n13;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        int n14 = Build.VERSION.SDK_INT;
        int n15 = 26;
        n14 = n14 >= n15 ? 2038 : 2003;
        layoutParams.type = n14;
        layoutParams.format = -3;
        layoutParams.flags = 40;
        layoutParams.gravity = n14 = 0x800033;
        layoutParams.width = n8;
        layoutParams.height = n10;
        layoutParams.x = n11;
        layoutParams.y = n12;
        this.h = layoutParams;
        object2 = this.a.b.getLayoutParams();
        n10 = object2 instanceof ConstraintLayout$b;
        if (n10 != 0) {
            object2 = (ConstraintLayout$b)object2;
        } else {
            n8 = 0;
            object2 = null;
        }
        object3 = "h,16:9";
        String string2 = "h,9:16";
        if (object2 != null) {
            FloatPlayType floatPlayType2 = object.i();
            if (floatPlayType2 == floatPlayType) {
                object3 = string2;
            }
            ((ConstraintLayout$b)object2).I = object3;
        } else {
            n12 = 0;
            f11 = 0.0f;
            object2 = new ConstraintLayout$b(0, 0);
            FloatPlayType floatPlayType3 = object.i();
            if (floatPlayType3 == floatPlayType) {
                object3 = string2;
            }
            ((ConstraintLayout$b)object2).I = object3;
        }
        this.a.b.setLayoutParams((ViewGroup.LayoutParams)object2);
        object = object.i();
        this.b = object;
    }

    private final void I() {
        AppCompatImageView appCompatImageView = this.a.h;
        boolean bl = true;
        ((View)appCompatImageView).setSelected(bl);
        this.J(false);
        this.setForwardStatus(bl);
    }

    private final void J(boolean bl) {
        Object object = this.a.c;
        String string2 = "groupControl";
        Intrinsics.g(object, string2);
        jg.c.k((View)object);
        if (bl) {
            bl = false;
            Object var4_4 = null;
            this.r(false);
        } else {
            Handler handler = this.o;
            object = this.s;
            handler.removeCallbacks((Runnable)object);
        }
    }

    private final void K(int n8) {
        float f9 = (float)n8 * 1.0f;
        float f10 = this.d;
        f9 = RangesKt.h(f9 / f10 * 12.0f, 16.0f);
        this.a.i.setTextSize(f9);
    }

    public static final /* synthetic */ int access$getDefMinWidth$p(VideoFloatView videoFloatView) {
        return videoFloatView.c;
    }

    public static final /* synthetic */ px.a access$getFloatBean$p(VideoFloatView videoFloatView) {
        return videoFloatView.l;
    }

    public static final /* synthetic */ int access$getScreenHeight$p(VideoFloatView videoFloatView) {
        return videoFloatView.f;
    }

    public static final /* synthetic */ int access$getScreenWidth$p(VideoFloatView videoFloatView) {
        return videoFloatView.e;
    }

    public static final /* synthetic */ WindowManager.LayoutParams access$getWindowLp$p(VideoFloatView videoFloatView) {
        return videoFloatView.h;
    }

    public static final /* synthetic */ WindowManager access$getWindowManager$p(VideoFloatView videoFloatView) {
        return videoFloatView.g;
    }

    public static final /* synthetic */ void access$onSpaceClick(VideoFloatView videoFloatView) {
        videoFloatView.E();
    }

    public static final /* synthetic */ void access$updateSubtitleSize(VideoFloatView videoFloatView, int n8) {
        videoFloatView.K(n8);
    }

    public static /* synthetic */ void h(VideoFloatView videoFloatView, View view) {
        VideoFloatView.y(videoFloatView, view);
    }

    public static /* synthetic */ void i(VideoFloatView videoFloatView, View view) {
        VideoFloatView.z(videoFloatView, view);
    }

    public static /* synthetic */ void j(VideoFloatView videoFloatView, View view) {
        VideoFloatView.w(videoFloatView, view);
    }

    public static /* synthetic */ void k(VideoFloatView videoFloatView) {
        VideoFloatView.p(videoFloatView);
    }

    public static /* synthetic */ void l(VideoFloatView videoFloatView, View view) {
        VideoFloatView.A(videoFloatView, view);
    }

    public static /* synthetic */ Unit m(VideoFloatView videoFloatView, boolean bl) {
        return VideoFloatView.G(videoFloatView, bl);
    }

    public static /* synthetic */ boolean n(VideoFloatView videoFloatView, View view, MotionEvent motionEvent) {
        return VideoFloatView.v(videoFloatView, view, motionEvent);
    }

    public static /* synthetic */ void o(VideoFloatView videoFloatView, View view) {
        VideoFloatView.x(videoFloatView, view);
    }

    private static final void p(VideoFloatView view) {
        view = view.a.c;
        Intrinsics.g(view, "groupControl");
        jg.c.g(view);
    }

    private final void q(boolean bl) {
        long l8;
        g g9;
        a$a a$a = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        String string2 = "VideoFloatView--forwardOrBackward :";
        charSequence.append(string2);
        charSequence.append(bl);
        charSequence = charSequence.toString();
        boolean bl2 = true;
        String string3 = "VideoFloat";
        a$a.c(string3, (String)charSequence, bl2);
        int n8 = 10000;
        long l9 = 0L;
        if (bl) {
            g9 = this.j;
            long l10 = g9 != null ? g9.getCurrentPosition() : l9;
            long l11 = n8;
            l10 += l11;
            g9 = this.j;
            if (g9 != null) {
                l9 = g9.getDuration();
            }
            l8 = RangesKt.j(l10, l9);
        } else {
            bl = false;
            this.setForwardStatus(false);
            g9 = this.j;
            long l12 = g9 != null ? g9.getCurrentPosition() : l9;
            long l13 = n8;
            l8 = RangesKt.g(l9, l12 -= l13);
        }
        g9 = this.j;
        if (g9 != null) {
            g9.seekTo(l8);
        }
    }

    private final void r(boolean bl) {
        if (bl) {
            Group group = this.a.c;
            String string2 = "groupControl";
            Intrinsics.g(group, string2);
            jg.c.g(group);
        } else {
            Handler handler = this.o;
            Runnable runnable2 = this.s;
            handler.removeCallbacks(runnable2);
            handler = this.o;
            runnable2 = this.s;
            long l8 = 2000L;
            handler.postDelayed(runnable2, l8);
        }
    }

    private final void s(px.a object) {
        g g9 = ((px.a)object).f();
        boolean bl = g9.isPrepared();
        com.transsion.videofloat.manager.d d9 = new com.transsion.videofloat.manager.d((px.a)object, bl);
        d9.d();
        d9.a();
        object = ((px.a)object).j();
        if (object == null) {
            object = "";
        }
        d9.p((String)object);
        d9.n();
        this.n = d9;
    }

    /*
     * WARNING - void declaration
     */
    private final void setForwardStatus(boolean bl) {
        void var1_4;
        AppCompatImageView appCompatImageView = this.a.f;
        boolean bl2 = appCompatImageView.isClickable();
        if (bl2 && !bl) {
            return;
        }
        appCompatImageView = this.a.f;
        boolean bl3 = bl ^ true;
        appCompatImageView.setClickable(bl3);
        appCompatImageView = this.a.f;
        Context context = this.getContext();
        if (bl) {
            int n8 = R$color.gray_dark_50;
        } else {
            int n9 = R$color.white;
        }
        ColorStateList colorStateList = ColorStateList.valueOf(androidx.core.content.b.getColor(context, (int)var1_4));
        appCompatImageView.setImageTintList(colorStateList);
    }

    private final void t(px.a a9) {
        SimpleSubtitleView simpleSubtitleView = this.a.i;
        Intrinsics.g(simpleSubtitleView, "vSubtitle");
        VideoFloatSubtitleControl videoFloatSubtitleControl = new VideoFloatSubtitleControl(simpleSubtitleView, a9);
        float f9 = com.transsion.baselib.helper.d.a.d();
        videoFloatSubtitleControl.w(f9);
        this.m = videoFloatSubtitleControl;
    }

    private final void u() {
        Object object = new tx.c(this);
        this.setOnTouchListener((View.OnTouchListener)object);
        object = this.a.g;
        View.OnClickListener onClickListener = new tx.d(this);
        ((View)object).setOnClickListener(onClickListener);
        object = this.a.e;
        onClickListener = new e(this);
        ((View)object).setOnClickListener(onClickListener);
        object = this.a.h;
        onClickListener = new tx.f(this);
        ((View)object).setOnClickListener(onClickListener);
        object = this.a.d;
        onClickListener = new tx.g(this);
        ((View)object).setOnClickListener(onClickListener);
        object = this.a.f;
        onClickListener = new h(this);
        ((View)object).setOnClickListener(onClickListener);
    }

    private static final boolean v(VideoFloatView object, View view, MotionEvent motionEvent) {
        object = ((VideoFloatView)object).r;
        Intrinsics.e(motionEvent);
        return ((rx.a)object).d(motionEvent);
    }

    private static final void w(VideoFloatView videoFloatView, View view) {
        videoFloatView.C();
    }

    private static final void x(VideoFloatView videoFloatView, View view) {
        videoFloatView.B();
    }

    private static final void y(VideoFloatView videoFloatView, View view) {
        Intrinsics.e(view);
        videoFloatView.D(view);
    }

    private static final void z(VideoFloatView videoFloatView, View view) {
        videoFloatView.q(false);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void addToWindow(boolean bl, px.a object) {
        Throwable throwable2;
        block5: {
            Object object2;
            block4: {
                Intrinsics.h(object, "floatBean");
                object2 = lg.a.a;
                Object object3 = new String[]{"VideoFloatView--addToWindow"};
                Object object4 = "VideoFloat";
                boolean bl2 = true;
                ((a$a)object2).p((String)object4, (String[])object3, bl2);
                this.t((px.a)object);
                this.s((px.a)object);
                this.j = object2 = ((px.a)object).f();
                this.l = object;
                this.J(bl2);
                object2 = this.j;
                if (object2 != null) {
                    object2.addPlayerListener(this);
                }
                this.H((px.a)object);
                try {
                    object2 = Result.Companion;
                    object3 = Utils.a();
                    object4 = "getApp(...)";
                    Intrinsics.g(object3, (String)object4);
                    object4 = RenderType.SURFACE_VIEW;
                    object2 = new ORPlayerView((Context)object3, (RenderType)((Object)object4));
                    ((View)object2).setKeepScreenOn(bl2);
                    this.k = object2;
                    int n8 = -1;
                    object3 = new FrameLayout.LayoutParams(n8, n8);
                    object4 = this.a;
                    object4 = ((qx.b)object4).b;
                    ((ViewGroup)object4).removeAllViews();
                    object4 = this.a;
                    object4 = ((qx.b)object4).b;
                    ((ViewGroup)object4).addView((View)object2, (ViewGroup.LayoutParams)object3);
                    object3 = this.g;
                    object4 = this.h;
                    object3.addView(this, (ViewGroup.LayoutParams)object4);
                    object3 = this.j;
                    if (object3 == null) break block4;
                    object2 = ((ORPlayerView)object2).getSurface();
                    object3.setSurfaceView((SurfaceView)object2);
                }
                catch (Throwable throwable2) {
                    break block5;
                }
            }
            this.F();
            object2 = ((px.a)object).f();
            bl = object2.isPlaying();
            if (!bl) {
                object2 = ((px.a)object).f();
                object2.play();
            }
            object2 = Unit.a;
            Result.constructor-impl(object2);
            return;
        }
        object = Result.Companion;
        Object object5 = ResultKt.a(throwable2);
        Result.constructor-impl(object5);
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, d d9) {
        f$a.a(this, bl, n8, n9, d9);
    }

    public final px.a getFloatBean() {
        return this.l;
    }

    public final g getPlayer() {
        return this.j;
    }

    public void initPlayer() {
        f$a.b(this);
    }

    public final boolean isPlaying() {
        boolean bl;
        g g9 = this.j;
        if (g9 != null) {
            bl = g9.isPlaying();
        } else {
            bl = false;
            g9 = null;
        }
        return bl;
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e e9) {
        f$a.c(this, e9);
    }

    public void onBufferedPosition(long l8, ao.e e9) {
        f$a.d(this, l8, e9);
    }

    public void onCompletion(ao.e object) {
        int n8;
        Object object2;
        int n9;
        f$a.e(this, (ao.e)object);
        object = this.n;
        if (object != null) {
            ((com.transsion.videofloat.manager.d)object).e();
        }
        object = this.i;
        String string2 = "VideoFloatView--onCompletion curEp:";
        Integer n10 = null;
        if (object != null && (n9 = object.a((px.a)(object2 = this.l))) == (n8 = 1)) {
            object = this.n;
            if (object != null) {
                ((com.transsion.videofloat.manager.d)object).a();
            }
            object2 = lg.a.a;
            object = this.l;
            if (object != null) {
                n9 = ((px.a)object).c();
                n10 = n9;
            }
            object = new StringBuilder();
            ((StringBuilder)object).append(string2);
            ((StringBuilder)object).append(n10);
            string2 = ", play next";
            ((StringBuilder)object).append(string2);
            String string3 = ((StringBuilder)object).toString();
            int n11 = 4;
            String string4 = "VideoFloat";
            a$a.f((a$a)object2, string4, string3, false, n11, null);
        } else {
            a$a a$a = lg.a.a;
            object = this.l;
            if (object != null) {
                n9 = ((px.a)object).c();
                n10 = n9;
            }
            object = new StringBuilder();
            ((StringBuilder)object).append(string2);
            ((StringBuilder)object).append(n10);
            string2 = ",no next";
            ((StringBuilder)object).append(string2);
            String string5 = ((StringBuilder)object).toString();
            int n12 = 4;
            String string6 = "VideoFloat";
            a$a.f(a$a, string6, string5, false, n12, null);
            object = this.n;
            if (object != null) {
                ((com.transsion.videofloat.manager.d)object).b();
            }
            this.I();
        }
    }

    protected void onDraw(Canvas canvas) {
        int n8;
        Intrinsics.h(canvas, "canvas");
        super.onDraw(canvas);
        this.e = n8 = y.e();
        this.f = n8 = y.c();
    }

    public void onFocusChange(boolean bl) {
        f$a.g(this, bl);
    }

    public void onIsPlayingChanged(boolean bl) {
        f$a.h(this, bl);
    }

    public void onLoadingBegin(ao.e object) {
        f$a.i(this, (ao.e)object);
        object = this.n;
        if (object != null) {
            ((com.transsion.videofloat.manager.d)object).f();
        }
    }

    public void onLoadingEnd(ao.e object) {
        f$a.k(this, (ao.e)object);
        object = this.n;
        if (object != null) {
            ((com.transsion.videofloat.manager.d)object).g();
        }
    }

    public void onLoadingProgress(int n8, float f9, ao.e e9) {
        f$a.m(this, n8, f9, e9);
    }

    public void onLoopingStart() {
        f$a.o(this);
    }

    public void onMediaItemTransition(String string2) {
        int n8;
        px.a a9;
        int n9;
        VideoFloatView videoFloatView = this;
        f$a.p(this, string2);
        Object object = this.n;
        if (object != null) {
            ((com.transsion.videofloat.manager.d)object).e();
        }
        object = videoFloatView.i;
        String string3 = "VideoFloatView--onMediaItemTransition curEp:";
        Integer n10 = null;
        if (object != null && (n9 = object.a(a9 = videoFloatView.l)) == (n8 = 1)) {
            a$a a$a = lg.a.a;
            object = videoFloatView.l;
            if (object != null) {
                n9 = ((px.a)object).c();
                n10 = n9;
            }
            object = new StringBuilder();
            ((StringBuilder)object).append(string3);
            ((StringBuilder)object).append(n10);
            string3 = ", play next";
            ((StringBuilder)object).append(string3);
            String string4 = ((StringBuilder)object).toString();
            int n11 = 4;
            String string5 = "VideoFloat";
            a$a.f(a$a, string5, string4, false, n11, null);
        } else {
            a$a a$a = lg.a.a;
            object = videoFloatView.l;
            if (object != null) {
                n9 = ((px.a)object).c();
                n10 = n9;
            }
            object = new StringBuilder();
            ((StringBuilder)object).append(string3);
            ((StringBuilder)object).append(n10);
            string3 = ",no next";
            ((StringBuilder)object).append(string3);
            String string6 = ((StringBuilder)object).toString();
            int n12 = 4;
            String string7 = "VideoFloat";
            a$a.f(a$a, string7, string6, false, n12, null);
            this.I();
        }
    }

    public void onPlayError(PlayError playError, ao.e e9) {
        f$a.q(this, playError, e9);
    }

    public void onPlayErrorChangePayer(TnPlayerType tnPlayerType, ao.e e9) {
        f$a.s(this, tnPlayerType, e9);
    }

    public void onPlayerRelease(ao.e e9) {
        f$a.t(this, e9);
    }

    public void onPlayerReset() {
        f$a.v(this);
    }

    public void onPrepare(ao.e e9) {
        f$a.w(this, e9);
    }

    public void onProgress(long l8, ao.e object) {
        com.transsion.videofloat.manager.d d9;
        f$a.y(this, l8, (ao.e)object);
        if (object != null && (object = ((ao.e)object).k()) != null && (d9 = this.n) != null) {
            d9.r((String)object);
        }
        if ((object = this.n) != null) {
            ((com.transsion.videofloat.manager.d)object).h(l8);
        }
        if ((object = this.l) != null) {
            ((px.a)object).F(l8);
        }
        if ((object = this.m) != null) {
            ((VideoFloatSubtitleControl)object).u(l8);
        }
    }

    public void onRenderFirstFrame() {
        f$a.A(this);
        com.transsion.videofloat.manager.d d9 = this.n;
        if (d9 != null) {
            d9.i();
        }
    }

    public void onSetDataSource() {
        f$a.B(this);
    }

    public void onTracksAudioBitrateChange(int n8) {
        f$a.C(this, n8);
    }

    public void onTracksChange(c c9) {
        f$a.D(this, c9);
    }

    public void onTracksVideoBitrateChange(int n8) {
        f$a.E(this, n8);
    }

    public void onVideoPause(ao.e object) {
        f$a.F(this, (ao.e)object);
        object = this.a.h;
        boolean bl = true;
        ((View)object).setSelected(bl);
        object = this.m;
        if (object != null) {
            bl = false;
            ((VideoFloatSubtitleControl)object).v(false);
        }
        if ((object = this.m) != null) {
            ((VideoFloatSubtitleControl)object).q();
        }
        if ((object = this.n) != null) {
            ((com.transsion.videofloat.manager.d)object).j();
        }
    }

    public void onVideoSizeChanged(int n8, int n9) {
        f$a.H(this, n8, n9);
    }

    public void onVideoStart(ao.e object) {
        f$a.I(this, (ao.e)object);
        object = this.a.h;
        boolean bl = false;
        ((View)object).setSelected(false);
        object = this.m;
        if (object != null) {
            bl = true;
            ((VideoFloatSubtitleControl)object).v(bl);
        }
        if ((object = this.m) != null) {
            ((VideoFloatSubtitleControl)object).s();
        }
        if ((object = this.n) != null) {
            ((com.transsion.videofloat.manager.d)object).k();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void removeFromWindow() {
        block7: {
            Throwable throwable2;
            block6: {
                VideoFloatView$a videoFloatView$a;
                Object object;
                block5: {
                    Object object2 = lg.a.a;
                    object = "VideoFloatView--removeFromWindow";
                    boolean bl = true;
                    String string2 = "VideoFloat";
                    ((a$a)object2).x(string2, (String)object, bl);
                    object2 = this.m;
                    if (object2 != null) {
                        ((VideoFloatSubtitleControl)object2).r();
                    }
                    object2 = null;
                    this.m = null;
                    object = this.n;
                    if (object != null) {
                        ((com.transsion.videofloat.manager.d)object).b();
                    }
                    this.n = null;
                    object = this.j;
                    if (object != null) {
                        object.removePlayerListener(this);
                    }
                    try {
                        object = Result.Companion;
                        object = this.k;
                        if (object == null) break block5;
                        bl = false;
                        videoFloatView$a = null;
                        ((View)object).setKeepScreenOn(false);
                    }
                    catch (Throwable throwable2) {
                        break block6;
                    }
                }
                object = this.g;
                object.removeViewImmediate(this);
                object = this.getContext();
                videoFloatView$a = this.p;
                ((Context)object).unregisterReceiver(videoFloatView$a);
                object = Unit.a;
                Result.constructor-impl(object);
                break block7;
            }
            Result$Companion result$Companion = Result.Companion;
            Object object = ResultKt.a(throwable2);
            Result.constructor-impl(object);
        }
        this.k = null;
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }

    public final void setVideoFloatListener(a a9) {
        Intrinsics.h(a9, "listener");
        this.i = a9;
    }
}

