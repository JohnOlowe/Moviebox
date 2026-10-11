/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$localVideoPrepare$1$1;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$localVideoPrepare$1$2;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$localVideoPrepare$1$a;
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

final class LocalVideoDetailFragment$localVideoPrepare$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $path;
    int label;
    final /* synthetic */ LocalVideoDetailFragment this$0;

    LocalVideoDetailFragment$localVideoPrepare$1(String string2, LocalVideoDetailFragment localVideoDetailFragment, Continuation continuation) {
        this.$path = string2;
        this.this$0 = localVideoDetailFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$path;
        LocalVideoDetailFragment localVideoDetailFragment = this.this$0;
        object = new LocalVideoDetailFragment$localVideoPrepare$1(string2, localVideoDetailFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalVideoDetailFragment$localVideoPrepare$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalVideoDetailFragment$localVideoPrepare$1)object).invokeSuspend(object2);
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
            Object object3 = this.$path;
            LocalVideoDetailFragment localVideoDetailFragment = this.this$0;
            object = new LocalVideoDetailFragment$localVideoPrepare$1$1((String)object3, localVideoDetailFragment, null);
            object = d.s((Function2)object);
            object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new LocalVideoDetailFragment$localVideoPrepare$1$2(null);
            object = d.f((b)object, (Function3)object3);
            localVideoDetailFragment = this.this$0;
            String string2 = this.$path;
            object3 = new LocalVideoDetailFragment$localVideoPrepare$1$a(localVideoDetailFragment, string2);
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

