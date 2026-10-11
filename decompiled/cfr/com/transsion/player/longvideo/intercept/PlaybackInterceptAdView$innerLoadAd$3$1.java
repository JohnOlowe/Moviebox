/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.strategy.d;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;
import di.a;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class PlaybackInterceptAdView$innerLoadAd$3$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ PlaybackInterceptAdView this$0;

    PlaybackInterceptAdView$innerLoadAd$3$1(PlaybackInterceptAdView playbackInterceptAdView, String string2, AppCompatActivity appCompatActivity, Continuation continuation) {
        this.this$0 = playbackInterceptAdView;
        this.$sceneId = string2;
        this.$activity = appCompatActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PlaybackInterceptAdView playbackInterceptAdView = this.this$0;
        String string2 = this.$sceneId;
        AppCompatActivity appCompatActivity = this.$activity;
        object = new PlaybackInterceptAdView$innerLoadAd$3$1(playbackInterceptAdView, string2, appCompatActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PlaybackInterceptAdView$innerLoadAd$3$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PlaybackInterceptAdView$innerLoadAd$3$1)object).invokeSuspend(object2);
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
        object = this.this$0;
        Object object4 = new BiddingNativeManager();
        PlaybackInterceptAdView.access$setLandAd$p((PlaybackInterceptAdView)object, (BiddingNativeManager)object4);
        object = PlaybackInterceptAdView.access$getLandAd$p(this.this$0);
        if (object != null) {
            object4 = this.$sceneId;
            ((AbsAdBidding)object).O0((String)object4);
        }
        if ((object = PlaybackInterceptAdView.access$getLandAd$p(this.this$0)) != null) {
            object4 = d.a;
            object2 = PlaybackInterceptAdView.access$getGenre$p(this.this$0);
            object4 = ((d)object4).a((String)object2);
            ((AbsAdBidding)object).M0((Map)object4);
        }
        if ((object = PlaybackInterceptAdView.access$getLandAd$p(this.this$0)) != null) {
            object4 = this.$activity;
            ((AbsAdBidding)object).L0((Context)object4);
        }
        if ((object = PlaybackInterceptAdView.access$getLandAd$p(this.this$0)) != null) {
            object4 = PlaybackInterceptAdView.access$getListener$p(this.this$0);
            ((AbsAdBidding)object).N0((a)object4);
        }
        if ((object2 = PlaybackInterceptAdView.access$getLandAd$p((PlaybackInterceptAdView)(object = this.this$0))) == null) return Unit.a;
        this.label = n9;
        int n10 = 3;
        object = AbsAdBidding.w0((AbsAdBidding)object2, 0, false, this, n10, null);
        if (object != object3) return Unit.a;
        return object3;
    }
}

