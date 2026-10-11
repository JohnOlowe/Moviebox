/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$getVideoDetail$1$1$detailDeferred$1;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$getVideoDetail$1$1$playInfoDeferred$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

final class UGCVideoDetailViewModel$getVideoDetail$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ String $ugcVideoId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UGCVideoDetailViewModel this$0;

    UGCVideoDetailViewModel$getVideoDetail$1$1(UGCVideoDetailViewModel uGCVideoDetailViewModel, String string2, String string3, Continuation continuation) {
        this.this$0 = uGCVideoDetailViewModel;
        this.$ugcVideoId = string2;
        this.$collectionId = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCVideoDetailViewModel uGCVideoDetailViewModel = this.this$0;
        String string2 = this.$ugcVideoId;
        String string3 = this.$collectionId;
        UGCVideoDetailViewModel$getVideoDetail$1$1 uGCVideoDetailViewModel$getVideoDetail$1$1 = new UGCVideoDetailViewModel$getVideoDetail$1$1(uGCVideoDetailViewModel, string2, string3, continuation);
        uGCVideoDetailViewModel$getVideoDetail$1$1.L$0 = object;
        return uGCVideoDetailViewModel$getVideoDetail$1$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCVideoDetailViewModel$getVideoDetail$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCVideoDetailViewModel$getVideoDetail$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        int n9;
        Object object2;
        String string2;
        Object object3;
        Object object4;
        int n10;
        int n11;
        Object object5;
        block8: {
            block9: {
                block5: {
                    block6: {
                        block7: {
                            object5 = IntrinsicsKt.f();
                            int n12 = this.label;
                            n11 = 2;
                            n10 = 1;
                            if (n12 == 0) break block5;
                            if (n12 == n10) break block6;
                            if (n12 != n11) break block7;
                            object5 = (UGCVideo)this.L$0;
                            ResultKt.b(object);
                            break block8;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object4 = (r0)this.L$0;
                    ResultKt.b(object);
                    break block9;
                }
                ResultKt.b(object);
                object = (n0)this.L$0;
                object3 = y0.b();
                object4 = this.this$0;
                Object object6 = this.$ugcVideoId;
                string2 = this.$collectionId;
                object2 = new UGCVideoDetailViewModel$getVideoDetail$1$1$detailDeferred$1((UGCVideoDetailViewModel)object4, (String)object6, string2, null);
                n9 = 2;
                n8 = 0;
                object6 = object;
                object4 = i.b((n0)object, (CoroutineContext)object3, null, (Function2)object2, n9, null);
                object3 = y0.b();
                object6 = this.this$0;
                string2 = this.$ugcVideoId;
                object2 = new UGCVideoDetailViewModel$getVideoDetail$1$1$playInfoDeferred$1((UGCVideoDetailViewModel)object6, string2, null);
                string2 = null;
                object6 = object;
                this.L$0 = object = i.b((n0)object, (CoroutineContext)object3, null, (Function2)object2, n9, null);
                this.label = n10;
                object4 = object4.i(this);
                if (object4 == object5) {
                    return object5;
                }
                Object object7 = object4;
                object4 = object;
                object = object7;
            }
            this.L$0 = object = (UGCVideo)object;
            this.label = n11;
            object4 = object4.i(this);
            if (object4 == object5) {
                return object5;
            }
            object5 = object;
            object = object4;
        }
        object = (UGCVideoPlayInfo)object;
        UGCVideoDetailViewModel.j(this.this$0).q(object5);
        object4 = UGCVideoDetailViewModel.l(this.this$0);
        ((b0)object4).q(object);
        if (object5 != null && (object = ((UGCVideo)object5).getBelongToCollection()) != null && ((object4 = (String)((UGCVideoDetailViewModel)(object5 = this.this$0)).B().f()) != null || (object4 = ((UGCVideoBelongToCollection)object).getCollectionId()) != null)) {
            int n13 = (object = ((UGCVideoBelongToCollection)object).getPosition()) != null ? (Integer)object : n10;
            boolean bl = UGCVideoDetailViewModel.t((UGCVideoDetailViewModel)object5, (String)object4, n13 = Math.max(n13 + -4, n10), n11 = n13 + 7);
            if (bl) {
                ((UGCVideoDetailViewModel)object5).X((String)object4, n13, n11, n10 != 0);
            } else {
                object3 = a.a;
                object5 = new StringBuilder();
                String string3 = "Skip duplicate playList request: collectionId=";
                ((StringBuilder)object5).append(string3);
                ((StringBuilder)object5).append((String)object4);
                object4 = ", start=";
                ((StringBuilder)object5).append((String)object4);
                ((StringBuilder)object5).append(n13);
                object = ", end=";
                ((StringBuilder)object5).append((String)object);
                ((StringBuilder)object5).append(n11);
                object2 = ((StringBuilder)object5).toString();
                n8 = 4;
                string2 = "UGCVideoDetailViewModel";
                n9 = 0;
                a$a.f((a$a)object3, string2, (String)object2, false, n8, null);
            }
        }
        return Unit.a;
    }
}

