/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.ad.test.ad_config.TestAdPsOfferActivity;
import com.transsion.ad.test.ad_config.TestAdPsOfferActivity$a;
import java.util.Collection;
import java.util.List;
import ji.y;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class TestAdPsOfferActivity$onCreate$2$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $allPslink;
    final /* synthetic */ TestAdPsOfferActivity$a $mAdPlanAdapter;
    int label;
    final /* synthetic */ TestAdPsOfferActivity this$0;

    TestAdPsOfferActivity$onCreate$2$1$1(TestAdPsOfferActivity$a testAdPsOfferActivity$a, List list2, TestAdPsOfferActivity testAdPsOfferActivity, Continuation continuation) {
        this.$mAdPlanAdapter = testAdPsOfferActivity$a;
        this.$allPslink = list2;
        this.this$0 = testAdPsOfferActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TestAdPsOfferActivity$a testAdPsOfferActivity$a = this.$mAdPlanAdapter;
        List list2 = this.$allPslink;
        TestAdPsOfferActivity testAdPsOfferActivity = this.this$0;
        object = new TestAdPsOfferActivity$onCreate$2$1$1(testAdPsOfferActivity$a, list2, testAdPsOfferActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestAdPsOfferActivity$onCreate$2$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestAdPsOfferActivity$onCreate$2$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$mAdPlanAdapter;
            Object object2 = this.$allPslink;
            ((BaseQuickAdapter)object).n1((Collection)object2);
            object = this.$allPslink;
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
            object3 = TestAdPsOfferActivity.V(this.this$0);
            if (object3 == null) {
                object3 = "binding";
                Intrinsics.z((String)object3);
            } else {
                object2 = object3;
            }
            ((y)object2).f.setText((CharSequence)object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

