/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.dialog;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.Utils;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.dialog.BaseDialogFragment;
import com.transsion.edcation.bean.InterestBody;
import com.transsion.edcation.c;
import com.transsion.edcation.c$a;
import com.transsion.edcation.dialog.InterestSelectDialog;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class InterestSelectDialog$initView$1$1$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ InterestSelectDialog this$0;

    InterestSelectDialog$initView$1$1$1(InterestSelectDialog interestSelectDialog, Continuation continuation) {
        this.this$0 = interestSelectDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        InterestSelectDialog interestSelectDialog = this.this$0;
        InterestSelectDialog$initView$1$1$1 interestSelectDialog$initView$1$1$1 = new InterestSelectDialog$initView$1$1$1(interestSelectDialog, continuation);
        interestSelectDialog$initView$1$1$1.L$0 = object;
        return interestSelectDialog$initView$1$1$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (InterestSelectDialog$initView$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((InterestSelectDialog$initView$1$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Throwable throwable2;
        Object object3;
        int n8;
        Object object4;
        block11: {
            Object object5;
            block10: {
                block12: {
                    object4 = IntrinsicsKt.f();
                    n8 = this.label;
                    int n9 = 1;
                    if (n8 != 0) {
                        if (n8 != n9) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        object4 = (InterestSelectDialog)this.L$0;
                        try {
                            ResultKt.b(object);
                            break block10;
                        }
                        finally {
                            break block11;
                        }
                    }
                    ResultKt.b(object);
                    object = (n0)this.L$0;
                    object = this.this$0;
                    try {
                        object3 = Result.Companion;
                        object5 = InterestSelectDialog.o0((InterestSelectDialog)object);
                        object3 = InterestSelectDialog.q0((InterestSelectDialog)object);
                        InterestBody interestBody = new InterestBody((List)object3);
                        this.L$0 = object;
                        this.label = n9;
                        int n10 = 1;
                        object3 = c$a.c((c)object5, null, interestBody, this, n10, null);
                        if (object3 != object4) break block12;
                        return object4;
                    }
                    catch (Throwable throwable2) {}
                }
                object4 = object;
                object = object3;
            }
            object = (BaseDto)object;
            InterestSelectDialog.r0((InterestSelectDialog)object4);
            object3 = InterestSelectDialog.q0((InterestSelectDialog)object4);
            object2 = new StringBuilder();
            object5 = "res: ";
            ((StringBuilder)object2).append((String)object5);
            ((StringBuilder)object2).append(object);
            object5 = ", ids: ";
            ((StringBuilder)object2).append((String)object5);
            ((StringBuilder)object2).append(object3);
            object = ((BaseDto)object).getCode();
            object3 = "0";
            boolean bl = Intrinsics.c(object, object3);
            if (bl) {
                ((BaseDialogFragment)object4).a0();
            }
            object = Unit.a;
            return Result.constructor-impl(object);
        }
        object4 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object4 = this.this$0;
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return Unit.a;
        }
        n8 = ((Fragment)object4).isAdded() ? '\u0001' : '\u0000';
        if (n8 == 0) return Unit.a;
        n8 = ((Fragment)object4).isDetached() ? '\u0001' : '\u0000';
        if (n8 != 0) return Unit.a;
        n8 = ((Fragment)object4).isRemoving() ? '\u0001' : '\u0000';
        if (n8 != 0) {
            return Unit.a;
        }
        object3 = h.a;
        object2 = Utils.a();
        int n11 = R$string.no_error_content;
        object2 = ((Context)object2).getString(n11);
        ((h)object3).l((CharSequence)object2);
        InterestSelectDialog.r0((InterestSelectDialog)object4);
        object = ((Throwable)object).getMessage();
        object4 = new StringBuilder();
        object3 = "error: ";
        ((StringBuilder)object4).append((String)object3);
        ((StringBuilder)object4).append((String)object);
        return Unit.a;
    }
}

