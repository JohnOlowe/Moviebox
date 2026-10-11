/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import com.transsion.ad.db.mcc.LocalMcc;
import com.transsion.usercenter.laboratory.LabCountryDialog;
import com.transsion.usercenter.laboratory.LabCountryDialog$handleMcc$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class LabCountryDialog$handleMcc$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $text;
    Object L$0;
    int label;
    final /* synthetic */ LabCountryDialog this$0;

    LabCountryDialog$handleMcc$1(LabCountryDialog labCountryDialog, String string2, Continuation continuation) {
        this.this$0 = labCountryDialog;
        this.$text = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LabCountryDialog labCountryDialog = this.this$0;
        String string2 = this.$text;
        object = new LabCountryDialog$handleMcc$1(labCountryDialog, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LabCountryDialog$handleMcc$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LabCountryDialog$handleMcc$1)object).invokeSuspend(object2);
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
            object3 = (Ref$ObjectRef)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = new Ref$ObjectRef();
            object2 = y0.b();
            LabCountryDialog labCountryDialog = this.this$0;
            String string2 = this.$text;
            LabCountryDialog$handleMcc$1$1 labCountryDialog$handleMcc$1$1 = new LabCountryDialog$handleMcc$1$1(labCountryDialog, string2, (Ref$ObjectRef)object, null);
            this.L$0 = object;
            this.label = n9;
            object2 = i.g((CoroutineContext)object2, labCountryDialog$handleMcc$1$1, this);
            if (object2 == object3) {
                return object3;
            }
            object3 = object;
        }
        object = this.this$0;
        object2 = this.$text;
        object3 = (LocalMcc)((Ref$ObjectRef)object3).element;
        if (object3 == null || (object3 = ((LocalMcc)object3).getMcc()) == null) {
            object3 = "";
        }
        LabCountryDialog.u0((LabCountryDialog)object, (String)object2, (String)object3);
        this.this$0.dismiss();
        return Unit.a;
    }
}

