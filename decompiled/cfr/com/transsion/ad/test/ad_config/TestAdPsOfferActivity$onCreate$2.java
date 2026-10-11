/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import com.transsion.ad.test.ad_config.TestAdPsOfferActivity;
import com.transsion.ad.test.ad_config.TestAdPsOfferActivity$a;
import com.transsion.ad.test.ad_config.TestAdPsOfferActivity$onCreate$2$1;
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

final class TestAdPsOfferActivity$onCreate$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ TestAdPsOfferActivity$a $mAdPlanAdapter;
    int label;
    final /* synthetic */ TestAdPsOfferActivity this$0;

    TestAdPsOfferActivity$onCreate$2(TestAdPsOfferActivity testAdPsOfferActivity, TestAdPsOfferActivity$a testAdPsOfferActivity$a, Continuation continuation) {
        this.this$0 = testAdPsOfferActivity;
        this.$mAdPlanAdapter = testAdPsOfferActivity$a;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TestAdPsOfferActivity testAdPsOfferActivity = this.this$0;
        TestAdPsOfferActivity$a testAdPsOfferActivity$a = this.$mAdPlanAdapter;
        object = new TestAdPsOfferActivity$onCreate$2(testAdPsOfferActivity, testAdPsOfferActivity$a, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestAdPsOfferActivity$onCreate$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestAdPsOfferActivity$onCreate$2)object).invokeSuspend(object2);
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
            TestAdPsOfferActivity$a testAdPsOfferActivity$a = this.$mAdPlanAdapter;
            TestAdPsOfferActivity$onCreate$2$1 testAdPsOfferActivity$onCreate$2$1 = new TestAdPsOfferActivity$onCreate$2$1(testAdPsOfferActivity, testAdPsOfferActivity$a, null);
            this.label = n9;
            object = i.g((CoroutineContext)object, testAdPsOfferActivity$onCreate$2$1, this);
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

