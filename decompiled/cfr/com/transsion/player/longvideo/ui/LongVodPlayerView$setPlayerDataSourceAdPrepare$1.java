/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import android.os.Handler;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import io.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;

final class LongVodPlayerView$setPlayerDataSourceAdPrepare$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ LongVodPlayerView this$0;

    LongVodPlayerView$setPlayerDataSourceAdPrepare$1(LongVodPlayerView longVodPlayerView, Continuation continuation) {
        this.this$0 = longVodPlayerView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LongVodPlayerView longVodPlayerView = this.this$0;
        object = new LongVodPlayerView$setPlayerDataSourceAdPrepare$1(longVodPlayerView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LongVodPlayerView$setPlayerDataSourceAdPrepare$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LongVodPlayerView$setPlayerDataSourceAdPrepare$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            Object object2 = lg.a.a;
            int n9 = 4;
            String string2 = "premium_p";
            String string3 = "LongVodPlayerView --> playerControl?.prepare() --> \u8fd9\u91cc\u624d\u662f\u8bbe\u7f6e\u64ad\u653e\u5668\u7684\u64ad\u653e\u8d44\u6e90";
            a$a.f((a$a)object2, string2, string3, false, n9, null);
            LongVodPlayerView.access$getPlayerControl$p(this.this$0).prepare();
            object = LongVodPlayerView.access$getPlayTimeoutHandler$p(this.this$0);
            Runnable runnable2 = LongVodPlayerView.access$getPlayTimeoutRunnable$p(this.this$0);
            object2 = this.this$0;
            long l8 = LongVodPlayerView.access$getPlayTimeoutStream((LongVodPlayerView)object2);
            ((Handler)object).postDelayed(runnable2, l8);
            object = this.this$0;
            boolean bl = LongVodPlayerView.access$showMobileDataTips((LongVodPlayerView)object);
            if (bl && !(bl = ((a)(object = a.a)).b())) {
                object = this.this$0;
                LongVodPlayerView.access$handleMobileDataPause((LongVodPlayerView)object);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

