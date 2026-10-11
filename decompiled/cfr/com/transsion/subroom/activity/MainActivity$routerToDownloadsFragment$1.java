/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import com.transsion.subroom.activity.MainActivity;
import com.transsion.subroom.activity.MainActivity$routerToDownloadsFragment$1$1;
import com.transsion.subroom.activity.MainActivity$routerToDownloadsFragment$1$2;
import com.transsion.subroom.activity.MainActivity$routerToDownloadsFragment$1$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class MainActivity$routerToDownloadsFragment$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ MainActivity this$0;

    MainActivity$routerToDownloadsFragment$1(MainActivity mainActivity, Continuation continuation) {
        this.this$0 = mainActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MainActivity mainActivity = this.this$0;
        object = new MainActivity$routerToDownloadsFragment$1(mainActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MainActivity$routerToDownloadsFragment$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MainActivity$routerToDownloadsFragment$1)object).invokeSuspend(object2);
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
            n8 = 0;
            object = new MainActivity$routerToDownloadsFragment$1$1(null);
            object = d.s((Function2)object);
            Object object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new MainActivity$routerToDownloadsFragment$1$2(null);
            object = d.f((b)object, (Function3)object3);
            object3 = this.this$0;
            MainActivity$routerToDownloadsFragment$1$a mainActivity$routerToDownloadsFragment$1$a = new MainActivity$routerToDownloadsFragment$1$a((MainActivity)object3);
            this.label = n9;
            object = object.a(mainActivity$routerToDownloadsFragment$1$a, this);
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

