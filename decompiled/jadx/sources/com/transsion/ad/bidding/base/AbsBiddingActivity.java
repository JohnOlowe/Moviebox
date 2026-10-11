package com.transsion.ad.bidding.base;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.activity.u;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import ao.e;
import bo.d;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.gyf.immersionbar.ImmersionBar;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.ad.MBAd;
import com.transsion.ad.R$mipmap;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.MbAdImage;
import com.transsion.ad.monopoly.model.MbAdVideo;
import com.transsion.ad.strategy.i;
import com.transsion.ad.strategy.r;
import com.transsion.player.config.RenderType;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.player.p008enum.ScaleMode;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oi.b;

@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 ­\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001uB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0006J\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0006J\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u0019\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001c\u0010\u0006J\u000f\u0010\u001d\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001d\u0010\u0006J\u0017\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u0010H\u0016¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\n¢\u0006\u0004\b(\u0010\u0006J\r\u0010)\u001a\u00020\n¢\u0006\u0004\b)\u0010\u0006J!\u0010.\u001a\u00020\n2\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u0010\u0006J\u0019\u00103\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b3\u00101J\u0019\u00104\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b4\u00101J\u0019\u00105\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b5\u00101J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H&¢\u0006\u0004\b:\u0010;J\u0011\u0010<\u001a\u0004\u0018\u00010\"H&¢\u0006\u0004\b<\u0010$J\u000f\u0010=\u001a\u00020\nH&¢\u0006\u0004\b=\u0010\u0006J\u0011\u0010?\u001a\u0004\u0018\u00010>H&¢\u0006\u0004\b?\u0010@J\u0011\u0010A\u001a\u0004\u0018\u00010>H&¢\u0006\u0004\bA\u0010@J\u0017\u0010C\u001a\u00020\n2\u0006\u0010B\u001a\u000209H&¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\nH&¢\u0006\u0004\bE\u0010\u0006J\u0011\u0010F\u001a\u0004\u0018\u00010\"H&¢\u0006\u0004\bF\u0010$J\u0011\u0010G\u001a\u0004\u0018\u00010\"H&¢\u0006\u0004\bG\u0010$J\u0011\u0010H\u001a\u0004\u0018\u00010\"H&¢\u0006\u0004\bH\u0010$J\u000f\u0010I\u001a\u000209H\u0016¢\u0006\u0004\bI\u0010;J-\u0010N\u001a\u00020\n2\b\u0010K\u001a\u0004\u0018\u00010J2\b\u0010L\u001a\u0004\u0018\u0001092\b\u0010M\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0010H\u0016¢\u0006\u0004\bP\u0010\u0012J\u000f\u0010Q\u001a\u00020\u0010H\u0016¢\u0006\u0004\bQ\u0010\u0012J\u000f\u0010R\u001a\u00020\nH\u0016¢\u0006\u0004\bR\u0010\u0006J\u0017\u0010U\u001a\u00020\n2\u0006\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bU\u0010VJ\u0011\u0010W\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\bW\u0010$J\u0017\u0010Y\u001a\u00020\n2\u0006\u0010X\u001a\u00020\"H\u0004¢\u0006\u0004\bY\u0010ZJ\u000f\u0010\\\u001a\u00020[H\u0016¢\u0006\u0004\b\\\u0010]J\u000f\u0010_\u001a\u00020^H\u0016¢\u0006\u0004\b_\u0010`J\r\u0010a\u001a\u00020\n¢\u0006\u0004\ba\u0010\u0006J\r\u0010b\u001a\u00020\n¢\u0006\u0004\bb\u0010\u0006J\u000f\u0010c\u001a\u00020\nH\u0017¢\u0006\u0004\bc\u0010\u0006J\u0015\u0010e\u001a\u00020\n2\u0006\u0010d\u001a\u00020\u0010¢\u0006\u0004\be\u0010'J\r\u0010f\u001a\u000209¢\u0006\u0004\bf\u0010;J\r\u0010g\u001a\u000209¢\u0006\u0004\bg\u0010;J\u000f\u0010i\u001a\u0004\u0018\u00010h¢\u0006\u0004\bi\u0010jJ\u000f\u0010l\u001a\u0004\u0018\u00010k¢\u0006\u0004\bl\u0010mJ\r\u0010n\u001a\u00020\n¢\u0006\u0004\bn\u0010\u0006J\r\u0010o\u001a\u00020\n¢\u0006\u0004\bo\u0010\u0006J\r\u0010p\u001a\u00020\n¢\u0006\u0004\bp\u0010\u0006J\r\u0010q\u001a\u00020\n¢\u0006\u0004\bq\u0010\u0006J\u0017\u0010s\u001a\u00020\n2\b\u0010r\u001a\u0004\u0018\u000106¢\u0006\u0004\bs\u0010tR\u0018\u0010w\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010vR$\u0010\u001a\u0004\u0018\u00010x8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R\u001b\u0010\u0001\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R*\u0010\u0001\u001a\u00030\u00018\u0004@\u0004X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\u0017\u0010\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010qR\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u0002098\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010 \u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010¢\u0001\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b¡\u0001\u0010qR\u001a\u0010¦\u0001\u001a\u00030£\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u001a\u0010¨\u0001\u001a\u00030£\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¥\u0001R\u0018\u0010¬\u0001\u001a\u00030©\u00018\u0002X\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001¨\u0006®\u0001"}, d2 = {"Lcom/transsion/ad/bidding/base/AbsBiddingActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/transsion/ad/strategy/r$a;", "Loi/b;", "Lcom/transsion/player/orplayer/f;", "<init>", "()V", "Lcom/transsion/player/orplayer/g;", "s0", "()Lcom/transsion/player/orplayer/g;", "", "K0", "X", "x0", "A0", "Q0", "", "L0", "()Z", "S0", "P0", "G0", "U0", "F0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onDestroy", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/view/View;", "getVisibilityView", "()Landroid/view/View;", "isVisible", "onVisibilityChanged", "(Z)V", "I0", "J0", "Lcom/transsion/player/orplayer/PlayError;", "errorInfo", "Lao/e;", "mediaSource", "onPlayError", "(Lcom/transsion/player/orplayer/PlayError;Lao/e;)V", "onPrepare", "(Lao/e;)V", "onRenderFirstFrame", "onVideoPause", "onVideoStart", "onCompletion", "", "getSceneId", "()Ljava/lang/String;", "", "h0", "()I", "u0", "O0", "Landroid/widget/FrameLayout;", "o0", "()Landroid/widget/FrameLayout;", "w0", "i", "H0", "(I)V", "z0", "e0", "p0", "q0", "j0", "Landroidx/appcompat/widget/AppCompatImageView;", "imageView", "width", "height", "B0", "(Landroidx/appcompat/widget/AppCompatImageView;Ljava/lang/Integer;Ljava/lang/Integer;)V", "m0", "r0", "E0", "Lcom/gyf/immersionbar/ImmersionBar;", "with", "W0", "(Lcom/gyf/immersionbar/ImmersionBar;)V", "t0", "view", "a0", "(Landroid/view/View;)V", "Landroid/widget/ImageView$ScaleType;", "l0", "()Landroid/widget/ImageView$ScaleType;", "Lcom/transsion/player/enum/ScaleMode;", "v0", "()Lcom/transsion/player/enum/ScaleMode;", "d0", "V0", "M0", "isShow", "N0", "k0", "i0", "Lcom/transsion/ad/monopoly/model/AdPlans;", "g0", "()Lcom/transsion/ad/monopoly/model/AdPlans;", "Lcom/transsion/ad/monopoly/model/AdMaterialList;", "f0", "()Lcom/transsion/ad/monopoly/model/AdMaterialList;", "Y", "c0", "W", "Z", "errorMsg", "C0", "(Ljava/lang/String;)V", "a", "Lcom/transsion/ad/monopoly/model/AdPlans;", "mAdPlan", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "b", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "n0", "()Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "setMaxEcpmObject", "(Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;)V", "maxEcpmObject", "c", "Lcom/transsion/ad/monopoly/model/AdMaterialList;", "mAdMaterialList", "d", "I", "mAppLayoutId", "e", "Ljava/lang/String;", "mSceneId", "", "f", "J", "displayTimestamp", "Ljava/util/concurrent/atomic/AtomicBoolean;", "g", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isReportAdDisplay", "h", "y0", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setAdMaterialShow", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "isAdMaterialShow", "mIsMute", "Landroid/os/Handler;", "j", "Landroid/os/Handler;", "mHandler", "k", "countDownTimes", "l", "Lcom/transsion/player/orplayer/g;", "mOrPlayer", "m", "isInScreen", "", "n", "F", "touchStartX", "o", "touchStartY", "Ljava/lang/Runnable;", "p", "Ljava/lang/Runnable;", "countdownRunnable", "q", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public abstract class AbsBiddingActivity extends AppCompatActivity implements r.a, oi.b, f {

    /* renamed from: q  reason: collision with root package name */
    public static final a f51173q = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private AdPlans f51174a;

    /* renamed from: b  reason: collision with root package name */
    private BiddingIntermediateMaterialBean f51175b;

    /* renamed from: c  reason: collision with root package name */
    private AdMaterialList f51176c;

    /* renamed from: d  reason: collision with root package name */
    private int f51177d;

    /* renamed from: e  reason: collision with root package name */
    private String f51178e;

    /* renamed from: f  reason: collision with root package name */
    private long f51179f;

    /* renamed from: g  reason: collision with root package name */
    private AtomicBoolean f51180g = new AtomicBoolean(false);

    /* renamed from: h  reason: collision with root package name */
    private AtomicBoolean f51181h = new AtomicBoolean(false);

    /* renamed from: i  reason: collision with root package name */
    private boolean f51182i = true;

    /* renamed from: j  reason: collision with root package name */
    private final Handler f51183j = new Handler(Looper.getMainLooper());

    /* renamed from: k  reason: collision with root package name */
    private int f51184k;

    /* renamed from: l  reason: collision with root package name */
    private g f51185l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f51186m;

    /* renamed from: n  reason: collision with root package name */
    private float f51187n;

    /* renamed from: o  reason: collision with root package name */
    private float f51188o;

    /* renamed from: p  reason: collision with root package name */
    private final Runnable f51189p = new l(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class c implements RequestListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AbsBiddingActivity f51190a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AppCompatImageView f51191b;

        c(AbsBiddingActivity absBiddingActivity, AppCompatImageView appCompatImageView) {
            this.f51190a = absBiddingActivity;
            this.f51191b = appCompatImageView;
        }

        /* access modifiers changed from: private */
        public static final void c(AbsBiddingActivity absBiddingActivity, AppCompatImageView appCompatImageView, int i11, int i12) {
            absBiddingActivity.B0(appCompatImageView, Integer.valueOf(i11), Integer.valueOf(i12));
        }

        /* renamed from: b */
        public boolean onResourceReady(Drawable drawable, Object obj, Target target, DataSource dataSource, boolean z10) {
            Intrinsics.h(drawable, "resource");
            Intrinsics.h(obj, "model");
            Intrinsics.h(dataSource, "dataSource");
            if (drawable instanceof GifDrawable) {
                ((GifDrawable) drawable).start();
            }
            this.f51190a.y0().set(true);
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                return false;
            }
            AppCompatImageView appCompatImageView = this.f51191b;
            appCompatImageView.post(new p(this.f51190a, appCompatImageView, intrinsicWidth, intrinsicHeight));
            return false;
        }

        public boolean onLoadFailed(GlideException glideException, Object obj, Target target, boolean z10) {
            String str;
            Intrinsics.h(target, "target");
            AbsBiddingActivity absBiddingActivity = this.f51190a;
            if (glideException != null) {
                str = glideException.getMessage();
            } else {
                str = null;
            }
            absBiddingActivity.C0("图片加载失败 --> " + str);
            return false;
        }
    }

    private final void A0() {
        getOnBackPressedDispatcher().i(this, new b());
    }

    /* access modifiers changed from: private */
    public static final void D0(AbsBiddingActivity absBiddingActivity, String str) {
        String str2;
        Intent intent = absBiddingActivity.getIntent();
        if (intent != null) {
            str2 = intent.getStringExtra("show_error");
        } else {
            str2 = null;
        }
        if (str2 != null) {
            Intent intent2 = new Intent(str2);
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = absBiddingActivity.f51175b;
            if (biddingIntermediateMaterialBean != null) {
                biddingIntermediateMaterialBean.setErrorMsg(str);
            }
            intent2.putExtra("ad_max_ecpm_object", absBiddingActivity.f51175b);
            r1.a.b(absBiddingActivity).d(intent2);
        }
        absBiddingActivity.d0();
    }

    private final void F0() {
        this.f51183j.removeCallbacksAndMessages((Object) null);
    }

    private final void G0() {
        String str;
        String str2;
        AdMaterialList f02;
        MbAdVideo video;
        String path;
        AdMaterialList f03;
        MbAdVideo video2;
        MbAdVideo video3;
        FrameLayout o02 = o0();
        if (o02 != null) {
            TextureView textureView = new TextureView(this);
            g a11 = new g.a(this).b(new d((RenderType) null, false, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, true, false, false, false, (String) null, 94207, (DefaultConstructorMarker) null)).a();
            a11.setMute(r0());
            a11.setTextureView(textureView);
            a11.setLooping(m0());
            a11.setPlayerListener(this);
            this.f51185l = a11;
            AdMaterialList f04 = f0();
            if (f04 == null || (video3 = f04.getVideo()) == null) {
                str = null;
            } else {
                str = video3.getPath();
            }
            if (!TextUtils.isEmpty(str) ? (f02 = f0()) == null || (video = f02.getVideo()) == null || (path = video.getPath()) == null : (f03 = f0()) == null || (video2 = f03.getVideo()) == null || (path = video2.getUrl()) == null) {
                str2 = "";
            } else {
                str2 = path;
            }
            g gVar = this.f51185l;
            if (gVar != null) {
                gVar.setScaleMode(v0());
            }
            g gVar2 = this.f51185l;
            if (gVar2 != null) {
                gVar2.setDataSource(new e(str2, str2, 0, (PlayMimeType) null, (MediaItem) null, 28, (DefaultConstructorMarker) null));
            }
            g gVar3 = this.f51185l;
            if (gVar3 != null) {
                gVar3.prepare();
            }
            b.a.c(this, 0, "mOrPlayer?.prepare()", "zxb_video", false, 9, (Object) null);
            o02.addView(textureView, new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        C0("视频广告容器为空");
    }

    private final void K0() {
        Intent intent;
        String stringExtra;
        if (this.f51179f > 0 && (intent = getIntent()) != null && (stringExtra = intent.getStringExtra("action_display_timestamp")) != null) {
            Intent intent2 = new Intent(stringExtra);
            intent2.putExtra("ad_max_ecpm_object", this.f51175b);
            intent2.putExtra("display_timestamp", SystemClock.elapsedRealtime() - this.f51179f);
            r1.a.b(this).d(intent2);
            this.f51179f = 0;
        }
    }

    private final boolean L0() {
        this.f51182i = !this.f51182i;
        g s02 = s0();
        if (s02 != null) {
            s02.setMute(this.f51182i);
        }
        return this.f51182i;
    }

    private final void P0() {
        MbAdImage image;
        FrameLayout o02 = o0();
        if (o02 != null) {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this);
            appCompatImageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            appCompatImageView.setScaleType(l0());
            AdMaterialList f02 = f0();
            if (f02 == null || (image = f02.getImage()) == null) {
                C0("图片广告素材为空");
            } else {
                String path = image.getPath();
                Object url = image.getUrl();
                if (path != null) {
                    if (!new File(path).exists()) {
                        path = null;
                    }
                    if (path != null) {
                        url = new File(path);
                    }
                }
                Glide.with((FragmentActivity) this).load(url).listener(new c(this, appCompatImageView)).into((ImageView) appCompatImageView);
                if (image.getWidth() == null || image.getHeight() == null) {
                    B0(appCompatImageView, Integer.valueOf(y.e()), Integer.valueOf(y.c()));
                } else {
                    B0(appCompatImageView, image.getWidth(), image.getHeight());
                }
            }
            o02.removeAllViews();
            o02.addView(appCompatImageView);
            return;
        }
        C0("图片广告容器为空");
    }

    private final void Q0() {
        String str;
        AdMaterialList f02 = f0();
        if (f02 != null) {
            str = f02.getType();
        } else {
            str = null;
        }
        if (Intrinsics.c(str, AdMaterialList.NON_AD_TYPE_TEXT)) {
            P0();
        } else {
            G0();
        }
        FrameLayout o02 = o0();
        if (o02 != null) {
            o02.setOnClickListener(new ti.g(0, new m(this), 1, (DefaultConstructorMarker) null));
        }
        S0();
        View e02 = e0();
        if (e02 != null) {
            i.f51593a.a(e02);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit R0(AbsBiddingActivity absBiddingActivity, View view) {
        Intrinsics.h(view, "it");
        absBiddingActivity.W();
        return Unit.f74408a;
    }

    private final void S0() {
        String str;
        int i11;
        FrameLayout w02 = w0();
        if (w02 != null) {
            AdMaterialList f02 = f0();
            if (f02 != null) {
                str = f02.getType();
            } else {
                str = null;
            }
            if (Intrinsics.c(str, AdMaterialList.NON_AD_TYPE_TEXT)) {
                i11 = 8;
            } else {
                AppCompatImageView appCompatImageView = new AppCompatImageView(this);
                appCompatImageView.setImageResource(R$mipmap.ad_volumeoff);
                w02.removeAllViews();
                w02.addView(appCompatImageView, -1, -1);
                w02.setOnClickListener(new o(this, appCompatImageView));
                i11 = 0;
            }
            w02.setVisibility(i11);
        }
    }

    /* access modifiers changed from: private */
    public static final void T0(AbsBiddingActivity absBiddingActivity, AppCompatImageView appCompatImageView, View view) {
        if (absBiddingActivity.L0()) {
            appCompatImageView.setImageResource(R$mipmap.ad_volumeoff);
        } else {
            appCompatImageView.setImageResource(R$mipmap.ad_volumeon);
        }
    }

    private final void U0() {
        F0();
        if (this.f51184k >= 0) {
            this.f51183j.postDelayed(this.f51189p, 1000);
        }
    }

    private final void X() {
        String stringExtra;
        Intent intent = getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("action_close")) != null) {
            Intent intent2 = new Intent(stringExtra);
            intent2.putExtra("ad_max_ecpm_object", this.f51175b);
            r1.a.b(this).d(intent2);
        }
    }

    /* access modifiers changed from: private */
    public static final void b0(AbsBiddingActivity absBiddingActivity) {
        absBiddingActivity.H0(absBiddingActivity.f51184k);
        b.a.c(absBiddingActivity, 3, "countdownRunnable() --> times = " + absBiddingActivity.j0() + " --> i = " + absBiddingActivity.f51184k, (String) null, false, 4, (Object) null);
        if (absBiddingActivity.f51184k == 0) {
            absBiddingActivity.z0();
        }
        absBiddingActivity.f51184k--;
        absBiddingActivity.U0();
    }

    private final g s0() {
        return this.f51185l;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v22, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: com.transsion.ad.monopoly.model.AdMaterialList} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00b9 A[Catch:{ all -> 0x0032, all -> 0x0010 }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00be A[Catch:{ all -> 0x0032, all -> 0x0010 }] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void x0() {
        /*
            r10 = this;
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x0010 }
            android.content.Intent r0 = r10.getIntent()     // Catch:{ all -> 0x0010 }
            r1 = 0
            if (r0 == 0) goto L_0x0013
            java.lang.String r2 = "scene_id"
            java.lang.String r0 = r0.getStringExtra(r2)     // Catch:{ all -> 0x0010 }
            goto L_0x0014
        L_0x0010:
            r0 = move-exception
            goto L_0x00ed
        L_0x0013:
            r0 = r1
        L_0x0014:
            r10.f51178e = r0     // Catch:{ all -> 0x0010 }
            android.content.Intent r0 = r10.getIntent()     // Catch:{ all -> 0x0010 }
            r2 = 0
            if (r0 == 0) goto L_0x0024
            java.lang.String r3 = "app_layout_id"
            int r0 = r0.getIntExtra(r3, r2)     // Catch:{ all -> 0x0010 }
            goto L_0x0025
        L_0x0024:
            r0 = r2
        L_0x0025:
            r10.f51177d = r0     // Catch:{ all -> 0x0010 }
            android.content.Intent r0 = r10.getIntent()     // Catch:{ all -> 0x0032 }
            if (r0 == 0) goto L_0x0034
            android.os.Bundle r0 = r0.getExtras()     // Catch:{ all -> 0x0032 }
            goto L_0x0035
        L_0x0032:
            r0 = move-exception
            goto L_0x0087
        L_0x0034:
            r0 = r1
        L_0x0035:
            if (r0 == 0) goto L_0x0082
            java.util.Set r3 = r0.keySet()     // Catch:{ all -> 0x0032 }
            if (r3 == 0) goto L_0x0082
            java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch:{ all -> 0x0032 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x0032 }
        L_0x0043:
            boolean r4 = r3.hasNext()     // Catch:{ all -> 0x0032 }
            if (r4 == 0) goto L_0x007f
            java.lang.Object r4 = r3.next()     // Catch:{ all -> 0x0032 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0032 }
            java.lang.Object r5 = r0.get(r4)     // Catch:{ all -> 0x0032 }
            if (r5 == 0) goto L_0x005e
            java.lang.Class r5 = r5.getClass()     // Catch:{ all -> 0x0032 }
            java.lang.String r5 = r5.getName()     // Catch:{ all -> 0x0032 }
            goto L_0x005f
        L_0x005e:
            r5 = r1
        L_0x005f:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0032 }
            r6.<init>()     // Catch:{ all -> 0x0032 }
            java.lang.String r7 = "处理 FM Parcelable 异常 --> Bundle key = "
            r6.append(r7)     // Catch:{ all -> 0x0032 }
            r6.append(r4)     // Catch:{ all -> 0x0032 }
            java.lang.String r4 = ", valueClass = "
            r6.append(r4)     // Catch:{ all -> 0x0032 }
            r6.append(r5)     // Catch:{ all -> 0x0032 }
            java.lang.String r4 = r6.toString()     // Catch:{ all -> 0x0032 }
            java.lang.String r5 = "parcelable"
            r6 = 6
            r10.onLog(r6, r4, r5, r2)     // Catch:{ all -> 0x0032 }
            goto L_0x0043
        L_0x007f:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0032 }
            goto L_0x0083
        L_0x0082:
            r0 = r1
        L_0x0083:
            kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0032 }
            goto L_0x0090
        L_0x0087:
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch:{ all -> 0x0010 }
            java.lang.Object r0 = kotlin.ResultKt.a(r0)     // Catch:{ all -> 0x0010 }
            kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0010 }
        L_0x0090:
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x0010 }
            r2 = 33
            java.lang.String r3 = "ad_max_ecpm_object"
            if (r0 < r2) goto L_0x00a9
            android.content.Intent r0 = r10.getIntent()     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x00a7
            java.lang.Class<com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean> r2 = com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean.class
            java.lang.Object r0 = r0.getParcelableExtra(r3, r2)     // Catch:{ all -> 0x0010 }
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r0 = (com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean) r0     // Catch:{ all -> 0x0010 }
            goto L_0x00b5
        L_0x00a7:
            r0 = r1
            goto L_0x00b5
        L_0x00a9:
            android.content.Intent r0 = r10.getIntent()     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x00a7
            android.os.Parcelable r0 = r0.getParcelableExtra(r3)     // Catch:{ all -> 0x0010 }
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r0 = (com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean) r0     // Catch:{ all -> 0x0010 }
        L_0x00b5:
            r10.f51175b = r0     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x00be
            com.transsion.ad.monopoly.model.AdPlans r0 = r0.getPlans()     // Catch:{ all -> 0x0010 }
            goto L_0x00bf
        L_0x00be:
            r0 = r1
        L_0x00bf:
            r10.f51174a = r0     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x00e6
            java.util.List r0 = r0.getAdMaterialList()     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x00e6
            java.util.Collection r0 = (java.util.Collection) r0     // Catch:{ all -> 0x0010 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0010 }
            r2 = 1
            r0 = r0 ^ r2
            if (r0 != r2) goto L_0x00e6
            com.transsion.ad.monopoly.model.AdPlans r0 = r10.f51174a     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x00e4
            java.util.List r0 = r0.getAdMaterialList()     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x00e4
            java.lang.Object r0 = kotlin.collections.CollectionsKt.k0(r0)     // Catch:{ all -> 0x0010 }
            r1 = r0
            com.transsion.ad.monopoly.model.AdMaterialList r1 = (com.transsion.ad.monopoly.model.AdMaterialList) r1     // Catch:{ all -> 0x0010 }
        L_0x00e4:
            r10.f51176c = r1     // Catch:{ all -> 0x0010 }
        L_0x00e6:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0010 }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0010 }
            goto L_0x00f7
        L_0x00ed:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x00f7:
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 != 0) goto L_0x00fe
            goto L_0x011d
        L_0x00fe:
            java.lang.String r0 = r0.getMessage()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "initExtData() --> it = "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r5 = r1.toString()
            r8 = 12
            r9 = 0
            r4 = 6
            r6 = 0
            r7 = 0
            r3 = r10
            oi.b.a.c(r3, r4, r5, r6, r7, r8, r9)
        L_0x011d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.bidding.base.AbsBiddingActivity.x0():void");
    }

    public final void C0(String str) {
        FrameLayout o02 = o0();
        if (o02 != null) {
            o02.post(new n(this, str));
        }
    }

    public void E0() {
        if (com.transsion.ad.scene.a.f51559a.v(getSceneId())) {
            W();
        }
    }

    public abstract void H0(int i11);

    public final void I0() {
        if (this.f51179f == 0) {
            this.f51179f = SystemClock.elapsedRealtime();
            U0();
        }
    }

    public final void J0() {
        if (!this.f51180g.get() && this.f51181h.get()) {
            this.f51180g.set(true);
            c0();
        }
    }

    public void M0() {
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
    }

    public final void N0(boolean z10) {
        if (z10) {
            g s02 = s0();
            if (s02 != null) {
                s02.pause();
            }
            F0();
            return;
        }
        g s03 = s0();
        if (s03 != null) {
            s03.play();
        }
        U0();
    }

    public abstract void O0();

    public final void V0() {
        hi.a e11;
        MBAd.a c11 = MBAd.f51109a.c();
        if (c11 != null && (e11 = c11.e()) != null) {
            e11.c(getSceneId());
        }
    }

    public final void W() {
        String stringExtra;
        Intent intent = getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("action_click")) != null) {
            Intent intent2 = new Intent(stringExtra);
            intent2.putExtra("ad_max_ecpm_object", this.f51175b);
            r1.a.b(this).d(intent2);
        }
    }

    public void W0(ImmersionBar immersionBar) {
        Intrinsics.h(immersionBar, "with");
    }

    public final void Y() {
        String stringExtra;
        Intent intent = getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("action_resume")) != null) {
            Intent intent2 = new Intent(stringExtra);
            intent2.putExtra("ad_max_ecpm_object", this.f51175b);
            r1.a.b(this).d(intent2);
        }
    }

    public final void Z() {
        String stringExtra;
        Intent intent = getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("action_rewarded")) != null) {
            Intent intent2 = new Intent(stringExtra);
            intent2.putExtra("ad_max_ecpm_object", this.f51175b);
            r1.a.b(this).d(intent2);
        }
    }

    /* access modifiers changed from: protected */
    public final void a0(View view) {
        ConstraintLayout.b bVar;
        int i11;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            bVar = (ConstraintLayout.b) layoutParams;
        } else {
            bVar = null;
        }
        if (bVar != null) {
            i11 = bVar.topMargin;
        } else {
            i11 = 0;
        }
        int statusBarHeight = ImmersionBar.getStatusBarHeight((Activity) this);
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 != null) {
            ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
            bVar2.topMargin = statusBarHeight + i11;
            view.setLayoutParams(bVar2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    public final void c0() {
        String stringExtra;
        Intent intent = getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("action_display")) != null) {
            Intent intent2 = new Intent(stringExtra);
            intent2.putExtra("ad_max_ecpm_object", this.f51175b);
            r1.a.b(this).d(intent2);
        }
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, mo.d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public final void d0() {
        v vVar = v.f51251a;
        if (vVar.a(h0())) {
            vVar.c();
        }
        finish();
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "ev");
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f51187n = motionEvent.getX();
            this.f51188o = motionEvent.getY();
        } else if (actionMasked == 1) {
            float x10 = motionEvent.getX() - this.f51187n;
            float y10 = motionEvent.getY() - this.f51188o;
            if ((x10 * x10) + (y10 * y10) > 10000.0f) {
                E0();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public abstract View e0();

    public final AdMaterialList f0() {
        return this.f51176c;
    }

    public final AdPlans g0() {
        return this.f51174a;
    }

    public String getClassTag() {
        return b.a.a(this);
    }

    public String getSceneId() {
        String str = this.f51178e;
        if (str == null) {
            return "";
        }
        return str;
    }

    public double getVisibilityThreshold() {
        return r.a.C0659a.a(this);
    }

    public View getVisibilityView() {
        return o0();
    }

    public abstract int h0();

    public final int i0() {
        return this.f51177d;
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public int j0() {
        Integer num;
        int i11;
        int h02 = h0();
        if (h02 == 3) {
            num = com.transsion.ad.scene.a.f51559a.u(getSceneId());
        } else if (h02 != 4) {
            num = null;
        } else {
            num = com.transsion.ad.scene.a.f51559a.j(getSceneId());
        }
        if (num == null) {
            int h03 = h0();
            if (h03 == 3) {
                i11 = com.transsion.ad.scene.b.f51560a.h();
            } else if (h03 != 4) {
                i11 = 0;
            } else {
                i11 = com.transsion.ad.scene.b.f51560a.c();
            }
            num = Integer.valueOf(i11);
        }
        return num.intValue();
    }

    public final int k0() {
        return com.transsion.ad.scene.a.f51559a.e(getSceneId());
    }

    public ImageView.ScaleType l0() {
        return ImageView.ScaleType.FIT_CENTER;
    }

    public boolean m0() {
        return true;
    }

    /* access modifiers changed from: protected */
    public final BiddingIntermediateMaterialBean n0() {
        return this.f51175b;
    }

    public abstract FrameLayout o0();

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e eVar) {
        f.a.c(this, eVar);
    }

    public void onBufferedPosition(long j11, e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onCompletion(e eVar) {
        f.a.e(this, eVar);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        Boolean bool;
        M0();
        super.onCreate(bundle);
        ImmersionBar with = ImmersionBar.with((Activity) this);
        with.statusBarAlpha(0.0f);
        Intrinsics.e(with);
        W0(with);
        with.init();
        setContentView(u0());
        View t02 = t0();
        if (t02 != null) {
            a0(t02);
        }
        getWindow().setLayout(-1, -1);
        setFinishOnTouchOutside(false);
        x0();
        if (g0() == null || TextUtils.isEmpty(getSceneId())) {
            C0("onCreate() --> 开始展示广告 --> getAdPlan() == null || getSceneId() is empty");
            return;
        }
        b.a.c(this, 3, "onCreate() --> 开始展示广告", (String) null, false, 4, (Object) null);
        this.f51184k = j0();
        r.f51598a.g(this);
        O0();
        Q0();
        A0();
        Intent intent = getIntent();
        if (intent != null) {
            bool = Boolean.valueOf(intent.getBooleanExtra("is_show_member_btn", true));
        } else {
            bool = null;
        }
        if (bool != null && (!bool.booleanValue())) {
            View p02 = p0();
            if (p02 != null) {
                p02.setVisibility(8);
            }
            View q02 = q0();
            if (q02 != null) {
                q02.setVisibility(8);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        this.f51183j.removeCallbacksAndMessages((Object) null);
        r.f51598a.n(this);
        g s02 = s0();
        if (s02 != null) {
            s02.release();
        }
        K0();
        X();
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onIsPlayingChanged(boolean z10) {
        f.a.h(this, z10);
    }

    public void onLoadingBegin(e eVar) {
        f.a.i(this, eVar);
    }

    public void onLoadingEnd(e eVar) {
        f.a.k(this, eVar);
    }

    public void onLoadingProgress(int i11, float f11, e eVar) {
        f.a.m(this, i11, f11, eVar);
    }

    public void onLog(int i11, String str, String str2, boolean z10) {
        b.a.b(this, i11, str, str2, z10);
    }

    public void onLoopingStart() {
        f.a.o(this);
    }

    public void onMediaItemTransition(String str) {
        f.a.p(this, str);
    }

    public void onPlayError(PlayError playError, e eVar) {
        Intrinsics.h(playError, "errorInfo");
        f.a.q(this, playError, eVar);
        C0(playError.getErrorMessage());
    }

    public void onPlayerRelease(e eVar) {
        f.a.t(this, eVar);
    }

    public void onPlayerReset() {
        f.a.v(this);
    }

    public void onPrepare(e eVar) {
        f.a.w(this, eVar);
        g s02 = s0();
        if (s02 != null) {
            s02.play();
        }
    }

    public void onProgress(long j11, e eVar) {
        f.a.y(this, j11, eVar);
    }

    public void onRenderFirstFrame() {
        f.a.A(this);
        this.f51181h.set(true);
        b.a.c(this, 0, "onRenderFirstFrame", "zxb_video", false, 9, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        if (com.transsion.ad.scene.c.f51561a.g(this.f51178e)) {
            b.a.c(this, 0, "onResume() --> 重新进入页面的时候需要校验一下，isVipSkipAd == true", (String) null, false, 13, (Object) null);
            d0();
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

    public void onVideoPause(e eVar) {
        f.a.F(this, eVar);
    }

    public void onVideoSizeChanged(int i11, int i12) {
        f.a.H(this, i11, i12);
    }

    public void onVideoStart(e eVar) {
        f.a.I(this, eVar);
    }

    public void onVisibilityChanged(boolean z10) {
        g s02;
        if (!this.f51186m && z10) {
            Y();
        }
        this.f51186m = z10;
        if (z10) {
            I0();
            g s03 = s0();
            if (!(s03 == null || s03.isPlaying() || (s02 = s0()) == null)) {
                s02.play();
            }
            J0();
            return;
        }
        g s04 = s0();
        if (s04 != null) {
            s04.pause();
        }
        K0();
        F0();
    }

    public abstract View p0();

    public abstract View q0();

    public boolean r0() {
        return true;
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }

    /* access modifiers changed from: protected */
    public View t0() {
        return null;
    }

    public abstract View u0();

    public ScaleMode v0() {
        return ScaleMode.SCALE_ASPECT_FIT;
    }

    public abstract FrameLayout w0();

    /* access modifiers changed from: protected */
    public final AtomicBoolean y0() {
        return this.f51181h;
    }

    public abstract void z0();

    /* compiled from: source */
    public static final class b extends u {
        b() {
            super(true);
        }

        public void handleOnBackPressed() {
        }
    }

    public void B0(AppCompatImageView appCompatImageView, Integer num, Integer num2) {
    }
}
