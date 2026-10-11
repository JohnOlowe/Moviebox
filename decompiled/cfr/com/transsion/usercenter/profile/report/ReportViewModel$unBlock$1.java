/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.report;

import com.google.gson.JsonObject;
import com.transsion.usercenter.profile.report.ReportViewModel;
import com.transsion.usercenter.profile.report.ReportViewModel$unBlock$1$1;
import com.transsion.usercenter.profile.report.ReportViewModel$unBlock$1$2;
import com.transsion.usercenter.profile.report.ReportViewModel$unBlock$1$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class ReportViewModel$unBlock$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ JsonObject $json;
    int label;
    final /* synthetic */ ReportViewModel this$0;

    ReportViewModel$unBlock$1(JsonObject jsonObject, ReportViewModel reportViewModel, Continuation continuation) {
        this.$json = jsonObject;
        this.this$0 = reportViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        JsonObject jsonObject = this.$json;
        ReportViewModel reportViewModel = this.this$0;
        object = new ReportViewModel$unBlock$1(jsonObject, reportViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ReportViewModel$unBlock$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ReportViewModel$unBlock$1)object).invokeSuspend(object2);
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
            Object object3 = this.$json;
            ReportViewModel reportViewModel = this.this$0;
            object = new ReportViewModel$unBlock$1$1((JsonObject)object3, reportViewModel, null);
            object = d.s((Function2)object);
            object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            reportViewModel = this.this$0;
            object3 = new ReportViewModel$unBlock$1$2(reportViewModel, null);
            object = d.f((b)object, (Function3)object3);
            reportViewModel = this.this$0;
            object3 = new ReportViewModel$unBlock$1$a(reportViewModel);
            this.label = n9;
            object = object.a((c)object3, this);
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

