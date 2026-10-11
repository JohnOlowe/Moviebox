/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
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
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tn.lib.view.bubbleview.BubbleTextView;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.baseui.R$mipmap;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView$a;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView$innerLoadAd$1;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView$innerLoadAd$2;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView$innerLoadAd$3$1;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView$listener$1;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView$loadNativeAd$1$1;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.d;
import com.transsion.player.longvideo.intercept.f;
import com.transsion.player.longvideo.intercept.g;
import com.transsion.player.longvideo.intercept.i;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.wrapperad.R$id;
import go.a;
import ho.j;
import ho.m;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.n0;
import lg.a$a;
import ti.n;

public final class PlaybackInterceptAdView
extends FrameLayout {
    private final m a;
    private BiddingNativeManager b;
    private AnimatorSet c;
    private String d;
    private int e;
    private CountDownTimer f;
    private d g;
    private a h;
    private final Lazy i;
    private PlaybackInterceptionManager j;
    private di.a k;

    public PlaybackInterceptAdView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public PlaybackInterceptAdView(Context context, AttributeSet object) {
        Intrinsics.h(context, "context");
        super(context, (AttributeSet)object);
        object = m.c(LayoutInflater.from(context), this, true);
        Intrinsics.g(object, "inflate(...)");
        this.a = object;
        Object object2 = new f();
        this.i = object2 = LazyKt.b((Function0)object2);
        object2 = ((m)object).f;
        View.OnClickListener onClickListener = new g(this);
        ((View)object2).setOnClickListener(onClickListener);
        object2 = ((m)object).b;
        super(this);
        ((View)object2).setOnClickListener(onClickListener);
        object = ((m)object).c;
        object2 = new i(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        this.k = object = new PlaybackInterceptAdView$listener$1(this, context);
    }

    public /* synthetic */ PlaybackInterceptAdView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static /* synthetic */ void a(PlaybackInterceptAdView playbackInterceptAdView, View view) {
        PlaybackInterceptAdView.f(playbackInterceptAdView, view);
    }

    public static final /* synthetic */ void access$adShowCountDown(PlaybackInterceptAdView playbackInterceptAdView, String string2) {
        playbackInterceptAdView.h(string2);
    }

    public static final /* synthetic */ void access$destroyAdShowCountdownTimer(PlaybackInterceptAdView playbackInterceptAdView) {
        playbackInterceptAdView.i();
    }

    public static final /* synthetic */ String access$getClassTag(PlaybackInterceptAdView playbackInterceptAdView) {
        return playbackInterceptAdView.getClassTag();
    }

    public static final /* synthetic */ int access$getEndAdConfigT(PlaybackInterceptAdView playbackInterceptAdView) {
        return playbackInterceptAdView.getEndAdConfigT();
    }

    public static final /* synthetic */ String access$getGenre$p(PlaybackInterceptAdView playbackInterceptAdView) {
        return playbackInterceptAdView.d;
    }

    public static final /* synthetic */ BiddingNativeManager access$getLandAd$p(PlaybackInterceptAdView playbackInterceptAdView) {
        return playbackInterceptAdView.b;
    }

    public static final /* synthetic */ di.a access$getListener$p(PlaybackInterceptAdView playbackInterceptAdView) {
        return playbackInterceptAdView.k;
    }

    public static final /* synthetic */ a access$getLongVdPlayerBean$p(PlaybackInterceptAdView playbackInterceptAdView) {
        return playbackInterceptAdView.h;
    }

    public static final /* synthetic */ PlaybackRecordDao access$getPlaybackRecordDao(PlaybackInterceptAdView playbackInterceptAdView) {
        return playbackInterceptAdView.getPlaybackRecordDao();
    }

    public static final /* synthetic */ int access$getRemainCountdownTime$p(PlaybackInterceptAdView playbackInterceptAdView) {
        return playbackInterceptAdView.e;
    }

    public static final /* synthetic */ int access$getStartAdConfigT(PlaybackInterceptAdView playbackInterceptAdView) {
        return playbackInterceptAdView.getStartAdConfigT();
    }

    public static final /* synthetic */ void access$innerLoadAd(PlaybackInterceptAdView playbackInterceptAdView, String string2, PlaybackRecordTable playbackRecordTable, d d9) {
        playbackInterceptAdView.k(string2, playbackRecordTable, d9);
    }

    public static final /* synthetic */ boolean access$isMoreThanThreshold(PlaybackInterceptAdView playbackInterceptAdView, int n8, long l8) {
        return playbackInterceptAdView.l(n8, l8);
    }

    public static final /* synthetic */ void access$onComplete(PlaybackInterceptAdView playbackInterceptAdView) {
        playbackInterceptAdView.n();
    }

    public static final /* synthetic */ void access$setLandAd$p(PlaybackInterceptAdView playbackInterceptAdView, BiddingNativeManager biddingNativeManager) {
        playbackInterceptAdView.b = biddingNativeManager;
    }

    public static final /* synthetic */ void access$setRemainCountdownTime$p(PlaybackInterceptAdView playbackInterceptAdView, int n8) {
        playbackInterceptAdView.e = n8;
    }

    public static final /* synthetic */ void access$startBubbleTipAnimation(PlaybackInterceptAdView playbackInterceptAdView) {
        playbackInterceptAdView.p();
    }

    public static /* synthetic */ void b(PlaybackInterceptAdView playbackInterceptAdView, View view) {
        PlaybackInterceptAdView.g(playbackInterceptAdView, view);
    }

    public static /* synthetic */ PlaybackRecordDao c() {
        return PlaybackInterceptAdView.o();
    }

    public static /* synthetic */ void d(PlaybackInterceptAdView playbackInterceptAdView, View view) {
        PlaybackInterceptAdView.e(playbackInterceptAdView, view);
    }

    private static final void e(PlaybackInterceptAdView object, View view) {
        object = ((PlaybackInterceptAdView)object).g;
        if (object != null) {
            object.f();
        }
    }

    private static final void f(PlaybackInterceptAdView playbackInterceptAdView, View object) {
        object = playbackInterceptAdView.g;
        if (object != null) {
            object.onComplete();
        }
        playbackInterceptAdView.destroy();
    }

    private static final void g(PlaybackInterceptAdView object, View view) {
        PlaybackInterceptionManager playbackInterceptionManager = ((PlaybackInterceptAdView)object).j;
        if (playbackInterceptionManager != null) {
            object = n.a;
            String string2 = ((n)object).b();
            int n8 = 8;
            boolean bl = true;
            String string3 = "PlaybackInterceptAdView";
            PlaybackInterceptionManager.X(playbackInterceptionManager, bl, string3, string2, false, n8, null);
        }
    }

    private final String getClassTag() {
        String string2 = PlaybackInterceptAdView.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final int getEndAdConfigT() {
        Object object = com.transsion.ad.scene.d.a;
        String string2 = "VideoEndBidScene";
        int n8 = (object = ((com.transsion.ad.scene.d)object).b(string2)) != null && (object = ((JsonObject)object).get(string2 = "interval")) != null ? ((JsonElement)object).getAsInt() : 1440;
        return n8 * 60000;
    }

    private final PlaybackRecordDao getPlaybackRecordDao() {
        return (PlaybackRecordDao)this.i.getValue();
    }

    private final int getStartAdConfigT() {
        Object object = com.transsion.ad.scene.d.a;
        String string2 = "VideoStartBidScene";
        int n8 = (object = ((com.transsion.ad.scene.d)object).b(string2)) != null && (object = ((JsonObject)object).get(string2 = "interval")) != null ? ((JsonElement)object).getAsInt() : 1440;
        return n8 * 60000;
    }

    private final void h(String object) {
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        int n8 = this.e;
        if (n8 == 0) {
            n8 = this.j((String)object);
        }
        ref$IntRef.element = n8;
        this.a.c.refreshCountDown(n8);
        this.i();
        long l8 = (long)ref$IntRef.element * 1000L;
        this.f = object = new PlaybackInterceptAdView$a(this, ref$IntRef, l8);
        ((CountDownTimer)object).start();
    }

    private final void i() {
        CountDownTimer countDownTimer = this.f;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f = null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final int j(String object) {
        int n8 = ((String)object).hashCode();
        int n9 = -172473003;
        int n10 = 10;
        if (n8 != n9) {
            n9 = -73588874;
            if (n8 != n9) {
                String string2;
                boolean bl;
                n9 = 2049503279;
                if (n8 != n9 || !(bl = ((String)object).equals(string2 = "VideoEndBidScene"))) return 0;
                object = com.transsion.ad.scene.d.a.b(string2);
                if (object == null) return n10;
                string2 = "videoEndAdCountdownTime";
                if ((object = ((JsonObject)object).get(string2)) == null) return n10;
                return ((JsonElement)object).getAsInt();
            }
            String string3 = "VideoStartBidScene";
            boolean bl = ((String)object).equals(string3);
            if (!bl) return 0;
            object = com.transsion.ad.scene.d.a.b(string3);
            if (object == null) return n10;
            string3 = "videoStartAdCountdownTime";
            if ((object = ((JsonObject)object).get(string3)) == null) return n10;
            return ((JsonElement)object).getAsInt();
        }
        String string4 = "VideoInterpolateBidScene";
        boolean bl = ((String)object).equals(string4);
        if (!bl) {
            return 0;
        }
        object = com.transsion.ad.scene.d.a.b(string4);
        if (object == null) return n10;
        string4 = "videoInterpolateAdCountdownTime";
        if ((object = ((JsonObject)object).get(string4)) == null) return n10;
        return ((JsonElement)object).getAsInt();
    }

    private final void k(String string2, PlaybackRecordTable playbackRecordTable, d d9) {
        String string3;
        int n8;
        Object object;
        Object object2;
        SuspendLambda suspendLambda;
        Object object3;
        int n9;
        PlaybackInterceptAdView playbackInterceptAdView = this;
        String string4 = string2;
        Object object4 = "VideoStartBidScene";
        boolean bl = Intrinsics.c(string2, object4);
        if (bl) {
            object4 = this.getContext();
            n9 = object4 instanceof AppCompatActivity;
            if (n9 != 0) {
                object4 = (AppCompatActivity)object4;
            } else {
                bl = false;
                object4 = null;
            }
            if (object4 != null && (object3 = v.a((u)object4)) != null) {
                object4 = suspendLambda;
                object2 = playbackRecordTable;
                object = this;
                suspendLambda = new PlaybackInterceptAdView$innerLoadAd$1(playbackRecordTable, this, string2, d9, null);
                n8 = 3;
                string3 = null;
                kotlinx.coroutines.i.d((n0)object3, null, null, suspendLambda, n8, null);
            }
        } else {
            object4 = "VideoEndBidScene";
            bl = Intrinsics.c(string2, object4);
            if (bl) {
                object4 = this.getContext();
                n9 = object4 instanceof AppCompatActivity;
                if (n9 != 0) {
                    object4 = (AppCompatActivity)object4;
                } else {
                    bl = false;
                    object4 = null;
                }
                if (object4 != null && (object3 = v.a((u)object4)) != null) {
                    object4 = suspendLambda;
                    object2 = this;
                    object = playbackRecordTable;
                    suspendLambda = new PlaybackInterceptAdView$innerLoadAd$2(this, playbackRecordTable, string2, d9, null);
                    n8 = 3;
                    string3 = null;
                    kotlinx.coroutines.i.d((n0)object3, null, null, suspendLambda, n8, null);
                }
            }
        }
        object3 = lg.a.a;
        object4 = this.getClassTag();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object4);
        string3 = " --> loadNativeAd(\u5f00\u59cb\u52a0\u8f7d\u5e7f\u544a) --> sceneId = ";
        ((StringBuilder)object2).append(string3);
        ((StringBuilder)object2).append(string4);
        object = ((StringBuilder)object2).toString();
        int n10 = 4;
        object2 = "premium_p";
        object4 = object3;
        a$a.f((a$a)object3, (String)object2, (String)object, false, n10, null);
        object4 = playbackInterceptAdView.b;
        if (object4 != null) {
            ((BiddingNativeManager)object4).V();
        }
        playbackInterceptAdView.b = null;
        object4 = d9;
        playbackInterceptAdView.g = d9;
        object4 = "VerticalPauseScene";
        bl = TextUtils.equals((CharSequence)object4, string4);
        n9 = 8;
        if (bl) {
            this.setVisibility(n9);
            object4 = this.getClassTag();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object4);
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append(string4);
            ((StringBuilder)object2).append(" --> \u4e0d\u53ef\u89c1");
            object = ((StringBuilder)object2).toString();
            n10 = 4;
            object2 = "premium_p";
            object4 = object3;
            a$a.f((a$a)object3, (String)object2, (String)object, false, n10, null);
        } else {
            this.setVisibility(n9);
            object4 = playbackInterceptAdView.a.d;
            ((View)object4).setVisibility(n9);
        }
        object4 = this.getContext();
        n9 = object4 instanceof AppCompatActivity;
        if (n9 != 0) {
            object4 = (AppCompatActivity)object4;
        } else {
            bl = false;
            object4 = null;
        }
        if (object4 != null) {
            n9 = ((Activity)object4).isDestroyed() ? 1 : 0;
            if (n9 == 0 && (n9 = (int)(((Activity)object4).isFinishing() ? 1 : 0)) == 0) {
                object2 = object4;
            } else {
                n9 = 0;
                object2 = null;
            }
            if (object2 == null) {
                return;
            }
            object3 = v.a((u)object4);
            suspendLambda = new PlaybackInterceptAdView$innerLoadAd$3$1(this, string4, (AppCompatActivity)object2, null);
            n8 = 3;
            string3 = null;
            kotlinx.coroutines.i.d((n0)object3, null, null, suspendLambda, n8, null);
        }
    }

    private final boolean l(int n8, long l8) {
        long l9;
        l8 = Math.abs(System.currentTimeMillis() - l8);
        long l10 = l8 - (l9 = (long)n8);
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        n8 = n8 > 0 ? 1 : 0;
        return n8 != 0;
    }

    public static /* synthetic */ void loadNativeAd$default(PlaybackInterceptAdView playbackInterceptAdView, String string2, PlaybackInterceptionManager playbackInterceptionManager, a a9, d d9, int n8, Object object) {
        int n9 = n8 & 4;
        if (n9 != 0) {
            a9 = null;
        }
        if ((n8 &= 8) != 0) {
            d9 = null;
        }
        playbackInterceptAdView.loadNativeAd(string2, playbackInterceptionManager, a9, d9);
    }

    private final void m(LongVodUiType object) {
        LongVodUiType longVodUiType = LongVodUiType.LAND;
        if (object == longVodUiType) {
            object = this.a.f;
            int n8 = R$mipmap.ad_rotate;
            ((AppCompatImageView)object).setImageResource(n8);
        } else {
            object = this.a.f;
            int n9 = R$mipmap.ad_fullscreen;
            ((AppCompatImageView)object).setImageResource(n9);
        }
    }

    private final void n() {
        int n8 = 8;
        this.setVisibility(n8);
        Object object = this.b;
        if (object != null) {
            ((BiddingNativeManager)object).V();
        }
        n8 = 0;
        this.b = null;
        this.i();
        object = this.g;
        if (object != null) {
            object.onComplete();
        }
    }

    private static final PlaybackRecordDao o() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).v1();
    }

    private final void p() {
        View view = this.a.e;
        int n8 = R$id.bubble_tip;
        if ((view = (BubbleTextView)view.findViewById(n8)) != null) {
            n8 = 3;
            Object object = new float[n8];
            float[] fArray = object;
            object[0] = -35.0f;
            fArray[1] = 15.0f;
            fArray[2] = -35.0f;
            object = ObjectAnimator.ofFloat((Object)view, "translationY", (float[])object);
            long l8 = 900L;
            ((ObjectAnimator)object).setDuration(l8);
            Object object2 = new AccelerateDecelerateInterpolator();
            ((Animator)object).setInterpolator((TimeInterpolator)object2);
            ((ValueAnimator)object).setRepeatCount(-1);
            int n9 = 1;
            ((ValueAnimator)object).setRepeatMode(n9);
            object2 = new AnimatorSet();
            ((AnimatorSet)object2).play((Animator)object);
            ((AnimatorSet)object2).start();
            jg.c.k(view);
            this.c = object2;
        }
    }

    private final void setBubbleTip(LongVodUiType longVodUiType) {
        View view = this.a.e;
        int n8 = R$id.bubble_tip;
        if ((view = (BubbleTextView)view.findViewById(n8)) != null) {
            float f9;
            int n9;
            LongVodUiType longVodUiType2 = LongVodUiType.LAND;
            float f10 = longVodUiType == longVodUiType2 ? 16.0f : 12.0f;
            ((TextView)view).setTextSize(f10);
            if (longVodUiType == longVodUiType2) {
                n9 = 1121714176;
                f9 = 110.0f;
            } else {
                n9 = 1119092736;
                f9 = 90.0f;
            }
            n9 = a0.a(f9);
            f9 = n9;
            ((BubbleTextView)view).setArrowPosition(f9);
        }
    }

    private final void setLandLearnMore(LongVodUiType longVodUiType) {
        View view = this.a.e;
        int n8 = R$id.native_ad_action;
        if ((view = (AppCompatTextView)view.findViewById(n8)) != null) {
            float f9;
            int n9;
            Object object = LongVodUiType.LAND;
            if (longVodUiType == object) {
                n9 = 1;
            } else {
                n9 = 0;
                longVodUiType = null;
            }
            object = view.getLayoutParams();
            int n10 = object instanceof ConstraintLayout$b;
            if (n10 != 0) {
                object = (ConstraintLayout$b)object;
            } else {
                n8 = 0;
                f9 = 0.0f;
                object = null;
            }
            n10 = 1098907648;
            float f10 = 16.0f;
            if (object != null) {
                float f11;
                int n11;
                if (n9 != 0) {
                    n11 = 1110441984;
                    f11 = 44.0f;
                } else {
                    n11 = 1105199104;
                    f11 = 28.0f;
                }
                ((ViewGroup.MarginLayoutParams)object).height = n11 = a0.a(f11);
                if (n9 != 0) {
                    n11 = 1116864512;
                    f11 = 73.0f;
                } else {
                    n11 = 1112539136;
                    f11 = 52.0f;
                }
                ((ViewGroup.MarginLayoutParams)object).rightMargin = n11 = a0.a(f11);
                if (n9 != 0) {
                    n11 = n10;
                    f11 = f10;
                } else {
                    n11 = 1092616192;
                    f11 = 10.0f;
                }
                ((ViewGroup.MarginLayoutParams)object).bottomMargin = n11 = a0.a(f11);
            }
            if (n9 != 0) {
                n8 = n10;
                f9 = f10;
            } else {
                n8 = 0x41400000;
                f9 = 12.0f;
            }
            ((TextView)view).setTextSize(f9);
            if (n9 == 0) {
                n10 = 0x40C00000;
                f10 = 6.0f;
            }
            n9 = a0.a(f10);
            n8 = 3;
            f9 = 4.2E-45f;
            n10 = 4;
            f10 = 5.6E-45f;
            view.setPadding(n9, n8, n9, n10);
        }
    }

    public final void cannelPauseAd() {
        boolean bl;
        Object object = this.b;
        if (object != null) {
            object = ((AbsAdBidding)object).getSceneId();
        } else {
            bl = false;
            object = null;
        }
        String string2 = "VerticalPauseScene";
        bl = Intrinsics.c(object, string2);
        if (bl) {
            object = this.b;
            if (object != null) {
                ((BiddingNativeManager)object).V();
            }
            this.b = null;
        }
    }

    public final void destroy() {
        BiddingNativeManager biddingNativeManager = this.b;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.b = null;
        this.i();
        int n8 = 8;
        this.setVisibility(n8);
        this.a.d.setVisibility(n8);
        this.e = 0;
    }

    public final m getBinding() {
        return this.a;
    }

    public final void loadNativeAd(String string2, PlaybackInterceptionManager object, a a9, d d9) {
        Object object2 = "sceneId";
        Intrinsics.h(string2, (String)object2);
        if (a9 != null) {
            this.h = a9;
            this.j = object;
            object = this.getContext();
            boolean bl = object instanceof AppCompatActivity;
            object = bl ? (AppCompatActivity)object : null;
            if (object != null && (object2 = v.a((u)object)) != null) {
                object = new PlaybackInterceptAdView$loadNativeAd$1$1(this, a9, string2, d9, null);
                int n8 = 3;
                kotlinx.coroutines.i.d((n0)object2, null, null, (Function2)object, n8, null);
            }
        }
    }

    public final void onUiTypeChanged(LongVodUiType longVodUiType, j object) {
        Intrinsics.h((Object)longVodUiType, "uiType");
        a$a a$a = lg.a.a;
        object = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> loadNativeAd() --> uiType = ");
        stringBuilder.append((Object)longVodUiType);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "premium_p", string2, false, 4, null);
        this.m(longVodUiType);
        this.setBubbleTip(longVodUiType);
        this.setLandLearnMore(longVodUiType);
    }
}

