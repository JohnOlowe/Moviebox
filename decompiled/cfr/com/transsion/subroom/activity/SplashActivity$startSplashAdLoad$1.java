/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.splash.b;
import com.transsion.subroom.activity.SplashActivity;
import com.transsion.subroom.activity.SplashActivity$startSplashAdLoad$1$1;
import di.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SplashActivity$startSplashAdLoad$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ SplashActivity this$0;

    SplashActivity$startSplashAdLoad$1(SplashActivity splashActivity, Continuation continuation) {
        this.this$0 = splashActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SplashActivity splashActivity = this.this$0;
        object = new SplashActivity$startSplashAdLoad$1(splashActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SplashActivity$startSplashAdLoad$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SplashActivity$startSplashAdLoad$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            Object object3 = new b();
            SplashActivity.W((SplashActivity)object, (b)object3);
            object = SplashActivity.U(this.this$0);
            if (object == null) return Unit.a;
            object3 = "ColdStartScene";
            if ((object = ((AbsAdBidding)object).O0((String)object3)) == null) return Unit.a;
            SplashActivity splashActivity = this.this$0;
            object3 = new SplashActivity$startSplashAdLoad$1$1(splashActivity);
            AbsAdBidding absAdBidding = ((AbsAdBidding)object).N0((a)object3);
            if (absAdBidding == null) return Unit.a;
            this.label = n9;
            int n10 = 3;
            object = AbsAdBidding.w0(absAdBidding, 0, false, this, n10, null);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

