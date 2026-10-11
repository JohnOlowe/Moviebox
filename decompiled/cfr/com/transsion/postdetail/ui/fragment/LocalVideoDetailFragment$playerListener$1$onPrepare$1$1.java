/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.layer.a;
import com.transsion.postdetail.layer.listener.LayerFlag;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class LocalVideoDetailFragment$playerListener$1$onPrepare$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ LocalVideoDetailFragment this$0;

    LocalVideoDetailFragment$playerListener$1$onPrepare$1$1(LocalVideoDetailFragment localVideoDetailFragment, Continuation continuation) {
        this.this$0 = localVideoDetailFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LocalVideoDetailFragment localVideoDetailFragment = this.this$0;
        object = new LocalVideoDetailFragment$playerListener$1$onPrepare$1$1(localVideoDetailFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalVideoDetailFragment$playerListener$1$onPrepare$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalVideoDetailFragment$playerListener$1$onPrepare$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = LocalVideoDetailFragment.U0(this.this$0);
            Object object2 = LayerFlag.INIT_PLAY;
            Object[] objectArray = new Object[]{};
            ((a)object).g((LayerFlag)((Object)object2), objectArray);
            object = this.this$0;
            object2 = LocalVideoDetailFragment.Q0((LocalVideoDetailFragment)object);
            LocalVideoDetailFragment.s1((LocalVideoDetailFragment)object, (DownloadBean)object2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

