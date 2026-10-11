/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import android.content.Context;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.MbAdDatabase$n;
import com.transsion.ad.test.ad_config.TestAdPsOfferActivity;
import com.transsion.ad.test.ad_config.TestAdPsOfferActivity$a;
import com.transsion.ad.test.ad_config.TestAdPsOfferActivity$onCreate$2$1$1;
import java.util.List;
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

final class TestAdPsOfferActivity$onCreate$2$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ TestAdPsOfferActivity$a $mAdPlanAdapter;
    int label;
    final /* synthetic */ TestAdPsOfferActivity this$0;

    TestAdPsOfferActivity$onCreate$2$1(TestAdPsOfferActivity testAdPsOfferActivity, TestAdPsOfferActivity$a testAdPsOfferActivity$a, Continuation continuation) {
        this.this$0 = testAdPsOfferActivity;
        this.$mAdPlanAdapter = testAdPsOfferActivity$a;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TestAdPsOfferActivity testAdPsOfferActivity = this.this$0;
        TestAdPsOfferActivity$a testAdPsOfferActivity$a = this.$mAdPlanAdapter;
        object = new TestAdPsOfferActivity$onCreate$2$1(testAdPsOfferActivity, testAdPsOfferActivity$a, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestAdPsOfferActivity$onCreate$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestAdPsOfferActivity$onCreate$2$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block5: {
            Object object2;
            int n8;
            Object object3;
            block6: {
                int n9;
                block2: {
                    block3: {
                        block4: {
                            object3 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n8 = 2;
                            n9 = 1;
                            if (n10 == 0) break block2;
                            if (n10 == n9) break block3;
                            if (n10 != n8) break block4;
                            ResultKt.b(object);
                            break block5;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block6;
                }
                ResultKt.b(object);
                object = MbAdDatabase.p;
                object2 = this.this$0;
                object = ((MbAdDatabase$n)object).b((Context)object2).A0();
                this.label = n9;
                object = object.a(this);
                if (object == object3) {
                    return object3;
                }
            }
            object = (List)object;
            object2 = y0.c();
            TestAdPsOfferActivity$a testAdPsOfferActivity$a = this.$mAdPlanAdapter;
            TestAdPsOfferActivity testAdPsOfferActivity = this.this$0;
            TestAdPsOfferActivity$onCreate$2$1$1 testAdPsOfferActivity$onCreate$2$1$1 = new TestAdPsOfferActivity$onCreate$2$1$1(testAdPsOfferActivity$a, (List)object, testAdPsOfferActivity, null);
            this.label = n8;
            object = i.g((CoroutineContext)object2, testAdPsOfferActivity$onCreate$2$1$1, this);
            if (object == object3) {
                return object3;
            }
        }
        return Unit.a;
    }
}

