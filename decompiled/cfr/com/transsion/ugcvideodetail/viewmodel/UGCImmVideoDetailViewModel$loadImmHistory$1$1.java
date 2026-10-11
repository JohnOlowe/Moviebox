/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;

final class UGCImmVideoDetailViewModel$loadImmHistory$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $ugcVideoId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    UGCImmVideoDetailViewModel$loadImmHistory$1$1(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String string2, Continuation continuation) {
        this.this$0 = uGCImmVideoDetailViewModel;
        this.$ugcVideoId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
        String string2 = this.$ugcVideoId;
        UGCImmVideoDetailViewModel$loadImmHistory$1$1 uGCImmVideoDetailViewModel$loadImmHistory$1$1 = new UGCImmVideoDetailViewModel$loadImmHistory$1$1(uGCImmVideoDetailViewModel, string2, continuation);
        uGCImmVideoDetailViewModel$loadImmHistory$1$1.L$0 = object;
        return uGCImmVideoDetailViewModel$loadImmHistory$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (UGCImmVideoDetailViewModel$loadImmHistory$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoDetailViewModel$loadImmHistory$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        int n8;
        Object object3;
        block13: {
            int n9;
            Object object4;
            block14: {
                object3 = IntrinsicsKt.f();
                int n10 = this.label;
                n8 = 0;
                switch (n10) {
                    default: {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    case 4: 
                    case 5: {
                        object3 = (c)this.L$0;
                    }
                    case 6: 
                    case 7: {
                        ResultKt.b(object);
                        return Unit.a;
                    }
                    case 3: {
                        object2 = (c)this.L$0;
                        ResultKt.b(object);
                        break block13;
                    }
                    case 2: {
                        object2 = (c)this.L$0;
                        ResultKt.b(object);
                        break block14;
                    }
                    case 1: {
                        object2 = (c)this.L$0;
                        ResultKt.b(object);
                        break;
                    }
                    case 0: {
                        ResultKt.b(object);
                        object2 = object = this.L$0;
                        object2 = (c)object;
                        object = this.this$0.K();
                        object4 = this.$ugcVideoId;
                        this.L$0 = object2;
                        this.label = n9 = 1;
                        object = object.r((String)object4, this);
                        if (object != object3) break;
                        return object3;
                    }
                }
                object = (UGCVideoDetailPlayBean)object;
                if (object != null) {
                    this.L$0 = null;
                    this.label = n8 = 7;
                    if ((object = object2.emit(object, this)) != object3) return Unit.a;
                    return object3;
                }
                object = this.this$0.z();
                object4 = this.$ugcVideoId;
                this.L$0 = object2;
                this.label = n9 = 2;
                if ((object = object.c((String)object4, this)) == object3) {
                    return object3;
                }
            }
            object = (String)object;
            if (object == null) {
                int n11;
                this.L$0 = null;
                this.label = n11 = 6;
                object = object2.emit(null, this);
                if (object != object3) return Unit.a;
                return object3;
            }
            object4 = this.this$0.K();
            this.L$0 = object2;
            this.label = n9 = 3;
            if ((object = object4.c((String)object, this)) == object3) {
                return object3;
            }
        }
        object = (UGCVideoDetailPlayBean)object;
        if (object == null) {
            int n12;
            this.L$0 = object2;
            this.label = n12 = 4;
            object = object2.emit(null, this);
            if (object != object3) return Unit.a;
            return object3;
        }
        this.L$0 = object2;
        this.label = n8 = 5;
        if ((object = object2.emit(object, this)) != object3) return Unit.a;
        return object3;
    }
}

