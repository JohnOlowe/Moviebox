package com.transsion.player.longvideo.intercept;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Application;
import android.content.Context;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tn.lib.view.bubbleview.BubbleTextView;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.scene.d;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.baseui.R$mipmap;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.wrapperad.R$id;
import ho.j;
import ho.m;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import ti.n;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\nJ7\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010 \u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\nJ\u000f\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010\nJ\u0017\u0010$\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010\nJ\u0017\u0010,\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b,\u0010%J\u0017\u0010-\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b-\u0010%J\u001f\u00102\u001a\u0002012\u0006\u0010.\u001a\u00020&2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020&H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020&H\u0002¢\u0006\u0004\b6\u00105R\u0017\u0010<\u001a\u0002078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010QR\u001b\u0010W\u001a\u00020S8BX\u0002¢\u0006\f\n\u0004\b+\u0010T\u001a\u0004\bU\u0010VR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010XR\u0016\u0010[\u001a\u00020Y8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010Z¨\u0006\\"}, d2 = {"Lcom/transsion/player/longvideo/intercept/PlaybackInterceptAdView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "destroy", "()V", "Lcom/transsion/player/longvideo/ui/LongVodUiType;", "uiType", "Lho/j;", "viewBinding", "onUiTypeChanged", "(Lcom/transsion/player/longvideo/ui/LongVodUiType;Lho/j;)V", "cannelPauseAd", "", "sceneId", "Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;", "playbackManager", "Lgo/a;", "bean", "Lcom/transsion/player/longvideo/intercept/d;", "callback", "loadNativeAd", "(Ljava/lang/String;Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;Lgo/a;Lcom/transsion/player/longvideo/intercept/d;)V", "getClassTag", "()Ljava/lang/String;", "Lcom/transsion/baselib/db/video/PlaybackRecordTable;", "playbackRecord", "k", "(Ljava/lang/String;Lcom/transsion/baselib/db/video/PlaybackRecordTable;Lcom/transsion/player/longvideo/intercept/d;)V", "n", "p", "setBubbleTip", "(Lcom/transsion/player/longvideo/ui/LongVodUiType;)V", "", "j", "(Ljava/lang/String;)I", "h", "(Ljava/lang/String;)V", "i", "m", "setLandLearnMore", "time", "", "timestamp2", "", "l", "(IJ)Z", "getStartAdConfigT", "()I", "getEndAdConfigT", "Lho/m;", "a", "Lho/m;", "getBinding", "()Lho/m;", "binding", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "b", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "landAd", "Landroid/animation/AnimatorSet;", "c", "Landroid/animation/AnimatorSet;", "bubbleTipAnimator", "d", "Ljava/lang/String;", "genre", "e", "I", "remainCountdownTime", "Landroid/os/CountDownTimer;", "f", "Landroid/os/CountDownTimer;", "adShowCountDownTimer", "g", "Lcom/transsion/player/longvideo/intercept/d;", "Lgo/a;", "longVdPlayerBean", "Lcom/transsion/baselib/db/video/PlaybackRecordDao;", "Lkotlin/Lazy;", "getPlaybackRecordDao", "()Lcom/transsion/baselib/db/video/PlaybackRecordDao;", "playbackRecordDao", "Lcom/transsion/player/longvideo/intercept/PlaybackInterceptionManager;", "Ldi/a;", "Ldi/a;", "listener", "LongVideo_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class PlaybackInterceptAdView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final m f56924a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public BiddingNativeManager f56925b;

    /* renamed from: c  reason: collision with root package name */
    private AnimatorSet f56926c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f56927d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f56928e;

    /* renamed from: f  reason: collision with root package name */
    private CountDownTimer f56929f;

    /* renamed from: g  reason: collision with root package name */
    private d f56930g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public go.a f56931h;

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f56932i;

    /* renamed from: j  reason: collision with root package name */
    private PlaybackInterceptionManager f56933j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public di.a f56934k;

    /* compiled from: source */
    public static final class a extends CountDownTimer {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PlaybackInterceptAdView f56935a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Ref.IntRef f56936b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(PlaybackInterceptAdView playbackInterceptAdView, Ref.IntRef intRef, long j11) {
            super(j11, 1000);
            this.f56935a = playbackInterceptAdView;
            this.f56936b = intRef;
        }

        public void onFinish() {
            this.f56935a.f56928e = 0;
            this.f56935a.i();
            a.C0299a.f(lg.a.f27369a, "premium_p", "StartInterceptView --> adShowCountDown() --> 广告展示结束，关闭启播广告", false, 4, (Object) null);
            this.f56935a.n();
        }

        public void onTick(long j11) {
            PlaybackInterceptAdView playbackInterceptAdView = this.f56935a;
            Ref.IntRef intRef = this.f56936b;
            int i11 = intRef.element;
            intRef.element = i11 - 1;
            playbackInterceptAdView.f56928e = i11;
            this.f56935a.getBinding().f61848c.refreshCountDown(this.f56935a.f56928e);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlaybackInterceptAdView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void e(PlaybackInterceptAdView playbackInterceptAdView, View view) {
        d dVar = playbackInterceptAdView.f56930g;
        if (dVar != null) {
            dVar.f();
        }
    }

    /* access modifiers changed from: private */
    public static final void f(PlaybackInterceptAdView playbackInterceptAdView, View view) {
        d dVar = playbackInterceptAdView.f56930g;
        if (dVar != null) {
            dVar.onComplete();
        }
        playbackInterceptAdView.destroy();
    }

    /* access modifiers changed from: private */
    public static final void g(PlaybackInterceptAdView playbackInterceptAdView, View view) {
        PlaybackInterceptionManager playbackInterceptionManager = playbackInterceptAdView.f56933j;
        if (playbackInterceptionManager != null) {
            PlaybackInterceptionManager.X(playbackInterceptionManager, true, "PlaybackInterceptAdView", n.f63665a.b(), false, 8, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final String getClassTag() {
        String simpleName = PlaybackInterceptAdView.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public final int getEndAdConfigT() {
        int i11;
        JsonElement jsonElement;
        JsonObject b11 = d.f51562a.b("VideoEndBidScene");
        if (b11 == null || (jsonElement = b11.get("interval")) == null) {
            i11 = 1440;
        } else {
            i11 = jsonElement.getAsInt();
        }
        return i11 * 60000;
    }

    /* access modifiers changed from: private */
    public final PlaybackRecordDao getPlaybackRecordDao() {
        return (PlaybackRecordDao) this.f56932i.getValue();
    }

    /* access modifiers changed from: private */
    public final int getStartAdConfigT() {
        int i11;
        JsonElement jsonElement;
        JsonObject b11 = d.f51562a.b("VideoStartBidScene");
        if (b11 == null || (jsonElement = b11.get("interval")) == null) {
            i11 = 1440;
        } else {
            i11 = jsonElement.getAsInt();
        }
        return i11 * 60000;
    }

    /* access modifiers changed from: private */
    public final void h(String str) {
        Ref.IntRef intRef = new Ref.IntRef();
        int i11 = this.f56928e;
        if (i11 == 0) {
            i11 = j(str);
        }
        intRef.element = i11;
        this.f56924a.f61848c.refreshCountDown(i11);
        i();
        a aVar = new a(this, intRef, ((long) intRef.element) * 1000);
        this.f56929f = aVar;
        aVar.start();
    }

    /* access modifiers changed from: private */
    public final void i() {
        CountDownTimer countDownTimer = this.f56929f;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f56929f = null;
    }

    private final int j(String str) {
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        int hashCode = str.hashCode();
        if (hashCode != -172473003) {
            if (hashCode != -73588874) {
                if (hashCode == 2049503279 && str.equals("VideoEndBidScene")) {
                    JsonObject b11 = d.f51562a.b("VideoEndBidScene");
                    if (b11 == null || (jsonElement3 = b11.get("videoEndAdCountdownTime")) == null) {
                        return 10;
                    }
                    return jsonElement3.getAsInt();
                }
            } else if (str.equals("VideoStartBidScene")) {
                JsonObject b12 = d.f51562a.b("VideoStartBidScene");
                if (b12 == null || (jsonElement2 = b12.get("videoStartAdCountdownTime")) == null) {
                    return 10;
                }
                return jsonElement2.getAsInt();
            }
        } else if (str.equals("VideoInterpolateBidScene")) {
            JsonObject b13 = d.f51562a.b("VideoInterpolateBidScene");
            if (b13 == null || (jsonElement = b13.get("videoInterpolateAdCountdownTime")) == null) {
                return 10;
            }
            return jsonElement.getAsInt();
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public final void k(String str, PlaybackRecordTable playbackRecordTable, d dVar) {
        AppCompatActivity appCompatActivity;
        AppCompatActivity appCompatActivity2;
        AppCompatActivity appCompatActivity3;
        LifecycleCoroutineScope a11;
        AppCompatActivity appCompatActivity4;
        LifecycleCoroutineScope a12;
        String str2 = str;
        if (Intrinsics.c(str2, "VideoStartBidScene")) {
            Context context = getContext();
            if (context instanceof AppCompatActivity) {
                appCompatActivity4 = (AppCompatActivity) context;
            } else {
                appCompatActivity4 = null;
            }
            if (!(appCompatActivity4 == null || (a12 = v.a(appCompatActivity4)) == null)) {
                t1 unused = k.d(a12, (CoroutineContext) null, (CoroutineStart) null, new PlaybackInterceptAdView$innerLoadAd$1(playbackRecordTable, this, str, dVar, (Continuation<? super PlaybackInterceptAdView$innerLoadAd$1>) null), 3, (Object) null);
            }
        } else if (Intrinsics.c(str2, "VideoEndBidScene")) {
            Context context2 = getContext();
            if (context2 instanceof AppCompatActivity) {
                appCompatActivity3 = (AppCompatActivity) context2;
            } else {
                appCompatActivity3 = null;
            }
            if (!(appCompatActivity3 == null || (a11 = v.a(appCompatActivity3)) == null)) {
                t1 unused2 = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new PlaybackInterceptAdView$innerLoadAd$2(this, playbackRecordTable, str, dVar, (Continuation<? super PlaybackInterceptAdView$innerLoadAd$2>) null), 3, (Object) null);
            }
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "premium_p", getClassTag() + " --> loadNativeAd(开始加载广告) --> sceneId = " + str2, false, 4, (Object) null);
        BiddingNativeManager biddingNativeManager = this.f56925b;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.f56925b = null;
        this.f56930g = dVar;
        if (TextUtils.equals("VerticalPauseScene", str2)) {
            setVisibility(8);
            a.C0299a.f(aVar, "premium_p", getClassTag() + " --> loadNativeAd(开始加载广告) --> sceneId = " + str2 + " --> 不可见", false, 4, (Object) null);
        } else {
            setVisibility(8);
            this.f56924a.f61849d.setVisibility(8);
        }
        Context context3 = getContext();
        if (context3 instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context3;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            if (appCompatActivity.isDestroyed() || appCompatActivity.isFinishing()) {
                appCompatActivity2 = null;
            } else {
                appCompatActivity2 = appCompatActivity;
            }
            if (appCompatActivity2 != null) {
                t1 unused3 = k.d(v.a(appCompatActivity), (CoroutineContext) null, (CoroutineStart) null, new PlaybackInterceptAdView$innerLoadAd$3$1(this, str2, appCompatActivity2, (Continuation<? super PlaybackInterceptAdView$innerLoadAd$3$1>) null), 3, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public final boolean l(int i11, long j11) {
        if (Math.abs(System.currentTimeMillis() - j11) > ((long) i11)) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ void loadNativeAd$default(PlaybackInterceptAdView playbackInterceptAdView, String str, PlaybackInterceptionManager playbackInterceptionManager, go.a aVar, d dVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            aVar = null;
        }
        if ((i11 & 8) != 0) {
            dVar = null;
        }
        playbackInterceptAdView.loadNativeAd(str, playbackInterceptionManager, aVar, dVar);
    }

    private final void m(LongVodUiType longVodUiType) {
        if (longVodUiType == LongVodUiType.LAND) {
            this.f56924a.f61851f.setImageResource(R$mipmap.ad_rotate);
        } else {
            this.f56924a.f61851f.setImageResource(R$mipmap.ad_fullscreen);
        }
    }

    /* access modifiers changed from: private */
    public final void n() {
        setVisibility(8);
        BiddingNativeManager biddingNativeManager = this.f56925b;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.f56925b = null;
        i();
        d dVar = this.f56930g;
        if (dVar != null) {
            dVar.onComplete();
        }
    }

    /* access modifiers changed from: private */
    public static final PlaybackRecordDao o() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).v1();
    }

    /* access modifiers changed from: private */
    public final void p() {
        BubbleTextView bubbleTextView = (BubbleTextView) this.f56924a.f61850e.findViewById(R$id.bubble_tip);
        if (bubbleTextView != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(bubbleTextView, "translationY", new float[]{-35.0f, 15.0f, -35.0f});
            ofFloat.setDuration(900);
            ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            ofFloat.setRepeatCount(-1);
            ofFloat.setRepeatMode(1);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(ofFloat);
            animatorSet.start();
            c.k(bubbleTextView);
            this.f56926c = animatorSet;
        }
    }

    private final void setBubbleTip(LongVodUiType longVodUiType) {
        float f11;
        float f12;
        BubbleTextView bubbleTextView = (BubbleTextView) this.f56924a.f61850e.findViewById(R$id.bubble_tip);
        if (bubbleTextView != null) {
            LongVodUiType longVodUiType2 = LongVodUiType.LAND;
            if (longVodUiType == longVodUiType2) {
                f11 = 16.0f;
            } else {
                f11 = 12.0f;
            }
            bubbleTextView.setTextSize(f11);
            if (longVodUiType == longVodUiType2) {
                f12 = 110.0f;
            } else {
                f12 = 90.0f;
            }
            bubbleTextView.setArrowPosition((float) a0.a(f12));
        }
    }

    private final void setLandLearnMore(LongVodUiType longVodUiType) {
        boolean z10;
        ConstraintLayout.b bVar;
        float f11;
        float f12;
        float f13;
        float f14;
        AppCompatTextView appCompatTextView = (AppCompatTextView) this.f56924a.f61850e.findViewById(R$id.native_ad_action);
        if (appCompatTextView != null) {
            if (longVodUiType == LongVodUiType.LAND) {
                z10 = true;
            } else {
                z10 = false;
            }
            ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.b) {
                bVar = (ConstraintLayout.b) layoutParams;
            } else {
                bVar = null;
            }
            float f15 = 16.0f;
            if (bVar != null) {
                if (z10) {
                    f12 = 44.0f;
                } else {
                    f12 = 28.0f;
                }
                bVar.height = a0.a(f12);
                if (z10) {
                    f13 = 73.0f;
                } else {
                    f13 = 52.0f;
                }
                bVar.rightMargin = a0.a(f13);
                if (z10) {
                    f14 = 16.0f;
                } else {
                    f14 = 10.0f;
                }
                bVar.bottomMargin = a0.a(f14);
            }
            if (z10) {
                f11 = 16.0f;
            } else {
                f11 = 12.0f;
            }
            appCompatTextView.setTextSize(f11);
            if (!z10) {
                f15 = 6.0f;
            }
            int a11 = a0.a(f15);
            appCompatTextView.setPadding(a11, 3, a11, 4);
        }
    }

    public final void cannelPauseAd() {
        String str;
        BiddingNativeManager biddingNativeManager = this.f56925b;
        if (biddingNativeManager != null) {
            str = biddingNativeManager.getSceneId();
        } else {
            str = null;
        }
        if (Intrinsics.c(str, "VerticalPauseScene")) {
            BiddingNativeManager biddingNativeManager2 = this.f56925b;
            if (biddingNativeManager2 != null) {
                biddingNativeManager2.V();
            }
            this.f56925b = null;
        }
    }

    public final void destroy() {
        BiddingNativeManager biddingNativeManager = this.f56925b;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.f56925b = null;
        i();
        setVisibility(8);
        this.f56924a.f61849d.setVisibility(8);
        this.f56928e = 0;
    }

    public final m getBinding() {
        return this.f56924a;
    }

    public final void loadNativeAd(String str, PlaybackInterceptionManager playbackInterceptionManager, go.a aVar, d dVar) {
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        Intrinsics.h(str, "sceneId");
        if (aVar != null) {
            this.f56931h = aVar;
            this.f56933j = playbackInterceptionManager;
            Context context = getContext();
            if (context instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) context;
            } else {
                appCompatActivity = null;
            }
            if (appCompatActivity != null && (a11 = v.a(appCompatActivity)) != null) {
                t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new PlaybackInterceptAdView$loadNativeAd$1$1(this, aVar, str, dVar, (Continuation<? super PlaybackInterceptAdView$loadNativeAd$1$1>) null), 3, (Object) null);
            }
        }
    }

    public final void onUiTypeChanged(LongVodUiType longVodUiType, j jVar) {
        Intrinsics.h(longVodUiType, "uiType");
        a.C0299a aVar = lg.a.f27369a;
        String classTag = getClassTag();
        a.C0299a.f(aVar, "premium_p", classTag + " --> loadNativeAd() --> uiType = " + longVodUiType, false, 4, (Object) null);
        m(longVodUiType);
        setBubbleTip(longVodUiType);
        setLandLearnMore(longVodUiType);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PlaybackInterceptAdView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlaybackInterceptAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        m c11 = m.c(LayoutInflater.from(context), this, true);
        Intrinsics.g(c11, "inflate(...)");
        this.f56924a = c11;
        this.f56932i = LazyKt.b(new f());
        c11.f61851f.setOnClickListener(new g(this));
        c11.f61847b.setOnClickListener(new h(this));
        c11.f61848c.setOnClickListener(new i(this));
        this.f56934k = new PlaybackInterceptAdView$listener$1(this, context);
    }
}
