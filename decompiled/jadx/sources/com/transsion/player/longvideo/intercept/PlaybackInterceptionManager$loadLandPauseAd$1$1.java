package com.transsion.player.longvideo.intercept;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.strategy.d;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.player.longvideo.intercept.PlaybackInterceptionManager$loadLandPauseAd$1$1", f = "PlaybackInterceptionManager.kt", l = {493}, m = "invokeSuspend")
/* compiled from: source */
final class PlaybackInterceptionManager$loadLandPauseAd$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ go.a $bean;
    final /* synthetic */ AppCompatActivity $compatActivity;
    final /* synthetic */ PlaybackInterceptAdView $startView;
    int label;
    final /* synthetic */ PlaybackInterceptionManager this$0;

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ PlaybackInterceptAdView f56970d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ PlaybackInterceptionManager f56971e;

        a(PlaybackInterceptAdView playbackInterceptAdView, PlaybackInterceptionManager playbackInterceptionManager) {
            this.f56970d = playbackInterceptAdView;
            this.f56971e = playbackInterceptionManager;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            BiddingInterstitialManager q11 = this.f56971e.f56954p;
            if (q11 != null) {
                q11.V();
            }
            this.f56971e.f56954p = null;
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            BiddingInterstitialManager q11;
            super.j(biddingIntermediateMaterialBean);
            Context context = this.f56970d.getContext();
            if (context != null && (q11 = this.f56971e.f56954p) != null) {
                AbsAdBidding.R0(q11, (AppCompatActivity) context, biddingIntermediateMaterialBean, false, 4, (Object) null);
            }
        }

        public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.m(biddingIntermediateMaterialBean);
            BiddingInterstitialManager q11 = this.f56971e.f56954p;
            if (q11 != null) {
                q11.V();
            }
            this.f56971e.f56954p = null;
        }

        public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.p(biddingIntermediateMaterialBean);
            BiddingInterstitialManager q11 = this.f56971e.f56954p;
            if (q11 != null) {
                q11.V();
            }
            this.f56971e.f56954p = null;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PlaybackInterceptionManager$loadLandPauseAd$1$1(AppCompatActivity appCompatActivity, PlaybackInterceptionManager playbackInterceptionManager, go.a aVar, PlaybackInterceptAdView playbackInterceptAdView, Continuation<? super PlaybackInterceptionManager$loadLandPauseAd$1$1> continuation) {
        super(2, continuation);
        this.$compatActivity = appCompatActivity;
        this.this$0 = playbackInterceptionManager;
        this.$bean = aVar;
        this.$startView = playbackInterceptAdView;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlaybackInterceptionManager$loadLandPauseAd$1$1(this.$compatActivity, this.this$0, this.$bean, this.$startView, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Subject m11;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            AppCompatActivity appCompatActivity = this.$compatActivity;
            String str = null;
            if (appCompatActivity.isDestroyed() || appCompatActivity.isFinishing()) {
                appCompatActivity = null;
            }
            if (appCompatActivity == null) {
                return Unit.f74408a;
            }
            this.this$0.f56954p = new BiddingInterstitialManager();
            BiddingInterstitialManager q11 = this.this$0.f56954p;
            if (q11 != null) {
                q11.O0("LandscapePauseSceneNew");
            }
            BiddingInterstitialManager q12 = this.this$0.f56954p;
            if (q12 != null) {
                d dVar = d.f51589a;
                go.a aVar = this.$bean;
                if (!(aVar == null || (m11 = aVar.m()) == null)) {
                    str = m11.getGenre();
                }
                q12.M0(dVar.a(str));
            }
            BiddingInterstitialManager q13 = this.this$0.f56954p;
            if (q13 != null) {
                q13.L0(appCompatActivity);
            }
            BiddingInterstitialManager q14 = this.this$0.f56954p;
            if (q14 != null) {
                q14.N0(new a(this.$startView, this.this$0));
            }
            BiddingInterstitialManager q15 = this.this$0.f56954p;
            if (q15 != null) {
                this.label = 1;
                if (AbsAdBidding.w0(q15, 0, false, this, 3, (Object) null) == f11) {
                    return f11;
                }
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PlaybackInterceptionManager$loadLandPauseAd$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
