/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import com.transsion.ad.test.ad_config.TestAdPlansActivity;
import com.transsion.ad.test.ad_config.TestAdPlansActivity$AdPlansAdapter;
import com.transsion.ad.test.ad_config.TestAdPlansActivity$onCreate$4$1$1;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class TestAdPlansActivity$onCreate$4$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ TestAdPlansActivity$AdPlansAdapter $mAdPlanAdapter;
    int label;
    final /* synthetic */ TestAdPlansActivity this$0;

    TestAdPlansActivity$onCreate$4$1(TestAdPlansActivity$AdPlansAdapter testAdPlansActivity$AdPlansAdapter, TestAdPlansActivity testAdPlansActivity, Continuation continuation) {
        this.$mAdPlanAdapter = testAdPlansActivity$AdPlansAdapter;
        this.this$0 = testAdPlansActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TestAdPlansActivity$AdPlansAdapter testAdPlansActivity$AdPlansAdapter = this.$mAdPlanAdapter;
        TestAdPlansActivity testAdPlansActivity = this.this$0;
        object = new TestAdPlansActivity$onCreate$4$1(testAdPlansActivity$AdPlansAdapter, testAdPlansActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestAdPlansActivity$onCreate$4$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestAdPlansActivity$onCreate$4$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block5: {
            int n8;
            Object object2;
            block6: {
                int n9;
                block2: {
                    block3: {
                        block4: {
                            object2 = IntrinsicsKt.f();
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
                object = AdPlansStorageManager.a;
                this.label = n9;
                object = AdPlansStorageManager.m((AdPlansStorageManager)object, null, this, n9, null);
                if (object == object2) {
                    return object2;
                }
            }
            object = (List)object;
            a2 a22 = y0.c();
            TestAdPlansActivity$AdPlansAdapter testAdPlansActivity$AdPlansAdapter = this.$mAdPlanAdapter;
            TestAdPlansActivity testAdPlansActivity = this.this$0;
            TestAdPlansActivity$onCreate$4$1$1 testAdPlansActivity$onCreate$4$1$1 = new TestAdPlansActivity$onCreate$4$1$1(testAdPlansActivity$AdPlansAdapter, (List)object, testAdPlansActivity, null);
            this.label = n8;
            object = i.g(a22, testAdPlansActivity$onCreate$4$1$1, this);
            if (object == object2) {
                return object2;
            }
        }
        return Unit.a;
    }
}

