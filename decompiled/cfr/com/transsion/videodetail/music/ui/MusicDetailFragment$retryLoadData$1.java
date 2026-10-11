/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import com.transsion.videodetail.music.ui.MusicDetailFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class MusicDetailFragment$retryLoadData$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ MusicDetailFragment this$0;

    MusicDetailFragment$retryLoadData$1(MusicDetailFragment musicDetailFragment, Continuation continuation) {
        this.this$0 = musicDetailFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MusicDetailFragment musicDetailFragment = this.this$0;
        object = new MusicDetailFragment$retryLoadData$1(musicDetailFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MusicDetailFragment$retryLoadData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MusicDetailFragment$retryLoadData$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        boolean bl = this.label;
        boolean bl2 = true;
        if (bl) {
            if (bl != bl2) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            this.label = bl2;
            long l8 = 1000L;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        object = this.this$0;
        object2 = MusicDetailFragment.S0((MusicDetailFragment)object);
        MusicDetailFragment.W0((MusicDetailFragment)object, (String)object2, bl2, "retryLoadData()");
        return Unit.a;
    }
}

