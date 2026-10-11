/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsnet.downloader.manager.DownloadEsHelper;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;

final class UGCLocalVideoDetailViewModel$getPlayList$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $resourceId;
    private /* synthetic */ Object L$0;
    int label;

    UGCLocalVideoDetailViewModel$getPlayList$1$1(String string2, Continuation continuation) {
        this.$resourceId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$resourceId;
        UGCLocalVideoDetailViewModel$getPlayList$1$1 uGCLocalVideoDetailViewModel$getPlayList$1$1 = new UGCLocalVideoDetailViewModel$getPlayList$1$1(string2, continuation);
        uGCLocalVideoDetailViewModel$getPlayList$1$1.L$0 = object;
        return uGCLocalVideoDetailViewModel$getPlayList$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (UGCLocalVideoDetailViewModel$getPlayList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCLocalVideoDetailViewModel$getPlayList$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block5: {
            Object object2;
            int n8;
            int n9;
            Object object3;
            block6: {
                block2: {
                    block3: {
                        block4: {
                            object3 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n9 = 2;
                            n8 = 1;
                            if (n10 == 0) break block2;
                            if (n10 == n8) break block3;
                            if (n10 != n9) break block4;
                            ResultKt.b(object);
                            break block5;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object2 = (c)this.L$0;
                    ResultKt.b(object);
                    break block6;
                }
                ResultKt.b(object);
                object2 = object = this.L$0;
                object2 = (c)object;
                object = DownloadEsHelper.m.a();
                String string2 = this.$resourceId;
                this.L$0 = object2;
                this.label = n8;
                object = ((DownloadEsHelper)object).Q(string2, this);
                if (object == object3) {
                    return object3;
                }
            }
            object = (List)object;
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

