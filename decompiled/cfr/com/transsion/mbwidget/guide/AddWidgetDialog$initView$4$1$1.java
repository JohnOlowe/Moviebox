/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.guide;

import androidx.fragment.app.DialogFragment;
import com.transsion.mbwidget.guide.AddWidgetDialog;
import com.transsion.mbwidget.utils.a;
import java.io.Serializable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;

final class AddWidgetDialog$initView$4$1$1
extends SuspendLambda
implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ AddWidgetDialog this$0;

    AddWidgetDialog$initView$4$1$1(AddWidgetDialog addWidgetDialog, Continuation continuation) {
        this.this$0 = addWidgetDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl;
        AddWidgetDialog addWidgetDialog = this.this$0;
        AddWidgetDialog$initView$4$1$1 addWidgetDialog$initView$4$1$1 = new AddWidgetDialog$initView$4$1$1(addWidgetDialog, continuation);
        addWidgetDialog$initView$4$1$1.Z$0 = bl = ((Boolean)object).booleanValue();
        return addWidgetDialog$initView$4$1$1;
    }

    public final Object invoke(boolean bl, Continuation object) {
        Serializable serializable = Boolean.valueOf(bl);
        serializable = (AddWidgetDialog$initView$4$1$1)this.create(serializable, (Continuation)object);
        object = Unit.a;
        return ((AddWidgetDialog$initView$4$1$1)serializable).invokeSuspend(object);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            boolean bl = this.Z$0;
            if (bl) {
                object = a.a;
                String string2 = "hot_desk_widget";
                String string3 = "dialog_add";
                int n9 = 1;
                ((a)object).k(string2, n9 != 0, string3);
                object = AddWidgetDialog.l0(this.this$0);
                if (object != null) {
                    n8 = 0;
                    string2 = null;
                    t1$a.b((t1)object, null, n9, null);
                }
                object = this.this$0;
                ((DialogFragment)object).dismiss();
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

