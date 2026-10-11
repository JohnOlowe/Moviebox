/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment;

import com.transsion.search_pugc.fragment.SearchSubjectFragment$initView$3$a;
import com.transsion.search_pugc.k;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SearchSubjectFragment$initView$3
extends SuspendLambda
implements Function2 {
    int label;

    SearchSubjectFragment$initView$3(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new SearchSubjectFragment$initView$3(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SearchSubjectFragment$initView$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SearchSubjectFragment$initView$3)object).invokeSuspend(object2);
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
            object = k.a.a();
            SearchSubjectFragment$initView$3$a searchSubjectFragment$initView$3$a = SearchSubjectFragment$initView$3$a.a;
            this.label = n9;
            object = object.a(searchSubjectFragment$initView$3$a, this);
            if (object == object2) {
                return object2;
            }
        }
        object = new KotlinNothingValueException();
        throw object;
    }
}

