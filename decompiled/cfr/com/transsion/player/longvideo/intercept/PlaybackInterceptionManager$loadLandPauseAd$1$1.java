/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.strategy.d;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager$loadLandPauseAd$1$1$a;
import go.a;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class PlaybackInterceptionManager$loadLandPauseAd$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $bean;
    final /* synthetic */ AppCompatActivity $compatActivity;
    final /* synthetic */ PlaybackInterceptAdView $startView;
    int label;
    final /* synthetic */ PlaybackInterceptionManager this$0;

    PlaybackInterceptionManager$loadLandPauseAd$1$1(AppCompatActivity appCompatActivity, PlaybackInterceptionManager playbackInterceptionManager, a a9, PlaybackInterceptAdView playbackInterceptAdView, Continuation continuation) {
        this.$compatActivity = appCompatActivity;
        this.this$0 = playbackInterceptionManager;
        this.$bean = a9;
        this.$startView = playbackInterceptAdView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AppCompatActivity appCompatActivity = this.$compatActivity;
        PlaybackInterceptionManager playbackInterceptionManager = this.this$0;
        a a9 = this.$bean;
        PlaybackInterceptAdView playbackInterceptAdView = this.$startView;
        object = new PlaybackInterceptionManager$loadLandPauseAd$1$1(appCompatActivity, playbackInterceptionManager, a9, playbackInterceptAdView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PlaybackInterceptionManager$loadLandPauseAd$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PlaybackInterceptionManager$loadLandPauseAd$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = this.$compatActivity;
        n8 = ((Activity)object).isDestroyed() ? 1 : 0;
        Object object4 = null;
        if (n8 != 0 || (n8 = (int)(((Activity)object).isFinishing() ? 1 : 0)) != 0) {
            object = null;
        }
        if (object == null) {
            return Unit.a;
        }
        Object object5 = this.this$0;
        Object object6 = new BiddingInterstitialManager();
        PlaybackInterceptionManager.u((PlaybackInterceptionManager)object5, (BiddingInterstitialManager)object6);
        object5 = PlaybackInterceptionManager.q(this.this$0);
        if (object5 != null) {
            object6 = "LandscapePauseSceneNew";
            ((AbsAdBidding)object5).O0((String)object6);
        }
        if ((object5 = PlaybackInterceptionManager.q(this.this$0)) != null) {
            object6 = d.a;
            object2 = this.$bean;
            if (object2 != null && (object2 = ((a)object2).m()) != null) {
                object4 = ((Subject)object2).getGenre();
            }
            object4 = ((d)object6).a((String)object4);
            ((AbsAdBidding)object5).M0((Map)object4);
        }
        if ((object5 = PlaybackInterceptionManager.q(this.this$0)) != null) {
            ((AbsAdBidding)object5).L0((Context)object);
        }
        if ((object = PlaybackInterceptionManager.q(this.this$0)) != null) {
            object4 = this.$startView;
            object6 = this.this$0;
            object5 = new PlaybackInterceptionManager$loadLandPauseAd$1$1$a((PlaybackInterceptAdView)object4, (PlaybackInterceptionManager)object6);
            ((AbsAdBidding)object).N0((di.a)object5);
        }
        if ((object4 = PlaybackInterceptionManager.q((PlaybackInterceptionManager)(object = this.this$0))) == null) return Unit.a;
        this.label = n9;
        object6 = null;
        object2 = null;
        int n10 = 3;
        object = AbsAdBidding.w0((AbsAdBidding)object4, 0, false, this, n10, null);
        if (object != object3) return Unit.a;
        return object3;
    }
}

