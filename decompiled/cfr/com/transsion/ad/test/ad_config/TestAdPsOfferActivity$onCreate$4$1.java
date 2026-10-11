/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import com.transsion.ad.test.ad_config.TestAdPsOfferActivity;
import com.transsion.ad.test.ad_config.TestAdPsOfferActivity$onCreate$4$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class TestAdPsOfferActivity$onCreate$4$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ TestAdPsOfferActivity this$0;

    TestAdPsOfferActivity$onCreate$4$1(TestAdPsOfferActivity testAdPsOfferActivity, Continuation continuation) {
        this.this$0 = testAdPsOfferActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TestAdPsOfferActivity testAdPsOfferActivity = this.this$0;
        object = new TestAdPsOfferActivity$onCreate$4$1(testAdPsOfferActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestAdPsOfferActivity$onCreate$4$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestAdPsOfferActivity$onCreate$4$1)object).invokeSuspend(object2);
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
            object = y0.b();
            TestAdPsOfferActivity testAdPsOfferActivity = this.this$0;
            TestAdPsOfferActivity$onCreate$4$1$1 testAdPsOfferActivity$onCreate$4$1$1 = new TestAdPsOfferActivity$onCreate$4$1$1(testAdPsOfferActivity, null);
            this.label = n9;
            object = i.g((CoroutineContext)object, testAdPsOfferActivity$onCreate$4$1$1, this);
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

