/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.adapter;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.adapter.CommunityRoomsAdapter$RecommendRoomsItemVH;
import com.transsion.room.adapter.CommunityRoomsAdapter$convert$1$1$1;
import java.io.InputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class CommunityRoomsAdapter$convert$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ CommunityRoomsAdapter$RecommendRoomsItemVH $holder;
    final /* synthetic */ RoomItem $item;
    int label;

    CommunityRoomsAdapter$convert$1(RoomItem roomItem, CommunityRoomsAdapter$RecommendRoomsItemVH communityRoomsAdapter$RecommendRoomsItemVH, Continuation continuation) {
        this.$item = roomItem;
        this.$holder = communityRoomsAdapter$RecommendRoomsItemVH;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RoomItem roomItem = this.$item;
        CommunityRoomsAdapter$RecommendRoomsItemVH communityRoomsAdapter$RecommendRoomsItemVH = this.$holder;
        object = new CommunityRoomsAdapter$convert$1(roomItem, communityRoomsAdapter$RecommendRoomsItemVH, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (CommunityRoomsAdapter$convert$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((CommunityRoomsAdapter$convert$1)object).invokeSuspend(object2);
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
        object = this.$item.getAvatar();
        if (object == null) return Unit.a;
        CommunityRoomsAdapter$RecommendRoomsItemVH communityRoomsAdapter$RecommendRoomsItemVH = this.$holder;
        Object object3 = communityRoomsAdapter$RecommendRoomsItemVH.f().c.getContext();
        object = object3 != null && (object3 = ((Context)object3).getAssets()) != null ? ((AssetManager)object3).open((String)object) : null;
        object = BitmapFactory.decodeStream((InputStream)object);
        object3 = y0.c();
        CommunityRoomsAdapter$convert$1$1$1 communityRoomsAdapter$convert$1$1$1 = new CommunityRoomsAdapter$convert$1$1$1(communityRoomsAdapter$RecommendRoomsItemVH, (Bitmap)object, null);
        this.label = n9;
        object = i.g((CoroutineContext)object3, communityRoomsAdapter$convert$1$1$1, this);
        if (object != object2) return Unit.a;
        return object2;
    }
}

