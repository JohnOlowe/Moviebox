/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import ti.n;

final class LongVodPlayerView$showResolutionIntercept$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ LongVodPlayerView this$0;

    LongVodPlayerView$showResolutionIntercept$1(LongVodPlayerView longVodPlayerView, String string2, Continuation continuation) {
        this.this$0 = longVodPlayerView;
        this.$sceneId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LongVodPlayerView longVodPlayerView = this.this$0;
        String string2 = this.$sceneId;
        object = new LongVodPlayerView$showResolutionIntercept$1(longVodPlayerView, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LongVodPlayerView$showResolutionIntercept$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LongVodPlayerView$showResolutionIntercept$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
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
            this.label = n9;
            long l8 = 500L;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        object = this.this$0;
        object2 = LongVodPlayerView.access$getPlaybackInterceptionManager$p((LongVodPlayerView)object);
        if (object2 != null) {
            String string2 = this.$sceneId;
            object = n.a;
            String string3 = ((n)object).b();
            int n10 = 8;
            boolean bl = true;
            PlaybackInterceptionManager.X((PlaybackInterceptionManager)object2, bl, string2, string3, false, n10, null);
        }
        return Unit.a;
    }
}

