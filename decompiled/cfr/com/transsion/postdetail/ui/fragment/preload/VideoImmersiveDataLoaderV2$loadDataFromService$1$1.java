/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment.preload;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.ui.fragment.preload.VideoImmersiveDataLoaderV2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import vg.a;
import xo.b;

final class VideoImmersiveDataLoaderV2$loadDataFromService$1$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VideoImmersiveDataLoaderV2 this$0;

    VideoImmersiveDataLoaderV2$loadDataFromService$1$1(VideoImmersiveDataLoaderV2 videoImmersiveDataLoaderV2, Continuation continuation) {
        this.this$0 = videoImmersiveDataLoaderV2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        VideoImmersiveDataLoaderV2 videoImmersiveDataLoaderV2 = this.this$0;
        VideoImmersiveDataLoaderV2$loadDataFromService$1$1 videoImmersiveDataLoaderV2$loadDataFromService$1$1 = new VideoImmersiveDataLoaderV2$loadDataFromService$1$1(videoImmersiveDataLoaderV2, continuation);
        videoImmersiveDataLoaderV2$loadDataFromService$1$1.L$0 = object;
        return videoImmersiveDataLoaderV2$loadDataFromService$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (VideoImmersiveDataLoaderV2$loadDataFromService$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VideoImmersiveDataLoaderV2$loadDataFromService$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            b b9;
            Object object2;
            int n8;
            int n9;
            int n10;
            Object object3;
            block9: {
                block6: {
                    block7: {
                        object3 = IntrinsicsKt.f();
                        int n11 = this.label;
                        n10 = 3;
                        n9 = 2;
                        n8 = 1;
                        if (n11 == 0) break block6;
                        if (n11 == n8) break block7;
                        if (n11 != n9 && n11 != n10) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        ResultKt.b(object);
                        break block8;
                    }
                    object2 = (c)this.L$0;
                    ResultKt.b(object);
                    break block9;
                }
                ResultKt.b(object);
                object2 = object = this.L$0;
                object2 = (c)object;
                b9 = VideoImmersiveDataLoaderV2.l(this.this$0);
                String string2 = a.a.a();
                String string3 = this.this$0.p();
                String string4 = this.this$0.m();
                int n12 = this.this$0.o();
                String string5 = this.this$0.n();
                this.L$0 = object2;
                this.label = n8;
                object = b9.f(string2, string3, string4, n12, string5, this);
                if (object == object3) {
                    return object3;
                }
            }
            object = (BaseDto)object;
            String string6 = ((BaseDto)object).getCode();
            n8 = Intrinsics.c(string6, "0") ? 1 : 0;
            b9 = null;
            if (n8 == 0) {
                this.L$0 = null;
                this.label = n9;
                object = object2.emit(null, this);
                if (object == object3) {
                    return object3;
                }
            } else {
                object = ((BaseDto)object).getData();
                this.L$0 = null;
                this.label = n10;
                if ((object = object2.emit(object, this)) == object3) {
                    return object3;
                }
            }
        }
        return Unit.a;
    }
}

