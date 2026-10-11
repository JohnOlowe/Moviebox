/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import com.transsion.home.viewmodel.SubTabViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SubTabViewModel$fetchOperateData$1$1$operationTask$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $grade;
    final /* synthetic */ int $tabId;
    int label;
    final /* synthetic */ SubTabViewModel this$0;

    SubTabViewModel$fetchOperateData$1$1$operationTask$1(SubTabViewModel subTabViewModel, int n8, String string2, Continuation continuation) {
        this.this$0 = subTabViewModel;
        this.$tabId = n8;
        this.$grade = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubTabViewModel subTabViewModel = this.this$0;
        int n8 = this.$tabId;
        String string2 = this.$grade;
        object = new SubTabViewModel$fetchOperateData$1$1$operationTask$1(subTabViewModel, n8, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubTabViewModel$fetchOperateData$1$1$operationTask$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubTabViewModel$fetchOperateData$1$1$operationTask$1)object).invokeSuspend(object2);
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
            n8 = this.$tabId;
            String string2 = this.$grade;
            this.label = n9;
            object = SubTabViewModel.f((SubTabViewModel)object, n8, string2, this);
            if (object != object2) return object;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return object;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

