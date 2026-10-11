/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import android.content.Context;
import com.blankj.utilcode.util.o;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.MbAdDatabase$n;
import com.transsion.ad.test.ad_config.TestAdPsOfferActivity;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import oi.a;

final class TestAdPsOfferActivity$onCreate$4$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ TestAdPsOfferActivity this$0;

    TestAdPsOfferActivity$onCreate$4$1$1(TestAdPsOfferActivity testAdPsOfferActivity, Continuation continuation) {
        this.this$0 = testAdPsOfferActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TestAdPsOfferActivity testAdPsOfferActivity = this.this$0;
        object = new TestAdPsOfferActivity$onCreate$4$1$1(testAdPsOfferActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestAdPsOfferActivity$onCreate$4$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestAdPsOfferActivity$onCreate$4$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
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
        object = o.f().toJson(object);
        object3 = a.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("TestAdPsOfferActivity --> toJson = ");
        ((StringBuilder)object2).append((String)object);
        String string2 = ((StringBuilder)object2).toString();
        a.g((a)object3, null, string2, 0, false, 13, null);
        return Unit.a;
    }
}

