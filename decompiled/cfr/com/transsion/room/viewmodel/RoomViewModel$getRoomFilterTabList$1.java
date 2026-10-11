/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import com.transsion.room.viewmodel.RoomViewModel;
import com.transsion.room.viewmodel.RoomViewModel$getRoomFilterTabList$1$1;
import com.transsion.room.viewmodel.RoomViewModel$getRoomFilterTabList$1$2;
import com.transsion.room.viewmodel.RoomViewModel$getRoomFilterTabList$1$a;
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

final class RoomViewModel$getRoomFilterTabList$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ RoomViewModel this$0;

    RoomViewModel$getRoomFilterTabList$1(RoomViewModel roomViewModel, Continuation continuation) {
        this.this$0 = roomViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomViewModel roomViewModel = this.this$0;
        object = new RoomViewModel$getRoomFilterTabList$1(roomViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomViewModel$getRoomFilterTabList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomViewModel$getRoomFilterTabList$1)object).invokeSuspend(object2);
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
            Object object3 = this.this$0;
            object = new RoomViewModel$getRoomFilterTabList$1$1((RoomViewModel)object3, null);
            object = d.s((Function2)object);
            object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new RoomViewModel$getRoomFilterTabList$1$2(null);
            object = d.f((b)object, (Function3)object3);
            RoomViewModel roomViewModel = this.this$0;
            object3 = new RoomViewModel$getRoomFilterTabList$1$a(roomViewModel);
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

