/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import com.transsion.ad.db.mcc.LocalMcc;
import com.transsion.usercenter.laboratory.LabCountryDialog;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.n0;

final class LabCountryDialog$handleMcc$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Ref$ObjectRef $localMcc;
    final /* synthetic */ String $text;
    int label;
    final /* synthetic */ LabCountryDialog this$0;

    LabCountryDialog$handleMcc$1$1(LabCountryDialog labCountryDialog, String string2, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
        this.this$0 = labCountryDialog;
        this.$text = string2;
        this.$localMcc = ref$ObjectRef;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LabCountryDialog labCountryDialog = this.this$0;
        String string2 = this.$text;
        Ref$ObjectRef ref$ObjectRef = this.$localMcc;
        object = new LabCountryDialog$handleMcc$1$1(labCountryDialog, string2, ref$ObjectRef, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LabCountryDialog$handleMcc$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LabCountryDialog$handleMcc$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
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
            object = LabCountryDialog.t0(this.this$0);
            String string2 = this.$text;
            this.label = n9;
            object = object.b(string2, this);
            if (object == object2) {
                return object2;
            }
        }
        object = (List)object;
        object2 = this.$localMcc;
        object = object != null ? (LocalMcc)CollectionsKt.k0((List)object) : null;
        ((Ref$ObjectRef)object2).element = object;
        return Unit.a;
    }
}

