/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.history;

import com.transsion.member.history.PointsHistoryViewModel;
import com.transsion.member.history.PointsHistoryViewModel$fetchHistory$1$a;
import com.transsion.member.history.PointsHistoryViewModel$fetchHistory$1$b;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lz.h;
import qz.a;
import sg.d;
import vm.a$a;

final class PointsHistoryViewModel$fetchHistory$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $page;
    int label;
    final /* synthetic */ PointsHistoryViewModel this$0;

    PointsHistoryViewModel$fetchHistory$1(PointsHistoryViewModel pointsHistoryViewModel, String string2, Continuation continuation) {
        this.this$0 = pointsHistoryViewModel;
        this.$page = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PointsHistoryViewModel pointsHistoryViewModel = this.this$0;
        String string2 = this.$page;
        object = new PointsHistoryViewModel$fetchHistory$1(pointsHistoryViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PointsHistoryViewModel$fetchHistory$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PointsHistoryViewModel$fetchHistory$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            Object object2 = PointsHistoryViewModel.c(this.this$0);
            Object object3 = this.$page;
            object = a$a.h((vm.a)object2, (String)object3, 0, null, 6, null);
            object2 = a.c();
            object = ((j)object).v((Scheduler)object2);
            object2 = PointsHistoryViewModel$fetchHistory$1$a.a;
            object = ((j)object).x((h)object2);
            object2 = d.a.c();
            object = ((j)object).f((n)object2);
            object3 = this.this$0;
            object2 = new PointsHistoryViewModel$fetchHistory$1$b((PointsHistoryViewModel)object3);
            ((j)object).subscribe((o)object2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

