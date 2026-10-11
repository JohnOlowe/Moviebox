/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1$1$1;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1$1$2;
import go.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

final class PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ BiddingIntermediateMaterialBean $maxEcpmObject;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ PlaybackInterceptAdView this$0;

    PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1(PlaybackInterceptAdView playbackInterceptAdView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Context context, Continuation continuation) {
        this.this$0 = playbackInterceptAdView;
        this.$maxEcpmObject = biddingIntermediateMaterialBean;
        this.$context = context;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PlaybackInterceptAdView playbackInterceptAdView = this.this$0;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
        Context context = this.$context;
        object = new PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1(playbackInterceptAdView, biddingIntermediateMaterialBean, context, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block16: {
            int n8;
            int n9;
            String string2;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            Object object6;
            Object object7;
            Object object8;
            int n10;
            Object object9;
            block15: {
                block13: {
                    block14: {
                        object9 = IntrinsicsKt.f();
                        int n11 = this.label;
                        n10 = 1;
                        if (n11 == 0) break block13;
                        if (n11 != n10) break block14;
                        object9 = (Ref$ObjectRef)this.L$5;
                        object8 = (Ref$ObjectRef)this.L$4;
                        object7 = (a)this.L$3;
                        object6 = (Context)this.L$2;
                        object5 = (BiddingIntermediateMaterialBean)this.L$1;
                        object4 = (PlaybackInterceptAdView)this.L$0;
                        ResultKt.b(object);
                        object3 = object4;
                        object4 = object5;
                        object5 = object6;
                        object6 = object7;
                        object7 = object;
                        break block15;
                    }
                    object9 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object9;
                }
                ResultKt.b(object);
                object8 = PlaybackInterceptAdView.access$getLongVdPlayerBean$p(this.this$0);
                if (object8 == null) break block16;
                object4 = this.this$0;
                object5 = this.$maxEcpmObject;
                object6 = this.$context;
                object3 = new Ref$ObjectRef();
                object2 = PlaybackInterceptAdView.access$getPlaybackRecordDao((PlaybackInterceptAdView)object4);
                string2 = ((a)object8).o();
                n9 = ((a)object8).l();
                n8 = ((a)object8).e();
                this.L$0 = object4;
                this.L$1 = object5;
                this.L$2 = object6;
                this.L$3 = object8;
                this.L$4 = object3;
                this.L$5 = object3;
                this.label = n10;
                object7 = object2.a(string2, n9, n8, this);
                if (object7 == object9) {
                    return object9;
                }
                object9 = object3;
                object3 = object4;
                object4 = object5;
                object5 = object6;
                object6 = object8;
                object8 = object9;
            }
            ((Ref$ObjectRef)object9).element = object7;
            object9 = ((Ref$ObjectRef)object8).element;
            if (object9 == null) {
                string2 = ((a)object6).o();
                n9 = ((a)object6).l();
                n8 = ((a)object6).e();
                int n12 = 56;
                long l8 = 0L;
                long l9 = 0L;
                object2 = object9;
                ((Ref$ObjectRef)object8).element = object9 = new PlaybackRecordTable(string2, n9, n8, l8, l9, false, n12, null);
            }
            object9 = null;
            if (object4 != null) {
                object7 = ((BiddingIntermediateMaterialBean)object4).getSceneId();
            } else {
                n10 = 0;
                object7 = null;
            }
            object6 = "VideoStartBidScene";
            n10 = Intrinsics.c(object7, object6) ? 1 : 0;
            if (n10 != 0) {
                n10 = object5 instanceof AppCompatActivity;
                if ((object5 = n10 != 0 ? (AppCompatActivity)object5 : null) != null && (object2 = v.a((u)object5)) != null) {
                    PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1$1$1 playbackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1$1$1 = new PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1$1$1((Ref$ObjectRef)object8, (PlaybackInterceptAdView)object3, null);
                    int n13 = 3;
                    string2 = null;
                    n9 = 0;
                    i.d((n0)object2, null, null, playbackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1$1$1, n13, null);
                }
            } else {
                if (object4 != null) {
                    object7 = ((BiddingIntermediateMaterialBean)object4).getSceneId();
                } else {
                    n10 = 0;
                    object7 = null;
                }
                object6 = "VideoEndBidScene";
                n10 = Intrinsics.c(object7, object6) ? 1 : 0;
                if (n10 != 0 && (object5 = (n10 = object5 instanceof AppCompatActivity) != 0 ? (AppCompatActivity)object5 : null) != null && (object2 = v.a((u)object5)) != null) {
                    PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1$1$2 playbackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1$1$2 = new PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1$1$2((Ref$ObjectRef)object8, (PlaybackInterceptAdView)object3, null);
                    int n14 = 3;
                    string2 = null;
                    n9 = 0;
                    i.d((n0)object2, null, null, playbackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1$1$2, n14, null);
                }
            }
        }
        return Unit.a;
    }
}

