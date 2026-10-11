/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.viewmodel;

import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetail.viewmodel.HotViewModel;
import com.transsion.room.api.bean.RoomRequestEntity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import okhttp3.MediaType;
import okhttp3.MediaType$Companion;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;
import vg.a;

final class HotViewModel$getRecommendRooms$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $page;
    final /* synthetic */ int $perPage;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HotViewModel this$0;

    HotViewModel$getRecommendRooms$1$1(HotViewModel hotViewModel, String string2, int n8, Continuation continuation) {
        this.this$0 = hotViewModel;
        this.$page = string2;
        this.$perPage = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        HotViewModel hotViewModel = this.this$0;
        String string2 = this.$page;
        int n8 = this.$perPage;
        HotViewModel$getRecommendRooms$1$1 hotViewModel$getRecommendRooms$1$1 = new HotViewModel$getRecommendRooms$1$1(hotViewModel, string2, n8, continuation);
        hotViewModel$getRecommendRooms$1$1.L$0 = object;
        return hotViewModel$getRecommendRooms$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (HotViewModel$getRecommendRooms$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HotViewModel$getRecommendRooms$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        HotViewModel$getRecommendRooms$1$1 hotViewModel$getRecommendRooms$1$1 = this;
        Object object6 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 4;
        int n10 = 3;
        int n11 = 2;
        int n12 = 1;
        if (n8 != 0) {
            if (n8 == n12) {
                ResultKt.b(object);
                return Unit.a;
            }
            if (n8 != n11) {
                if (n8 != n10 && n8 != n9) {
                    object6 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object6;
                }
                ResultKt.b(object);
                return Unit.a;
            }
            object5 = (c)this.L$0;
            ResultKt.b(object);
            object4 = object;
        } else {
            RoomRequestEntity roomRequestEntity;
            ResultKt.b(object);
            object5 = (c)this.L$0;
            object3 = this.this$0.f0();
            if (object3 == null) {
                this.label = n12;
                if ((object5 = object5.emit(null, this)) != object6) return Unit.a;
                return object6;
            }
            object2 = RequestBody.Companion;
            Object object7 = this.$page;
            int n13 = this.$perPage;
            String string2 = this.this$0.f0();
            int n14 = 24;
            object3 = roomRequestEntity;
            roomRequestEntity = new RoomRequestEntity((String)object7, n13, 0, null, null, string2, n14, null);
            object3 = o.j(roomRequestEntity);
            Intrinsics.g(object3, "toJson(...)");
            object7 = MediaType.Companion;
            String string3 = "application/json";
            object7 = ((MediaType$Companion)object7).parse(string3);
            object2 = ((RequestBody$Companion)object2).create((String)object3, (MediaType)object7);
            object3 = HotViewModel.V(this.this$0);
            object7 = a.a.a();
            this.L$0 = object5;
            this.label = n11;
            object4 = object3.b((String)object7, (RequestBody)object2, this);
            if (object4 == object6) {
                return object6;
            }
        }
        object4 = (BaseDto)object4;
        object2 = ((BaseDto)object4).getCode();
        object3 = "0";
        n12 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n12 == 0) {
            hotViewModel$getRecommendRooms$1$1.L$0 = null;
            hotViewModel$getRecommendRooms$1$1.label = n10;
            if ((object5 = object5.emit(null, hotViewModel$getRecommendRooms$1$1)) != object6) return Unit.a;
            return object6;
        }
        Object object8 = ((BaseDto)object4).getData();
        hotViewModel$getRecommendRooms$1$1.L$0 = null;
        hotViewModel$getRecommendRooms$1$1.label = n9;
        if ((object5 = object5.emit(object8, hotViewModel$getRecommendRooms$1$1)) != object6) return Unit.a;
        return object6;
    }
}

