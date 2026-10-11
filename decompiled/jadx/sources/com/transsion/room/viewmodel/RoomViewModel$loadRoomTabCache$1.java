package com.transsion.room.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.room.viewmodel.RoomViewModel$loadRoomTabCache$1", f = "RoomViewModel.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class RoomViewModel$loadRoomTabCache$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RoomViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RoomViewModel$loadRoomTabCache$1(RoomViewModel roomViewModel, Continuation<? super RoomViewModel$loadRoomTabCache$1> continuation) {
        super(2, continuation);
        this.this$0 = roomViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RoomViewModel$loadRoomTabCache$1 roomViewModel$loadRoomTabCache$1 = new RoomViewModel$loadRoomTabCache$1(this.this$0, continuation);
        roomViewModel$loadRoomTabCache$1.L$0 = obj;
        return roomViewModel$loadRoomTabCache$1;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(10:3|4|(10:6|(1:8)|12|13|14|15|16|17|19|20)|11|12|13|14|15|16|17) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x0037 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r0 = r3.label
            if (r0 != 0) goto L_0x0050
            kotlin.ResultKt.b(r4)
            java.lang.Object r4 = r3.L$0
            kotlinx.coroutines.n0 r4 = (kotlinx.coroutines.n0) r4
            com.transsion.room.viewmodel.RoomViewModel r4 = r3.this$0
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x0028 }
            com.transsion.baselib.report.launch.b r0 = com.transsion.baselib.report.launch.b.f1681a     // Catch:{ all -> 0x0028 }
            com.tencent.mmkv.MMKV r0 = r0.b()     // Catch:{ all -> 0x0028 }
            java.lang.String r1 = "k_room_tab_cache"
            r2 = 0
            java.lang.String r0 = r0.getString(r1, r2)     // Catch:{ all -> 0x0028 }
            if (r0 == 0) goto L_0x002a
            int r1 = r0.length()     // Catch:{ all -> 0x0028 }
            if (r1 != 0) goto L_0x002e
            goto L_0x002a
        L_0x0028:
            r4 = move-exception
            goto L_0x0044
        L_0x002a:
            java.lang.String r0 = r4.M()     // Catch:{ all -> 0x0028 }
        L_0x002e:
            java.lang.Class<com.transsion.moviedetailapi.bean.RoomTabBean> r1 = com.transsion.moviedetailapi.bean.RoomTabBean.class
            java.lang.Object r0 = com.blankj.utilcode.util.o.d(r0, r1)     // Catch:{ all -> 0x0037 }
            com.transsion.moviedetailapi.bean.RoomTabBean r0 = (com.transsion.moviedetailapi.bean.RoomTabBean) r0     // Catch:{ all -> 0x0037 }
            r2 = r0
        L_0x0037:
            androidx.lifecycle.b0 r4 = r4.f60692d     // Catch:{ all -> 0x0028 }
            r4.n(r2)     // Catch:{ all -> 0x0028 }
            kotlin.Unit r4 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0028 }
            kotlin.Result.m1constructorimpl(r4)     // Catch:{ all -> 0x0028 }
            goto L_0x004d
        L_0x0044:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            kotlin.Result.m1constructorimpl(r4)
        L_0x004d:
            kotlin.Unit r4 = kotlin.Unit.f74408a
            return r4
        L_0x0050:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.viewmodel.RoomViewModel$loadRoomTabCache$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((RoomViewModel$loadRoomTabCache$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
