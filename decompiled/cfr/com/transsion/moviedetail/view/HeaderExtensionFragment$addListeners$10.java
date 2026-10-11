/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.view;

import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.u;
import com.transsion.moviedetail.view.HeaderExtensionFragment;
import com.transsion.moviedetail.view.HeaderExtensionFragment$addListeners$10$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class HeaderExtensionFragment$addListeners$10
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ HeaderExtensionFragment this$0;

    HeaderExtensionFragment$addListeners$10(HeaderExtensionFragment headerExtensionFragment, Continuation continuation) {
        this.this$0 = headerExtensionFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        HeaderExtensionFragment headerExtensionFragment = this.this$0;
        object = new HeaderExtensionFragment$addListeners$10(headerExtensionFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HeaderExtensionFragment$addListeners$10)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HeaderExtensionFragment$addListeners$10)object).invokeSuspend(object2);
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
            object = this.this$0;
            Lifecycle$State lifecycle$State = Lifecycle$State.RESUMED;
            HeaderExtensionFragment$addListeners$10$1 headerExtensionFragment$addListeners$10$1 = new HeaderExtensionFragment$addListeners$10$1((HeaderExtensionFragment)object, null);
            this.label = n9;
            object = RepeatOnLifecycleKt.b((u)object, lifecycle$State, headerExtensionFragment$addListeners$10$1, this);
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

