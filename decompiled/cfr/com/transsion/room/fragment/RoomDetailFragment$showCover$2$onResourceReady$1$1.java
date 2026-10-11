/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.graphics.Bitmap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;

final class RoomDetailFragment$showCover$2$onResourceReady$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Bitmap $resource;
    private /* synthetic */ Object L$0;
    int label;

    RoomDetailFragment$showCover$2$onResourceReady$1$1(Bitmap bitmap2, Continuation continuation) {
        this.$resource = bitmap2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Bitmap bitmap2 = this.$resource;
        RoomDetailFragment$showCover$2$onResourceReady$1$1 roomDetailFragment$showCover$2$onResourceReady$1$1 = new RoomDetailFragment$showCover$2$onResourceReady$1$1(bitmap2, continuation);
        roomDetailFragment$showCover$2$onResourceReady$1$1.L$0 = object;
        return roomDetailFragment$showCover$2$onResourceReady$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (RoomDetailFragment$showCover$2$onResourceReady$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomDetailFragment$showCover$2$onResourceReady$1$1)object).invokeSuspend(object2);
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
            object = (c)this.L$0;
            Bitmap bitmap2 = this.$resource;
            this.label = n9;
            object = object.emit(bitmap2, this);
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

