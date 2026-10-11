/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.ad.test.ad_config.TestAdPlansActivity;
import com.transsion.ad.test.ad_config.TestAdPlansActivity$AdPlansAdapter;
import java.util.Collection;
import java.util.List;
import ji.x;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class TestAdPlansActivity$onCreate$4$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $allAdPlans;
    final /* synthetic */ TestAdPlansActivity$AdPlansAdapter $mAdPlanAdapter;
    int label;
    final /* synthetic */ TestAdPlansActivity this$0;

    TestAdPlansActivity$onCreate$4$1$1(TestAdPlansActivity$AdPlansAdapter testAdPlansActivity$AdPlansAdapter, List list2, TestAdPlansActivity testAdPlansActivity, Continuation continuation) {
        this.$mAdPlanAdapter = testAdPlansActivity$AdPlansAdapter;
        this.$allAdPlans = list2;
        this.this$0 = testAdPlansActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TestAdPlansActivity$AdPlansAdapter testAdPlansActivity$AdPlansAdapter = this.$mAdPlanAdapter;
        List list2 = this.$allAdPlans;
        TestAdPlansActivity testAdPlansActivity = this.this$0;
        object = new TestAdPlansActivity$onCreate$4$1$1(testAdPlansActivity$AdPlansAdapter, list2, testAdPlansActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestAdPlansActivity$onCreate$4$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestAdPlansActivity$onCreate$4$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$mAdPlanAdapter;
            Object object2 = this.$allAdPlans;
            ((BaseQuickAdapter)object).n1((Collection)object2);
            object = this.$allAdPlans;
            n8 = 0;
            object2 = null;
            if (object != null) {
                int n9 = object.size();
                object = Boxing.d(n9);
            } else {
                boolean bl = false;
                object = null;
            }
            Object object3 = new StringBuilder();
            String string2 = "\u8ba1\u5212\u6570\u91cf = ";
            ((StringBuilder)object3).append(string2);
            ((StringBuilder)object3).append(object);
            object = ((StringBuilder)object3).toString();
            object3 = TestAdPlansActivity.U(this.this$0);
            if (object3 == null) {
                object3 = "binding";
                Intrinsics.z((String)object3);
            } else {
                object2 = object3;
            }
            ((x)object2).d.setText((CharSequence)object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

