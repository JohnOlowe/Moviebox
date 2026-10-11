/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.test.ad_example.TestAdIconActivity;
import di.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class TestAdIconActivity$onCreate$2
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ TestAdIconActivity this$0;

    TestAdIconActivity$onCreate$2(TestAdIconActivity testAdIconActivity, Continuation continuation) {
        this.this$0 = testAdIconActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TestAdIconActivity testAdIconActivity = this.this$0;
        object = new TestAdIconActivity$onCreate$2(testAdIconActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestAdIconActivity$onCreate$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestAdIconActivity$onCreate$2)object).invokeSuspend(object2);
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
            BiddingIconAdManager biddingIconAdManager = TestAdIconActivity.R(this.this$0);
            a a9 = TestAdIconActivity.U(this.this$0);
            this.label = n9;
            String string2 = "MBNativeTestId";
            boolean bl = true;
            int n10 = 10;
            int n11 = 16;
            object = BiddingIconAdManager.S(biddingIconAdManager, string2, bl, n10, a9, null, this, n11, null);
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

