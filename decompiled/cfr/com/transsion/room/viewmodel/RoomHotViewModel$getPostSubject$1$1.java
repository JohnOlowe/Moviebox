/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.room.viewmodel.RoomHotViewModel;
import eq.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;

final class RoomHotViewModel$getPostSubject$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    final /* synthetic */ String $sortType;
    final /* synthetic */ String $subjectId;
    final /* synthetic */ boolean $with;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RoomHotViewModel this$0;

    RoomHotViewModel$getPostSubject$1$1(RoomHotViewModel roomHotViewModel, String string2, String string3, int n8, String string4, boolean bl, Continuation continuation) {
        this.this$0 = roomHotViewModel;
        this.$subjectId = string2;
        this.$page = string3;
        this.$perPage = n8;
        this.$sortType = string4;
        this.$with = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomHotViewModel roomHotViewModel = this.this$0;
        String string2 = this.$subjectId;
        String string3 = this.$page;
        int n8 = this.$perPage;
        String string4 = this.$sortType;
        boolean bl = this.$with;
        RoomHotViewModel$getPostSubject$1$1 roomHotViewModel$getPostSubject$1$1 = new RoomHotViewModel$getPostSubject$1$1(roomHotViewModel, string2, string3, n8, string4, bl, continuation);
        roomHotViewModel$getPostSubject$1$1.L$0 = object;
        return roomHotViewModel$getPostSubject$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (RoomHotViewModel$getPostSubject$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomHotViewModel$getPostSubject$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block6: {
            Object object2;
            int n8;
            int n9;
            Object object3;
            block7: {
                block3: {
                    block4: {
                        block5: {
                            object3 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n9 = 2;
                            n8 = 1;
                            if (n10 == 0) break block3;
                            if (n10 == n8) break block4;
                            if (n10 != n9) break block5;
                            ResultKt.b(object);
                            break block6;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object2 = (c)this.L$0;
                    ResultKt.b(object);
                    break block7;
                }
                ResultKt.b(object);
                object2 = object = this.L$0;
                object2 = (c)object;
                a a9 = RoomHotViewModel.U(this.this$0);
                String string2 = vg.a.a.a();
                object = this.$subjectId;
                if (object == null) {
                    object = "";
                }
                String string3 = this.$page;
                int n11 = this.$perPage;
                String string4 = this.$sortType;
                boolean bl = this.$with;
                this.L$0 = object2;
                this.label = n8;
                if ((object = a9.j(string2, (String)object, string3, n11, string4, bl, this)) == object3) {
                    return object3;
                }
            }
            object = ((BaseDto)object).getData();
            n8 = 0;
            this.L$0 = null;
            this.label = n9;
            object = object2.emit(object, this);
            if (object == object3) {
                return object3;
            }
        }
        return Unit.a;
    }
}

