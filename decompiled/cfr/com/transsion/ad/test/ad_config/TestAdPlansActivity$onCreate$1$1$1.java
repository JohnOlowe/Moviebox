/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import com.blankj.utilcode.util.o;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import oi.a;

final class TestAdPlansActivity$onCreate$1$1$1
extends SuspendLambda
implements Function2 {
    int label;

    TestAdPlansActivity$onCreate$1$1$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new TestAdPlansActivity$onCreate$1$1$1(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestAdPlansActivity$onCreate$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestAdPlansActivity$onCreate$1$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        StringBuilder stringBuilder;
        Object object2 = IntrinsicsKt.f();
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
            object = AdPlansStorageManager.a;
            this.label = n9;
            n8 = 0;
            stringBuilder = null;
            object = AdPlansStorageManager.m((AdPlansStorageManager)object, null, this, n9, null);
            if (object == object2) {
                return object2;
            }
        }
        object = (List)object;
        object = o.f().toJson(object);
        object2 = a.a;
        stringBuilder = new StringBuilder();
        stringBuilder.append("TestAdPlansActivity --> toJson = ");
        stringBuilder.append((String)object);
        String string2 = stringBuilder.toString();
        a.g((a)object2, null, string2, 0, false, 13, null);
        return Unit.a;
    }
}

