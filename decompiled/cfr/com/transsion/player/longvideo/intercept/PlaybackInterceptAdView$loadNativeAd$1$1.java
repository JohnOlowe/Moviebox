/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;
import com.transsion.player.longvideo.intercept.d;
import go.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;

final class PlaybackInterceptAdView$loadNativeAd$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ d $callback;
    final /* synthetic */ a $longVdPlayerBean;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ PlaybackInterceptAdView this$0;

    PlaybackInterceptAdView$loadNativeAd$1$1(PlaybackInterceptAdView playbackInterceptAdView, a a9, String string2, d d9, Continuation continuation) {
        this.this$0 = playbackInterceptAdView;
        this.$longVdPlayerBean = a9;
        this.$sceneId = string2;
        this.$callback = d9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PlaybackInterceptAdView playbackInterceptAdView = this.this$0;
        a a9 = this.$longVdPlayerBean;
        String string2 = this.$sceneId;
        d d9 = this.$callback;
        object = new PlaybackInterceptAdView$loadNativeAd$1$1(playbackInterceptAdView, a9, string2, d9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PlaybackInterceptAdView$loadNativeAd$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PlaybackInterceptAdView$loadNativeAd$1$1)object).invokeSuspend(object2);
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
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = PlaybackInterceptAdView.access$getPlaybackRecordDao(this.this$0);
            object2 = this.$longVdPlayerBean.m();
            if (object2 == null || (object2 = ((Subject)object2).getSubjectId()) == null) {
                object2 = "";
            }
            a a9 = this.$longVdPlayerBean;
            int n10 = a9.l();
            a a10 = this.$longVdPlayerBean;
            int n11 = a10.e();
            this.label = n9;
            if ((object = object.a((String)object2, n10, n11, this)) == object3) {
                return object3;
            }
        }
        object = (PlaybackRecordTable)object;
        object3 = lg.a.a;
        object2 = PlaybackInterceptAdView.access$getClassTag(this.this$0);
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object2);
        ((StringBuilder)object4).append(" --> loadNativeAd() --> playbackRecord = ");
        ((StringBuilder)object4).append(object);
        object4 = ((StringBuilder)object4).toString();
        a$a.f((a$a)object3, "premium_p", (String)object4, false, 4, null);
        object3 = this.this$0;
        object2 = this.$sceneId;
        object4 = this.$callback;
        PlaybackInterceptAdView.access$innerLoadAd((PlaybackInterceptAdView)object3, (String)object2, (PlaybackRecordTable)object, (d)object4);
        return Unit.a;
    }
}

