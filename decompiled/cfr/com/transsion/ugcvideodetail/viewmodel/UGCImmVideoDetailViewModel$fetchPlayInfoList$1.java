/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$fetchPlayInfoList$1$1;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$fetchPlayInfoList$1$2;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$fetchPlayInfoList$1$a;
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

final class UGCImmVideoDetailViewModel$fetchPlayInfoList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isCollectionList;
    final /* synthetic */ boolean $isLoadDown;
    final /* synthetic */ Pager $pager;
    final /* synthetic */ int $startPosition;
    final /* synthetic */ UGCVideoList $videoData;
    int label;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    UGCImmVideoDetailViewModel$fetchPlayInfoList$1(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, UGCVideoList uGCVideoList, int n8, boolean bl, boolean bl2, Pager pager, Continuation continuation) {
        this.this$0 = uGCImmVideoDetailViewModel;
        this.$videoData = uGCVideoList;
        this.$startPosition = n8;
        this.$isCollectionList = bl;
        this.$isLoadDown = bl2;
        this.$pager = pager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
        UGCVideoList uGCVideoList = this.$videoData;
        int n8 = this.$startPosition;
        boolean bl = this.$isCollectionList;
        boolean bl2 = this.$isLoadDown;
        Pager pager = this.$pager;
        object = new UGCImmVideoDetailViewModel$fetchPlayInfoList$1(uGCImmVideoDetailViewModel, uGCVideoList, n8, bl, bl2, pager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCImmVideoDetailViewModel$fetchPlayInfoList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoDetailViewModel$fetchPlayInfoList$1)object).invokeSuspend(object2);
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
            Object object4 = this.$videoData;
            object = new UGCImmVideoDetailViewModel$fetchPlayInfoList$1$1((UGCImmVideoDetailViewModel)object3, (UGCVideoList)object4, null);
            object = d.s((Function2)object);
            object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new UGCImmVideoDetailViewModel$fetchPlayInfoList$1$2(null);
            object = d.f((b)object, (Function3)object3);
            UGCVideoList uGCVideoList = this.$videoData;
            int n10 = this.$startPosition;
            boolean bl = this.$isCollectionList;
            UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
            boolean bl2 = this.$isLoadDown;
            Pager pager = this.$pager;
            object4 = object3;
            object3 = new UGCImmVideoDetailViewModel$fetchPlayInfoList$1$a(uGCVideoList, n10, bl, uGCImmVideoDetailViewModel, bl2, pager);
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

