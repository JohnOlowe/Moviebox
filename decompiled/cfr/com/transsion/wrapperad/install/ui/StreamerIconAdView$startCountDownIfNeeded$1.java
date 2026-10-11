/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.install.ui;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.wrapperad.install.ui.StreamerIconAdView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import lg.a;
import lg.a$a;

final class StreamerIconAdView$startCountDownIfNeeded$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ AppCompatActivity $activity;
    int label;
    final /* synthetic */ StreamerIconAdView this$0;

    StreamerIconAdView$startCountDownIfNeeded$1(StreamerIconAdView streamerIconAdView, AppCompatActivity appCompatActivity, Continuation continuation) {
        this.this$0 = streamerIconAdView;
        this.$activity = appCompatActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        StreamerIconAdView streamerIconAdView = this.this$0;
        AppCompatActivity appCompatActivity = this.$activity;
        object = new StreamerIconAdView$startCountDownIfNeeded$1(streamerIconAdView, appCompatActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (StreamerIconAdView$startCountDownIfNeeded$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((StreamerIconAdView$startCountDownIfNeeded$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        int n8;
        Object object2 = IntrinsicsKt.f();
        boolean bl = this.label;
        boolean bl2 = true;
        if (bl) {
            if (bl != bl2) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            n8 = StreamerIconAdView.access$getCountDownSeconds(this.this$0);
            long l8 = n8;
            long l9 = 1000L;
            this.label = bl2;
            object = u0.a(l8 *= l9, this);
            if (object == object2) {
                return object2;
            }
        }
        object = this.this$0;
        n8 = ((View)object).getVisibility();
        if (n8 == 0) {
            a$a a$a = a.a;
            object = StreamerIconAdView.access$getClassTag(this.this$0);
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(" --> countDown finished --> \u5012\u8ba1\u65f6\u7ed3\u675f\uff0c\u81ea\u52a8\u5173\u95ed\u5e7f\u544a");
            String string2 = ((StringBuilder)object2).toString();
            a$a.f(a$a, "StreamerIcon", string2, false, 4, null);
            object = this.this$0;
            object2 = this.$activity;
            StreamerIconAdView.access$closeAd((StreamerIconAdView)object, (Activity)object2, bl2);
            return Unit.a;
        }
        return Unit.a;
    }
}

