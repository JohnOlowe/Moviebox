/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$detailDeferred$1;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$playInfoDeferred$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.y0;

final class UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ String $ugcVideoId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String string2, String string3, Continuation continuation) {
        this.this$0 = uGCImmVideoDetailViewModel;
        this.$ugcVideoId = string2;
        this.$collectionId = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
        String string2 = this.$ugcVideoId;
        String string3 = this.$collectionId;
        UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1 uGCImmVideoDetailViewModel$getFirstVideoDetail$1$1 = new UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1(uGCImmVideoDetailViewModel, string2, string3, continuation);
        uGCImmVideoDetailViewModel$getFirstVideoDetail$1$1.L$0 = object;
        return uGCImmVideoDetailViewModel$getFirstVideoDetail$1$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block7: {
            Object object2;
            int n8;
            Object object3;
            block8: {
                Object object4;
                int n9;
                block9: {
                    int n10;
                    block3: {
                        block4: {
                            block5: {
                                block6: {
                                    object3 = IntrinsicsKt.f();
                                    int n11 = this.label;
                                    n8 = 3;
                                    n9 = 2;
                                    n10 = 1;
                                    if (n11 == 0) break block3;
                                    if (n11 == n10) break block4;
                                    if (n11 == n9) break block5;
                                    if (n11 != n8) break block6;
                                    ResultKt.b(object);
                                    break block7;
                                }
                                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw object;
                            }
                            object2 = (UGCVideo)this.L$0;
                            ResultKt.b(object);
                            break block8;
                        }
                        object2 = (r0)this.L$0;
                        ResultKt.b(object);
                        break block9;
                    }
                    ResultKt.b(object);
                    object = (n0)this.L$0;
                    i0 i02 = y0.b();
                    object2 = this.this$0;
                    Object object5 = this.$ugcVideoId;
                    String string2 = this.$collectionId;
                    SuspendLambda suspendLambda = new UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$detailDeferred$1((UGCImmVideoDetailViewModel)object2, (String)object5, string2, null);
                    int n12 = 2;
                    object5 = object;
                    object2 = i.b((n0)object, i02, null, suspendLambda, n12, null);
                    i02 = y0.b();
                    object5 = this.this$0;
                    string2 = this.$ugcVideoId;
                    suspendLambda = new UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1$playInfoDeferred$1((UGCImmVideoDetailViewModel)object5, string2, null);
                    string2 = null;
                    object5 = object;
                    this.L$0 = object = i.b((n0)object, i02, null, suspendLambda, n12, null);
                    this.label = n10;
                    object2 = object2.i(this);
                    if (object2 == object3) {
                        return object3;
                    }
                    object4 = object2;
                    object2 = object;
                    object = object4;
                }
                this.L$0 = object = (UGCVideo)object;
                this.label = n9;
                object2 = object2.i(this);
                if (object2 == object3) {
                    return object3;
                }
                object4 = object2;
                object2 = object;
                object = object4;
            }
            object = (UGCVideoPlayInfo)object;
            UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
            this.L$0 = null;
            this.label = n8;
            object = UGCImmVideoDetailViewModel.z0(uGCImmVideoDetailViewModel, (UGCVideo)object2, (UGCVideoPlayInfo)object, this);
            if (object == object3) {
                return object3;
            }
        }
        return Unit.a;
    }
}

