/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.dialog;

import android.view.View;
import com.transsion.edcation.dialog.InterestSelectDialog;
import java.util.List;
import jg.c;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class InterestSelectDialog$getInterestList$2$onSuccess$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $list;
    int label;
    final /* synthetic */ InterestSelectDialog this$0;

    InterestSelectDialog$getInterestList$2$onSuccess$1(InterestSelectDialog interestSelectDialog, List list2, Continuation continuation) {
        this.this$0 = interestSelectDialog;
        this.$list = list2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        InterestSelectDialog interestSelectDialog = this.this$0;
        List list2 = this.$list;
        object = new InterestSelectDialog$getInterestList$2$onSuccess$1(interestSelectDialog, list2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (InterestSelectDialog$getInterestList$2$onSuccess$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((InterestSelectDialog$getInterestList$2$onSuccess$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            List list2 = this.$list;
            InterestSelectDialog.n0((InterestSelectDialog)object, list2);
            object = InterestSelectDialog.p0((InterestSelectDialog)this.this$0).c;
            Intrinsics.g(object, "loadView");
            c.g((View)object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

