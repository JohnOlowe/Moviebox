/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import com.transsion.ad.test.ad_config.TestAdPlansActivity;
import com.transsion.ad.test.ad_config.TestAdPlansActivity$AdPlansAdapter;
import com.transsion.ad.test.ad_config.TestAdPlansActivity$onCreate$4$1;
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

final class TestAdPlansActivity$onCreate$4
extends SuspendLambda
implements Function2 {
    final /* synthetic */ TestAdPlansActivity$AdPlansAdapter $mAdPlanAdapter;
    int label;
    final /* synthetic */ TestAdPlansActivity this$0;

    TestAdPlansActivity$onCreate$4(TestAdPlansActivity$AdPlansAdapter testAdPlansActivity$AdPlansAdapter, TestAdPlansActivity testAdPlansActivity, Continuation continuation) {
        this.$mAdPlanAdapter = testAdPlansActivity$AdPlansAdapter;
        this.this$0 = testAdPlansActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TestAdPlansActivity$AdPlansAdapter testAdPlansActivity$AdPlansAdapter = this.$mAdPlanAdapter;
        TestAdPlansActivity testAdPlansActivity = this.this$0;
        object = new TestAdPlansActivity$onCreate$4(testAdPlansActivity$AdPlansAdapter, testAdPlansActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestAdPlansActivity$onCreate$4)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestAdPlansActivity$onCreate$4)object).invokeSuspend(object2);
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
            TestAdPlansActivity$AdPlansAdapter testAdPlansActivity$AdPlansAdapter = this.$mAdPlanAdapter;
            TestAdPlansActivity testAdPlansActivity = this.this$0;
            TestAdPlansActivity$onCreate$4$1 testAdPlansActivity$onCreate$4$1 = new TestAdPlansActivity$onCreate$4$1(testAdPlansActivity$AdPlansAdapter, testAdPlansActivity, null);
            this.label = n9;
            object = i.g((CoroutineContext)object, testAdPlansActivity$onCreate$4$1, this);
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

