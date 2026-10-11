/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.room.viewmodel.RoomViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;
import vg.a;

final class RoomViewModel$getRoomFilterTabList$1$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RoomViewModel this$0;

    RoomViewModel$getRoomFilterTabList$1$1(RoomViewModel roomViewModel, Continuation continuation) {
        this.this$0 = roomViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomViewModel roomViewModel = this.this$0;
        RoomViewModel$getRoomFilterTabList$1$1 roomViewModel$getRoomFilterTabList$1$1 = new RoomViewModel$getRoomFilterTabList$1$1(roomViewModel, continuation);
        roomViewModel$getRoomFilterTabList$1$1.L$0 = object;
        return roomViewModel$getRoomFilterTabList$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (RoomViewModel$getRoomFilterTabList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomViewModel$getRoomFilterTabList$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            Object object2;
            Object object3;
            int n8;
            int n9;
            int n10;
            Object object4;
            block9: {
                block6: {
                    block7: {
                        object4 = IntrinsicsKt.f();
                        int n11 = this.label;
                        n10 = 3;
                        n9 = 2;
                        n8 = 1;
                        if (n11 == 0) break block6;
                        if (n11 == n8) break block7;
                        if (n11 != n9 && n11 != n10) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        ResultKt.b(object);
                        break block8;
                    }
                    object3 = (c)this.L$0;
                    ResultKt.b(object);
                    break block9;
                }
                ResultKt.b(object);
                object3 = object = this.L$0;
                object3 = (c)object;
                object = RequestBody.Companion;
                object2 = MediaType.Companion.parse("application/json");
                object = ((RequestBody$Companion)object).create("{}", (MediaType)object2);
                object2 = RoomViewModel.o(this.this$0);
                String string2 = a.a.a();
                this.L$0 = object3;
                this.label = n8;
                object = object2.a(string2, (RequestBody)object, this);
                if (object == object4) {
                    return object4;
                }
            }
            object = (BaseDto)object;
            String string3 = ((BaseDto)object).getCode();
            n8 = Intrinsics.c(string3, "0") ? 1 : 0;
            object2 = null;
            if (n8 == 0) {
                this.L$0 = null;
                this.label = n9;
                object = object3.emit(null, this);
                if (object == object4) {
                    return object4;
                }
            } else {
                object = ((BaseDto)object).getData();
                this.L$0 = null;
                this.label = n10;
                if ((object = object3.emit(object, this)) == object4) {
                    return object4;
                }
            }
        }
        return Unit.a;
    }
}

