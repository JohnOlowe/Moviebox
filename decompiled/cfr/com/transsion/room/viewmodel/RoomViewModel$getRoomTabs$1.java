/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.room.viewmodel.RoomViewModel;
import com.transsion.room.viewmodel.RoomViewModel$getRoomTabs$1$1;
import com.transsion.room.viewmodel.RoomViewModel$getRoomTabs$1$2;
import com.transsion.room.viewmodel.RoomViewModel$getRoomTabs$1$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

final class RoomViewModel$getRoomTabs$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ RoomViewModel this$0;

    RoomViewModel$getRoomTabs$1(RoomViewModel roomViewModel, Continuation continuation) {
        this.this$0 = roomViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomViewModel roomViewModel = this.this$0;
        object = new RoomViewModel$getRoomTabs$1(roomViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomViewModel$getRoomTabs$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomViewModel$getRoomTabs$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = b.a.b();
        Object object3 = "k_room_tab_cache_version";
        Object object4 = "2493811379";
        object = ((MMKV)object).getString((String)object3, (String)object4);
        if (object != null) {
            object4 = object;
        }
        Object object5 = a.a;
        object = new StringBuilder();
        ((StringBuilder)object).append("getRoomTabs savedVersion\uff1a");
        ((StringBuilder)object).append((String)object4);
        String string2 = ((StringBuilder)object).toString();
        int n10 = 4;
        String string3 = "RoomViewModel";
        a$a.f((a$a)object5, string3, string2, false, n10, null);
        object3 = this.this$0;
        object = new RoomViewModel$getRoomTabs$1$1((RoomViewModel)object3, (String)object4, null);
        object = d.s((Function2)object);
        object3 = y0.b();
        object = d.u((kotlinx.coroutines.flow.b)object, (CoroutineContext)object3);
        object3 = new RoomViewModel$getRoomTabs$1$2(null);
        object = d.f((kotlinx.coroutines.flow.b)object, (Function3)object3);
        object5 = this.this$0;
        object3 = new RoomViewModel$getRoomTabs$1$a((RoomViewModel)object5, (String)object4);
        this.label = n9;
        object = object.a((c)object3, this);
        if (object != object2) return Unit.a;
        return object2;
    }
}

