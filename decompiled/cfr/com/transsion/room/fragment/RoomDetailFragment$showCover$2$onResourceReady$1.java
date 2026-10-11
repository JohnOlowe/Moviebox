/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.graphics.Bitmap;
import com.transsion.room.fragment.RoomDetailFragment;
import com.transsion.room.fragment.RoomDetailFragment$showCover$2$onResourceReady$1$1;
import com.transsion.room.fragment.RoomDetailFragment$showCover$2$onResourceReady$1$3;
import com.transsion.room.fragment.RoomDetailFragment$showCover$2$onResourceReady$1$a;
import com.transsion.room.fragment.RoomDetailFragment$showCover$2$onResourceReady$1$invokeSuspend$$inlined$map$1;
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

final class RoomDetailFragment$showCover$2$onResourceReady$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Bitmap $resource;
    int label;
    final /* synthetic */ RoomDetailFragment this$0;

    RoomDetailFragment$showCover$2$onResourceReady$1(Bitmap bitmap2, RoomDetailFragment roomDetailFragment, Continuation continuation) {
        this.$resource = bitmap2;
        this.this$0 = roomDetailFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Bitmap bitmap2 = this.$resource;
        RoomDetailFragment roomDetailFragment = this.this$0;
        object = new RoomDetailFragment$showCover$2$onResourceReady$1(bitmap2, roomDetailFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RoomDetailFragment$showCover$2$onResourceReady$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RoomDetailFragment$showCover$2$onResourceReady$1)object).invokeSuspend(object2);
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
            Object object3 = this.$resource;
            object = new RoomDetailFragment$showCover$2$onResourceReady$1$1((Bitmap)object3, null);
            object = d.s((Function2)object);
            object3 = new RoomDetailFragment$showCover$2$onResourceReady$1$invokeSuspend$$inlined$map$1((b)object);
            object = y0.a();
            object = d.u((b)object3, (CoroutineContext)object);
            object3 = new RoomDetailFragment$showCover$2$onResourceReady$1$3(null);
            object = d.f((b)object, (Function3)object3);
            RoomDetailFragment roomDetailFragment = this.this$0;
            Bitmap bitmap2 = this.$resource;
            object3 = new RoomDetailFragment$showCover$2$onResourceReady$1$a(roomDetailFragment, bitmap2);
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

