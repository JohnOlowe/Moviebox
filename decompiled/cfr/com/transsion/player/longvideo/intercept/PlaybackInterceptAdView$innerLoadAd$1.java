/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.view.View;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;
import com.transsion.player.longvideo.intercept.d;
import com.transsion.player.longvideo.intercept.j;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class PlaybackInterceptAdView$innerLoadAd$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ d $callback;
    final /* synthetic */ PlaybackRecordTable $playbackRecord;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ PlaybackInterceptAdView this$0;

    PlaybackInterceptAdView$innerLoadAd$1(PlaybackRecordTable playbackRecordTable, PlaybackInterceptAdView playbackInterceptAdView, String string2, d d9, Continuation continuation) {
        this.$playbackRecord = playbackRecordTable;
        this.this$0 = playbackInterceptAdView;
        this.$sceneId = string2;
        this.$callback = d9;
        super(2, continuation);
    }

    public static /* synthetic */ void a(d d9) {
        PlaybackInterceptAdView$innerLoadAd$1.d(d9);
    }

    private static final void d(d d9) {
        if (d9 != null) {
            d9.onComplete();
        }
    }

    public final Continuation create(Object object, Continuation continuation) {
        PlaybackRecordTable playbackRecordTable = this.$playbackRecord;
        PlaybackInterceptAdView playbackInterceptAdView = this.this$0;
        String string2 = this.$sceneId;
        d d9 = this.$callback;
        object = new PlaybackInterceptAdView$innerLoadAd$1(playbackRecordTable, playbackInterceptAdView, string2, d9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PlaybackInterceptAdView$innerLoadAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PlaybackInterceptAdView$innerLoadAd$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$playbackRecord;
            long l8 = object != null ? ((PlaybackRecordTable)object).getLastAdStartTimeStamp() : 0L;
            object = this.this$0;
            int n9 = PlaybackInterceptAdView.access$getStartAdConfigT((PlaybackInterceptAdView)object);
            Object object2 = this.this$0;
            n8 = PlaybackInterceptAdView.access$isMoreThanThreshold((PlaybackInterceptAdView)object2, n9, l8) ? 1 : 0;
            if (n8 == 0) {
                Object object3 = a.a;
                Object object4 = PlaybackInterceptAdView.access$getClassTag(this.this$0);
                object2 = this.$sceneId;
                CharSequence charSequence = new StringBuilder();
                charSequence.append((String)object4);
                charSequence.append(" --> loadNativeAd() --> \u5f53\u524d\u4e0d\u7b26\u5408\u5c55\u793a\u6761\u4ef6 --> sceneId = ");
                charSequence.append((String)object2);
                charSequence.append(" --> startAdConfigT = ");
                charSequence.append(n9);
                charSequence = charSequence.toString();
                a$a.f((a$a)object3, "premium_p", (String)charSequence, false, 4, null);
                object = this.this$0;
                object4 = this.$callback;
                object3 = new j((d)object4);
                ((View)object).postDelayed((Runnable)object3, 200L);
                return Unit.a;
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

