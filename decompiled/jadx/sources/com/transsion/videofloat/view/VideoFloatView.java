package com.transsion.videofloat.view;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.ViewCompat;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.card.MaterialCardView;
import com.tn.lib.widget.R$color;
import com.transsion.player.config.RenderType;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.orplayer.global.TnPlayerType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.videofloat.R$layout;
import com.transsion.videofloat.bean.FloatPlayType;
import com.transsion.videofloat.manager.VideoFloatSubtitleControl;
import com.transsion.videofloat.manager.a0;
import com.transsion.videofloat.manager.d;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import lg.a;
import rx.c;
import tx.e;
import tx.h;

@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u0001QB!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\u000bB\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\r2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\rH\u0016¢\u0006\u0004\b-\u0010\u000fJ!\u00100\u001a\u00020\r2\u0006\u0010/\u001a\u00020.2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b2\u0010(J\u0019\u00103\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b3\u0010(J\u0019\u00104\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b4\u0010(J\u0019\u00105\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b5\u0010(J\u000f\u00106\u001a\u00020\rH\u0003¢\u0006\u0004\b6\u0010\u000fJ\u0017\u00107\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\rH\u0002¢\u0006\u0004\b9\u0010\u000fJ\u000f\u0010:\u001a\u00020\rH\u0002¢\u0006\u0004\b:\u0010\u000fJ\u000f\u0010;\u001a\u00020\rH\u0002¢\u0006\u0004\b;\u0010\u000fJ\u0017\u0010>\u001a\u00020\r2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\r2\u0006\u0010@\u001a\u00020\u0010H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\rH\u0002¢\u0006\u0004\bC\u0010\u000fJ\u0019\u0010E\u001a\u00020\r2\b\b\u0002\u0010D\u001a\u00020\u0010H\u0002¢\u0006\u0004\bE\u0010BJ\u0017\u0010G\u001a\u00020\r2\u0006\u0010F\u001a\u00020\u0010H\u0002¢\u0006\u0004\bG\u0010BJ\u000f\u0010H\u001a\u00020\rH\u0002¢\u0006\u0004\bH\u0010\u000fJ\u0017\u0010J\u001a\u00020\r2\u0006\u0010I\u001a\u00020\u0010H\u0002¢\u0006\u0004\bJ\u0010BJ\u0017\u0010K\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\bK\u00108J\u0017\u0010M\u001a\u00020\r2\u0006\u0010L\u001a\u00020\u0007H\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\bO\u00108R\u0014\u0010S\u001a\u00020P8\u0002X\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010HR\u0016\u0010[\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010HR\u0016\u0010]\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010HR\u0016\u0010_\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010HR\u0014\u0010c\u001a\u00020`8\u0002X\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010j\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010m\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010q\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010w\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010{\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010\u001a\u00020|8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b}\u0010~R \u0010\u0001\u001a\t\u0018\u00010\u0001R\u00020\u00008\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bA\u0010\u0001R\u0017\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\bG\u0010\u0001R\u0017\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\bO\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/transsion/videofloat/view/VideoFloatView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/transsion/player/orplayer/f;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "removeFromWindow", "()V", "", "proactive", "Lpx/a;", "floatBean", "addToWindow", "(ZLpx/a;)V", "Lsx/a;", "listener", "setVideoFloatListener", "(Lsx/a;)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "isPlaying", "()Z", "Lcom/transsion/player/orplayer/g;", "getPlayer", "()Lcom/transsion/player/orplayer/g;", "getFloatBean", "()Lpx/a;", "Lao/e;", "mediaSource", "onCompletion", "(Lao/e;)V", "", "uuid", "onMediaItemTransition", "(Ljava/lang/String;)V", "onRenderFirstFrame", "", "progress", "onProgress", "(JLao/e;)V", "onVideoPause", "onVideoStart", "onLoadingBegin", "onLoadingEnd", "u", "H", "(Lpx/a;)V", "C", "B", "F", "Landroid/view/View;", "view", "D", "(Landroid/view/View;)V", "forward", "q", "(Z)V", "E", "autoHide", "J", "fastHide", "r", "I", "complete", "setForwardStatus", "t", "width", "K", "(I)V", "s", "Lqx/b;", "a", "Lqx/b;", "viewBinding", "Lcom/transsion/videofloat/bean/FloatPlayType;", "b", "Lcom/transsion/videofloat/bean/FloatPlayType;", "lastFloatType", "c", "defMinWidth", "d", "defWidth", "e", "screenWidth", "f", "screenHeight", "Landroid/view/WindowManager;", "g", "Landroid/view/WindowManager;", "windowManager", "Landroid/view/WindowManager$LayoutParams;", "h", "Landroid/view/WindowManager$LayoutParams;", "windowLp", "i", "Lsx/a;", "floatListener", "j", "Lcom/transsion/player/orplayer/g;", "orPlayer", "Lcom/transsion/player/ui/ORPlayerView;", "k", "Lcom/transsion/player/ui/ORPlayerView;", "orPlayerView", "l", "Lpx/a;", "Lcom/transsion/videofloat/manager/VideoFloatSubtitleControl;", "m", "Lcom/transsion/videofloat/manager/VideoFloatSubtitleControl;", "subtitleControl", "Lcom/transsion/videofloat/manager/d;", "n", "Lcom/transsion/videofloat/manager/d;", "floatDot", "Landroid/os/Handler;", "o", "Landroid/os/Handler;", "controlHandler", "Lcom/transsion/videofloat/view/VideoFloatView$a;", "p", "Lcom/transsion/videofloat/view/VideoFloatView$a;", "screenStateReceiver", "Z", "isPressedPause", "Lrx/a;", "Lrx/a;", "gestureController", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "controlRunnable", "VideoFloat_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class VideoFloatView extends ConstraintLayout implements f {

    /* renamed from: a  reason: collision with root package name */
    private final qx.b f70100a;

    /* renamed from: b  reason: collision with root package name */
    private FloatPlayType f70101b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f70102c;

    /* renamed from: d  reason: collision with root package name */
    private int f70103d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f70104e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f70105f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final WindowManager f70106g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public WindowManager.LayoutParams f70107h;

    /* renamed from: i  reason: collision with root package name */
    private sx.a f70108i;

    /* renamed from: j  reason: collision with root package name */
    private g f70109j;

    /* renamed from: k  reason: collision with root package name */
    private ORPlayerView f70110k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public px.a f70111l;

    /* renamed from: m  reason: collision with root package name */
    private VideoFloatSubtitleControl f70112m;

    /* renamed from: n  reason: collision with root package name */
    private d f70113n;

    /* renamed from: o  reason: collision with root package name */
    private Handler f70114o;

    /* renamed from: p  reason: collision with root package name */
    private a f70115p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f70116q;

    /* renamed from: r  reason: collision with root package name */
    private final rx.a f70117r;

    /* renamed from: s  reason: collision with root package name */
    private final Runnable f70118s;

    /* compiled from: source */
    private final class a extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        private final Function1 f70119a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f70120b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ VideoFloatView f70121c;

        public a(VideoFloatView videoFloatView, Function1 function1) {
            Intrinsics.h(function1, "callback");
            this.f70121c = videoFloatView;
            this.f70119a = function1;
        }

        public void onReceive(Context context, Intent intent) {
            Intrinsics.h(context, "context");
            Intrinsics.h(intent, "intent");
            String action = intent.getAction();
            if (action != null) {
                int hashCode = action.hashCode();
                if (hashCode != -2128145023) {
                    if (hashCode == 823795052 && action.equals("android.intent.action.USER_PRESENT")) {
                        this.f70120b = false;
                        this.f70119a.invoke(Boolean.FALSE);
                        a.C0299a.f(lg.a.f27369a, "VideoFloat", "User present", false, 4, (Object) null);
                    }
                } else if (action.equals("android.intent.action.SCREEN_OFF")) {
                    this.f70120b = true;
                    this.f70119a.invoke(Boolean.TRUE);
                    a.C0299a.f(lg.a.f27369a, "VideoFloat", "Screen off", false, 4, (Object) null);
                }
            }
        }
    }

    /* compiled from: source */
    public static final class b implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ VideoFloatView f70122a;

        b(VideoFloatView videoFloatView) {
            this.f70122a = videoFloatView;
        }

        public void a() {
            this.f70122a.E();
        }

        public void b(float f11, float f12) {
            WindowManager.LayoutParams access$getWindowLp$p = this.f70122a.f70107h;
            if (access$getWindowLp$p != null) {
                VideoFloatView videoFloatView = this.f70122a;
                access$getWindowLp$p.x += (int) f11;
                access$getWindowLp$p.y += (int) f12;
                int access$getScreenWidth$p = videoFloatView.f70104e - access$getWindowLp$p.width;
                int access$getScreenHeight$p = videoFloatView.f70105f - access$getWindowLp$p.height;
                int i11 = access$getWindowLp$p.x;
                if (access$getScreenWidth$p <= 0) {
                    access$getScreenWidth$p = 0;
                }
                access$getWindowLp$p.x = RangesKt.m(i11, 0, access$getScreenWidth$p);
                int i12 = access$getWindowLp$p.y;
                if (access$getScreenHeight$p <= 0) {
                    access$getScreenHeight$p = 0;
                }
                access$getWindowLp$p.y = RangesKt.m(i12, 0, access$getScreenHeight$p);
                videoFloatView.f70106g.updateViewLayout(videoFloatView, access$getWindowLp$p);
            }
        }

        public void onScale(ScaleGestureDetector scaleGestureDetector) {
            FloatPlayType floatPlayType;
            int i11;
            Intrinsics.h(scaleGestureDetector, "detector");
            WindowManager.LayoutParams access$getWindowLp$p = this.f70122a.f70107h;
            if (access$getWindowLp$p != null) {
                VideoFloatView videoFloatView = this.f70122a;
                int scaleFactor = (int) (((float) access$getWindowLp$p.width) * scaleGestureDetector.getScaleFactor());
                access$getWindowLp$p.width = scaleFactor;
                if (scaleFactor > videoFloatView.f70104e) {
                    access$getWindowLp$p.width = videoFloatView.f70104e;
                }
                if (access$getWindowLp$p.width < videoFloatView.f70102c) {
                    access$getWindowLp$p.width = videoFloatView.f70102c;
                }
                videoFloatView.K(access$getWindowLp$p.width);
                px.a access$getFloatBean$p = videoFloatView.f70111l;
                if (access$getFloatBean$p != null) {
                    floatPlayType = access$getFloatBean$p.i();
                } else {
                    floatPlayType = null;
                }
                if (floatPlayType == FloatPlayType.SHORT_TV) {
                    i11 = (access$getWindowLp$p.width * 16) / 9;
                } else {
                    i11 = (access$getWindowLp$p.width * 9) / 16;
                }
                access$getWindowLp$p.height = i11;
                videoFloatView.f70106g.updateViewLayout(videoFloatView, access$getWindowLp$p);
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VideoFloatView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        Object systemService = context.getSystemService("window");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f70106g = (WindowManager) systemService;
        this.f70114o = new Handler(Looper.getMainLooper());
        this.f70117r = new rx.a(context, new b(this));
        View.inflate(getContext(), R$layout.view_video_float, this);
        qx.b a11 = qx.b.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f70100a = a11;
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        u();
        this.f70118s = new tx.b(this);
    }

    /* access modifiers changed from: private */
    public static final void A(VideoFloatView videoFloatView, View view) {
        videoFloatView.q(true);
    }

    private final void B() {
        d dVar = this.f70113n;
        if (dVar != null) {
            dVar.m();
        }
        removeFromWindow();
        a0.f70040a.d();
        g gVar = this.f70109j;
        this.f70109j = null;
        if (gVar != null) {
            gVar.release();
        }
        sx.a aVar = this.f70108i;
        if (aVar != null) {
            aVar.c(this.f70111l);
        }
    }

    private final void C() {
        d dVar = this.f70113n;
        if (dVar != null) {
            dVar.l();
        }
        sx.a aVar = this.f70108i;
        if (aVar != null) {
            aVar.b(this.f70111l);
        }
        removeFromWindow();
    }

    private final void D(View view) {
        g gVar;
        g gVar2 = this.f70109j;
        if (gVar2 == null || !gVar2.isPlaying()) {
            g gVar3 = this.f70109j;
            if (!(gVar3 == null || !gVar3.isComplete() || (gVar = this.f70109j) == null)) {
                gVar.seekTo(0);
            }
            g gVar4 = this.f70109j;
            if (gVar4 != null) {
                gVar4.play();
            }
            view.setSelected(false);
            setForwardStatus(false);
            J(true);
            return;
        }
        this.f70116q = true;
        g gVar5 = this.f70109j;
        if (gVar5 != null) {
            gVar5.pause();
        }
        view.setSelected(true);
        J(false);
    }

    /* access modifiers changed from: private */
    public final void E() {
        Group group = this.f70100a.f76967c;
        Intrinsics.g(group, "groupControl");
        if (jg.c.i(group)) {
            r(true);
        } else {
            J(true);
        }
    }

    private final void F() {
        Intent intent;
        this.f70115p = new a(this, new tx.a(this));
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        try {
            Result.Companion companion = Result.Companion;
            if (Build.VERSION.SDK_INT >= 33) {
                intent = getContext().registerReceiver(this.f70115p, intentFilter, 2);
            } else {
                intent = getContext().registerReceiver(this.f70115p, intentFilter);
            }
            Result.m1constructorimpl(intent);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit G(VideoFloatView videoFloatView, boolean z10) {
        g gVar;
        if (z10) {
            g gVar2 = videoFloatView.f70109j;
            if (gVar2 != null) {
                gVar2.pause();
            }
        } else if (!videoFloatView.f70116q && (gVar = videoFloatView.f70109j) != null) {
            gVar.play();
        }
        return Unit.f74408a;
    }

    private final void H(px.a aVar) {
        int i11;
        int i12;
        int i13;
        int i14;
        ConstraintLayout.b bVar;
        if (this.f70101b != aVar.i()) {
            this.f70104e = y.e();
            int c11 = y.c();
            this.f70105f = c11;
            int i15 = this.f70104e;
            if (i15 > c11) {
                this.f70104e = c11;
                this.f70105f = i15;
            }
            FloatPlayType i16 = aVar.i();
            FloatPlayType floatPlayType = FloatPlayType.SHORT_TV;
            if (i16 == floatPlayType) {
                i11 = com.blankj.utilcode.util.a0.a(120.0f);
            } else {
                i11 = com.blankj.utilcode.util.a0.a(180.0f);
            }
            this.f70102c = i11;
            if (aVar.i() == floatPlayType) {
                i12 = com.blankj.utilcode.util.a0.a(120.0f);
            } else {
                i12 = com.blankj.utilcode.util.a0.a(180.0f);
            }
            this.f70103d = i12;
            if (aVar.i() == floatPlayType) {
                i13 = (i12 * 16) / 9;
            } else {
                i13 = (i12 * 9) / 16;
            }
            int a11 = (this.f70104e - i12) - com.blankj.utilcode.util.a0.a(12.0f);
            int a12 = ((this.f70105f - i13) - com.blankj.utilcode.util.a0.a(64.0f)) - com.blankj.utilcode.util.d.c();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            if (Build.VERSION.SDK_INT >= 26) {
                i14 = 2038;
            } else {
                i14 = 2003;
            }
            layoutParams.type = i14;
            layoutParams.format = -3;
            layoutParams.flags = 40;
            layoutParams.gravity = MaterialCardView.CHECKED_ICON_GRAVITY_TOP_START;
            layoutParams.width = i12;
            layoutParams.height = i13;
            layoutParams.x = a11;
            layoutParams.y = a12;
            this.f70107h = layoutParams;
            ViewGroup.LayoutParams layoutParams2 = this.f70100a.f76966b.getLayoutParams();
            if (layoutParams2 instanceof ConstraintLayout.b) {
                bVar = (ConstraintLayout.b) layoutParams2;
            } else {
                bVar = null;
            }
            String str = "h,16:9";
            if (bVar != null) {
                if (aVar.i() == floatPlayType) {
                    str = "h,9:16";
                }
                bVar.I = str;
            } else {
                bVar = new ConstraintLayout.b(0, 0);
                if (aVar.i() == floatPlayType) {
                    str = "h,9:16";
                }
                bVar.I = str;
            }
            this.f70100a.f76966b.setLayoutParams(bVar);
            this.f70101b = aVar.i();
        }
    }

    private final void I() {
        this.f70100a.f76972h.setSelected(true);
        J(false);
        setForwardStatus(true);
    }

    private final void J(boolean z10) {
        Group group = this.f70100a.f76967c;
        Intrinsics.g(group, "groupControl");
        jg.c.k(group);
        if (z10) {
            r(false);
        } else {
            this.f70114o.removeCallbacks(this.f70118s);
        }
    }

    /* access modifiers changed from: private */
    public final void K(int i11) {
        this.f70100a.f76973i.setTextSize(RangesKt.h(((((float) i11) * 1.0f) / ((float) this.f70103d)) * 12.0f, 16.0f));
    }

    /* access modifiers changed from: private */
    public static final void p(VideoFloatView videoFloatView) {
        Group group = videoFloatView.f70100a.f76967c;
        Intrinsics.g(group, "groupControl");
        jg.c.g(group);
    }

    private final void q(boolean z10) {
        long j11;
        long j12;
        long j13;
        lg.a.f27369a.c("VideoFloat", "VideoFloatView--forwardOrBackward :" + z10, true);
        long j14 = 0;
        if (z10) {
            g gVar = this.f70109j;
            if (gVar != null) {
                j13 = gVar.getCurrentPosition();
            } else {
                j13 = 0;
            }
            long j15 = j13 + ((long) 10000);
            g gVar2 = this.f70109j;
            if (gVar2 != null) {
                j14 = gVar2.getDuration();
            }
            j11 = RangesKt.j(j15, j14);
        } else {
            setForwardStatus(false);
            g gVar3 = this.f70109j;
            if (gVar3 != null) {
                j12 = gVar3.getCurrentPosition();
            } else {
                j12 = 0;
            }
            j11 = RangesKt.g(0, j12 - ((long) 10000));
        }
        g gVar4 = this.f70109j;
        if (gVar4 != null) {
            gVar4.seekTo(j11);
        }
    }

    private final void r(boolean z10) {
        if (z10) {
            Group group = this.f70100a.f76967c;
            Intrinsics.g(group, "groupControl");
            jg.c.g(group);
            return;
        }
        this.f70114o.removeCallbacks(this.f70118s);
        this.f70114o.postDelayed(this.f70118s, 2000);
    }

    private final void s(px.a aVar) {
        d dVar = new d(aVar, aVar.f().isPrepared());
        dVar.d();
        dVar.a();
        String j11 = aVar.j();
        if (j11 == null) {
            j11 = "";
        }
        dVar.p(j11);
        dVar.n();
        this.f70113n = dVar;
    }

    private final void setForwardStatus(boolean z10) {
        int i11;
        if (!this.f70100a.f76970f.isClickable() || z10) {
            this.f70100a.f76970f.setClickable(!z10);
            AppCompatImageView appCompatImageView = this.f70100a.f76970f;
            Context context = getContext();
            if (z10) {
                i11 = R$color.gray_dark_50;
            } else {
                i11 = R$color.white;
            }
            appCompatImageView.setImageTintList(ColorStateList.valueOf(androidx.core.content.b.getColor(context, i11)));
        }
    }

    private final void t(px.a aVar) {
        SimpleSubtitleView simpleSubtitleView = this.f70100a.f76973i;
        Intrinsics.g(simpleSubtitleView, "vSubtitle");
        VideoFloatSubtitleControl videoFloatSubtitleControl = new VideoFloatSubtitleControl(simpleSubtitleView, aVar);
        videoFloatSubtitleControl.w(com.transsion.baselib.helper.d.f52517a.d());
        this.f70112m = videoFloatSubtitleControl;
    }

    private final void u() {
        setOnTouchListener(new tx.c(this));
        this.f70100a.f76971g.setOnClickListener(new tx.d(this));
        this.f70100a.f76969e.setOnClickListener(new e(this));
        this.f70100a.f76972h.setOnClickListener(new tx.f(this));
        this.f70100a.f76968d.setOnClickListener(new tx.g(this));
        this.f70100a.f76970f.setOnClickListener(new h(this));
    }

    /* access modifiers changed from: private */
    public static final boolean v(VideoFloatView videoFloatView, View view, MotionEvent motionEvent) {
        rx.a aVar = videoFloatView.f70117r;
        Intrinsics.e(motionEvent);
        return aVar.d(motionEvent);
    }

    /* access modifiers changed from: private */
    public static final void w(VideoFloatView videoFloatView, View view) {
        videoFloatView.C();
    }

    /* access modifiers changed from: private */
    public static final void x(VideoFloatView videoFloatView, View view) {
        videoFloatView.B();
    }

    /* access modifiers changed from: private */
    public static final void y(VideoFloatView videoFloatView, View view) {
        Intrinsics.e(view);
        videoFloatView.D(view);
    }

    /* access modifiers changed from: private */
    public static final void z(VideoFloatView videoFloatView, View view) {
        videoFloatView.q(false);
    }

    public final void addToWindow(boolean z10, px.a aVar) {
        Intrinsics.h(aVar, "floatBean");
        lg.a.f27369a.p("VideoFloat", new String[]{"VideoFloatView--addToWindow"}, true);
        t(aVar);
        s(aVar);
        this.f70109j = aVar.f();
        this.f70111l = aVar;
        J(true);
        g gVar = this.f70109j;
        if (gVar != null) {
            gVar.addPlayerListener(this);
        }
        H(aVar);
        try {
            Result.Companion companion = Result.Companion;
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            ORPlayerView oRPlayerView = new ORPlayerView(a11, RenderType.SURFACE_VIEW);
            oRPlayerView.setKeepScreenOn(true);
            this.f70110k = oRPlayerView;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            this.f70100a.f76966b.removeAllViews();
            this.f70100a.f76966b.addView(oRPlayerView, layoutParams);
            this.f70106g.addView(this, this.f70107h);
            g gVar2 = this.f70109j;
            if (gVar2 != null) {
                gVar2.setSurfaceView(oRPlayerView.getSurface());
            }
            F();
            if (!aVar.f().isPlaying()) {
                aVar.f().play();
            }
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, mo.d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public final px.a getFloatBean() {
        return this.f70111l;
    }

    public final g getPlayer() {
        return this.f70109j;
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public final boolean isPlaying() {
        g gVar = this.f70109j;
        if (gVar != null) {
            return gVar.isPlaying();
        }
        return false;
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e eVar) {
        f.a.c(this, eVar);
    }

    public void onBufferedPosition(long j11, ao.e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onCompletion(ao.e eVar) {
        f.a.e(this, eVar);
        d dVar = this.f70113n;
        if (dVar != null) {
            dVar.e();
        }
        sx.a aVar = this.f70108i;
        Integer num = null;
        if (aVar == null || !aVar.a(this.f70111l)) {
            a.C0299a aVar2 = lg.a.f27369a;
            px.a aVar3 = this.f70111l;
            if (aVar3 != null) {
                num = Integer.valueOf(aVar3.c());
            }
            a.C0299a.f(aVar2, "VideoFloat", "VideoFloatView--onCompletion curEp:" + num + ",no next", false, 4, (Object) null);
            d dVar2 = this.f70113n;
            if (dVar2 != null) {
                dVar2.b();
            }
            I();
            return;
        }
        d dVar3 = this.f70113n;
        if (dVar3 != null) {
            dVar3.a();
        }
        a.C0299a aVar4 = lg.a.f27369a;
        px.a aVar5 = this.f70111l;
        if (aVar5 != null) {
            num = Integer.valueOf(aVar5.c());
        }
        a.C0299a.f(aVar4, "VideoFloat", "VideoFloatView--onCompletion curEp:" + num + ", play next", false, 4, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        super.onDraw(canvas);
        this.f70104e = y.e();
        this.f70105f = y.c();
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onIsPlayingChanged(boolean z10) {
        f.a.h(this, z10);
    }

    public void onLoadingBegin(ao.e eVar) {
        f.a.i(this, eVar);
        d dVar = this.f70113n;
        if (dVar != null) {
            dVar.f();
        }
    }

    public void onLoadingEnd(ao.e eVar) {
        f.a.k(this, eVar);
        d dVar = this.f70113n;
        if (dVar != null) {
            dVar.g();
        }
    }

    public void onLoadingProgress(int i11, float f11, ao.e eVar) {
        f.a.m(this, i11, f11, eVar);
    }

    public void onLoopingStart() {
        f.a.o(this);
    }

    public void onMediaItemTransition(String str) {
        f.a.p(this, str);
        d dVar = this.f70113n;
        if (dVar != null) {
            dVar.e();
        }
        sx.a aVar = this.f70108i;
        Integer num = null;
        if (aVar == null || !aVar.a(this.f70111l)) {
            a.C0299a aVar2 = lg.a.f27369a;
            px.a aVar3 = this.f70111l;
            if (aVar3 != null) {
                num = Integer.valueOf(aVar3.c());
            }
            a.C0299a.f(aVar2, "VideoFloat", "VideoFloatView--onMediaItemTransition curEp:" + num + ",no next", false, 4, (Object) null);
            I();
            return;
        }
        a.C0299a aVar4 = lg.a.f27369a;
        px.a aVar5 = this.f70111l;
        if (aVar5 != null) {
            num = Integer.valueOf(aVar5.c());
        }
        a.C0299a.f(aVar4, "VideoFloat", "VideoFloatView--onMediaItemTransition curEp:" + num + ", play next", false, 4, (Object) null);
    }

    public void onPlayError(PlayError playError, ao.e eVar) {
        f.a.q(this, playError, eVar);
    }

    public void onPlayErrorChangePayer(TnPlayerType tnPlayerType, ao.e eVar) {
        f.a.s(this, tnPlayerType, eVar);
    }

    public void onPlayerRelease(ao.e eVar) {
        f.a.t(this, eVar);
    }

    public void onPlayerReset() {
        f.a.v(this);
    }

    public void onPrepare(ao.e eVar) {
        f.a.w(this, eVar);
    }

    public void onProgress(long j11, ao.e eVar) {
        String k11;
        d dVar;
        f.a.y(this, j11, eVar);
        if (!(eVar == null || (k11 = eVar.k()) == null || (dVar = this.f70113n) == null)) {
            dVar.r(k11);
        }
        d dVar2 = this.f70113n;
        if (dVar2 != null) {
            dVar2.h(j11);
        }
        px.a aVar = this.f70111l;
        if (aVar != null) {
            aVar.F(j11);
        }
        VideoFloatSubtitleControl videoFloatSubtitleControl = this.f70112m;
        if (videoFloatSubtitleControl != null) {
            videoFloatSubtitleControl.u(j11);
        }
    }

    public void onRenderFirstFrame() {
        f.a.A(this);
        d dVar = this.f70113n;
        if (dVar != null) {
            dVar.i();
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
        f.a.F(this, eVar);
        this.f70100a.f76972h.setSelected(true);
        VideoFloatSubtitleControl videoFloatSubtitleControl = this.f70112m;
        if (videoFloatSubtitleControl != null) {
            videoFloatSubtitleControl.v(false);
        }
        VideoFloatSubtitleControl videoFloatSubtitleControl2 = this.f70112m;
        if (videoFloatSubtitleControl2 != null) {
            videoFloatSubtitleControl2.q();
        }
        d dVar = this.f70113n;
        if (dVar != null) {
            dVar.j();
        }
    }

    public void onVideoSizeChanged(int i11, int i12) {
        f.a.H(this, i11, i12);
    }

    public void onVideoStart(ao.e eVar) {
        f.a.I(this, eVar);
        this.f70100a.f76972h.setSelected(false);
        VideoFloatSubtitleControl videoFloatSubtitleControl = this.f70112m;
        if (videoFloatSubtitleControl != null) {
            videoFloatSubtitleControl.v(true);
        }
        VideoFloatSubtitleControl videoFloatSubtitleControl2 = this.f70112m;
        if (videoFloatSubtitleControl2 != null) {
            videoFloatSubtitleControl2.s();
        }
        d dVar = this.f70113n;
        if (dVar != null) {
            dVar.k();
        }
    }

    public final void removeFromWindow() {
        lg.a.f27369a.x("VideoFloat", "VideoFloatView--removeFromWindow", true);
        VideoFloatSubtitleControl videoFloatSubtitleControl = this.f70112m;
        if (videoFloatSubtitleControl != null) {
            videoFloatSubtitleControl.r();
        }
        this.f70112m = null;
        d dVar = this.f70113n;
        if (dVar != null) {
            dVar.b();
        }
        this.f70113n = null;
        g gVar = this.f70109j;
        if (gVar != null) {
            gVar.removePlayerListener(this);
        }
        try {
            Result.Companion companion = Result.Companion;
            ORPlayerView oRPlayerView = this.f70110k;
            if (oRPlayerView != null) {
                oRPlayerView.setKeepScreenOn(false);
            }
            this.f70106g.removeViewImmediate(this);
            getContext().unregisterReceiver(this.f70115p);
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        this.f70110k = null;
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }

    public final void setVideoFloatListener(sx.a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f70108i = aVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public VideoFloatView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public VideoFloatView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }
}
