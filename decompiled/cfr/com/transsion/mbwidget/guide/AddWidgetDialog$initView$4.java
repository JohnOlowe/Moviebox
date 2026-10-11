/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.guide;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.transsion.mbwidget.guide.AddWidgetDialog;
import com.transsion.mbwidget.guide.AddWidgetDialog$initView$4$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class AddWidgetDialog$initView$4
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ AddWidgetDialog this$0;

    AddWidgetDialog$initView$4(AddWidgetDialog addWidgetDialog, Continuation continuation) {
        this.this$0 = addWidgetDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AddWidgetDialog addWidgetDialog = this.this$0;
        object = new AddWidgetDialog$initView$4(addWidgetDialog, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AddWidgetDialog$initView$4)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AddWidgetDialog$initView$4)object).invokeSuspend(object2);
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
            object = this.this$0.getLifecycle();
            Intrinsics.g(object, "<get-lifecycle>(...)");
            Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
            AddWidgetDialog addWidgetDialog = this.this$0;
            AddWidgetDialog$initView$4$1 addWidgetDialog$initView$4$1 = new AddWidgetDialog$initView$4$1(addWidgetDialog, null);
            this.label = n9;
            object = RepeatOnLifecycleKt.a((Lifecycle)object, lifecycle$State, addWidgetDialog$initView$4$1, this);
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

