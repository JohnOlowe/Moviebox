/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.view.View;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;
import com.transsion.player.longvideo.intercept.d;
import com.transsion.player.longvideo.intercept.k;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class PlaybackInterceptAdView$innerLoadAd$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ d $callback;
    final /* synthetic */ PlaybackRecordTable $playbackRecord;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ PlaybackInterceptAdView this$0;

    PlaybackInterceptAdView$innerLoadAd$2(PlaybackInterceptAdView playbackInterceptAdView, PlaybackRecordTable playbackRecordTable, String string2, d d9, Continuation continuation) {
        this.this$0 = playbackInterceptAdView;
        this.$playbackRecord = playbackRecordTable;
        this.$sceneId = string2;
        this.$callback = d9;
        super(2, continuation);
    }

    public static /* synthetic */ void a(d d9) {
        PlaybackInterceptAdView$innerLoadAd$2.d(d9);
    }

    private static final void d(d d9) {
        if (d9 != null) {
            d9.onComplete();
        }
    }

    public final Continuation create(Object object, Continuation continuation) {
        PlaybackInterceptAdView playbackInterceptAdView = this.this$0;
        PlaybackRecordTable playbackRecordTable = this.$playbackRecord;
        String string2 = this.$sceneId;
        d d9 = this.$callback;
        object = new PlaybackInterceptAdView$innerLoadAd$2(playbackInterceptAdView, playbackRecordTable, string2, d9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PlaybackInterceptAdView$innerLoadAd$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PlaybackInterceptAdView$innerLoadAd$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            n8 = PlaybackInterceptAdView.access$getEndAdConfigT((PlaybackInterceptAdView)object);
            Object object2 = this.$playbackRecord;
            long l8 = object2 != null ? ((PlaybackRecordTable)object2).getLastAdEndTimeStamp() : 0L;
            boolean bl = PlaybackInterceptAdView.access$isMoreThanThreshold((PlaybackInterceptAdView)object, n8, l8);
            if (!bl) {
                Object object3 = a.a;
                object = PlaybackInterceptAdView.access$getClassTag(this.this$0);
                object2 = this.$sceneId;
                CharSequence charSequence = new StringBuilder();
                charSequence.append((String)object);
                charSequence.append(" --> loadNativeAd() --> \u5f53\u524d\u4e0d\u7b26\u5408\u5c55\u793a\u6761\u4ef6 --> sceneId = ");
                charSequence.append((String)object2);
                charSequence = charSequence.toString();
                a$a.f((a$a)object3, "premium_p", (String)charSequence, false, 4, null);
                object = this.this$0;
                object3 = this.$callback;
                object2 = new k((d)object3);
                ((View)object).postDelayed((Runnable)object2, 200L);
                return Unit.a;
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

