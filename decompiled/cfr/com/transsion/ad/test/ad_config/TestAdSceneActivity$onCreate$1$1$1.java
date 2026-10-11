/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import com.transsion.ad.scene.d;
import com.transsion.ad.test.ad_config.TestAdSceneActivity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import oi.a;

final class TestAdSceneActivity$onCreate$1$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ TestAdSceneActivity this$0;

    TestAdSceneActivity$onCreate$1$1$1(TestAdSceneActivity testAdSceneActivity, Continuation continuation) {
        this.this$0 = testAdSceneActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TestAdSceneActivity testAdSceneActivity = this.this$0;
        object = new TestAdSceneActivity$onCreate$1$1$1(testAdSceneActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestAdSceneActivity$onCreate$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestAdSceneActivity$onCreate$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            a a9 = a.a;
            object = this.this$0;
            CharSequence charSequence = d.a.c();
            object = TestAdSceneActivity.U((TestAdSceneActivity)object, (String)charSequence);
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("TestAdPlansActivity --> toJson = ");
            ((StringBuilder)charSequence).append((String)object);
            String string2 = ((StringBuilder)charSequence).toString();
            a.g(a9, null, string2, 0, false, 13, null);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

