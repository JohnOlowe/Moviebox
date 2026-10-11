/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate;

import com.transsion.edcation.CourseManager;
import com.transsion.home.adapter.suboperate.SubTabAdapter;
import com.transsion.home.adapter.suboperate.SubTabAdapter$registerCourse$1$a;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SubTabAdapter$registerCourse$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ SubTabAdapter this$0;

    SubTabAdapter$registerCourse$1(SubTabAdapter subTabAdapter, Continuation continuation) {
        this.this$0 = subTabAdapter;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubTabAdapter subTabAdapter = this.this$0;
        object = new SubTabAdapter$registerCourse$1(subTabAdapter, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubTabAdapter$registerCourse$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubTabAdapter$registerCourse$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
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
            object = CourseManager.a.k();
            SubTabAdapter subTabAdapter = this.this$0;
            SubTabAdapter$registerCourse$1$a subTabAdapter$registerCourse$1$a = new SubTabAdapter$registerCourse$1$a(subTabAdapter);
            this.label = n9;
            object = object.a(subTabAdapter$registerCourse$1$a, this);
            if (object == object2) {
                return object2;
            }
        }
        object = new KotlinNothingValueException();
        throw object;
    }
}

