/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.helper;

import com.transsion.baseui.R$string;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import uh.b;
import uh.b$a;

final class FileHelper$saveToAlbum$2$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $needToast;
    int label;

    FileHelper$saveToAlbum$2$1$1(boolean bl, Continuation continuation) {
        this.$needToast = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$needToast;
        object = new FileHelper$saveToAlbum$2$1$1(bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (FileHelper$saveToAlbum$2$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((FileHelper$saveToAlbum$2$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            boolean bl = this.$needToast;
            if (bl) {
                object = b.a;
                n8 = R$string.post_saved_to_gallery;
                ((b$a)object).d(n8);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

