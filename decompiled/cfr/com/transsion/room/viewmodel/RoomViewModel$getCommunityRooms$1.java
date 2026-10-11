/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import android.content.Context;
import com.transsion.room.viewmodel.RoomViewModel;
import com.transsion.room.viewmodel.RoomViewModel$getCommunityRooms$1$1;
import com.transsion.room.viewmodel.RoomViewModel$getCommunityRooms$1$2;
import com.transsion.room.viewmodel.RoomViewModel$getCommunityRooms$1$4;
import com.transsion.room.viewmodel.RoomViewModel$getCommunityRooms$1$5;
import com.transsion.room.viewmodel.RoomViewModel$getCommunityRooms$1$a;
import com.transsion.room.viewmodel.RoomViewModel$getCommunityRooms$1$b;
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

final class RoomViewModel$getCommunityRooms$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    int label;
    final /* synthetic */ RoomViewModel this$0;

    RoomViewModel$getCommunityRooms$1(RoomViewModel roomViewModel, Context context, String string2, int n8, Continuation continuation) {
        this.this$0 = roomViewModel;
        this.$context = context;
        this.$page = string2;
        this.$perPage = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomViewModel roomViewModel = this.this$0;
        Context context = this.$context;
        String string2 = this.$page;
        int n8 = this.$perPage;
        object = new RoomViewModel$getCommunityRooms$1(roomViewModel, context, string2, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomViewModel$getCommunityRooms$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomViewModel$getCommunityRooms$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block5: {
            Object object2;
            Object object3;
            int n8;
            int n9;
            Object object4;
            block6: {
                block2: {
                    block3: {
                        block4: {
                            object4 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n9 = 2;
                            n8 = 1;
                            if (n10 == 0) break block2;
                            if (n10 == n8) break block3;
                            if (n10 != n9) break block4;
                            ResultKt.b(object);
                            break block5;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block6;
                }
                ResultKt.b(object);
                object3 = this.this$0;
                object2 = this.$context;
                object = new RoomViewModel$getCommunityRooms$1$1((RoomViewModel)object3, (Context)object2, null);
                object = d.s((Function2)object);
                object3 = y0.b();
                object = d.u((b)object, (CoroutineContext)object3);
                object3 = new RoomViewModel$getCommunityRooms$1$2(null);
                object = d.f((b)object, (Function3)object3);
                object2 = this.this$0;
                object3 = new RoomViewModel$getCommunityRooms$1$a((RoomViewModel)object2);
                this.label = n8;
                object = object.a((c)object3, this);
                if (object == object4) {
                    return object4;
                }
            }
            object3 = this.$page;
            n8 = this.$perPage;
            object2 = this.this$0;
            object = new RoomViewModel$getCommunityRooms$1$4((String)object3, n8, (RoomViewModel)object2, null);
            object = d.s((Function2)object);
            object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new RoomViewModel$getCommunityRooms$1$5(null);
            object = d.f((b)object, (Function3)object3);
            RoomViewModel roomViewModel = this.this$0;
            object3 = new RoomViewModel$getCommunityRooms$1$b(roomViewModel);
            this.label = n9;
            object = object.a((c)object3, this);
            if (object == object4) {
                return object4;
            }
        }
        return Unit.a;
    }
}

